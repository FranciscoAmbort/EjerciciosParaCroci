package main

import (
	"febrero25_energia/handlers"
	"febrero25_energia/middlweares"
	"febrero25_energia/services"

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
	protegidas := router.Group("/api").Use(middlweares.CheckHeadear())
	{
		protegidas.POST("/consumo", handler.CalcularConsumo)
		protegidas.POST("/costo", handler.CalcularCostoConsumo)
		protegidas.POST("/proyeccion", handler.CalcularProyeccion)
	}

}
