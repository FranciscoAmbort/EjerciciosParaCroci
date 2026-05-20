package repositories

import (
	"context"
	"crud_productos/database"
	"crud_productos/dto"
	"crud_productos/model"

	"go.mongodb.org/mongo-driver/bson"
	"go.mongodb.org/mongo-driver/bson/primitive"
	"go.mongodb.org/mongo-driver/mongo"
)

type CategoriaRepositoryInterface interface {
	CrearCategoria(cat model.Categoria) (*mongo.InsertOneResult, error)
	EliminarCategoria(id primitive.ObjectID) (*mongo.DeleteResult, error)
	ObtenerCategoriaByID(id primitive.ObjectID) (model.Categoria, error)
	ObtenerCategorias(filtroParam dto.SearchCategoria) ([]model.Categoria, error)
	ActualizarCategoria(cat model.Categoria) (*mongo.UpdateResult, error)
}
type CategoriaRepository struct {
	db database.DB
}

func NewCategoriaRepository(db database.DB) *CategoriaRepository {
	return &CategoriaRepository{db: db}
}

func (repository CategoriaRepository) CrearCategoria(cat model.Categoria) (*mongo.InsertOneResult, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("categorias")
	resultado, err := collection.InsertOne(context.TODO(), cat)
	return resultado, err
}
func (repository CategoriaRepository) EliminarCategoria(id primitive.ObjectID) (*mongo.DeleteResult, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("categorias")
	filtro := bson.M{"_id": id}
	resultado, err := collection.DeleteOne(context.TODO(), filtro)
	return resultado, err
}
func (repository CategoriaRepository) ObtenerCategoriaByID(id primitive.ObjectID) (model.Categoria, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("categorias")
	filtro := bson.M{"_id": id}
	var categoria model.Categoria
	err := collection.FindOne(context.TODO(), filtro).Decode(&categoria)
	return categoria, err
}
func (repository CategoriaRepository) ObtenerCategorias(filtroParam dto.SearchCategoria) ([]model.Categoria, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("categorias")
	filtro := bson.M{}
	if filtroParam.Nombre != "" {
		filtro["nombre"] = bson.M{"$regex": filtroParam.Nombre, "$options": "i"}
	}
	if filtroParam.Descripcion != "" {
		filtro["descripcion"] = bson.M{"$regex": filtroParam.Descripcion, "$options": "i"}
	}
	cursor, err := collection.Find(context.TODO(), filtro)
	if err != nil {
		return nil, err
	}
	defer cursor.Close(context.Background())
	var categorias []model.Categoria
	for cursor.Next(context.Background()) {
		var cat model.Categoria
		err := cursor.Decode(&cat)
		if err != nil {
			continue
		}
		categorias = append(categorias, cat)
	}
	return categorias, nil
}
func (repository CategoriaRepository) ActualizarCategoria(cat model.Categoria) (*mongo.UpdateResult, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("categorias")
	filtro := bson.M{"_id": cat.ID}
	actualizacion := bson.M{"$set": bson.M{
		"nombre":      cat.Nombre,
		"descripcion": cat.Descripcion,
	}}
	resultado, err := collection.UpdateOne(context.TODO(), filtro, actualizacion)
	return resultado, err
}
