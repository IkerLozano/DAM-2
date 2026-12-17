import 'package:flutter/material.dart';
import '../models/personaje.dart';
import '../services/simpsons_service.dart';

class DetailScreen extends StatefulWidget {
  final int id;

  const DetailScreen({super.key, required this.id});

  @override
  State<DetailScreen> createState() => _DetailScreenState();
}

class _DetailScreenState extends State<DetailScreen> {
  late final Future<Personaje> _futuro;

  @override
  void initState() {
    super.initState();
    _futuro = SimpsonsService().getPersonaje(widget.id);
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Detalle')),
      body: FutureBuilder<Personaje>(
        future: _futuro,
        builder: (context, snapshot) {
          if (snapshot.hasError) {
            return const Center(child: Text('No se ha podido cargar'));
          }
          if (!snapshot.hasData) {
            return const Center(child: CircularProgressIndicator());
          }
          return _detalle(snapshot.data!);
        },
      ),
    );
  }

  Widget _detalle(Personaje p) {
    return ListView(
      padding: const EdgeInsets.all(16),
      children: [
        Image.network(
          p.imagen,
          height: 280,
          errorBuilder: (_, __, ___) => const Icon(Icons.person, size: 120),
        ),
        const SizedBox(height: 16),
        Text(
          p.nombre,
          textAlign: TextAlign.center,
          style: const TextStyle(fontSize: 26, fontWeight: FontWeight.bold),
        ),
        const SizedBox(height: 16),
        _dato(Icons.cake, 'Edad', p.edad?.toString()),
        _dato(Icons.calendar_today, 'Nacimiento', p.nacimiento),
        _dato(Icons.person, 'Género', p.genero),
        _dato(Icons.work, 'Ocupación', p.ocupacion),
        _dato(Icons.favorite, 'Estado', p.estado),
        _dato(Icons.tv, 'Primera aparición', p.primerEpisodio),
        _dato(Icons.description, 'Descripción', p.descripcion),
        _dato(Icons.format_quote, 'Frases',
            p.frases.isEmpty ? null : p.frases.join('\n')),
      ],
    );
  }

  Widget _dato(IconData icono, String titulo, String? valor) {
    return Card(
      child: ListTile(
        leading: Icon(icono),
        title:
            Text(titulo, style: const TextStyle(fontWeight: FontWeight.bold)),
        subtitle: Text(valor == null || valor.isEmpty ? 'Desconocido' : valor),
      ),
    );
  }
}
