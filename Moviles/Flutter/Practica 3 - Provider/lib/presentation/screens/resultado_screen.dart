import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

import '../../providers/marcador_provider.dart';

class ResultadoScreen extends StatelessWidget {
  const ResultadoScreen({super.key});

  @override
  Widget build(BuildContext context) {
    final marcador = context.watch<MarcadorProvider>();

    String mensaje;
    if (marcador.local > marcador.visitante) {
      mensaje = 'Ganó el equipo local';
    } else if (marcador.local < marcador.visitante) {
      mensaje = 'Ganó el equipo visitante';
    } else {
      mensaje = 'Fue un empate';
    }

    return Column(
      children: [
        const Padding(
          padding: EdgeInsets.only(top: 20),
          child: Text('Local - Visitante', style: TextStyle(fontSize: 20)),
        ),
        Expanded(
          child: Center(
            child: Column(
              mainAxisSize: MainAxisSize.min,
              children: [
                Text(
                  '${marcador.local} - ${marcador.visitante}',
                  style: const TextStyle(fontSize: 70),
                ),
                const SizedBox(height: 30),
                Text(mensaje, style: const TextStyle(fontSize: 26)),
              ],
            ),
          ),
        ),
      ],
    );
  }
}
