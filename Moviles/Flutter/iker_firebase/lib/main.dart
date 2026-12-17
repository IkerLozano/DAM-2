import 'package:firebase_analytics/firebase_analytics.dart';
import 'package:firebase_auth/firebase_auth.dart';
import 'package:firebase_core/firebase_core.dart';
import 'package:firebase_crashlytics/firebase_crashlytics.dart';
import 'package:flutter/material.dart';
import 'package:iker_firebase/firebase_options.dart';
import 'package:iker_firebase/provider/authProvider.dart';
import 'package:iker_firebase/screens/login_screen.dart';
import 'package:iker_firebase/screens/register_screen.dart';
import 'package:iker_firebase/screens/wrapper.dart';
import 'package:provider/provider.dart';


Future<void> main() async {

  WidgetsFlutterBinding.ensureInitialized(); //si esta linea no esta o esta cometada da fallo
  await Firebase.initializeApp(

    options: DefaultFirebaseOptions.currentPlatform,

);

  //firebase - analitics
  final FirebaseAnalytics analytics = FirebaseAnalytics.instance;

  //aqui me creo un ecento con analitics
  await analytics.logEvent(name: "super_prueba" , 
                           parameters: {'timestamp': DateTime.now().toIso8601String()}
                          );

  //await FirebaseAnalytics.instance
  //.logBeginCheckout(
  //  value: 10.0,
  //  currency: 'USD',
  //  items: [
  //    AnalyticsEventItem(
  //      itemName: 'Socks',
  //      itemId: 'xjw73ndnw',
  //      price: 10.0
  //    ),
  //  ],
  //  coupon: '10PERCENTOFF'
  //);


  //crashlytics - Forzamos u error para mostarlo en el panel
  //FlutterError.onError = FirebaseCrashlytics.instance.recordFlutterFatalError;
  //FirebaseCrashlytics.instance.crash();


  runApp(const MyApp());

}


class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MultiProvider(
      providers: [
        ChangeNotifierProvider(create: (context) => Authprovider(),)
      ],
      child: MaterialApp(
        title: 'Firebase App',
        debugShowCheckedModeBanner: false,
        initialRoute: "/",
        routes: {
          "/" : (context) => Wrapper(),
          "/login" : (context) => LoginScreen(),
          "/register" : (context) => RegisterScreen()
        },
      ),
    );
  }
}