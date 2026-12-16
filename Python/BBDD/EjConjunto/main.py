from PyQt6.QtWidgets import QApplication, QMainWindow
from PyQt6.QtCore import QLocale

from vista.subventana4 import Ui_MainWindow
#from controlador.menu_controlador import Controller

app = QApplication([])
ventana = QMainWindow()

ui = Ui_MainWindow()
ui.setupUi(ventana)

#controlador = Controller(ui)

QLocale.setDefault(QLocale(QLocale.Language.Spanish, QLocale.Country.Spain))

ventana.show()
app.exec()