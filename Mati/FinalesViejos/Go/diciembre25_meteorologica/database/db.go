package database

import "go.mongodb.org/mongo-driver/v2/mongo"

type DB interface {
	Connect() error
	Disconnect() error
	GetClient() *mongo.Client
}
