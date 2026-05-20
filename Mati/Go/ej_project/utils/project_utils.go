package utils

import (
	"ej_project/dto"
	"ej_project/model"
)

func ConvertProjectModelToResponse(p model.Project) dto.ProjectResponse {
	return dto.ProjectResponse{
		ID:          p.ID.Hex(),
		Nombre:      p.Name,
		Estado:      p.Estado,
		FechaInicio: p.FechaInicio,
		UsuarioId:   p.UsuarioId,
	}
}
func ConvertProjectRequestToModel(p dto.ProjectRequest) model.Project {
	return model.Project{
		Name:        p.Nombre,
		Estado:      p.Estado,
		FechaInicio: p.FechaInicio,
		UsuarioId:   p.UsuarioId,
	}
}
