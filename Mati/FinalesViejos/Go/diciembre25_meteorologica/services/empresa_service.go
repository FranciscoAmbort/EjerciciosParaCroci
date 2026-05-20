package services

import (
	"diciembre25_meteorologica/dto"
	"diciembre25_meteorologica/model"
	"diciembre25_meteorologica/repositories"
	"diciembre25_meteorologica/utils"
	"errors"
	"math"
	"sort"
	"time"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type EmpresaServiceInterface interface {
	CrearRegistro(datos dto.TemperaturaRequest) (dto.ResultadoResponse, error)
	CrearEstacion(estacion dto.EstacionRequest) (dto.EstacionResponse, error)
	GenerarProyeccion(parametros dto.QueryParametrs) ([]dto.Proyeccion, error)
	GenerarReporteConsolidado(filtro dto.BuscarMetricas) ([]dto.ReporteIndividual, error)
}
type EmpresaService struct {
	repository repositories.EmpresaRepositoryInterface
}

func NewEmpresaService(repo repositories.EmpresaRepositoryInterface) *EmpresaService {
	return &EmpresaService{
		repository: repo,
	}
}
func (service *EmpresaService) CrearRegistro(datos dto.TemperaturaRequest) (dto.ResultadoResponse, error) {
	promedio, err := calcularPromedio(datos)
	if err != nil {
		return dto.ResultadoResponse{}, errors.New("ocurrio un error al calcular el promedio")
	}
	sort.Float64s(datos.Temperaturas)
	var cantidad = len(datos.Temperaturas)
	var mediana float64
	if cantidad%2 == 0 {
		mediana = (datos.Temperaturas[cantidad/2-1] + datos.Temperaturas[cantidad/2]) / 2
	} else {
		mediana = datos.Temperaturas[cantidad/2]
	}
	desviacion := calcularDesviacionEstandar(promedio, datos)
	var model = model.Registro{
		ID:           primitive.NewObjectID(),
		Fecha:        time.Now(),
		Promedio:     promedio,
		Mediana:      mediana,
		Desvio:       desviacion,
		Unidad:       datos.Unidad,
		Temperaturas: datos.Temperaturas,
	}
	_, err = service.repository.CrearRegistro(model)
	if err != nil {
		return dto.ResultadoResponse{}, errors.New("ocurrio un error al guardar los datos")
	}
	return utils.ConvertirModelToResponse(model), nil
}

func calcularPromedio(datos dto.TemperaturaRequest) (float64, error) {
	var suma float64
	for _, valor := range datos.Temperaturas {
		if valor < 0 {
			return 0.0, errors.New("ocurrio, un error, no pueden existir temperaturas negativas")
		}
		suma += valor
	}
	return suma / float64(len(datos.Temperaturas)), nil
}
func calcularDesviacionEstandar(promedio float64, datos dto.TemperaturaRequest) float64 {
	var sumaDiferencias float64
	for _, temp := range datos.Temperaturas {
		var diferencia = temp - promedio
		var diferenciaCuadrado = diferencia * diferencia
		sumaDiferencias += diferenciaCuadrado
	}
	var numDividido = sumaDiferencias / float64(len(datos.Temperaturas))
	return math.Sqrt(numDividido)
}
func (service *EmpresaService) CrearEstacion(estacion dto.EstacionRequest) (dto.EstacionResponse, error) {
	if estacion.Nombre == "" {
		return dto.EstacionResponse{}, errors.New("ingrese el nombre de la estacion")
	}
	model := utils.ConvertirEstacionRequestToModel(estacion)
	_, err := service.repository.CrearEstacion(model)
	if err != nil {
		return dto.EstacionResponse{}, errors.New("ocurrio un errror al intentar guardar la estacion")
	}
	return utils.ConvertirEstacionModelToResponse(model), nil
}
func (service *EmpresaService) GenerarProyeccion(parametros dto.QueryParametrs) ([]dto.Proyeccion, error) {
	if parametros.Anios < 0 || parametros.Tasa < 0 || parametros.Temperatura < 0 || parametros.Tasa > 100 {
		return []dto.Proyeccion{}, errors.New("ocurrio un error")
	}
	var tempAnterior = parametros.Temperatura
	var resultado []dto.Proyeccion
	for i := 0; i < parametros.Anios; i++ {
		var p dto.Proyeccion
		p.Anio = i + 1
		p.Temperatura = tempAnterior * (1 + parametros.Tasa/100)
		tempAnterior = p.Temperatura
		resultado = append(resultado, p)
	}
	return resultado, nil
}
func (service *EmpresaService) GenerarReporteConsolidado(filtro dto.BuscarMetricas) ([]dto.ReporteIndividual, error) {
	resultado, err := service.repository.GenerarReporte(filtro)
	if err != nil {
		return []dto.ReporteIndividual{}, errors.New("ocurrio un error al intentar obtener los registros")
	}
	var reportes []dto.ReporteIndividual
	for _, r := range resultado {
		reportes = append(reportes, dto.ReporteIndividual{
			Tipo:      "promedio",
			Resultado: r.Promedio,
			Fecha:     r.Fecha,
		})
		reportes = append(reportes, dto.ReporteIndividual{
			Tipo:      "mediana",
			Resultado: r.Mediana,
			Fecha:     r.Fecha,
		})
		reportes = append(reportes, dto.ReporteIndividual{
			Tipo:      "desvio",
			Resultado: r.Desvio,
			Fecha:     r.Fecha,
		})
	}
	return reportes, nil
}
