from PyQt6.QtWidgets import QApplication, QMainWindow

from vista.ventana import MainWindow
from controlador.productos_controlador import Controller



app = QApplication([])
ventana = MainWindow()
controlador = Controller(ventana)
ventana.show()
app.exec()