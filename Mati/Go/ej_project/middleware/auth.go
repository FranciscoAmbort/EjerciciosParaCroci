package middleware

import (
	"net/http"

	"github.com/gin-gonic/gin"
)

func AuthenticateAPIKey() gin.HandlerFunc {
	return func(c *gin.Context) {
		// 1. Obtener el valor del header X-API-KEY
		apiKey := c.GetHeader("X-API-KEY")

		// 2. Validar si el header falta o es incorrecto
		// Usaremos "SECRET_123" como ejemplo según el enunciado
		if apiKey != "SECRET_123" {
			// Interrumpir la solicitud y devolver 401 Unauthorized
			c.AbortWithStatusJSON(http.StatusUnauthorized, gin.H{
				"error": "Acceso no autorizado: API Key inválida o ausente",
			})
			return
		}

		// 3. Si es correcto, continuar con el siguiente handler
		c.Next()
	}
}
