package middlewares

import (
	"net/http"

	"github.com/gin-gonic/gin"
)

func CheckHeadear() gin.HandlerFunc {
	return func(c *gin.Context) {
		header := c.GetHeader("X-API-KEY")
		if header != "weather-secure-xyz-2025" {
			c.AbortWithStatusJSON(http.StatusUnauthorized, gin.H{"error": "acceso denegado, header incorrecto o no existente"})
		}
		c.Next()
	}
}
