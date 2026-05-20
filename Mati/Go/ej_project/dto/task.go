package dto

import "time"

type TaskRequest struct {
	Titulo      string    `json:"titulo"`
	ProjectId   string    `json:"project_id"`
	FechaLimite time.Time `json:"fecha_limite"`
	Prioridad   int       `json:"prioridad"`
}

type TaskResponse struct {
	ID          string    `json:"id"`
	Titulo      string    `json:"titulo"`
	ProjectId   string    `json:"project_id"`
	FechaLimite time.Time `json:"fecha_limite"`
	Prioridad   int       `json:"prioridad"`
}
type SearchTask struct {
	ProjectId string `json:"project_id"`
}
