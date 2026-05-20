package services

import (
	"crud_usuarios/dto"
	"crud_usuarios/repositories"
	"crud_usuarios/utils"
	"errors"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type UsuarioServiceInterface interface {
	CrearUsuario(u dto.UsuarioRequest) (dto.UsuarioResponse, error)
	ObtenerUsuarios(filtro dto.BuscarUsuario) ([]dto.UsuarioResponse, error)
	ObtenerUsuarioPorId(id string) (dto.UsuarioResponse, error)
	ActualizarUsuario(id string, u dto.UsuarioRequest) (dto.UsuarioResponse, error)
	EliminarUsuario(id string) error
}
type UsuarioService struct {
	repository repositories.UsuarioReposoitoryInterface
}

func NewUsuarioService(repo repositories.UsuarioReposoitoryInterface) *UsuarioService {
	return &UsuarioService{
		repository: repo,
	}
}
func (service *UsuarioService) CrearUsuario(u dto.UsuarioRequest) (dto.UsuarioResponse, error) {
	model := utils.ConvertirUsuarioRequestToModel(u)
	resultado, err := service.repository.CrearUsuario(model)
	if err != nil {
		return dto.UsuarioResponse{}, err
	}
	oid, ok := resultado.InsertedID.(primitive.ObjectID)
	if ok {
		model.ID = oid
		return utils.ConvertirUsuarioModelToResponse(model), nil
	}
	return dto.UsuarioResponse{}, errors.New("ocurrio un error al crear el usuario")
}
func (service *UsuarioService) ObtenerUsuarios(filtro dto.BuscarUsuario) ([]dto.UsuarioResponse, error) {
	usuarios, err := service.repository.ObtenerUsuarios(filtro)
	if err != nil {
		return []dto.UsuarioResponse{}, err
	}
	var usuariosResponse []dto.UsuarioResponse
	for _, u := range usuarios {
		usuariosResponse = append(usuariosResponse, utils.ConvertirUsuarioModelToResponse(u))
	}
	return usuariosResponse, nil
}
func (service *UsuarioService) ObtenerUsuarioPorId(id string) (dto.UsuarioResponse, error) {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return dto.UsuarioResponse{}, err
	}
	usuario, err := service.repository.ObtenerUsuarioPorId(oid)
	if err != nil {
		return dto.UsuarioResponse{}, err
	}
	return utils.ConvertirUsuarioModelToResponse(usuario), nil
}
func (service *UsuarioService) ActualizarUsuario(id string, u dto.UsuarioRequest) (dto.UsuarioResponse, error) {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return dto.UsuarioResponse{}, err
	}
	model := utils.ConvertirUsuarioRequestToModel(u)
	model.ID = oid
	resultado, err := service.repository.ActualizarUsuario(model)
	if err != nil {
		return dto.UsuarioResponse{}, err
	}
	if resultado.MatchedCount == 0 {
		return dto.UsuarioResponse{}, errors.New("usuario no encontrado")
	}
	return utils.ConvertirUsuarioModelToResponse(model), nil
}
func (service *UsuarioService) EliminarUsuario(id string) error {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return err
	}
	resultado, err := service.repository.EliminarUsuario(oid)
	if err != nil {
		return err
	}
	if resultado.DeletedCount == 0 {
		return errors.New("usuario no encontrado")
	}
	return nil
}
