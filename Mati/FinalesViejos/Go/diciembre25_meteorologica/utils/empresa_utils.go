package utils

import (
	"diciembre25_meteorologica/dto"
	"diciembre25_meteorologica/model"
	"time"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

func ConvertirModelToResponse(registro model.Registro) dto.ResultadoResponse {
	return dto.ResultadoResponse{
		Id:           registro.ID.Hex(),
		Fecha:        registro.Fecha,
		Promedio:     registro.Promedio,
		Mediana:      registro.Mediana,
		Desvio:       registro.Desvio,
		Temperaturas: registro.Temperaturas,
		Unidad:       registro.Unidad,
	}
}
func ConvertirEstacionRequestToModel(e dto.EstacionRequest) model.Estacion {
	return model.Estacion{
		Id:            primitive.NewObjectID(),
		Nombre:        e.Nombre,
		Altitud:       e.Altitud,
		Latitud:       e.Latitud,
		Longitud:      e.Longitud,
		FechaCreacion: time.Now(),
	}
}
func ConvertirEstacionModelToResponse(e model.Estacion) dto.EstacionResponse {
	return dto.EstacionResponse{
		Id:            e.Id.Hex(),
		Nombre:        e.Nombre,
		Altitud:       e.Altitud,
		Latitud:       e.Latitud,
		Longitud:      e.Longitud,
		FechaCreacion: e.FechaCreacion,
	}
}
