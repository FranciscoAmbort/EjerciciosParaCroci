package main

import (
	"crud_usuarios/database"
	"crud_usuarios/handlers"
	"crud_usuarios/middleware"
	"crud_usuarios/repositories"
	"crud_usuarios/services"

	"github.com/gin-gonic/gin"
)

var (
	router         *gin.Engine
	usuarioHandler *handlers.UsuarioHandler
)

func main() {
	router = gin.Default()
	dependencies()
	mappingRoutes()
	router.Run(":8080")
}

func dependencies() {
	var db database.DB
	var usuarioRepository repositories.UsuarioReposoitoryInterface
	var usuarioService services.UsuarioServiceInterface
	db = database.NewMongoDB()
	usuarioRepository = repositories.NewUsuarioRepository(db)
	usuarioService = services.NewUsuarioService(usuarioRepository)
	usuarioHandler = handlers.NewUsuarioHandler(usuarioService)
}
func mappingRoutes() {
	usuario := router.Group("/api")
	{
		usuario.POST("", usuarioHandler.CrearUsuario)
	}
	protegidas := router.Group("/admin").Use(middleware.CheckAdminRole())
	{
		protegidas.GET("", usuarioHandler.ObtenerUsuarios)
		protegidas.GET("/:id", usuarioHandler.ObtenerUsuarioPorId)
		protegidas.DELETE("/:id", usuarioHandler.EliminarUsuario)
		protegidas.PUT("/:id", usuarioHandler.ActualizarUsuario)
	}
}
