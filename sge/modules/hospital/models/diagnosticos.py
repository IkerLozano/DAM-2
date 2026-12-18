from datetime import date, datetime, timedelta
from sqlite3 import Date

from jsonschema import ValidationError
from odoo import api, models, fields



class Diagnosticos(models.Model):

    _name = "hospital.diagnostico"
    _description = "Modulo de los diagnosticos"
    #_rec_name = "nombre"

    # atributos
    diagnostico = fields.Char()
    fecha_diagnostico = fields.Date(default=fields.Date.today())

    #relacion con medicos
    medicos_id = fields.Many2one("hospital.medicos")

    #relacion con pacientes
    pacientes_ids = fields.Many2one("hospital.pacientes")



   
    
    
