package dto

import "time"

type ProjectRequest struct {
	Nombre      string    `json:"nombre"`
	Estado      string    `json:"estado"`
	FechaInicio time.Time `json:"fecha_inicio"`
	UsuarioId   string    `json:"usuario_id"`
}
type ProjectResponse struct {
	ID          string    `json:"id"`
	Nombre      string    `json:"nombre"`
	Estado      string    `json:"estado"`
	FechaInicio time.Time `json:"fecha_inicio"`
	UsuarioId   string    `json:"usuario_id"`
}
type SearchProject struct {
	Nombre      string    `json:"nombre"`
	FechaInicio time.Time `json:"fecha_inicio"`
	Estado      string    `json:"estado"`
}
