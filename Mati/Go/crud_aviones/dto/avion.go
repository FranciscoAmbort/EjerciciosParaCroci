package dto

type AvionRequest struct {
	Nombre            string `json:"nombre" binding:"required"`
	Modelo            string `json:"modelo" binding:"required"`
	CantidadPasajeros int    `json:"cantidad_pasajeros" binding:"required"`
}
type AvionResponse struct {
	ID                string `json:"id"`
	Nombre            string `json:"nombre"`
	Modelo            string `json:"modelo"`
	CantidadPasajeros int    `json:"cantidad_pasajeros"`
}
type SearchRequest struct {
	Nombre       string `json:"nombre"`
	Modelo       string `json:"modelo"`
	MinPasajeros int    `json:"min_pasajeros"`
}
