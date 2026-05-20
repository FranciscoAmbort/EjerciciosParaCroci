package handlers

import (
	"julio25_temperatura/dto"
	"julio25_temperatura/services"
	"net/http"

	"github.com/gin-gonic/gin"
)

type EmpresaHandler struct {
	services services.EmpresaServiceInterface
}

func NewEmpresaHandler(ser services.EmpresaServiceInterface) *EmpresaHandler {
	return &EmpresaHandler{
		services: ser,
	}
}
func (handler *EmpresaHandler) CalcularPromedio(c *gin.Context) {
	var temperaturas dto.TemperaturasRequest
	if err := c.ShouldBindJSON(&temperaturas); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	resultado, err := handler.services.CalcularTemperaturaPromedio(temperaturas)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
func (handler *EmpresaHandler) CalcularDesviacionEstandar(c *gin.Context) {
	var temperaturas dto.TemperaturasRequest
	if err := c.ShouldBindJSON(&temperaturas); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	resultado, err := handler.services.CalcularDesviacionEstandar(temperaturas)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
func (handler *EmpresaHandler) CalcularProyeccion(c *gin.Context) {
	var datos dto.QueryParameters
	if err := c.ShouldBindJSON(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	resultado, err := handler.services.CalcularProyeccion(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
