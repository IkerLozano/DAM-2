from odoo import api, models, fields
from datetime import date, datetime, timedelta
from dateutil.relativedelta import relativedelta




class Pacientes(models.Model):

    _name = "hospital.pacientes"
    _description = "Modulo de los pacientes"
    _rec_name = "nombre"

    # atributos
    nombre = fields.Char()
    apellido = fields.Char()
    direccion = fields.Char()
    poblacion = fields.Char()
    provincia = fields.Char()
    codigo_postal = fields.Char()
    telefono = fields.Char()
    fecha_nacimiento  = fields.Date()
    dias_ingresado = fields.Integer(compute="calcular_dias", help="Dias ingresado", default=0)

    #relacion con medicos
    medicos_ids = fields.Many2many("hospital.medicos")

    #relacion con ingresos
    ingresos_ids = fields.One2many("hospital.ingresos", "pacientes_ids")

  
    #fuincion de calcular dias
    @api.depends("ingresos_ids.fecha_ingreso")
    def calcular_dias(self):

        for paciente in self:
            paciente.dias_ingresado = 0
            
            for ingreso in paciente.ingresos_ids:

                paciente.dias_ingresado = relativedelta(datetime.today(), ingreso.fecha_ingreso).days

                # relativedelta --> calcula la diferencia entre dos fechas (y con el .years nos da los años)
                # datetime.today() --> Obtiene la fecha y hora actual del ordenador