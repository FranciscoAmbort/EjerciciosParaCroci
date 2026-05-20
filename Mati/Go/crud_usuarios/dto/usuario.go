package dto

type UsuarioRequest struct {
	Nombre      string             `json:"nombre"`
	Email       string             `json:"email"`
	Rol         string             `json:"rol"`
	Preferences UsuarioPreferences `json:"preferences"`
}

type UsuarioPreferences struct {
	Tema           string `json:"tema"`
	Notificaciones bool   `json:"notificaciones"`
}
type UsuarioResponse struct {
	ID          string             `json:"id"`
	Nombre      string             `json:"nombre"`
	Email       string             `json:"email"`
	Role        string             `json:"role"`
	Preferences UsuarioPreferences `json:"preferences"`
}
type BuscarUsuario struct {
	Nombre string `json:"nombre"`
	Role   string `json:"role"`
}
