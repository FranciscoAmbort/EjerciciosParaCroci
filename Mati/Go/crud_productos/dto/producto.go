package dto

type ProductoRequest struct {
	Nombre      string  `json:"nombre"`
	Descripcion string  `json:"descripcion,omitempty"`
	Precio      float64 `json:"precio"`
	CategoriaID string  `json:"categoria_id"`
}
type ProductoResponse struct {
	ID          string            `json:"id"`
	Nombre      string            `json:"nombre"`
	Descripcion string            `json:"descripcion,omitempty"`
	Precio      float64           `json:"precio"`
	Categoria   CategoriaResponse `json:"categoria"`
}
type SearchProducto struct {
	Nombre      string `json:"nombre"`
	Descripcion string `json:"descripcion"`
}
