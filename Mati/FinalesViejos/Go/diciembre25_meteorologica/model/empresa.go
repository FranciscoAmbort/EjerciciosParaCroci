package model

import (
	"time"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type Registro struct {
	ID           primitive.ObjectID `bson:"_id,omitempty"`
	Fecha        time.Time          `bson:"fecha"`
	Promedio     float64            `bson:"promedio"`
	Mediana      float64            `bson:"mediana"`
	Desvio       float64            `bson:"desvio"`
	Unidad       string             `bson:"unidad"`
	Temperaturas []float64          `bson:"temperaturas"`
}
type Estacion struct {
	Id            primitive.ObjectID `bson:"_id,omitempty"`
	Nombre        string             `bson:"nombre"`
	Latitud       float64            `bson:"latitud"`
	Longitud      float64            `bson:"longitud"`
	Altitud       float64            `bson:"altitud"`
	FechaCreacion time.Time          `bson:"fecha_creacion"`
}
