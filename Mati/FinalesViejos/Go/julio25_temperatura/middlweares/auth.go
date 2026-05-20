package middlweares

import (
	"net/http"

	"github.com/gin-gonic/gin"
)

func CheckHeadear() gin.HandlerFunc {
	return func(c *gin.Context) {
		header := c.GetHeader("x-is-authentication")
		if header != "xur-2225-vcx-8900-aie" {
			c.AbortWithStatusJSON(http.StatusForbidden, gin.H{"error": "acceso denegeado, valor de header incorrecto"})
		}
		c.Next()
	}
}
