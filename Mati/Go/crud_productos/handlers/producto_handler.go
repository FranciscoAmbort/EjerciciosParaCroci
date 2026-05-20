package handlers

import (
	"crud_productos/dto"
	"crud_productos/services"
	"net/http"

	"github.com/gin-gonic/gin"
)

type ProductoHandler struct {
	service services.ProductoServiceInterface
}

func NewProductoHandler(ser services.ProductoServiceInterface) *ProductoHandler {
	return &ProductoHandler{
		service: ser,
	}
}
func (handler *ProductoHandler) CrearProducto(c *gin.Context) {
	var producto dto.ProductoRequest
	if err := c.ShouldBindJSON(&producto); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"Error": err.Error()})
		return
	}
	productoResponse, err := handler.service.CrearProducto(producto)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusCreated, productoResponse)
}
func (handler *ProductoHandler) EliminarProducto(c *gin.Context) {
	id := c.Param("id")
	err := handler.service.EliminarProducto(id)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, gin.H{"mensaje": "producto eliminado correctamente"})
}
func (handler *ProductoHandler) ObtenerProductoByID(c *gin.Context) {
	id := c.Param("id")
	producto, err := handler.service.ObtenerProductoByID(id)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, producto)
}
func (handler *ProductoHandler) ObtenerProductos(c *gin.Context) {
	var filtro dto.SearchProducto
	filtro.Nombre = c.Query("nombre")
	filtro.Descripcion = c.Query("descripcion")
	productos, err := handler.service.ObtenerProductos(filtro)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error:": err.Error()})
		return
	}
	c.JSON(http.StatusOK, productos)
}
func (handler *ProductoHandler) ActualizarProducto(c *gin.Context) {
	var producto dto.ProductoRequest
	id := c.Param("id")
	if err := c.ShouldBindJSON(&producto); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	productoResponse, err := handler.service.ActualizarProducto(id, producto)
	if err != nil {
		status := services.GetErrorStatus(err)
		c.JSON(status, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, productoResponse)
}
