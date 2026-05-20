package dto

import "time"

type EnvioRequest struct {
	Estado       string    `json:"estado" binding:"required"`
	CostoBase    float64   `json:"costo_base" binding:"required"`
	Fecha        time.Time `json:"fecha" binding:"required"`
	Destinatario string    `json:"destinatario" binding:"required"`
}
type EnvioResponse struct {
	ID                string    `json:"id"`
	CodigoSeguimiento int       `json:"codigo_seguimiento"`
	Estado            string    `json:"estado"`
	CostoBase         float64   `json:"costo_base"`
	Fecha             time.Time `json:"fecha"`
	Destinatario      string    `json:"destinatario"`
}
type SearchEnvio struct {
	Estado       string    `form:"estado"`
	Fecha        time.Time `form:"fecha"`
	Destinatario string    `form:"destinatario"`
}
