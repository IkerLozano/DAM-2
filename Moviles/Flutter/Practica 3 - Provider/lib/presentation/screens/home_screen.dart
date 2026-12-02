import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

import '../../providers/marcador_provider.dart';
import 'marcador_screen.dart';
import 'resultado_screen.dart';

class HomeScreen extends StatelessWidget {
  const HomeScreen({super.key});

  static const List<Widget> _paginas = [MarcadorScreen(), ResultadoScreen()];

  @override
  Widget build(BuildContext context) {
    final marcador = context.watch<MarcadorProvider>();

    return Scaffold(
      appBar: AppBar(title: const Text('Basketball Score')),
      body: _paginas[marcador.paginaActual],
      bottomNavigationBar: BottomNavigationBar(
        currentIndex: marcador.paginaActual,
        onTap: (indice) => marcador.cambiarPagina(indice),
        items: const [
          BottomNavigationBarItem(
            icon: Icon(Icons.sports_basketball),
            label: 'Marcador',
          ),
          BottomNavigationBarItem(
            icon: Icon(Icons.emoji_events),
            label: 'Resultado',
          ),
        ],
      ),
    );
  }
}
