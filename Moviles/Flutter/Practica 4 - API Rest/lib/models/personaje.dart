class Personaje {
  final int id;
  final String nombre;
  final String imagen;
  final int? edad;
  final String? nacimiento;
  final String? genero;
  final String? ocupacion;
  final String? estado;
  final String? descripcion;
  final String? primerEpisodio;
  final List<String> frases;

  Personaje({
    required this.id,
    required this.nombre,
    required this.imagen,
    this.edad,
    this.nacimiento,
    this.genero,
    this.ocupacion,
    this.estado,
    this.descripcion,
    this.primerEpisodio,
    this.frases = const [],
  });

  factory Personaje.fromJson(Map<String, dynamic> json) {
    return Personaje(
      id: json['id'],
      nombre: json['name'] ?? 'Sin nombre',
      imagen: 'https://cdn.thesimpsonsapi.com/500${json['portrait_path']}',
      edad: json['age'],
      nacimiento: json['birthdate'],
      genero: json['gender'],
      ocupacion: json['occupation'],
      estado: json['status'],
      descripcion: json['description'],
      primerEpisodio: json['first_appearance_ep']?['name'],
      frases: List<String>.from(json['phrases'] ?? []),
    );
  }
}
