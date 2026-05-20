package main

import (
	"crud_aviones/database"
	"crud_aviones/handlers"
	"crud_aviones/repositories"
	"crud_aviones/services"

	"github.com/gin-gonic/gin"
)

var (
	avionHandler *handlers.AvionHandler
	router       *gin.Engine
)

func main() {
	router = gin.Default()

	dependencias()

	mappingRoutes()
	router.Run(":8080")
}
func mappingRoutes() {
	aviones := router.Group("/aviones")
	{
		aviones.POST("", avionHandler.CrearAvion)
		aviones.GET("/:id", avionHandler.ObtenerAvionPorId)
		aviones.GET("", avionHandler.BuscarAviones)
		aviones.DELETE("/:id", avionHandler.EliminarAvion)
		aviones.PUT("/:id", avionHandler.ActualizarAvion)
	}
}
func dependencias() {
	var databaseInstance database.DB
	var AvionRepository repositories.AvionRepositoryInterface
	var AvionService services.AvionInterface
	databaseInstance = database.NewMongoDB()
	AvionRepository = repositories.NewAvionRepository(databaseInstance)
	AvionService = services.NewAvionService(AvionRepository)
	avionHandler = handlers.NewAvionHandler(AvionService)
}
