package model

import "go.mongodb.org/mongo-driver/bson/primitive"

type Usuario struct {
	ID           primitive.ObjectID      `bson:"_id,omitempty"`
	Nombre       string                  `bson:"nombre"`
	Email        string                  `bson:"email"`
	Rol          string                  `bson:"rol"`
	Preferencias UsuarioPreferencesModel `bson:"preferences"`
}

type UsuarioPreferencesModel struct {
	Tema           string `bson:"tema"`
	Notificaciones bool   `bson:"notificaciones"`
}
