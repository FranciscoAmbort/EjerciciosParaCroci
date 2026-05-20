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

type ProductoRepositoryInterface interface {
	CrearProducto(producto model.Producto) (*mongo.InsertOneResult, error)
	ObtenerProductoByID(id primitive.ObjectID) (model.Producto, error)
	EliminarProducto(id primitive.ObjectID) (*mongo.DeleteResult, error)
	ObtenerProductos(filtroParametros dto.SearchProducto) ([]model.Producto, error)
	ActualizarProducto(actualizar model.Producto) (*mongo.UpdateResult, error)
}
type ProductoRepository struct {
	db database.DB
}

func NewProductoRepository(db database.DB) *ProductoRepository {
	return &ProductoRepository{db: db}
}
func (repository ProductoRepository) CrearProducto(producto model.Producto) (*mongo.InsertOneResult, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("productos")
	resultado, err := collection.InsertOne(context.TODO(), producto)
	return resultado, err
}
func (repository ProductoRepository) ObtenerProductoByID(id primitive.ObjectID) (model.Producto, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("productos")
	var producto model.Producto
	filtro := bson.M{"_id": id}
	err := collection.FindOne(context.TODO(), filtro).Decode(&producto)
	return producto, err
}
func (repository ProductoRepository) EliminarProducto(id primitive.ObjectID) (*mongo.DeleteResult, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("productos")
	var filtro = bson.M{"_id": id}
	resultado, err := collection.DeleteOne(context.TODO(), filtro)
	return resultado, err
}
func (repository ProductoRepository) ObtenerProductos(filtroParametros dto.SearchProducto) ([]model.Producto, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("productos")
	filtro := bson.M{}
	if filtroParametros.Nombre != "" {
		filtro["nombre"] = bson.M{"$regex": filtroParametros.Nombre, "$options": "i"}
	}
	if filtroParametros.Descripcion != "" {
		filtro["descripcion"] = bson.M{"$regex": filtroParametros.Descripcion, "$options": "i"}
	}
	cursor, err := collection.Find(context.TODO(), filtro)
	if err != nil {
		return nil, err
	}
	defer cursor.Close(context.Background())
	var productos []model.Producto
	for cursor.Next(context.Background()) {
		var producto model.Producto
		err := cursor.Decode(&producto)
		if err != nil {
			continue
		}
		productos = append(productos, producto)
	}
	return productos, nil
}
func (repository ProductoRepository) ActualizarProducto(actualizar model.Producto) (*mongo.UpdateResult, error) {
	collection := repository.db.GetClient().Database("crud_productos").Collection("productos")
	filtro := bson.M{"_id": actualizar.ID}
	actualizacion := bson.M{"$set": bson.M{
		"categoria_id": actualizar.CategoriaID,
		"nombre":       actualizar.Nombre,
		"descripcion":  actualizar.Descripcion,
		"precio":       actualizar.Precio,
	}}
	resultado, err := collection.UpdateOne(context.TODO(), filtro, actualizacion)
	return resultado, err
}
