package repositories

import (
	"context"
	"ej_project/database"
	"ej_project/dto"
	"ej_project/model"

	"go.mongodb.org/mongo-driver/bson"
	"go.mongodb.org/mongo-driver/bson/primitive"
	"go.mongodb.org/mongo-driver/mongo"
)

type ProjectRepositoryInterface interface {
	CreateProject(project model.Project) (*mongo.InsertOneResult, error)
	DeleteProject(id primitive.ObjectID) (*mongo.DeleteResult, error)
	GetProjects(f dto.SearchProject) ([]model.Project, error)
	GetProjectById(id primitive.ObjectID) (model.Project, error)
}
type ProjectRepository struct {
	db database.DB
}

func NewProjectRepository(database database.DB) *ProjectRepository {
	return &ProjectRepository{
		db: database}
}

func (repository ProjectRepository) CreateProject(project model.Project) (*mongo.InsertOneResult, error) {
	collection := repository.db.GetClient().Database("crud_projects").Collection("projects")
	resultado, err := collection.InsertOne(context.TODO(), project)
	return resultado, err
}
func (repository ProjectRepository) DeleteProject(id primitive.ObjectID) (*mongo.DeleteResult, error) {
	collection := repository.db.GetClient().Database("crud_projects").Collection("projects")
	filtro := bson.M{"id": id}
	resultado, err := collection.DeleteOne(context.TODO(), filtro)
	return resultado, err
}
func (repository ProjectRepository) GetProjects(f dto.SearchProject) ([]model.Project, error) {
	collection := repository.db.GetClient().Database("crud_projects").Collection("projects")
	filtro := bson.M{}
	if f.Nombre != "" {
		filtro["nombre"] = bson.M{"$regex": f.Nombre, "$options": "i"}
	}
	if f.Estado != "" {
		filtro["estado"] = bson.M{"$regex": f.Estado, "$options": "i"}
	}
	if !f.FechaInicio.IsZero() {
		filtro["fecha_inicio"] = bson.M{"$gt": f.FechaInicio}
	}
	cursor, err := collection.Find(context.TODO(), filtro)
	if err != nil {
		return nil, err
	}
	defer cursor.Close(context.Background())
	var projects []model.Project
	for cursor.Next(context.Background()) {
		var p model.Project
		err := cursor.Decode(&p)
		if err != nil {
			continue
		}
		projects = append(projects, p)
	}
	return projects, nil
}
func (repository ProjectRepository) GetProjectById(id primitive.ObjectID) (model.Project, error) {
	collection := repository.db.GetClient().Database("crud_projects").Collection("projects")
	filtro := bson.M{"_id": id}
	var project model.Project
	err := collection.FindOne(context.TODO(), filtro).Decode(&project)
	if err != nil {
		return model.Project{}, err
	}
	return project, nil
}
