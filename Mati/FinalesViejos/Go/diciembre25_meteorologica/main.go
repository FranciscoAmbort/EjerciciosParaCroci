package main

import (
	"diciembre25_meteorologica/database"
	"diciembre25_meteorologica/handlers"
	"diciembre25_meteorologica/middlewares"
	"diciembre25_meteorologica/repositories"
	"diciembre25_meteorologica/services"

	"github.com/gin-gonic/gin"
)

var (
	handler *handlers.EmpresaHandler
	router  *gin.Engine
)

func main() {
	router = gin.Default()
	dependencies()
	mappingRoutes()
	router.Run(":8080")
}
func dependencies() {
	var db database.DB
	var repository repositories.EmpresaRepositoryInterface
	var service services.EmpresaServiceInterface
	db = database.NewMongoDB()
	repository = repositories.NewEmpresaRepository(db)
	service = services.NewEmpresaService(repository)
	handler = handlers.NewEmpresaHandler(service)
}
func mappingRoutes() {
	protegidas := router.Group("/api").Use(middlewares.CheckHeadear())
	{
		protegidas.POST("/registo", handler.CrearRegistro)
		protegidas.POST("/estacion", handler.CrearEstacion)
		protegidas.GET("/proyeccion", handler.GenerarProyeccion)
		protegidas.GET("/individual", handler.GenerarReporteIndividual)
	}
}
