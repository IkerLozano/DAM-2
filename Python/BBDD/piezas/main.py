from PyQt6.QtWidgets import QApplication
from PyQt6.QtCore import QLocale

from vista.ventana import MainWindow
from controlador.piezas_controlador import Controller



app = QApplication([])
QLocale.setDefault(QLocale(QLocale.Language.Spanish, QLocale.Country.Spain))
ventana = MainWindow()
controlador = Controller(ventana)
ventana.show()
app.exec()