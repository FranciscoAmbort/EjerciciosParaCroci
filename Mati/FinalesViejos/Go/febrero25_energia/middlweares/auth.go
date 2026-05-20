package middlweares

import (
	"net/http"

	"github.com/gin-gonic/gin"
)

func CheckHeadear() gin.HandlerFunc {
	return func(c *gin.Context) {
		header := c.GetHeader("x-caller-auth")
		if header != "true" {
			c.AbortWithStatusJSON(http.StatusForbidden, gin.H{"error": "Acceso Denegado, el header es incorrecto"})
		}
		c.Next()
	}
}
