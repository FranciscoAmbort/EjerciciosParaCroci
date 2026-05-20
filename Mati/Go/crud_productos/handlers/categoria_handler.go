package handlers

import (
	"crud_productos/dto"
	"crud_productos/services"
	"net/http"

	"github.com/gin-gonic/gin"
)

type CategoriaHandler struct {
	service services.CategoriaServiceInterface
}

func NewCategoriaHandler(ser services.CategoriaServiceInterface) *CategoriaHandler {
	return &CategoriaHandler{
		service: ser,
	}
}
func (handler *CategoriaHandler) CrearCategoria(c *gin.Context) {
	var categoria dto.CategoriaRequest
	if err := c.ShouldBindJSON(&categoria); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	categoriaResponse, err := handler.service.CrearCategoria(categoria)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusCreated, categoriaResponse)
}
func (handler *CategoriaHandler) ObtenerCategoriaByID(c *gin.Context) {
	id := c.Param("id")
	categoria, err := handler.service.ObtenerCategoriaByID(id)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, categoria)
}
func (handler *CategoriaHandler) ObtenerCategorias(c *gin.Context) {
	var filtro dto.SearchCategoria
	filtro.Nombre = c.Query("nombre")
	filtro.Descripcion = c.Query("descripcion")
	categorias, err := handler.service.ObtenerCategorias(filtro)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, categorias)
}
func (handler *CategoriaHandler) EliminarCategoria(c *gin.Context) {
	id := c.Param("id")
	err := handler.service.EliminarCategoria(id)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, gin.H{"mensaje": "categoria eliminada correctamente"})
}
func (handler *CategoriaHandler) ActualizarCategoria(c *gin.Context) {
	id := c.Param("id")
	var categoria dto.CategoriaRequest
	if err := c.ShouldBindJSON(&categoria); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	catResponse, err := handler.service.ActualizarCategoria(id, categoria)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, catResponse)
}
