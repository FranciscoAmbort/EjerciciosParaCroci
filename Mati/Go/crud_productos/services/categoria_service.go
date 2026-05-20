package services

import (
	"crud_productos/dto"
	"crud_productos/repositories"
	"crud_productos/utils"

	"go.mongodb.org/mongo-driver/bson/primitive"
	"go.mongodb.org/mongo-driver/mongo"
)

type CategoriaServiceInterface interface {
	CrearCategoria(categoria dto.CategoriaRequest) (dto.CategoriaResponse, error)
	EliminarCategoria(id string) error
	ObtenerCategorias(fil dto.SearchCategoria) ([]dto.CategoriaResponse, error)
	ObtenerCategoriaByID(id string) (dto.CategoriaResponse, error)
	ActualizarCategoria(id string, cat dto.CategoriaRequest) (dto.CategoriaResponse, error)
}
type CategoriaService struct {
	catRepository repositories.CategoriaRepositoryInterface
}

func NewCategoriaService(repo repositories.CategoriaRepositoryInterface) *CategoriaService {
	return &CategoriaService{
		catRepository: repo,
	}
}
func (service *CategoriaService) CrearCategoria(categoria dto.CategoriaRequest) (dto.CategoriaResponse, error) {
	catModel := utils.ConvertirCatRequestToModel(categoria)
	resultado, err := service.catRepository.CrearCategoria(catModel)
	if err != nil {
		return dto.CategoriaResponse{}, err
	}
	oid, ok := resultado.InsertedID.(primitive.ObjectID)
	if ok {
		catModel.ID = oid
		return utils.ConvertirCatModelToReponse(catModel), nil
	}
	return dto.CategoriaResponse{}, ErrCatIDInvalido
}

func (service *CategoriaService) EliminarCategoria(id string) error {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return ErrCatIDInvalido
	}
	resultado, err := service.catRepository.EliminarCategoria(oid)
	if err != nil {
		return err
	}
	if resultado.DeletedCount == 0 {
		return ErrCatNoEncontrada
	}
	return nil
}
func (service *CategoriaService) ObtenerCategorias(fil dto.SearchCategoria) ([]dto.CategoriaResponse, error) {
	categorias, err := service.catRepository.ObtenerCategorias(fil)
	if err != nil {
		return []dto.CategoriaResponse{}, err
	}
	var categoriasResponse []dto.CategoriaResponse
	for _, cate := range categorias {
		categoriaResponse := utils.ConvertirCatModelToReponse(cate)
		categoriasResponse = append(categoriasResponse, categoriaResponse)
	}
	return categoriasResponse, nil
}
func (service *CategoriaService) ObtenerCategoriaByID(id string) (dto.CategoriaResponse, error) {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return dto.CategoriaResponse{}, ErrCatIDInvalido
	}
	categoria, err := service.catRepository.ObtenerCategoriaByID(oid)
	if err != nil {
		if err == mongo.ErrNoDocuments {
			return dto.CategoriaResponse{}, ErrCatNoEncontrada
		}
		return dto.CategoriaResponse{}, err
	}
	return utils.ConvertirCatModelToReponse(categoria), nil
}
func (service *CategoriaService) ActualizarCategoria(id string, cat dto.CategoriaRequest) (dto.CategoriaResponse, error) {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return dto.CategoriaResponse{}, ErrCatIDInvalido
	}
	model := utils.ConvertirCatRequestToModel(cat)
	model.ID = oid
	resultado, err := service.catRepository.ActualizarCategoria(model)
	if err != nil {
		return dto.CategoriaResponse{}, err
	}
	if resultado.MatchedCount == 0 {
		return dto.CategoriaResponse{}, ErrCatNoEncontrada
	}
	catResponse := utils.ConvertirCatModelToReponse(model)
	return catResponse, nil
}
