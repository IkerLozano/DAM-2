from odoo import models, fields


class Notas(models.Model):

    _name = "school.notas"
    _description = "Modulo de las notas"


    #atributos
    nota = fields.Float(default="-1")
    estado = fields.Selection([
        ('1', 'Pendiente'),
        ('2', 'Aprobado'),
        ('3', 'Suspendido')
    ], default='1')

    asignatuta_id = fields.Many2one("school.asignaturas")
    estudiante_id = fields.Many2one("school.estudiante")


