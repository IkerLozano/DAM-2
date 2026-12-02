from PyQt6.QtWidgets import QApplication

from vista.ventana import MainWindow
from controlador.piezas_controlador import Controller





app = QApplication([])
ventana = MainWindow()
controlador = Controller(ventana)
ventana.show()
app.exec()
