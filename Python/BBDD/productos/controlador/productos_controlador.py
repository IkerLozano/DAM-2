from modelo.productosdb import (
    obtener_categoria,
    obtener_marca,
    obtener_todo,
    insertar_registros
)
from PyQt6.QtWidgets import QMessageBox
from PyQt6.QtCore import QLocale
from PyQt6.QtGui import QDoubleValidator, QIntValidator

class Controller:

    def __init__(self, ventana):

        self.v = ventana #dentro de def __init__ utilizo ventana. 
        #Y creo self.v para poder acceder a esta misma ventana desde el resto de funciones
        self.indice = 0

        #self.v.lineEdit_2.setValidator(QDoubleValidator(0.1,99.99,2))
        #self.v.lineEdit.setValidator(QIntValidator(1,9999))

        self.v.pushButton_6.setDisabled(True)

        # Conectar botones
        ventana.pushButton.clicked.connect(self.primero)
        ventana.pushButton_2.clicked.connect(self.ant)
        ventana.pushButton_3.clicked.connect(self.sig)
        ventana.pushButton_4.clicked.connect(self.ult)

        ventana.pushButton_5.clicked.connect(self.agregar)
        ventana.pushButton_6.clicked.connect(self.guardar)
        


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
        self.v.lineEdit_4.setText(QLocale().toString(self.resultado[self.indice][2], 'f',2))
        self.v.lineEdit_3.setText(str(self.resultado[self.indice][3]))
        self.v.lineEdit_2.setText(QLocale().toString(self.resultado[self.indice][2]*self.resultado[self.indice][3], 'f',2))
        self.v.lineEdit.setText(QLocale().toString(float(self.v.lineEdit_2.text().replace(".","").replace(",", "."))*1.21, 'f',2))
        self.v.comboBox_2.setCurrentIndex((self.resultado[self.indice][4])-1)
        self.v.comboBox.setCurrentIndex((self.resultado[self.indice][5])-1)
        self.v.checkBox.setChecked(self.resultado[self.indice][6])
        self.v.checkBox_2.setChecked(self.resultado[self.indice][7])
        self.v.radioButton.setChecked(self.resultado[self.indice][8])
        self.v.radioButton_2.setChecked(self.resultado[self.indice][8])



    def agregar(self):
        self.v.lineEdit_6.setText("")
        self.v.lineEdit_6.setEnabled(False)
        self.v.lineEdit_5.setText("")
        self.v.lineEdit_4.setText("")
        self.v.lineEdit_3.setText("")
        self.v.lineEdit_2.setText("")
        self.v.lineEdit_2.setEnabled(False)
        self.v.lineEdit.setText("")
        self.v.lineEdit.setEnabled(False)
        self.v.comboBox_2.setCurrentIndex(-1)
        self.v.comboBox.setCurrentIndex(-1)
        self.v.checkBox.setChecked(False)
        self.v.checkBox_2.setChecked(False)
        self.v.pushButton_6.setDisabled(False)
        self.v.comboBox_2.setCurrentIndex(-1)
        self.v.comboBox.setCurrentIndex(-1)
        self.v.checkBox.setChecked(False)
        self.v.checkBox_2.setChecked(False)
        self.v.buttonGroup_2.setExclusive(False)
        self.v.radioButton_2.setChecked(False)
        self.v.radioButton.setChecked(False)
        self.v.buttonGroup_2.setExclusive(True)



    def guardar(self):
        insertar_registros(self.v.lineEdit_5.text(), 
                           self.v.lineEdit_4.text().replace(",","."), 
                           self.v.lineEdit_3.text(), 
                           self.v.comboBox_2.currentIndex()+1, 
                           self.v.comboBox.currentIndex()+1, 
                           self.v.checkBox.isChecked(), 
                           self.v.checkBox_2.isChecked(), 
                           self.v.radioButton.isChecked()==False)
        
        self.resultado = obtener_todo()
        self.indice = 1

        print("Se a guardado correctamente")
