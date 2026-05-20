package main

import (
	"ej_project/database"
	"ej_project/handlers"
	"ej_project/middleware"
	"ej_project/repositories"
	"ej_project/services"

	"github.com/gin-gonic/gin"
)

var (
	router         *gin.Engine
	projectHandler *handlers.ProjectHandler
	taskHandler    *handlers.TaskHandler
)

func main() {
	router = gin.Default()
	dependencies()
	mappingRoutes()
	router.Run(":8080")
}

func dependencies() {
	var db database.DB
	var projectRepository repositories.ProjectRepositoryInterface
	var taskRepository repositories.TaskRepositoryInterface

	var projectService services.ProjectServiceInterface
	var taskService services.TaskServiceInterface
	db = database.NewMongoDB()
	projectRepository = repositories.NewProjectRepository(db)
	taskRepository = repositories.NewTaskRepository(db)
	projectService = services.NewProjectService(projectRepository)
	taskService = services.NewTaskService(taskRepository, projectRepository)
	projectHandler = handlers.NewProjectHandler(projectService)
	taskHandler = handlers.NewTaskHandler(taskService)
}
func mappingRoutes() {
	router.GET("", projectHandler.GetProjects)
	protegidas := router.Group("/api")
	protegidas.Use(middleware.AuthenticateAPIKey())
	{
		protegidas.POST("", projectHandler.CreateProject)
		protegidas.DELETE("/:id", projectHandler.DeleteProject)
		protegidas.POST("/task", taskHandler.CreateTask)
		protegidas.GET("/:id/tasks", taskHandler.GetTaskByProject)
		protegidas.PUT("/task/:id", taskHandler.UpdateTask)
	}
}
