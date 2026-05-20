package main

import (
	"marzo25_acciones/handlers"
	"marzo25_acciones/middlweares"
	"marzo25_acciones/services"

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
	protegidas := router.Group("/api").Use(middlweares.CheckHeader())
	{
		protegidas.POST("/promedio", handler.CalcularPromedio)
		protegidas.POST("/desviacion", handler.CalcularDesviacion)
		protegidas.POST("/proyeccion", handler.CalcularProyeccion)
	}
}
