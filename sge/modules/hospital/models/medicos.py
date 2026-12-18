from odoo import models, fields


class Medicos(models.Model):

    _name = "hospital.medicos"
    _description = "Modulo de los medicos"
    _rec_name = "nombre"

    # atributos
    nombre = fields.Char()
    apellido = fields.Char()
    telefono  = fields.Char()
    especialidad   = fields.Char()
    num_colegiado  = fields.Char()
    foto = fields.Image(max_width = 200, max_height = 150)


    #relacion con pacientes
    pacientes_ids = fields.Many2many("hospital.pacientes")

    #relacion con ingresos
    ingresos_ids = fields.One2many("hospital.ingresos", "medicos_ids")

    #relacion con diagnostico
    diagnostico_id = fields.One2many("hospital.diagnostico", "medicos_id")


    #restricciones
    _numColegiado_unico = models.Constraint(
        'unique(num_colegiado)',
        'El numero de colegiado debe ser unico'
    )