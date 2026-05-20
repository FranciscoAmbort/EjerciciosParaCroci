package handlers

import (
	"febrero25_energia/dto"
	"febrero25_energia/services"
	"net/http"

	"github.com/gin-gonic/gin"
)

type EmpresaHandler struct {
	service services.EmpresaServiceInterface
}

func NewEmpresaHandler(ser services.EmpresaServiceInterface) *EmpresaHandler {
	return &EmpresaHandler{service: ser}
}

func (handler *EmpresaHandler) CalcularConsumo(c *gin.Context) {
	var consumo dto.ConsumosRequest
	if err := c.ShouldBindJSON(&consumo); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los consumos"})
		return
	}
	resultado, err := handler.service.CalcularConsumo(consumo)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
func (handler *EmpresaHandler) CalcularCostoConsumo(c *gin.Context) {
	var consumo dto.ConsumoMensualRequest
	if err := c.ShouldBindJSON(&consumo); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los consumos"})
		return
	}
	resultado, err := handler.service.CalcularCostoConsumo(consumo)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
func (handler *EmpresaHandler) CalcularProyeccion(c *gin.Context) {
	var query dto.QueryParameters
	if err := c.ShouldBindJSON(&query); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los consumos"})
		return
	}
	resultado, err := handler.service.GenerarTablaProyeccion(query)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
