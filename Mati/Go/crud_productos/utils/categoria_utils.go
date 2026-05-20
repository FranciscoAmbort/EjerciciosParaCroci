package utils

import (
	"crud_productos/dto"
	"crud_productos/model"
)

func ConvertirCatRequestToModel(cat dto.CategoriaRequest) model.Categoria {
	return model.Categoria{
		Nombre:      cat.Nombre,
		Descripcion: cat.Descripcion,
	}
}
func ConvertirCatModelToReponse(cat model.Categoria) dto.CategoriaResponse {
	return dto.CategoriaResponse{
		ID:          cat.ID.Hex(),
		Nombre:      cat.Nombre,
		Descripcion: cat.Descripcion,
	}
}
