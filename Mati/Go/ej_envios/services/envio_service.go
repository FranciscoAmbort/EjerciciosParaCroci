package services

import (
	"ej_envios/dto"
	"ej_envios/repositories"
	"ej_envios/utils"
	"errors"
	"math/rand"
	"time"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type EnvioServiceInterface interface {
	CrearEnvio(envio dto.EnvioRequest) (dto.EnvioResponse, error)
	ObtenerEnvios(filtro dto.SearchEnvio) ([]dto.EnvioResponse, error)
}
type EnvioService struct {
	repository repositories.EnvioRepositoryInterface
}

func NewEnvioService(repo repositories.EnvioRepositoryInterface) *EnvioService {
	return &EnvioService{
		repository: repo,
	}
}
func (service *EnvioService) CrearEnvio(envio dto.EnvioRequest) (dto.EnvioResponse, error) {
	if envio.CostoBase < 0 || envio.Fecha.IsZero() || envio.Destinatario == "" || envio.Estado == "" {
		return dto.EnvioResponse{}, errors.New("ingrese correctamente los datos")
	}
	model := utils.ConvertirEnvioRequestToModel(envio)
	model.CodigoSeguimiento = generarCodigoAleatorio()
	resultado, err := service.repository.CrearEnvio(model)
	if err != nil {
		return dto.EnvioResponse{}, errors.New("ocurrio un error al crear el envio")
	}
	oid, ok := resultado.InsertedID.(primitive.ObjectID)
	if ok {
		model.ID = oid
		return utils.ConvertirModelToEnvioResponse(model), nil
	}
	return dto.EnvioResponse{}, errors.New("ocurrio un error al intentar procesar el ID")
}
func (service *EnvioService) ObtenerEnvios(filtro dto.SearchEnvio) ([]dto.EnvioResponse, error) {
	models, err := service.repository.ObtenerEnvios(filtro)
	if err != nil {
		return []dto.EnvioResponse{}, errors.New("ocurrio un error al intentar obtener los envios")
	}
	var resultado []dto.EnvioResponse
	for _, m := range models {
		resultado = append(resultado, utils.ConvertirModelToEnvioResponse(m))
	}
	return resultado, nil
}

func generarCodigoAleatorio() int {
	rand.Seed(time.Now().UnixNano())
	return rand.Intn(900000) + 100000
}
