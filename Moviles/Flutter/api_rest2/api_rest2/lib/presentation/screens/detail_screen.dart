import 'package:api_rest2/model/personaje.dart';
import 'package:flutter/material.dart';

class DetailScreen extends StatelessWidget {

  final Personaje personaje;
   
  const DetailScreen({
    super.key,
    required this.personaje
  });
  
  @override
  Widget build(BuildContext context) {

    final size = MediaQuery.of(context); //obtenemos el ancho y el alto del dispositivo nd se usa la app

    return Scaffold(
      appBar: AppBar(title: Text(personaje.name ?? "Sin  nombre"),),
      body: SizedBox(
        width: double.infinity,
        height: double.infinity,
        child: Column(
           children: [
            SizedBox(
              width: double.infinity,
              child: Hero(
                tag: personaje.id!,
                child: Image.network(
                  personaje.image!, 
                  fit: .cover,),
              )
              )
           ],
        ),
      ),
    );
  }
}