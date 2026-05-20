package handlers

import (
	"ej_project/dto"
	"ej_project/services"
	"net/http"

	"github.com/gin-gonic/gin"
)

type TaskHandler struct {
	service services.TaskServiceInterface
}

func NewTaskHandler(ser services.TaskServiceInterface) *TaskHandler {
	return &TaskHandler{
		service: ser,
	}
}

func (handler *TaskHandler) CreateTask(c *gin.Context) {
	var task dto.TaskRequest
	if err := c.ShouldBindJSON(&task); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	tareaResponse, err := handler.service.CreateTask(task)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusCreated, tareaResponse)
}
func (handler *TaskHandler) GetTaskByProject(c *gin.Context) {
	id := c.Param("id")
	tareas, err := handler.service.GetTasksByProject(id)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, tareas)
}
func (handler *TaskHandler) UpdateTask(c *gin.Context) {
	var tarea dto.TaskRequest
	id := c.Param("id")
	if err := c.ShouldBindJSON(&tarea); err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	tareaResponse, err := handler.service.UpdateTask(id, tarea)
	if err != nil {
		c.JSON(http.StatusBadRequest, gin.H{"error": err.Error()})
		return
	}
	c.JSON(http.StatusOK, tareaResponse)
}
