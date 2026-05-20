package utils

import (
	"ej_envios/dto"
	"ej_envios/model"
)

func ConvertirEnvioRequestToModel(envio dto.EnvioRequest) model.Envio {
	return model.Envio{
		Estado:       envio.Estado,
		Fecha:        envio.Fecha,
		CostoBase:    envio.CostoBase,
		Destinatario: envio.Destinatario,
	}
}
func ConvertirModelToEnvioResponse(envio model.Envio) dto.EnvioResponse {
	return dto.EnvioResponse{
		Estado:            envio.Estado,
		Fecha:             envio.Fecha,
		CostoBase:         envio.CostoBase,
		Destinatario:      envio.Destinatario,
		CodigoSeguimiento: envio.CodigoSeguimiento,
		ID:                envio.ID.Hex(),
	}
}
