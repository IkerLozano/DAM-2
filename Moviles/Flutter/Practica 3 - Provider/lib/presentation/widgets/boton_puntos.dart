import 'package:flutter/material.dart';

class BotonPuntos extends StatelessWidget {
  final String texto;
  final VoidCallback onPressed;

  const BotonPuntos({super.key, required this.texto, required this.onPressed});

  @override
  Widget build(BuildContext context) {
    return ElevatedButton(
      onPressed: onPressed, 
      child: Text(texto)
    );
  }
}
