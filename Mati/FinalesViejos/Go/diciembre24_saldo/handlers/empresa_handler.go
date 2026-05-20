package handlers

import (
	"diciembre24_saldo/dto"
	"diciembre24_saldo/services"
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
func (handler *EmpresaHandler) CalcularPresupuesto(c *gin.Context) {
	var datos dto.IngresosRequest
	if err := c.ShouldBindJSON(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los datos"})
		return
	}
	resultado, err := handler.service.CalculoPresupuesto(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
func (handler *EmpresaHandler) CalcularInteres(c *gin.Context) {
	var datos dto.DatosRequest
	if err := c.ShouldBindJSON(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los datos"})
		return
	}
	resultado, err := handler.service.CalcularInteresCompuesto(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
func (handler *EmpresaHandler) CalcularProyeccion(c *gin.Context) {
	var datos dto.DatosRequest
	if err := c.ShouldBindJSON(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los datos"})
		return
	}
	resultado, err := handler.service.CalcularTablaAmortizacion(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
