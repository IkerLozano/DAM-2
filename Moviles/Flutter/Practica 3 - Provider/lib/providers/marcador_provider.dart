import 'package:flutter/material.dart';

import '../models/marcador.dart';

class MarcadorProvider extends ChangeNotifier {
  final Marcador _marcador = Marcador();
  int _paginaActual = 0;

  int get local => _marcador.local;
  int get visitante => _marcador.visitante;
  int get paginaActual => _paginaActual;

  //Equipo local
  void sumarLocal(int puntos) {
    _marcador.local += puntos;
    notifyListeners();
  }

  void restarLocal() {
    if (_marcador.local > 0) _marcador.local--;
    notifyListeners();
  }

  //Equipo visitante
  void sumarVisitante(int puntos) {
    _marcador.visitante += puntos;
    notifyListeners();
  }

  void restarVisitante() {
    if (_marcador.visitante > 0) _marcador.visitante--;
    notifyListeners();
  }

  //Reiniciar marcador
  void reiniciar() {
    _marcador.local = 0;
    _marcador.visitante = 0;
    notifyListeners();
  }

  //Cambiar de pestaña
  void cambiarPagina(int indice) {
    _paginaActual = indice;
    notifyListeners();
  }
}
