package main

import (
	"diciembre24_saldo/handlers"
	"diciembre24_saldo/middlewares"
	"diciembre24_saldo/services"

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
	protegidas := router.Group("/api").Use(middlewares.CheckHeadear())
	{
		protegidas.POST("", handler.CalcularPresupuesto)
		protegidas.POST("/intereses", handler.CalcularInteres)
		protegidas.POST("/proyeccion", handler.CalcularProyeccion)
	}
}
