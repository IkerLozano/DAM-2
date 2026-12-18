from datetime import date, datetime, timedelta
from sqlite3 import Date

from jsonschema import ValidationError
from odoo import api, models, fields



class Ingresos(models.Model):

    _name = "hospital.ingresos"
    _description = "Modulo de los ingresos"
    #_rec_name = "nombre"

    # atributos
    num_habitacion = fields.Char()
    cama = fields.Char()
    fecha_ingreso = fields.Date(default= fields.Date.today())
    fecha_alta = fields.Date()
    sintomas = fields.Char()
    activo = fields.Boolean(default=True)

    #relacion con medicos
    medicos_ids = fields.Many2one("hospital.medicos")

    #relacion con pacientes
    pacientes_ids = fields.Many2one("hospital.pacientes")

    #relacion con habitaciones
    habitacion_id = fields.Many2one("hospital.habitacion")




    #restricciones
    @api.constrains("fecha_ingreso")
    def _check_fecha(self):
        for record in self:
            if record.fecha_ingreso < fields.Date.today() - timedelta(days=7):
                raise ValidationError("La fecha de ingreso no puede ser mayor a una semana (7 dias)")

    
    @api.constrains("fecha_alta")
    def _check_fecha(self):
        fecha_hoy = fields.Date.today()
        for record in self:
            if record.fecha_alta > fecha_hoy:
                raise ValidationError("La fecha alta solo puede ser anterior o igual a la fecha de hoy")

    