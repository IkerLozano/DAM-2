import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

import '../../providers/marcador_provider.dart';
import '../widgets/fila_equipo.dart';

class MarcadorScreen extends StatelessWidget {
  const MarcadorScreen({super.key});

  @override
  Widget build(BuildContext context) {
    final marcador = context.watch<MarcadorProvider>();

    return Column(
      mainAxisAlignment: MainAxisAlignment.spaceEvenly,
      children: [
        const Text(
          'Local',
          style: TextStyle(fontSize: 30, fontWeight: FontWeight.bold),
        ),
        FilaEquipo(
          puntos: marcador.local,
          onRestar: () => marcador.restarLocal(),
          onSumar1: () => marcador.sumarLocal(1),
          onSumar2: () => marcador.sumarLocal(2),
        ),
        Row(
          mainAxisAlignment: MainAxisAlignment.spaceEvenly,
          children: [
            IconButton(
              icon: const Icon(Icons.history),
              onPressed: () => marcador.reiniciar(),
            ),
            Image.asset('assets/basketball.png', width: 100, cacheWidth: 200),
            IconButton(
              icon: const Icon(Icons.chevron_right),
              onPressed: () => marcador.cambiarPagina(1),
            ),
          ],
        ),
        FilaEquipo(
          puntos: marcador.visitante,
          onRestar: () => marcador.restarVisitante(),
          onSumar1: () => marcador.sumarVisitante(1),
          onSumar2: () => marcador.sumarVisitante(2),
        ),
        const Text(
          'Visitante',
          style: TextStyle(fontSize: 30, fontWeight: FontWeight.bold),
        ),
      ],
    );
  }
}
