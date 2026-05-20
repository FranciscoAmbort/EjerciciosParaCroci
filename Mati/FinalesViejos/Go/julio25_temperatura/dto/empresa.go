package dto

type TemperaturasRequest struct {
	Temperaturas []float64 `json:"temperaturas"`
}
type CalculoResponse struct {
	Resultado float64 `json:"resultado"`
}
type QueryParameters struct {
	TemperaturaActual float64 `json:"temperatura_actual"`
	TasaCrecimiento   float64 `json:"tasa_crecimiento"`
	Anios             int     `json:"anios"`
}
type ProyeccionTemperatura struct {
	Anio        int     `json:"anio"`
	Temperatura float64 `json:"temperatura"`
}
