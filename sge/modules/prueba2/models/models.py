# from odoo import models, fields, api


# class prueba2(models.Model):
#     _name = 'prueba2.prueba2'
#     _description = 'prueba2.prueba2'

#     name = fields.Char()
#     value = fields.Integer()
#     value2 = fields.Float(compute="_value_pc", store=True)
#     description = fields.Text()
#
#     @api.depends('value')
#     def _value_pc(self):
#         for record in self:
#             record.value2 = float(record.value) / 100

