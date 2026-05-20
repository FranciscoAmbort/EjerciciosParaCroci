package services

import (
	"errors"
	"net/http"
)

var (
	ErrCatIDInvalido    = errors.New("el formato del ID de categoría no es válido")
	ErrCatNoEncontrada  = errors.New("la categoría especificada no existe en la base de datos")
	ErrProdNoEncontrado = errors.New("el producto solicitado no existe")
	ErrProdNoCreado     = errors.New("se produjo un error al intentar guardar el producto")
	ErrProdIdIncorrecto = errors.New("se produjo un error al procesar el ID de producto")
)

func GetErrorStatus(err error) int {
	if errors.Is(err, ErrCatIDInvalido) || errors.Is(err, ErrProdIdIncorrecto) {
		return http.StatusBadRequest // 400
	}
	if errors.Is(err, ErrCatNoEncontrada) || errors.Is(err, ErrProdNoEncontrado) {
		return http.StatusNotFound // 404
	}
	return http.StatusInternalServerError // 500 por defecto
}
