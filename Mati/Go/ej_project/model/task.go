package model

import (
	"time"

	"go.mongodb.org/mongo-driver/bson/primitive"
)

type Task struct {
	ID          primitive.ObjectID `bson:"_id,omitempty"`
	Titulo      string             `bson:"titulo"`
	ProjectId   primitive.ObjectID `bson:"project_id"`
	Prioridad   int                `bson:"prioridad"`
	FechaLimite time.Time          `bson:"fecha_limite"`
}
