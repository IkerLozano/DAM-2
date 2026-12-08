from odoo import models, fields


class Asignaturas(models.Model):

    _name = "school.asignaturas"
    _description = "Modulo de las asignaturas"
    _rec_name = "nombre"


    #atributos
    nombre = fields.Char()
    horas = fields.Integer()

    curso_id = fields.Many2one("school.curso")

