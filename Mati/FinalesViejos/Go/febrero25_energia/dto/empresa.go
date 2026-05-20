package dto

type ConsumosRequest struct {
	Consumos []float64 `json:"consumos"`
}
type ConsumoMensualRequest struct {
	ConsumoMensual float64 `json:"consumo_mensual"`
	CostoPorKWh    float64 `json:"costo_por_kwh"`
}
type QueryParameters struct {
	ConsumoMensual float64 `json:"consumo_mensual"`
	TasaAumento    float64 `json:"tasa_aumento"`
	Anios          int     `json:"anios"`
}
type CostoResponse struct {
	Total float64 `json:"total"`
}
type ProyeccionConsumo struct {
	Anio    int     `json:"anio"`
	Consumo float64 `json:"consumo"`
}
