package utils

import (
	"crud_aviones/dto"
	"crud_aviones/model"
)

func ConvertModelToResponse(avion model.Avion) dto.AvionResponse {
	return dto.AvionResponse{
		ID:                avion.ID.Hex(),
		Nombre:            avion.Nombre,
		Modelo:            avion.Modelo,
		CantidadPasajeros: avion.CantidadPasajeros,
	}
}
func ConvertRequestToModel(avion dto.AvionRequest) model.Avion {
	return model.Avion{
		Nombre:            avion.Nombre,
		Modelo:            avion.Modelo,
		CantidadPasajeros: avion.CantidadPasajeros,
	}
}
