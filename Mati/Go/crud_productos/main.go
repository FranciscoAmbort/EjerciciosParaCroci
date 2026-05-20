package main

import (
	"crud_productos/database"
	"crud_productos/handlers"
	"crud_productos/repositories"
	"crud_productos/services"

	"github.com/gin-gonic/gin"
)

var (
	productoHandler  *handlers.ProductoHandler
	categoriaHandler *handlers.CategoriaHandler
	router           *gin.Engine
)

func main() {
	router = gin.Default()
	dependencies()
	mappingRoutes()
	router.Run(":8080")
}
func dependencies() {
	var db database.DB
	var productoRepository repositories.ProductoRepositoryInterface
	var productoService services.ProductoServiceInterface
	var categoriaRepository repositories.CategoriaRepositoryInterface
	var categoriaService services.CategoriaServiceInterface
	db = database.NewMongoDB()
	productoRepository = repositories.NewProductoRepository(db)
	categoriaRepository = repositories.NewCategoriaRepository(db)

	productoService = services.NewProductoService(productoRepository, categoriaRepository)
	categoriaService = services.NewCategoriaService(categoriaRepository)

	productoHandler = handlers.NewProductoHandler(productoService)
	categoriaHandler = handlers.NewCategoriaHandler(categoriaService)
}

func mappingRoutes() {
	productos := router.Group("/productos")
	{
		productos.POST("", productoHandler.CrearProducto)
		productos.GET("", productoHandler.ObtenerProductos)
		productos.GET("/:id", productoHandler.ObtenerProductoByID)
		productos.PUT("/:id", productoHandler.ActualizarProducto)
		productos.DELETE("/:id", productoHandler.EliminarProducto)
	}
	categorias := router.Group("/categorias")
	{
		categorias.POST("", categoriaHandler.CrearCategoria)
		categorias.GET("", categoriaHandler.ObtenerCategorias)
		categorias.GET("/:id", categoriaHandler.ObtenerCategoriaByID)
		categorias.PUT("/:id", categoriaHandler.ActualizarCategoria)
		categorias.DELETE("/:id", categoriaHandler.EliminarCategoria)
	}

}
