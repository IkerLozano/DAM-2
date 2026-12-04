from modelo.productosdb import (
    obtener_categoria,
    obtener_marca,
    obtener_todo
)
from PyQt6.QtWidgets import QMessageBox

class Controller:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.indice = 0

        # Conectar botones
        ventana.pushButton.clicked.connect(self.primero)
        ventana.pushButton_2.clicked.connect(self.ant)
        ventana.pushButton_3.clicked.connect(self.sig)
        ventana.pushButton_4.clicked.connect(self.ult)


        self.cargar_combobox()
        self.cargar_combobox2()
        self.cargar_datos_db()

    def cargar_combobox(self):

        tipos = obtener_categoria()

        for tipo in tipos:
            self.v.comboBox_2.addItem(tipo[1], tipo[0])

    def cargar_combobox2(self):
    
            tipos = obtener_marca()
    
            for tipo in tipos:
                self.v.comboBox.addItem(tipo[1], tipo[0])

    def cargar_datos_db(self):
        self.resultado = obtener_todo()

        if self.resultado:
            self.indice = 0
            self.mostrar_registros()

    def primero(self):
        self.indice=0
        self.mostrar_registros()

    def ant(self):
        
        if self.indice>0:
            self.indice-=1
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
        self.v.lineEdit_6.setText(str(self.resultado[self.indice][0]))
        self.v.lineEdit_5.setText(self.resultado[self.indice][1])
        self.v.lineEdit_4.setText(str(self.resultado[self.indice][2]))
        self.v.lineEdit_3.setText(str(self.resultado[self.indice][3]))
        self.v.lineEdit_2.setText(str(self.resultado[self.indice][2]*self.resultado[self.indice][3]))
        self.v.lineEdit.setText(str(float(self.v.lineEdit_2.text())*1.21))
        self.v.comboBox_2.setCurrentIndex((self.resultado[self.indice][4])-1)
        self.v.comboBox.setCurrentIndex((self.resultado[self.indice][5])-1)
        self.v.checkBox.setChecked(self.resultado[self.indice][6])
        self.v.checkBox_2.setChecked(self.resultado[self.indice][7])
        self.v.radioButton.setChecked(self.resultado[self.indice][8])
        self.v.radioButton_2.setChecked(self.resultado[self.indice][8])
