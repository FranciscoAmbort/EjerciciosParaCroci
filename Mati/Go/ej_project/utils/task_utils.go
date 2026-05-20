package utils

import (
	"ej_project/dto"
	"ej_project/model"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

func ConvertTaskModelToResponse(t model.Task) dto.TaskResponse {
	return dto.TaskResponse{
		ID:          t.ID.Hex(),
		Titulo:      t.Titulo,
		Prioridad:   t.Prioridad,
		FechaLimite: t.FechaLimite,
		ProjectId:   t.ProjectId.Hex(),
	}
}
func ConvertTaskRequestToModel(t dto.TaskRequest) (model.Task, error) {
	oid, err := ConvertStringToObjectID(t.ProjectId)
	if err != nil {
		return model.Task{}, err
	}
	return model.Task{
		Titulo:      t.Titulo,
		Prioridad:   t.Prioridad,
		FechaLimite: t.FechaLimite,
		ProjectId:   oid,
	}, nil
}
func ConvertStringToObjectID(id string) (primitive.ObjectID, error) {
	oid, err := primitive.ObjectIDFromHex(id)
	if err != nil {
		return primitive.NilObjectID, err
	}
	return oid, nil
}
