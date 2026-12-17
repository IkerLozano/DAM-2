import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/personaje.dart';

class SimpsonsService {
  static const String _url = 'https://thesimpsonsapi.com/api/characters';

  /// Devuelve 20 personajes y si quedan más páginas.
  Future<({List<Personaje> personajes, bool hayMas})> getPersonajes(
      int pagina) async {
    final data = await _get('$_url?page=$pagina');
    final personajes = (data['results'] as List)
        .map((json) => Personaje.fromJson(json))
        .toList();
    return (personajes: personajes, hayMas: data['next'] != null);
  }

  /// Devuelve el detalle de un personaje.
  Future<Personaje> getPersonaje(int id) async {
    return Personaje.fromJson(await _get('$_url/$id'));
  }

  Future<Map<String, dynamic>> _get(String url) async {
    final respuesta = await http.get(Uri.parse(url));
    if (respuesta.statusCode != 200) {
      throw Exception('Error ${respuesta.statusCode}');
    }
    return jsonDecode(utf8.decode(respuesta.bodyBytes));
  }
}
