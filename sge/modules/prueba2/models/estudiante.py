import random
import string

from odoo import models, fields

from odoo import models, fields, api
from datetime import datetime
from dateutil.relativedelta import relativedelta
from odoo.exceptions import ValidationError


class Estudiante(models.Model):

    _name = "school.estudiante"
    _description = "Modulo de los estudiantes"
    _rec_name = "nombre"

    # atributos
    nombre = fields.Char(default="Sin nombre")
    apellido = fields.Char()
    dni = fields.Char()
    fecha_nacimiento = fields.Date()
    edad = fields.Integer(compute="calcular_edad", help="Campo calculado para la edad")
    contrasena = fields.Char()
    foto = fields.Image(max_width = 200, max_height = 150)

    
    asignaturas_ids = fields.Many2many(
        "school.asignaturas",
    )



    # funcion para el campo calculado
    @api.depends("fecha_nacimiento")
    def calcular_edad(self):

        for alumno in self:

            alumno.edad = relativedelta(datetime.today(), alumno.fecha_nacimiento).years

            # relativedelta --> calcula la diferencia entre dos fechas (y con el .years nos da los años)
            # datetime.today() --> Obtiene la fecha y hora actual del ordenador



    #funcion para generar contraseña
    def regenerar_contrasena(self):
        for alumno in self:
            aux=""
            for i in range (0,6):
                aux = aux + random.choice(string.ascii_letters)
            alumno.contrasena = aux
   
   
   
   
   
    # restricccion (forma 1)
    @api.constrains("fecha_nacimiento")
    def _check_edad(self):
        for record in self:
            if record.edad > 20:
                raise ValidationError("La edad no puede ser mayor de 20.")

    @api.constrains("dni")
    def _check_dni(self):
        for record in self:
            if not record.dni:
                raise ValidationError("El DNI no puede estar vacío.")





    # restriccion (forma 2)
    _dni_unico = models.Constraint("unique(dni)", 
    "El DNI ya existe, debe ser único.")




    _longitud_dni = models.Constraint(
        "CHECK(LENGTH(dni) >= 3)", 
        "El DNI debe tener al menos 3 caracteres."
    )
