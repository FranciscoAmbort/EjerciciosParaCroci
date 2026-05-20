package repositories

import (
	"context"
	"ej_envios/database"
	"ej_envios/dto"
	"ej_envios/model"

	"go.mongodb.org/mongo-driver/bson"
	"go.mongodb.org/mongo-driver/mongo"
)

type EnvioRepositoryInterface interface {
	CrearEnvio(envio model.Envio) (*mongo.InsertOneResult, error)
	ObtenerEnvios(f dto.SearchEnvio) ([]model.Envio, error)
}
type EventoRepository struct {
	db database.DB
}

func NewEnvioRepository(data database.DB) *EventoRepository {
	return &EventoRepository{
		db: data,
	}
}
func (repository EventoRepository) CrearEnvio(envio model.Envio) (*mongo.InsertOneResult, error) {
	collection := repository.db.GetClient().Database("ej_envios").Collection("envios")
	resultado, err := collection.InsertOne(context.TODO(), envio)
	return resultado, err
}
func (repository EventoRepository) ObtenerEnvios(f dto.SearchEnvio) ([]model.Envio, error) {
	collection := repository.db.GetClient().Database("ej_envios").Collection("envios")
	filtro := bson.M{}
	if f.Estado != "" {
		filtro["estado"] = bson.M{"$regex": f.Estado, "$options": "i"}
	}
	if !f.Fecha.IsZero() {
		filtro["fecha"] = bson.M{"$gte": f.Fecha}
	}
	if f.Destinatario != "" {
		filtro["destinatario"] = bson.M{"$regex": f.Destinatario, "$options": "i"}
	}
	cursor, err := collection.Find(context.TODO(), filtro)
	if err != nil {
		return []model.Envio{}, err
	}
	defer cursor.Close(context.Background())
	var resultado []model.Envio
	for cursor.Next(context.Background()) {
		var m model.Envio
		err := cursor.Decode(&m)
		if err != nil {
			continue
		}
		resultado = append(resultado, m)
	}
	return resultado, nil
}
