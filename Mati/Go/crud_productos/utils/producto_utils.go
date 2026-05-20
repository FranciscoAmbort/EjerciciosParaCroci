package utils

import (
	"crud_productos/dto"
	"crud_productos/model"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

func ConvertirModelToResponse(prod model.Producto) dto.ProductoResponse {
	return dto.ProductoResponse{
		ID:          prod.ID.Hex(),
		Nombre:      prod.Nombre,
		Descripcion: prod.Descripcion,
		Precio:      prod.Precio,
	}
}
func ConvertirRequestToModel(prod dto.ProductoRequest) model.Producto {
	oid, err := primitive.ObjectIDFromHex(prod.CategoriaID)
	if err != nil {
		return model.Producto{}
	}
	return model.Producto{
		Nombre:      prod.Nombre,
		Descripcion: prod.Descripcion,
		Precio:      prod.Precio,
		CategoriaID: oid,
	}
}
