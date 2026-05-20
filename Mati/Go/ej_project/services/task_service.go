package services

import (
	"ej_project/dto"
	"ej_project/repositories"
	"ej_project/utils"
	"errors"

	"go.mongodb.org/mongo-driver/bson/primitive"
	"go.mongodb.org/mongo-driver/mongo"
)

type TaskServiceInterface interface {
	CreateTask(t dto.TaskRequest) (dto.TaskResponse, error)
	GetTasksByProject(id string) ([]dto.TaskResponse, error)
	UpdateTask(id string, t dto.TaskRequest) (dto.TaskResponse, error)
}
type TaskService struct {
	taskRepository    repositories.TaskRepositoryInterface
	projectRepository repositories.ProjectRepositoryInterface
}

func NewTaskService(t repositories.TaskRepositoryInterface, p repositories.ProjectRepositoryInterface) *TaskService {
	return &TaskService{
		taskRepository:    t,
		projectRepository: p,
	}
}
func (service *TaskService) CreateTask(t dto.TaskRequest) (dto.TaskResponse, error) {
	model, err := utils.ConvertTaskRequestToModel(t)
	if err != nil {
		return dto.TaskResponse{}, err
	}
	_, err = service.projectRepository.GetProjectById(model.ProjectId)
	if err != nil {
		if err == mongo.ErrNoDocuments {
			return dto.TaskResponse{}, errors.New("el proyecto asociado no existe")
		}
		return dto.TaskResponse{}, err
	}
	resultado, err := service.taskRepository.CreateTask(model)
	if err != nil {
		return dto.TaskResponse{}, err
	}
	oid, ok := resultado.InsertedID.(primitive.ObjectID)
	if ok {
		model.ID = oid
		return utils.ConvertTaskModelToResponse(model), nil
	}
	return dto.TaskResponse{}, errors.New("ocurrio un error al crear la tarea, no se pudo procesar el ID")
}
func (service *TaskService) GetTasksByProject(id string) ([]dto.TaskResponse, error) {
	oid, err := utils.ConvertStringToObjectID(id)
	if err != nil {
		return []dto.TaskResponse{}, err
	}
	tareas, err := service.taskRepository.GetTasksByProject(oid)
	if err != nil {
		return []dto.TaskResponse{}, err
	}
	var tareasResponse []dto.TaskResponse
	for _, t := range tareas {
		tareasResponse = append(tareasResponse, utils.ConvertTaskModelToResponse(t))
	}
	return tareasResponse, nil
}
func (service *TaskService) UpdateTask(id string, t dto.TaskRequest) (dto.TaskResponse, error) {
	model, err := utils.ConvertTaskRequestToModel(t)
	if err != nil {
		return dto.TaskResponse{}, err
	}
	oid, err := utils.ConvertStringToObjectID(id)
	if err != nil {
		return dto.TaskResponse{}, err
	}
	model.ID = oid
	_, err = service.taskRepository.UpdateTask(model)
	if err != nil {
		return dto.TaskResponse{}, err
	}
	return utils.ConvertTaskModelToResponse(model), nil
}
