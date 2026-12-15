import random
import string

from odoo import models, fields, api
from datetime import date, datetime
from dateutil.relativedelta import relativedelta


class student(models.Model):
    _name = 'school.student'
    _description = 'Modelodonde se almacenan los alumnos'

    name = fields.Char()
    surname = fields.Char()
    birthDay = fields.Date()
    gender = fields.Selection([
        ('1', 'Femenino'),
        ('2', 'Masculino')
    ])
    provincia = fields.Char()
    dni = fields.Char()
    note_id = fields.One2many('school.note', 'student_id')
    #subject_id = fields.Many2many('school.subject')
    photo = fields.Image(max_width = 200, max_height = 150)
    anios = fields.Integer(compute='_calcularAnios', help='Campo calculado para la edad', store=True)#indico que es un campo calculado
    approved = fields.Boolean(default=False)
    password = fields.Char()

   
    def _get_default_country(self):
        codigo = self.env.company.country_id.code
        country = self.env["res.country"].search([("code", "=", codigo)])

        return country

    #nationality = fields.Many2one('res.country', default=68) #parq un estudiante sol tenga una nacionalidad
    nationality = fields.Many2one('res.country', default=_get_default_country,) #parq un estudiante sol tenga una nacionalidad
    
    province = fields.Many2one('res.country.state', domain="[('country_id', '=?', nationality)]",)
    #esto de provincia de nacionalidad


    level = fields.Selection([('1', 'Primero'), ('2', 'Segundo')])

    state = fields.Selection([('1', 'Prematricula'), ('2', 'Matriculado'), ('3', 'Ex-alumno')])



    @api.depends('birthDay')
    def _calcularAnios(self):
       
        for alumno in self:

            alumno.anios = relativedelta(datetime.today(),alumno.birthDay).years
            #record.anios = 20
        



    # Restricción UNIQUE en Odoo 19
    _dni_uniq = models.Constraint(
        'unique(dni)',
        'El dni ya existe, debe ser único.'
    )
    
    
    # Restricción CHECK en Odoo 19
    _LENGTH_DNI_check = models.Constraint(
        'CHECK(LENGTH(dni) >= 3)',
        'El dni debe tener 3 digitos.'
    )


    # genera un num radomn y te cohe la letra mediante ascii
    def regenerar_password(self):
         for alumno in self:
            aux=""
            for i in range (0,6):
                aux = aux + random.choice(string.ascii_letters)
            alumno.password = aux
            




   