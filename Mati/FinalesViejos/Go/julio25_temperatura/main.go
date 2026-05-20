package main

import (
	"julio25_temperatura/handlers"
	"julio25_temperatura/middlweares"
	"julio25_temperatura/services"

	"github.com/gin-gonic/gin"
)

var (
	router  *gin.Engine
	handler *handlers.EmpresaHandler
)

func main() {
	router = gin.Default()
	dependencies()
	mappingRoutes()
	router.Run(":8080")
}

func dependencies() {
	var service services.EmpresaServiceInterface

	service = services.NewEmpresaService()
	handler = handlers.NewEmpresaHandler(service)
}
func mappingRoutes() {
	rutas := router.Group("/api").Use(middlweares.CheckHeadear())
	{
		rutas.POST("/promedio", handler.CalcularPromedio)
		rutas.POST("/desviacion", handler.CalcularDesviacionEstandar)
		rutas.POST("/proyeccion", handler.CalcularProyeccion)
	}
}
