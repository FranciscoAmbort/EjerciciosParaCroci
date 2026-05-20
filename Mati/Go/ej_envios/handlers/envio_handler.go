package handlers

import (
	"ej_envios/dto"
	"ej_envios/services"
	"net/http"

	"github.com/gin-gonic/gin"
)

type EnvioHandler struct {
	service services.EnvioServiceInterface
}

func NewEnvioHandler(ser services.EnvioServiceInterface) *EnvioHandler {
	return &EnvioHandler{
		service: ser,
	}
}
func (handler *EnvioHandler) CrearEnvio(c *gin.Context) {
	var envio dto.EnvioRequest
	if err := c.ShouldBindJSON(&envio); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	envioResponse, err := handler.service.CrearEnvio(envio)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusCreated, envioResponse)
}
func (handler *EnvioHandler) ObtenerEnvios(c *gin.Context) {
	var filtro dto.SearchEnvio
	if err := c.ShouldBindQuery(&filtro); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	envios, err := handler.service.ObtenerEnvios(filtro)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, envios)
}
