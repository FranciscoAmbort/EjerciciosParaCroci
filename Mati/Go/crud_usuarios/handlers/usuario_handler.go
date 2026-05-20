package handlers

import (
	"crud_usuarios/dto"
	"crud_usuarios/services"
	"net/http"

	"github.com/gin-gonic/gin"
)

type UsuarioHandler struct {
	sercice services.UsuarioServiceInterface
}

func NewUsuarioHandler(ser services.UsuarioServiceInterface) *UsuarioHandler {
	return &UsuarioHandler{
		sercice: ser,
	}
}
func (handler *UsuarioHandler) CrearUsuario(c *gin.Context) {
	var u dto.UsuarioRequest
	if err := c.ShouldBindJSON(&u); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	uResponse, err := handler.sercice.CrearUsuario(u)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusCreated, uResponse)
}
func (handler *UsuarioHandler) ObtenerUsuarioPorId(c *gin.Context) {
	id := c.Param("id")
	usuario, err := handler.sercice.ObtenerUsuarioPorId(id)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, usuario)
}
func (handler *UsuarioHandler) EliminarUsuario(c *gin.Context) {
	id := c.Param("id")
	err := handler.sercice.EliminarUsuario(id)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, gin.H{"mensaje": "usuario eliminado con exito"})
}
func (handler *UsuarioHandler) ObtenerUsuarios(c *gin.Context) {
	var filtro dto.BuscarUsuario
	filtro.Nombre = c.Query("nombre")
	filtro.Role = c.Query("rol")
	usuarios, err := handler.sercice.ObtenerUsuarios(filtro)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, usuarios)
}
func (handler *UsuarioHandler) ActualizarUsuario(c *gin.Context) {
	var u dto.UsuarioRequest
	id := c.Param("id")
	if err := c.ShouldBindJSON(&u); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	usuarioResponse, err := handler.sercice.ActualizarUsuario(id, u)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, usuarioResponse)
}
