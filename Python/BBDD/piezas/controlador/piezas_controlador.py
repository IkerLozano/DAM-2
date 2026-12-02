from modelo.piezasdb import (
    obtener_piezas,
    obtener_tipos
)
from PyQt6.QtWidgets import QMessageBox


class Controller:


    def __init__(self, ventana):
        self.v = ventana


        #llamada a las funciones
    
        ventana.pushButton.pressed.connect(self.primero)
        ventana.pushButton_2.pressed.connect(self.restar)
        ventana.pushButton_3.pressed.connect(self.sumar)
        ventana.pushButton_4.pressed.connect(self.ultimo)

        #ventana.comboBox.currentIndexChanged.connect(self.cargarDatos)
        self.obtener_tipos()
        self.cargarDatos()


    def actualizarDatos(self):
            self.lineEdit.setText(str(self.resultado[self.index][0]))
            self.lineEdit_2.setText(str(self.resultado[self.index][1]))
            self.lineEdit_3.setText(str(self.resultado[self.index][2]))
            self.lineEdit_4.setText(str(self.resultado[self.index][3]))



    def sumar(self):
        self.index+=1
        self.actualizarDatos()

    def restar(self):
        self.index-=1
        self.actualizarDatos()

    def primero(self):
        self.index=0
        self.actualizarDatos()

    def ultimo(self):
        self.index=len(self.resultado)-1
        self.actualizarDatos()