import 'package:api_rest2/model/personaje.dart';
import 'package:api_rest2/presentation/screens/cars_screens.dart';
import 'package:api_rest2/presentation/screens/detail_screen.dart';
import 'package:api_rest2/presentation/screens/home_screen.dart';
import 'package:api_rest2/presentation/screens/main_screen.dart';
import 'package:api_rest2/provider/rickmarty_provider.dart';
import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';
import 'package:provider/provider.dart';

void main() => runApp(
  MultiProvider(
    providers: [
      ChangeNotifierProvider(create: (context) => RickmartyProvider()),
    ],
    child: const MyApp(),
  ),
);

final GoRouter _router = GoRouter(
  routes: [
    GoRoute(
      path: "/cars",
      builder: (context, state) {
        return CarsScreens();
      },
    ),

    GoRoute(
      path: "/home",
      builder: (context, state) {
        return HomeScreen();
      },
    ),


    GoRoute(
      path: '/',
      builder: (context, state) {
        return MainScreen();
      },

      //aqui metemos las paginas que tengams
      routes: [
        GoRoute(
          path: 'detalle',
          builder: (context, state) {
            final personaje = state.extra as Personaje;
            return DetailScreen(personaje: personaje);
          },
        ),
      ],
    ),
  ],
);

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp.router(
      title: 'Material App',
      debugShowCheckedModeBanner: false,
      darkTheme: ThemeData.dark(),
      theme: ThemeData.dark(),
      routerConfig: _router,
    );
  }
}
