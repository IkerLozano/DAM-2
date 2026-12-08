from odoo import models, fields


class Curso(models.Model):

    _name = "school.curso"
    _description = "Modulo de los cursos"
    _rec_name = "nombre"


    #atributos
    nombre = fields.Char()
    fecha_inicio = fields.Date()
    fecha_fin = fields.Date()
    

    asignaturas_ids = fields.One2many(
        "school.asignaturas",
        "curso_id",
    )

