from modelo.piezasdb import (
    obtener_piezas,
    obtener_tipos
)
from PyQt6.QtWidgets import QMessageBox

class Controller:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.indice = 0

        # Conectar botones
        ventana.boton1.clicked.connect(self.primero)
        ventana.boton2.clicked.connect(self.ant)
        ventana.boton3.clicked.connect(self.sig)
        ventana.boton4.clicked.connect(self.ult)


        self.cargar_combobox()
        self.cargar_datos_db()

    def cargar_combobox(self):

        tipos = obtener_tipos()

        for tipo in tipos:
            self.v.campo5.addItem(tipo[1], tipo[0])

    def cargar_datos_db(self):
        self.resultado = obtener_piezas()

        if self.resultado:
            self.indice = 0
            self.mostrar_registros()

    def primero(self):
        self.indice=0
        self.mostrar_registros()

    def ant(self):
        self.indice-=1
        if self.indice>0:
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def sig(self):
        self.indice+=1
        if self.indice<len(self.resultado):
            self.mostrar_registros()
        else:
            msg=QMessageBox()
            msg.setWindowTitle("Aviso")
            msg.setText("Ya no hay más registros")
            msg.exec()

    def ult(self):
        self.indice=(len(self.resultado)-1)
        self.mostrar_registros()


    def mostrar_registros(self):
        print(self.resultado[self.indice][2])
        self.v.campo1.setText(str(self.resultado[self.indice][0]))
        self.v.campo2.setText(self.resultado[self.indice][1])
        self.v.campo3.setText(str(self.resultado[self.indice][2]))
        self.v.campo4.setText(str(self.resultado[self.indice][3]))
        self.v.campo5.setCurrentIndex(self.resultado[self.indice][4]-1)