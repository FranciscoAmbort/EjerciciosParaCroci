package dto

type PreciosRequest struct {
	Precios []float64 `json:"precios"`
}
type CalculoResponse struct {
	Resultado float64 `json:"resultado"`
}
type QueryParameters struct {
	PrecioActual    float64 `json:"precio_actual"`
	TasaCrecimiento float64 `json:"tasa_crecimiento"`
	Anios           int     `json:"anios"`
}
type ProyeccionValor struct {
	Anio  int     `json:"anio"`
	Valor float64 `json:"valor"`
}
