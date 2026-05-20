package utils

import (
	"crud_usuarios/dto"
	"crud_usuarios/model"
)

func ConvertirUsuarioRequestToModel(u dto.UsuarioRequest) model.Usuario {
	return model.Usuario{
		Nombre:       u.Nombre,
		Email:        u.Email,
		Rol:          u.Rol,
		Preferencias: ConvertirUsuarioPreferencesRequestToModel(u.Preferences),
	}
}
func ConvertirUsuarioPreferencesRequestToModel(p dto.UsuarioPreferences) model.UsuarioPreferencesModel {
	return model.UsuarioPreferencesModel{
		Tema:           p.Tema,
		Notificaciones: p.Notificaciones,
	}
}
func ConvertirUsuarioPreferencesModelToResponse(p model.UsuarioPreferencesModel) dto.UsuarioPreferences {
	return dto.UsuarioPreferences{
		Tema:           p.Tema,
		Notificaciones: p.Notificaciones,
	}
}
func ConvertirUsuarioModelToResponse(u model.Usuario) dto.UsuarioResponse {
	return dto.UsuarioResponse{
		ID:          u.ID.Hex(),
		Nombre:      u.Nombre,
		Email:       u.Email,
		Role:        u.Rol,
		Preferences: ConvertirUsuarioPreferencesModelToResponse(u.Preferencias),
	}
}
