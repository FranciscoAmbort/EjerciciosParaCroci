package handlers

import (
	"crud_aviones/dto"
	"crud_aviones/services"
	"net/http"

	"github.com/gin-gonic/gin"
)

type AvionHandler struct {
	service services.AvionInterface
}

func NewAvionHandler(service services.AvionInterface) *AvionHandler {
	return &AvionHandler{
		service: service,
	}
}
func (handler *AvionHandler) CrearAvion(c *gin.Context) {
	var request dto.AvionRequest
	if err := c.ShouldBindJSON(&request); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	avion, err := handler.service.CrearAvion(request)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusCreated, avion)
}
func (handler *AvionHandler) ObtenerAvionPorId(c *gin.Context) {
	id := c.Param("id")
	avion, err := handler.service.ObtenerAvionPorID(id)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, avion)
}
func (handler *AvionHandler) ActualizarAvion(c *gin.Context) {
	id := c.Param("id")
	var request dto.AvionRequest
	if err := c.ShouldBindJSON(&request); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	avion, err := handler.service.ActualizarAvion(id, request)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error:": err.Error()})
		return
	}
	c.JSON(http.StatusOK, avion)
}

func (handler *AvionHandler) EliminarAvion(c *gin.Context) {
	id := c.Param("id")
	err := handler.service.EliminarAvion(id)
	if err != nil {
		c.JSON(http.StatusNotFound, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, gin.H{"mensaje": "avion eliminado correctamente"})
}
func (handler *AvionHandler) BuscarAviones(c *gin.Context) {
	var filtro dto.SearchRequest
	filtro.Nombre = c.Query("nombre")
	aviones, err := handler.service.BuscarAviones(filtro)
	if err != nil {
		c.JSON(http.StatusInternalServerError, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, aviones)
}
