package dto

import "time"

type TemperaturaRequest struct {
	Temperaturas []float64 `json:"temperaturas"`
	Unidad       string    `json:"unidad"`
}

type ResultadoResponse struct {
	Id           string    `json:"id"`
	Fecha        time.Time `json:"fecha"`
	Promedio     float64   `json:"promedio"`
	Mediana      float64   `json:"mediana"`
	Desvio       float64   `json:"desvio"`
	Unidad       string    `json:"unidad"`
	Temperaturas []float64 `json:"temperaturas"`
}
type EstacionRequest struct {
	Nombre   string  `json:"nombre"`
	Latitud  float64 `json:"latitud"`
	Longitud float64 `json:"longitud"`
	Altitud  float64 `json:"altitud"`
}
type EstacionResponse struct {
	Id            string    `json:"id"`
	Nombre        string    `json:"nombre"`
	Latitud       float64   `json:"latitud"`
	Longitud      float64   `json:"longitud"`
	Altitud       float64   `json:"altitud"`
	FechaCreacion time.Time `json:"fecha_creacion"`
}
type QueryParametrs struct {
	Temperatura float64 `form:"temperatura"`
	Tasa        float64 `form:"tasa"`
	Anios       int     `form:"anios"`
}
type Proyeccion struct {
	Anio        int     `json:"anio"`
	Temperatura float64 `json:"temperatura"`
}
type BuscarMetricas struct {
	Fecha time.Time `form:"fecha"`
}
type ReporteIndividual struct {
	Tipo      string    `json:"tipo"`
	Resultado float64   `json:"resultado"`
	Fecha     time.Time `json:"fecha"`
}
