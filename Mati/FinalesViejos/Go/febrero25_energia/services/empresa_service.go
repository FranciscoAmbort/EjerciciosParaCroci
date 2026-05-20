package services

import (
	"errors"
	"febrero25_energia/dto"
)

type EmpresaServiceInterface interface {
	CalcularConsumo(datos dto.ConsumosRequest) (dto.CostoResponse, error)
	CalcularCostoConsumo(datos dto.ConsumoMensualRequest) (dto.CostoResponse, error)
	GenerarTablaProyeccion(datos dto.QueryParameters) ([]dto.ProyeccionConsumo, error)
}
type EmpresaService struct{}

func NewEmpresaService() *EmpresaService {
	return &EmpresaService{}
}
func (service *EmpresaService) CalcularConsumo(datos dto.ConsumosRequest) (dto.CostoResponse, error) {
	var suma float64
	for _, i := range datos.Consumos {
		if i < 0 {
			return dto.CostoResponse{}, errors.New("error: se encontro un consumo negativo")
		}
		suma += i
	}
	return dto.CostoResponse{Total: suma / float64(len(datos.Consumos))}, nil
}
func (service *EmpresaService) CalcularCostoConsumo(datos dto.ConsumoMensualRequest) (dto.CostoResponse, error) {
	if datos.ConsumoMensual < 0 || datos.CostoPorKWh < 0 {
		return dto.CostoResponse{}, errors.New("error: se encontro un consumo negativo")
	}
	return dto.CostoResponse{Total: datos.ConsumoMensual * datos.CostoPorKWh}, nil
}
func (service *EmpresaService) GenerarTablaProyeccion(datos dto.QueryParameters) ([]dto.ProyeccionConsumo, error) {
	if datos.Anios < 0 || datos.ConsumoMensual < 0 || datos.TasaAumento < 0 || datos.TasaAumento > 100 {
		return []dto.ProyeccionConsumo{}, errors.New("error: se encontro un consumo negativo")
	}
	var consumoAnterior = datos.ConsumoMensual
	var resultado []dto.ProyeccionConsumo
	for i := 0; i < datos.Anios; i++ {
		var p dto.ProyeccionConsumo
		p.Anio = i + 1
		p.Consumo = consumoAnterior * (1 + datos.TasaAumento/100)
		consumoAnterior = p.Consumo
		resultado = append(resultado, p)
	}
	return resultado, nil
}
