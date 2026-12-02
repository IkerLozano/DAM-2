import 'package:flutter/material.dart';

import 'boton_puntos.dart';

class FilaEquipo extends StatelessWidget {
  final int puntos;
  final VoidCallback onRestar;
  final VoidCallback onSumar1;
  final VoidCallback onSumar2;

  const FilaEquipo({
    super.key,
    required this.puntos,
    required this.onRestar,
    required this.onSumar1,
    required this.onSumar2,
  });

  @override
  Widget build(BuildContext context) {
    return Row(
      mainAxisAlignment: MainAxisAlignment.spaceEvenly,
      children: [
        BotonPuntos(
          texto: '-1', 
          onPressed: onRestar
        ),
        Text('$puntos', style: const TextStyle(fontSize: 70)),
        Column(
          mainAxisSize: MainAxisSize.min,
          children: [
            BotonPuntos(
              texto: '+1', 
              onPressed: onSumar1
            ),
            BotonPuntos(
              texto: '+2', 
              onPressed: onSumar2
            ),
          ],
        ),
      ],
    );
  }
}
