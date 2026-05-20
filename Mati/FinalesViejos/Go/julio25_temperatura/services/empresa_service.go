package services

import (
	"errors"
	"julio25_temperatura/dto"
	"math"
)

type EmpresaServiceInterface interface {
	CalcularTemperaturaPromedio(datos dto.TemperaturasRequest) (dto.CalculoResponse, error)
	CalcularDesviacionEstandar(datos dto.TemperaturasRequest) (dto.CalculoResponse, error)
	CalcularProyeccion(datos dto.QueryParameters) ([]dto.ProyeccionTemperatura, error)
}
type EmpresaService struct{}

func NewEmpresaService() *EmpresaService {
	return &EmpresaService{}
}
func (service *EmpresaService) CalcularTemperaturaPromedio(datos dto.TemperaturasRequest) (dto.CalculoResponse, error) {
	var suma float64
	for _, d := range datos.Temperaturas {
		if d < 0 {
			return dto.CalculoResponse{}, errors.New("no puede existir una temperatura negativa")
		}
		suma += d
	}
	return dto.CalculoResponse{
		Resultado: suma / float64(len(datos.Temperaturas)),
	}, nil
}
func (service *EmpresaService) CalcularDesviacionEstandar(datos dto.TemperaturasRequest) (dto.CalculoResponse, error) {
	promedio, err := service.CalcularTemperaturaPromedio(datos)
	if err != nil {
		return dto.CalculoResponse{}, errors.New("no pueden existir numeros negativos")
	}
	var suma float64
	for _, d := range datos.Temperaturas {
		var diferencia = (d - promedio.Resultado)
		var diferenciaAlCuadrado = diferencia * diferencia
		suma += diferenciaAlCuadrado
	}
	var varianza = suma / float64(len(datos.Temperaturas))
	var resultado = math.Sqrt(varianza)
	return dto.CalculoResponse{Resultado: resultado}, nil
}
func (service *EmpresaService) CalcularProyeccion(datos dto.QueryParameters) ([]dto.ProyeccionTemperatura, error) {
	if datos.Anios < 0 || datos.TasaCrecimiento < 0 || datos.TasaCrecimiento > 100 || datos.TemperaturaActual < 0 {
		return []dto.ProyeccionTemperatura{}, errors.New("ocurrio un error, los parametros son incorrectos")
	}
	var tempAnterior = datos.TemperaturaActual
	var resultado []dto.ProyeccionTemperatura
	for i := 0; i < datos.Anios; i++ {
		var p dto.ProyeccionTemperatura
		p.Anio = i + 1
		p.Temperatura = tempAnterior * (1 + datos.TasaCrecimiento/100)
		tempAnterior = p.Temperatura
		resultado = append(resultado, p)
	}
	return resultado, nil
}
