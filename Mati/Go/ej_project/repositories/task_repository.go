package repositories

import (
	"context"
	"ej_project/database"
	"ej_project/model"

	"go.mongodb.org/mongo-driver/bson"
	"go.mongodb.org/mongo-driver/bson/primitive"
	"go.mongodb.org/mongo-driver/mongo"
)

type TaskRepositoryInterface interface {
	CreateTask(tarea model.Task) (*mongo.InsertOneResult, error)
	GetTasksByProject(id primitive.ObjectID) ([]model.Task, error)
	UpdateTask(task model.Task) (*mongo.UpdateResult, error)
}
type TaskRepository struct {
	db database.DB
}

func NewTaskRepository(data database.DB) *TaskRepository {
	return &TaskRepository{
		db: data,
	}
}
func (repository TaskRepository) CreateTask(tarea model.Task) (*mongo.InsertOneResult, error) {
	collection := repository.db.GetClient().Database("crud_projects").Collection("tasks")
	resultado, err := collection.InsertOne(context.TODO(), tarea)
	return resultado, err
}
func (repository TaskRepository) GetTasksByProject(id primitive.ObjectID) ([]model.Task, error) {
	collection := repository.db.GetClient().Database("crud_projects").Collection("tasks")
	filtro := bson.M{"project_id": id}
	cursor, err := collection.Find(context.TODO(), filtro)
	if err != nil {
		return []model.Task{}, err
	}
	defer cursor.Close(context.Background())
	var tareas []model.Task
	for cursor.Next(context.Background()) {
		var t model.Task
		err := cursor.Decode(&t)
		if err != nil {
			continue
		}
		tareas = append(tareas, t)
	}
	return tareas, nil
}
func (repository TaskRepository) UpdateTask(task model.Task) (*mongo.UpdateResult, error) {
	collection := repository.db.GetClient().Database("crud_projects").Collection("tasks")
	filtro := bson.M{"_id": task.ID}
	actualizacion := bson.M{"$set": bson.M{
		"titulo":    task.Titulo,
		"prioridad": task.Prioridad,
	}}
	resultado, err := collection.UpdateOne(context.TODO(), filtro, actualizacion)
	return resultado, err
}
