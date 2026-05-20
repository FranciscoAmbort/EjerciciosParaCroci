package services

import (
	"crud_aviones/dto"
	"crud_aviones/repositories"
	"crud_aviones/utils"
	"errors"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type AvionInterface interface {
	CrearAvion(avion dto.AvionRequest) (dto.AvionResponse, error)
	ObtenerAvionPorID(id string) (dto.AvionResponse, error)
	ActualizarAvion(id string, avion dto.AvionRequest) (dto.AvionResponse, error)
	EliminarAvion(id string) error
	BuscarAviones(filtro dto.SearchRequest) ([]dto.AvionResponse, error)
}
type AvionService struct {
	repository repositories.AvionRepositoryInterface
}

func NewAvionService(repository repositories.AvionRepositoryInterface) *AvionService {
	return &AvionService{
		repository: repository,
	}
}

func (service *AvionService) CrearAvion(avion dto.AvionRequest) (dto.AvionResponse, error) {
	modelAvion := utils.ConvertRequestToModel(avion)
	result, err := service.repository.InsertarAvion(modelAvion)
	if err != nil {
		return dto.AvionResponse{}, err
	}
	if oid, ok := result.InsertedID.(primitive.ObjectID); ok {
		modelAvion.ID = oid
		return utils.ConvertModelToResponse(modelAvion), nil
	}
	return dto.AvionResponse{}, errors.New("ocurrio un error al obtener el ID del avion insertado")
}

func (service *AvionService) ObtenerAvionPorID(id string) (dto.AvionResponse, error) {
	objectId, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return dto.AvionResponse{}, err
	}
	avion, err := service.repository.ObtenerAvionPorID(objectId)
	if err != nil {
		return dto.AvionResponse{}, err
	}
	return utils.ConvertModelToResponse(avion), nil
}
func (service *AvionService) ActualizarAvion(id string, avion dto.AvionRequest) (dto.AvionResponse, error) {
	objectId, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return dto.AvionResponse{}, err
	}
	modelAvion := utils.ConvertRequestToModel(avion)
	modelAvion.ID = objectId
	_, err = service.repository.ModificarAvion(modelAvion)
	if err != nil {
		return dto.AvionResponse{}, err
	}
	return utils.ConvertModelToResponse(modelAvion), nil
}
func (service *AvionService) EliminarAvion(id string) error {
	objectId, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return errors.New("ID invalido")
	}
	_, err = service.repository.EliminarAvion(objectId)
	if err != nil {
		return err
	}
	return nil
}
func (service *AvionService) BuscarAviones(filtro dto.SearchRequest) ([]dto.AvionResponse, error) {
	aviones, err := service.repository.ObtenerAviones(filtro.Nombre)
	if err != nil {
		return nil, err
	}
	var resultado []dto.AvionResponse
	for _, avion := range aviones {
		resultado = append(resultado, utils.ConvertModelToResponse(avion))
	}
	return resultado, nil
}
