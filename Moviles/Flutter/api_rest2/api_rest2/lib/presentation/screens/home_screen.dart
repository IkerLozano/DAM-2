import 'package:api_rest2/model/personaje.dart';
import 'package:api_rest2/provider/rickmarty_provider.dart';
import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';
import 'package:provider/provider.dart';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  final _controller = ScrollController(); //este controlador me servira para saber cuando nos llegan los datos

  int paginas = 1;
  bool isLoading = false;

  @override
  void initState() {
    super.initState();
    final rickmortyProvider = Provider.of<RickmartyProvider>(context, listen: false);
    rickmortyProvider.obtenerPersonajes(paginas);
    _controller.addListener(() async {
      if (_controller.position.pixels == _controller.position.maxScrollExtent) {
        setState(() {
          isLoading = true;
        });
        paginas++;
        await rickmortyProvider.obtenerPersonajes(paginas);
        setState(() {
          isLoading = false;
        });
      }
    });
  }

  @override
  Widget build(BuildContext context) {
    // Leemos el provider del contexto para usar la misma instancia
    //final rickmortyProvider = Provider.of<RickmartyProvider>(context, listen: false);
    final rickmortyProvider = Provider.of<RickmartyProvider>(
      context);

    return Scaffold(
      appBar: AppBar(title: const Text("Rick & Morty"), centerTitle: true),
      body: SizedBox(
        height: double.infinity,
        width: double.infinity,
        child: rickmortyProvider.personajes.isNotEmpty
            ? ListaPersonajes(
                controller: _controller,
                isLoading: isLoading,
                rickmortyProvider: rickmortyProvider,
              )
            : Center(child: CircularProgressIndicator.adaptive()),
      ),
    );
  }
}

class ListaPersonajes extends StatelessWidget {
  final RickmartyProvider rickmortyProvider;
  final ScrollController _controller;
  final bool isLoading;

  const new({
    super.key,
    required this._controller,
    required this.rickmortyProvider,
    required this.isLoading,
  });

  @override
  Widget build(BuildContext context) {
    return GridView.builder(
      controller: _controller,
      gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
        crossAxisCount: 2,
        childAspectRatio: 0.87,
        mainAxisSpacing: 10,
        crossAxisSpacing: 10
      ),
      itemCount: isLoading
          ? rickmortyProvider.personajes.length + 2
          : rickmortyProvider.personajes.length,
      itemBuilder: (context, index) {
        if (index < rickmortyProvider.personajes.length) {
          final personaje = rickmortyProvider.personajes[index];
          return GestureDetector(
            onTap: () {
              context.go("detalle", extra: personaje);
            },
            child: Card(
              //color: Colors.amber,
              child: Column(
                children: [
                  Expanded(
                    child: Hero(
                      tag: personaje.id!,
                      child: FadeInImage(
                        placeholder: AssetImage("assets/portal.gif"),
                        image: NetworkImage(personaje.image!),
                        
                      ),

                    ),
                  ),
                  Text(
                    personaje.name!,
                    style: TextStyle(fontSize: 16, overflow: .ellipsis),
                  ),
                ],
              ),
            ),
          );
        } else {
          return Center(child: CircularProgressIndicator.adaptive());
        }
      },
    );
  }
}
