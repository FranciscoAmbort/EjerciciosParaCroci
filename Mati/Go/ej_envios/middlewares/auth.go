package middlewares

import (
	"net/http"

	"github.com/gin-gonic/gin"
)

func CheckHeader() gin.HandlerFunc {
	return func(c *gin.Context) {
		header := c.GetHeader("x-token")
		if header != "logistica-2026-secreta" {
			c.AbortWithStatusJSON(http.StatusForbidden, gin.H{"error": "acceso denegado, el header es incorrecto"})
		}
		c.Next()
	}
}
