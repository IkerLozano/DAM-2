from odoo import models, fields, api
from datetime import date, datetime
from dateutil.relativedelta import relativedelta


class note(models.Model):
    _name = 'school.note'
    _description = 'Modelo donde se almacenan los alumnos'
    #_rec_name = 'note' #para referenciar el campo

    subject_id = fields.Many2one('school.subject')
    student_id = fields.Many2one('school.student')
    level_subject = fields.Selection(related="subject_id.level")
    student_level = fields.Selection(related="student_id.level")
    note = fields.Integer()

    #restriccion
    _una_nota = models.Constraint(
        'unique(subject_id, student_id)',
        'Este alumno ya tiene una nota en esa asugnatura'
    )
    
 

   