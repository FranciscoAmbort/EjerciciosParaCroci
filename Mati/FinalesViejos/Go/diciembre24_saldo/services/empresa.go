package services

import (
	"diciembre24_saldo/dto"
	"errors"
	"math"
)

type EmpresaServiceInterface interface {
	CalculoPresupuesto(datos dto.IngresosRequest) (dto.BalanceResponse, error)
	CalcularInteresCompuesto(datos dto.DatosRequest) (dto.MontoTotalResponse, error)
	CalcularTablaAmortizacion(datos dto.DatosRequest) ([]dto.AmortizacionResponse, error)
}
type EmpresaService struct{}

func NewEmpresaService() *EmpresaService {
	return &EmpresaService{}
}
func (service *EmpresaService) CalculoPresupuesto(datos dto.IngresosRequest) (dto.BalanceResponse, error) {
	var sumaIngresos float64
	var sumaGastos float64
	for _, d := range datos.Ingresos {
		if d < 0 {
			return dto.BalanceResponse{}, errors.New("no puede haber numeros negativos")
		}
		sumaIngresos += d
	}
	for _, d := range datos.Gastos {
		if d < 0 {
			return dto.BalanceResponse{}, errors.New("no puede haber numeros negativos")
		}
		sumaGastos += d
	}
	return dto.BalanceResponse{Balance: sumaIngresos - sumaGastos}, nil
}
func (service *EmpresaService) CalcularInteresCompuesto(datos dto.DatosRequest) (dto.MontoTotalResponse, error) {
	if datos.Anios < 0 || datos.CapitalInicial < 0 || datos.TasaInteres < 0 || datos.TasaInteres > 100 {
		return dto.MontoTotalResponse{}, errors.New("ingrese correctamente los parametros")
	}
	base := 1 + datos.TasaInteres/100
	resultado := math.Pow(base, datos.Anios)
	return dto.MontoTotalResponse{
		MontoTotal: datos.CapitalInicial * resultado,
	}, nil
}
func (service *EmpresaService) CalcularTablaAmortizacion(datos dto.DatosRequest) ([]dto.AmortizacionResponse, error) {
	if datos.Anios < 0 || datos.CapitalInicial < 0 || datos.TasaInteres < 0 || datos.TasaInteres > 100 {
		return []dto.AmortizacionResponse{}, errors.New("ingrese correctamente los parametros")
	}
	var resultado []dto.AmortizacionResponse
	var saldoAnterior = datos.CapitalInicial
	for i := 0; i < int(datos.Anios); i++ {
		var r dto.AmortizacionResponse
		r.Anio = float64(i) + 1
		r.Intereses = saldoAnterior * datos.TasaInteres / 100
		r.SaldoFinal = saldoAnterior + r.Intereses
		saldoAnterior = r.SaldoFinal
		resultado = append(resultado, r)
	}
	return resultado, nil
}
