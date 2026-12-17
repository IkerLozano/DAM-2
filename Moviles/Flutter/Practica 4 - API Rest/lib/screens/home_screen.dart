import 'package:flutter/material.dart';
import '../models/personaje.dart';
import '../services/simpsons_service.dart';
import '../widgets/personaje_card.dart';
import 'detail_screen.dart';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  final _service = SimpsonsService();
  final _scroll = ScrollController();
  final List<Personaje> _personajes = [];

  int _pagina = 1;
  bool _cargando = false;
  bool _hayMas = true;
  bool _error = false;

  @override
  void initState() {
    super.initState();
    _cargarPersonajes();
    _scroll.addListener(() {
      // cuando se llege al final  carga otra pagina
      if (!_error && _scroll.position.extentAfter < 300) {
        _cargarPersonajes();
      }
    });
  }

  @override
  void dispose() {
    _scroll.dispose();
    super.dispose();
  }

  Future<void> _cargarPersonajes() async {
    if (_cargando || !_hayMas) return;
    setState(() {
      _cargando = true;
      _error = false;
    });

    try {
      final resultado = await _service.getPersonajes(_pagina);
      if (!mounted) return;
      setState(() {
        _personajes.addAll(resultado.personajes);
        _hayMas = resultado.hayMas;
        _pagina++;
      });
    } catch (e) {
      debugPrint('Error al cargar: $e');
      if (!mounted) return;
      setState(() => _error = true);
    }
    setState(() => _cargando = false);
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Los Simpson')),
      body: CustomScrollView(
        controller: _scroll,
        slivers: [
          SliverPadding(
            padding: const EdgeInsets.all(8),
            sliver: SliverGrid.builder(
              gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
                crossAxisCount: 3,
                childAspectRatio: 0.65,
              ),
              itemCount: _personajes.length,
              itemBuilder: (context, i) {
                final personaje = _personajes[i];
                return PersonajeCard(
                  personaje: personaje,
                  onTap: () => Navigator.push(
                    context,
                    MaterialPageRoute(
                      builder: (_) => DetailScreen(id: personaje.id),
                    ),
                  ),
                );
              },
            ),
          ),
          SliverToBoxAdapter(child: _pie()),
        ],
      ),
    );
  }

  Widget _pie() {
    if (_cargando) {
      return const Padding(
        padding: EdgeInsets.all(24),
        child: Center(child: CircularProgressIndicator()),
      );
    }
    if (!_hayMas) return const SizedBox(height: 16);
    return Padding(
      padding: const EdgeInsets.all(16),
      child: Column(
        children: [
          if (_error) const Text('No se han podido cargar los personajes'),
          ElevatedButton(
            onPressed: _cargarPersonajes,
            child: Text(_error ? 'Reintentar' : 'Cargar más'),
          ),
        ],
      ),
    );
  }
}
