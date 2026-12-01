from odoo import models, fields, api
from datetime import date, datetime
from dateutil.relativedelta import relativedelta





class course(models.Model):
    _name = 'school.course'
    _description = 'Modelo donde se almacenan los cursos'

    
    name = fields.Char()
    subject_id = fields.One2many('school.subject', 'course_id')
    date_start = fields.Date()
    date_end = fields.Date()


    # Restricción CHECK en Odoo 19 #ESTO LE MOLA EN EL EXAMEN
    _COMPROBAR_COMINEZO_FIN = models.Constraint(
        'CHECK(date_start<date_end)',
        'La fecha de fin no puede ser anterior a la fecha de inicio'
    )
   

   