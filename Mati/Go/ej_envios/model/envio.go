package model

import (
	"time"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type Envio struct {
	ID                primitive.ObjectID `bson:"_id,omitempty"`
	CodigoSeguimiento int                `bson:"codigo_seguimiento"`
	Estado            string             `bson:"estado"`
	CostoBase         float64            `bson:"costo_base"`
	Fecha             time.Time          `bson:"fecha"`
	Destinatario      string             `bson:"destinatario"`
}
