package middleware

import (
	"net/http"

	"github.com/gin-gonic/gin"
)

func CheckAdminRole() gin.HandlerFunc {
	return func(c *gin.Context) {
		userRole := c.GetHeader("X-User-Role")
		if userRole != "ADMIN" {
			c.AbortWithStatusJSON(http.StatusForbidden, gin.H{"error": "Acceso denegado, se requiere role admin"})
		}
		c.Next()
	}
}
