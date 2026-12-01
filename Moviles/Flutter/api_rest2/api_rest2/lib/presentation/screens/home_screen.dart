import 'package:api_rest2/model/personaje.dart';
import 'package:api_rest2/provider/rickmarty_provider.dart';
import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';
import 'package:provider/provider.dart';

class HomeScreen extends StatelessWidget {
  const HomeScreen({super.key});

  @override
  Widget build(BuildContext context) {
    // Leemos el provider del contexto para usar la misma instancia
    final rickmortyProvider = Provider.of<RickmartyProvider>(context, listen: false);

    return Scaffold(
      appBar: AppBar(title: const Text("Rick & Morty"), centerTitle: true),
      body: FutureBuilder(
        future: rickmortyProvider.obtenerPersonajes(),
        builder: (context, snapshot) {

          if (snapshot.hasError) {
            return const Center(child: Text("Se ha producido un error"));

          } else if (snapshot.connectionState == ConnectionState.waiting) {
            return const Center(child: CircularProgressIndicator());

          } else {
            final personajes = rickmortyProvider.personajes;

            return GridView.builder(
              gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
                crossAxisCount: 2,
              ),
              itemCount: personajes.length,
              itemBuilder: (context, index) {
                final personaje = personajes[index];
                return GestureDetector(
                  onTap: () {
                    context.go("detalle", extra: personaje);
                  },
                  child: Card(
                    //color: Colors.amber,
                    child: Column(
                      children: [
                        Expanded(child: Image.network(personaje.image)),
                        Text(personaje.name, style: TextStyle(fontSize: 16, overflow: .ellipsis),)
                      ],
                    )
                  ),
                );
              },
            );
          }
        },
      ),
    );
  }
}
