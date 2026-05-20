package repositories

import (
	"context"
	"crud_usuarios/database"
	"crud_usuarios/dto"
	"crud_usuarios/model"

	"go.mongodb.org/mongo-driver/bson"
	"go.mongodb.org/mongo-driver/bson/primitive"
	"go.mongodb.org/mongo-driver/mongo"
)

type UsuarioReposoitoryInterface interface {
	CrearUsuario(u model.Usuario) (*mongo.InsertOneResult, error)
	ObtenerUsuarios(f dto.BuscarUsuario) ([]model.Usuario, error)
	ObtenerUsuarioPorId(id primitive.ObjectID) (model.Usuario, error)
	EliminarUsuario(id primitive.ObjectID) (*mongo.DeleteResult, error)
	ActualizarUsuario(u model.Usuario) (*mongo.UpdateResult, error)
}
type UsuarioRepository struct {
	db database.DB
}

func NewUsuarioRepository(data database.DB) *UsuarioRepository {
	return &UsuarioRepository{
		db: data,
	}
}

func (repository UsuarioRepository) CrearUsuario(u model.Usuario) (*mongo.InsertOneResult, error) {
	collection := repository.db.GetClient().Database("crud_usuarios").Collection("usuarios")
	resultado, err := collection.InsertOne(context.TODO(), u)
	return resultado, err
}
func (repository UsuarioRepository) ObtenerUsuarios(f dto.BuscarUsuario) ([]model.Usuario, error) {
	collection := repository.db.GetClient().Database("crud_usuarios").Collection("usuarios")
	filtro := bson.M{}
	if f.Nombre != "" {
		filtro["nombre"] = bson.M{"$regex": f.Nombre, "$options": "i"}
	}
	if f.Role != "" {
		filtro["rol"] = f.Role
	}
	cursor, err := collection.Find(context.TODO(), filtro)
	if err != nil {
		return []model.Usuario{}, err
	}
	defer cursor.Close(context.Background())
	var usuarios []model.Usuario
	for cursor.Next(context.Background()) {
		var u model.Usuario
		err := cursor.Decode(&u)
		if err != nil {
			continue
		}
		usuarios = append(usuarios, u)
	}
	return usuarios, nil
}
func (repository UsuarioRepository) ObtenerUsuarioPorId(id primitive.ObjectID) (model.Usuario, error) {
	collection := repository.db.GetClient().Database("crud_usuarios").Collection("usuarios")
	filtro := bson.M{"_id": id}
	var usuario model.Usuario
	err := collection.FindOne(context.TODO(), filtro).Decode(&usuario)
	return usuario, err
}
func (repository UsuarioRepository) EliminarUsuario(id primitive.ObjectID) (*mongo.DeleteResult, error) {
	collection := repository.db.GetClient().Database("crud_usuarios").Collection("usuarios")
	filtro := bson.M{"_id": id}
	resultado, err := collection.DeleteOne(context.TODO(), filtro)
	return resultado, err
}
func (repository UsuarioRepository) ActualizarUsuario(u model.Usuario) (*mongo.UpdateResult, error) {
	collection := repository.db.GetClient().Database("crud_usuarios").Collection("usuarios")
	filtro := bson.M{"_id": u.ID}
	actualizacion := bson.M{"$set": bson.M{
		"nombre":      u.Nombre,
		"email":       u.Email,
		"rol":         u.Rol,
		"preferences": u.Preferencias,
	}}
	return collection.UpdateOne(context.TODO(), filtro, actualizacion)
}
