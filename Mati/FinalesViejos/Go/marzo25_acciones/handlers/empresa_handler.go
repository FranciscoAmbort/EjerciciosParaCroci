package handlers

import (
	"marzo25_acciones/dto"
	"marzo25_acciones/services"
	"net/http"

	"github.com/gin-gonic/gin"
)

type EmpresaHandler struct {
	service services.EmpresaServiceInterface
}

func NewEmpresaHandler(ser services.EmpresaServiceInterface) *EmpresaHandler {
	return &EmpresaHandler{
		service: ser,
	}
}
func (handler *EmpresaHandler) CalcularPromedio(c *gin.Context) {
	var datos dto.PreciosRequest
	if err := c.ShouldBindJSON(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	resultado, err := handler.service.CalcularPromedio(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
func (handler *EmpresaHandler) CalcularDesviacion(c *gin.Context) {
	var datos dto.PreciosRequest
	if err := c.ShouldBindJSON(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	resultado, err := handler.service.CalcularVolatilidadHistorica(datos)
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
	resultado, err := handler.service.CalcularProyeccion(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
