package middlweares

import (
	"net/http"

	"github.com/gin-gonic/gin"
)

func CheckHeader() gin.HandlerFunc {
	return func(c *gin.Context) {
		header := c.GetHeader("x-is-authentication")
		if header != "xur-2225-vcx-8900-aie" {
			c.AbortWithStatusJSON(http.StatusForbidden, gin.H{"error": "acceso denegado, el header es incorrecto"})
		}
		c.Next()
	}
}
