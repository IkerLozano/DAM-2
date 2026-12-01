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
    return Scaffold(
      appBar: AppBar(title: Text(personaje.name),),
      body: Center(
         child: Text('Detalle de ${personaje.name}'),
      ),
    );
  }
}