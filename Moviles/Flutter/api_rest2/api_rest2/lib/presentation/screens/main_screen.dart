import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';


class MainScreen extends StatelessWidget {

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text("Menu principal"),),
      drawer: Drawer(
        child: ListView(
          children: [
            //cabecera
            DrawerHeader(
              child: Text("Mi menu")
            ),
            ListTile(
              leading: Icon(Icons.home),
              title: Text("Rick y Morty"),
              onTap: (){
                Navigator.pop(context);
                context.go("/home");
              },
            ),

            ListTile(
              leading: Icon(Icons.home),
              title: Text("Home"),
              onTap: (){
                Navigator.pop(context);
               
              },
            ),

            ListTile(
              leading: Icon(Icons.person_2),
              title: Text("Mi perfil"),
              onTap: (){
                Navigator.pop(context);
                
              },
            ),

            ListTile(
              leading: Icon(Icons.settings),
              title: Text("Settings"),
              onTap: (){
                Navigator.pop(context);
                
              },
            ),

              ListTile(
              leading: Icon(Icons.cases_rounded),
              title: Text("Cars API"),
              onTap: (){
                Navigator.pop(context);
                context.go("cars");
              },
            )
          ],
        ),
      ),
      body: Center(
        child: Text('Hola Mundo'),
     ),
   );
  }
}