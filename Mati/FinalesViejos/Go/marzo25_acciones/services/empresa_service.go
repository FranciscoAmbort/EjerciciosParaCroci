package services

import (
	"errors"
	"marzo25_acciones/dto"
	"math"
)

type EmpresaServiceInterface interface {
	CalcularPromedio(datos dto.PreciosRequest) (dto.CalculoResponse, error)
	CalcularVolatilidadHistorica(datos dto.PreciosRequest) (dto.CalculoResponse, error)
	CalcularProyeccion(query dto.QueryParameters) ([]dto.ProyeccionValor, error)
}
type EmpresaService struct{}

func NewEmpresaService() *EmpresaService {
	return &EmpresaService{}
}
func (service *EmpresaService) CalcularPromedio(datos dto.PreciosRequest) (dto.CalculoResponse, error) {
	var suma float64
	for _, d := range datos.Precios {
		if d < 0 {
			return dto.CalculoResponse{}, errors.New("error al calcular el promedio, existe un numero negativo")
		}
		suma += d
	}
	return dto.CalculoResponse{
		Resultado: suma / float64(len(datos.Precios)),
	}, nil
}
func (service *EmpresaService) CalcularVolatilidadHistorica(datos dto.PreciosRequest) (dto.CalculoResponse, error) {
	resultado, err := service.CalcularPromedio(datos)
	if err != nil {
		return dto.CalculoResponse{}, errors.New("error al calcular, existe un numero negativo")
	}
	var sumaDiferencias float64
	for _, d := range datos.Precios {
		var diferencia = d - resultado.Resultado
		var diferenciaCuadrado = diferencia * diferencia
		sumaDiferencias += diferenciaCuadrado
	}
	var division = sumaDiferencias / float64(len(datos.Precios))
	var desviacion = math.Sqrt(division)
	return dto.CalculoResponse{
		Resultado: desviacion,
	}, nil

}
func (service *EmpresaService) CalcularProyeccion(query dto.QueryParameters) ([]dto.ProyeccionValor, error) {
	if query.Anios < 0 || query.PrecioActual < 0 || query.TasaCrecimiento < 0 || query.TasaCrecimiento > 100 {
		return []dto.ProyeccionValor{}, errors.New("los parametros ingresados son incorrectos")
	}
	var valorAnterior = query.PrecioActual
	var resultado []dto.ProyeccionValor
	for i := 0; i < query.Anios; i++ {
		var p dto.ProyeccionValor
		p.Anio = i + 1
		p.Valor = valorAnterior * (1 + query.TasaCrecimiento/100)
		valorAnterior = p.Valor
		resultado = append(resultado, p)
	}
	return resultado, nil
}
