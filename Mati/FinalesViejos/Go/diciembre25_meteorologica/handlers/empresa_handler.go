package handlers

import (
	"diciembre25_meteorologica/dto"
	"diciembre25_meteorologica/services"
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
func (handler *EmpresaHandler) CrearRegistro(c *gin.Context) {
	var datos dto.TemperaturaRequest
	if err := c.ShouldBindJSON(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los parametros"})
		return
	}
	resultado, err := handler.service.CrearRegistro(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusCreated, resultado)
}

func (handler *EmpresaHandler) CrearEstacion(c *gin.Context) {
	var datos dto.EstacionRequest
	if err := c.ShouldBindJSON(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los parametros"})
		return
	}
	resultado, err := handler.service.CrearEstacion(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusCreated, resultado)
}
func (handler *EmpresaHandler) GenerarProyeccion(c *gin.Context) {
	var datos dto.QueryParametrs
	if err := c.ShouldBindQuery(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los parametros"})
		return
	}
	resultado, err := handler.service.GenerarProyeccion(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
func (handler *EmpresaHandler) GenerarReporteIndividual(c *gin.Context) {
	var datos dto.BuscarMetricas
	if err := c.ShouldBindQuery(&datos); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": "ingrese correctamente los parametros"})
		return
	}
	resultado, err := handler.service.GenerarReporteConsolidado(datos)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, resultado)
}
