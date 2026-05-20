package services

import (
	"ej_project/dto"
	"ej_project/repositories"
	"ej_project/utils"
	"errors"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type ProjectServiceInterface interface {
	CreateProject(p dto.ProjectRequest) (dto.ProjectResponse, error)
	DeleteProject(id string) error
	GetProjects(f dto.SearchProject) ([]dto.ProjectResponse, error)
}
type ProjectService struct {
	repository repositories.ProjectRepositoryInterface
}

func NewProjectService(repo repositories.ProjectRepositoryInterface) *ProjectService {
	return &ProjectService{
		repository: repo,
	}
}
func (service *ProjectService) CreateProject(p dto.ProjectRequest) (dto.ProjectResponse, error) {
	projectModel := utils.ConvertProjectRequestToModel(p)
	resultado, err := service.repository.CreateProject(projectModel)
	if err != nil {
		return dto.ProjectResponse{}, err
	}
	oid, ok := resultado.InsertedID.(primitive.ObjectID)
	if ok {
		projectModel.ID = oid
		return utils.ConvertProjectModelToResponse(projectModel), nil
	}
	return dto.ProjectResponse{}, errors.New("ocurrio un error al procesar el ID")
}
func (service *ProjectService) DeleteProject(id string) error {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return err
	}
	resultado, err := service.repository.DeleteProject(oid)
	if err != nil || resultado.DeletedCount == 0 {
		return err
	}
	return nil
}
func (service *ProjectService) GetProjects(f dto.SearchProject) ([]dto.ProjectResponse, error) {
	proyectos, err := service.repository.GetProjects(f)
	if err != nil {
		return []dto.ProjectResponse{}, err
	}
	var proyectosReponse []dto.ProjectResponse
	for _, p := range proyectos {
		projectResponse := utils.ConvertProjectModelToResponse(p)
		proyectosReponse = append(proyectosReponse, projectResponse)
	}
	return proyectosReponse, nil
}
