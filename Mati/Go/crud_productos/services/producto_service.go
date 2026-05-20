package services

import (
	"crud_productos/dto"
	"crud_productos/repositories"
	"crud_productos/utils"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type ProductoServiceInterface interface {
	CrearProducto(producto dto.ProductoRequest) (dto.ProductoResponse, error)
	EliminarProducto(id string) error
	ObtenerProductoByID(id string) (dto.ProductoResponse, error)
	ObtenerProductos(filtro dto.SearchProducto) ([]dto.ProductoResponse, error)
	ActualizarProducto(id string, producto dto.ProductoRequest) (dto.ProductoResponse, error)
}
type ProductoService struct {
	prodRepository repositories.ProductoRepositoryInterface
	catRepository  repositories.CategoriaRepositoryInterface
}

func NewProductoService(prRepo repositories.ProductoRepositoryInterface, catRepository repositories.CategoriaRepositoryInterface) *ProductoService {
	return &ProductoService{
		prodRepository: prRepo,
		catRepository:  catRepository,
	}
}

func (service *ProductoService) CrearProducto(producto dto.ProductoRequest) (dto.ProductoResponse, error) {
	model := utils.ConvertirRequestToModel(producto)
	oidCat, err := primitive.ObjectIDFromHex(producto.CategoriaID)
	if err != nil {
		return dto.ProductoResponse{}, ErrCatIDInvalido
	}
	modelCategoria, err := service.catRepository.ObtenerCategoriaByID(oidCat)
	if err != nil {
		return dto.ProductoResponse{}, ErrCatNoEncontrada
	}
	categoriaResponse := utils.ConvertirCatModelToReponse(modelCategoria)
	resultado, err := service.prodRepository.CrearProducto(model)
	if err != nil {
		return dto.ProductoResponse{}, ErrProdNoCreado
	}
	oid, ok := resultado.InsertedID.(primitive.ObjectID)
	if ok {
		model.ID = oid
		productoResponse := utils.ConvertirModelToResponse(model)
		productoResponse.Categoria = categoriaResponse
		return productoResponse, nil
	}
	return dto.ProductoResponse{}, ErrProdIdIncorrecto
}

func (service *ProductoService) EliminarProducto(id string) error {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return ErrProdIdIncorrecto
	}
	_, err = service.prodRepository.EliminarProducto(oid)
	if err != nil {
		return ErrProdNoEncontrado
	}
	return nil
}
func (service *ProductoService) ObtenerProductoByID(id string) (dto.ProductoResponse, error) {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return dto.ProductoResponse{}, ErrProdIdIncorrecto
	}
	model, err := service.prodRepository.ObtenerProductoByID(oid)
	if err != nil {
		return dto.ProductoResponse{}, ErrProdNoEncontrado
	}
	modelCat, err := service.catRepository.ObtenerCategoriaByID(model.CategoriaID)
	if err != nil {
		return dto.ProductoResponse{}, ErrCatNoEncontrada
	}
	categoriaResponse := utils.ConvertirCatModelToReponse(modelCat)
	productoResponse := utils.ConvertirModelToResponse(model)
	productoResponse.Categoria = categoriaResponse
	return productoResponse, nil
}

func (service *ProductoService) ObtenerProductos(filtro dto.SearchProducto) ([]dto.ProductoResponse, error) {
	productos, err := service.prodRepository.ObtenerProductos(filtro)
	if err != nil {
		return []dto.ProductoResponse{}, ErrProdNoEncontrado
	}
	var productosResponse []dto.ProductoResponse

	for _, pr := range productos {
		categoriaModel, err := service.catRepository.ObtenerCategoriaByID(pr.CategoriaID)
		if err != nil {
			continue
		}
		productoResponse := utils.ConvertirModelToResponse(pr)
		productoResponse.Categoria = utils.ConvertirCatModelToReponse(categoriaModel)
		productosResponse = append(productosResponse, productoResponse)
	}
	return productosResponse, nil
}
func (service *ProductoService) ActualizarProducto(id string, producto dto.ProductoRequest) (dto.ProductoResponse, error) {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return dto.ProductoResponse{}, ErrProdIdIncorrecto
	}
	model := utils.ConvertirRequestToModel(producto)
	model.ID = oid
	categoriaModel, err := service.catRepository.ObtenerCategoriaByID(model.CategoriaID)
	if err != nil {
		return dto.ProductoResponse{}, ErrCatNoEncontrada
	}
	resultado, err := service.prodRepository.ActualizarProducto(model)
	if err != nil {
		return dto.ProductoResponse{}, err
	}
	if resultado.MatchedCount == 0 {
		return dto.ProductoResponse{}, ErrProdNoEncontrado
	}
	prodRespuesta := utils.ConvertirModelToResponse(model)
	prodRespuesta.Categoria = utils.ConvertirCatModelToReponse(categoriaModel)
	return prodRespuesta, nil
}
