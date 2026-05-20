package repositories

import (
	"context"
	"diciembre25_meteorologica/database"
	"diciembre25_meteorologica/dto"
	"diciembre25_meteorologica/model"

	"go.mongodb.org/mongo-driver/v2/bson"
	"go.mongodb.org/mongo-driver/v2/mongo"
)

type EmpresaRepositoryInterface interface {
	CrearRegistro(registro model.Registro) (*mongo.InsertOneResult, error)
	CrearEstacion(estacion model.Estacion) (*mongo.InsertOneResult, error)
	GenerarReporte(f dto.BuscarMetricas) ([]model.Registro, error)
}
type EmpresaRepository struct {
	db database.DB
}

func NewEmpresaRepository(data database.DB) *EmpresaRepository {
	return &EmpresaRepository{
		db: data}
}
func (repository *EmpresaRepository) CrearRegistro(registro model.Registro) (*mongo.InsertOneResult, error) {
	collection := repository.db.GetClient().Database("estacion_meteorologica").Collection("registros")
	resultado, err := collection.InsertOne(context.TODO(), registro)
	return resultado, err
}
func (repository *EmpresaRepository) CrearEstacion(estacion model.Estacion) (*mongo.InsertOneResult, error) {
	collection := repository.db.GetClient().Database("estacion_meteorologica").Collection("estaciones")
	resultado, err := collection.InsertOne(context.TODO(), estacion)
	return resultado, err
}
func (repository *EmpresaRepository) GenerarReporte(f dto.BuscarMetricas) ([]model.Registro, error) {
	collection := repository.db.GetClient().Database("estacion_meteorologica").Collection("registros")
	var filtro = bson.M{}
	filtro["fecha"] = bson.M{"$gte": f.Fecha}
	cursor, err := collection.Find(context.TODO(), filtro)
	if err != nil {
		return []model.Registro{}, err
	}
	defer cursor.Close(context.Background())
	var resultado []model.Registro
	for cursor.Next(context.Background()) {
		var e model.Registro
		err := cursor.Decode(&e)
		if err != nil {
			continue
		}
		resultado = append(resultado, e)
	}
	return resultado, nil
}
