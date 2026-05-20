package main

import (
	"ej_envios/database"
	"ej_envios/handlers"
	"ej_envios/middlewares"
	"ej_envios/repositories"
	"ej_envios/services"

	"github.com/gin-gonic/gin"
)

var (
	router  *gin.Engine
	handler *handlers.EnvioHandler
)

func main() {
	router = gin.Default()
	dependencies()
	mappingRoutes()
	router.Run(":8080")
}

func dependencies() {
	var db database.DB
	var repository repositories.EnvioRepositoryInterface
	var service services.EnvioServiceInterface
	db = database.NewMongoDB()
	repository = repositories.NewEnvioRepository(db)
	service = services.NewEnvioService(repository)
	handler = handlers.NewEnvioHandler(service)
}
func mappingRoutes() {
	rutas := router.Group("/api").Use(middlewares.CheckHeader())
	{
		rutas.POST("/envio", handler.CrearEnvio)
		rutas.GET("", handler.ObtenerEnvios)
	}
}
