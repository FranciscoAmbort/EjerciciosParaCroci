package dto

type IngresosRequest struct {
	Ingresos []float64 `json:"ingresos"`
	Gastos   []float64 `json:"gastos"`
}

type BalanceResponse struct {
	Balance float64 `json:"balance"`
}
type DatosRequest struct {
	CapitalInicial float64 `json:"capital_inicial"`
	TasaInteres    float64 `json:"tasa_interes"`
	Anios          float64 `json:"anios"`
}
type MontoTotalResponse struct {
	MontoTotal float64 `json:"monto_total"`
}
type AmortizacionResponse struct {
	Anio       float64 `json:"anio"`
	Intereses  float64 `json:"intereses"`
	SaldoFinal float64 `json:"saldo_final"`
}
