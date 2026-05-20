package model

import (
	"time"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type Project struct {
	ID          primitive.ObjectID `bson:"_id,omitempty"`
	Name        string             `bson:"nombre"`
	Estado      string             `bson:"estado"`
	FechaInicio time.Time          `bson:"fecha_inicio"`
	UsuarioId   string             `bson:"usuario_id"`
}
