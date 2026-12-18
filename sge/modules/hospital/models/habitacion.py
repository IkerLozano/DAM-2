from datetime import date, datetime, timedelta
from sqlite3 import Date

from jsonschema import ValidationError
from odoo import api, models, fields



class Habitacion(models.Model):

    _name = "hospital.habitacion"
    _description = "Modulo de las habitaciones"
    _rec_name = "cod"

    # atributos
    cod = fields.Char()
    dispinoble = fields.Boolean()

    #relacion con ingresos
    ingresos_id = fields.One2many("hospital.ingresos", "habitacion_id")



   
    
    
