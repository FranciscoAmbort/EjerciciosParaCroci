package handlers

import (
	"ej_project/dto"
	"ej_project/services"
	"net/http"
	"time"

	"github.com/gin-gonic/gin"
)

type ProjectHandler struct {
	service services.ProjectServiceInterface
}

func NewProjectHandler(ser services.ProjectServiceInterface) *ProjectHandler {
	return &ProjectHandler{
		service: ser,
	}
}

func (handler *ProjectHandler) CreateProject(c *gin.Context) {
	var project dto.ProjectRequest
	if err := c.ShouldBindJSON(&project); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	pResponse, err := handler.service.CreateProject(project)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusCreated, pResponse)
}
func (handler *ProjectHandler) GetProjects(c *gin.Context) {
	var filtro dto.SearchProject
	filtro.Nombre = c.Query("nombre")
	filtro.Estado = c.Query("estado")
	fecha := c.Query("fechaInicio")
	if fecha != "" {
		// Usamos el formato YYYY-MM-DD
		fechaParsed, err := time.Parse("2006-01-02", fecha)
		if err != nil {
			c.JSON(http.StatusBadRequest, gin.H{"error": "Formato de fecha inválido. Use YYYY-MM-DD"})
			return
		}
		filtro.FechaInicio = fechaParsed
	}
	proyectos, err := handler.service.GetProjects(filtro)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, proyectos)
}
func (handler *ProjectHandler) DeleteProject(c *gin.Context) {
	id := c.Param("id")
	err := handler.service.DeleteProject(id)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, gin.H{"mensaje": "proyecto eliminado correctamente"})
}
