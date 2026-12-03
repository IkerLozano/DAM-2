import 'package:api_rest2/model/personaje.dart';
import 'package:flutter/material.dart';
import 'package:http/http.dart' as http;

class RickmartyProvider extends ChangeNotifier{

  final url = "rickandmortyapi.com"; //la ruta completa es con /api/character, pero  no se puede asi que loponemos abajo
  List<Personaje> personajes = [];

  Future<void> obtenerPersonajes(int paginas) async{

    if (paginas > 41) return;

    final result = await http.get(Uri.https(url,"/api/character", {
      //aqui se meten las coasas opcionales
      "page" : paginas.toString(),
    }));

    final respose = personajeResponseFromJson(result.body); //aqui ya tengo todos los personajes
    
    //añado los 20 personajes a la lista
    personajes.addAll(respose.results!);

    //print(personajes); //para ver si nos llegan los datos
    
    //una vez tenemos los peronajes lo notificamos
    notifyListeners();
  }


}