import sys
from PyQt6.QtWidgets import QComboBox, QPushButton, QLineEdit, QLabel, QHBoxLayout, QVBoxLayout, QVBoxLayout, QWidget, QMainWindow

class MainWindow(QMainWindow):
    def __init__(self):
        super().__init__()
        self.setWindowTitle("Piezas")
        contenedor = QVBoxLayout()
        fila1 = QHBoxLayout()
        fila2 = QHBoxLayout()
        fila3 = QHBoxLayout()
        fila4 = QHBoxLayout()
        fila5 = QHBoxLayout()
        fila6 = QHBoxLayout()
        fila7 = QHBoxLayout()

        etiqueta1 = QLabel("Id:")
        etiqueta2 = QLabel("Nombre: ")
        etiqueta3 = QLabel("Precio: ")
        etiqueta4 = QLabel("Unidades: ")
        etiqueta5 = QLabel("Tipo")

        self.campo1 = QLineEdit()
        self.campo2 = QLineEdit()
        self.campo3 = QLineEdit()
        self.campo4 = QLineEdit()
        self.campo5 = QComboBox()

        self.boton1 = QPushButton("<<")
        self.boton2 = QPushButton("<")
        self.boton3 = QPushButton(">")
        self.boton4 = QPushButton(">>")

        self.agregar = QPushButton("Agregar")
        self.guaradr = QPushButton("Guardar")
        self.guaradr.setDisabled(True)

        fila1.addWidget(etiqueta1)
        fila1.addWidget(self.campo1)

        fila2.addWidget(etiqueta2)
        fila2.addWidget(self.campo2)

        fila3.addWidget(etiqueta3)
        fila3.addWidget(self.campo3)

        fila4.addWidget(etiqueta4)
        fila4.addWidget(self.campo4)

        fila5.addWidget(etiqueta5)
        fila5.addWidget(self.campo5)


        fila6.addWidget(self.boton1)
        fila6.addWidget(self.boton2)
        fila6.addWidget(self.boton3)
        fila6.addWidget(self.boton4)

        fila7.addWidget(self.agregar)
        fila7.addWidget(self.guaradr)

        contenedor.addLayout(fila1)
        contenedor.addLayout(fila2)
        contenedor.addLayout(fila3)
        contenedor.addLayout(fila4)
        contenedor.addLayout(fila5)
        contenedor.addLayout(fila6)
        contenedor.addLayout(fila7)

        widget = QWidget()
        widget.setLayout(contenedor)
        self.setCentralWidget(widget)



