{
    'name': "school",

    'summary': "Gestion de colegio",

    'description': """
Herramienta que permite gestionar datos de un colegio
    """,

    'author': "My Company",
    'website': "https://www.yourcompany.com",

    # Categories can be used to filter modules in modules listing
    # Check https://github.com/odoo/odoo/blob/15.0/odoo/addons/base/data/ir_module_category_data.xml
    # for the full list
    'category': 'Uncategorized',
    'version': '0.1',

    # any module necessary for this one to work correctly
    'depends': ['base'],

    # always loaded
    'data': [
        'security/group.xml',
        'security/ir.model.access.csv',
        'views/views.xml',
        'views/student.xml',
        'views/teacher.xml',
        'views/subject.xml',
        'views/templates.xml',
        'views/notes.xml',
        'views/course.xml',
    ],
    # only loaded in demonstration mode
    'demo': [
        'demo/demo.xml',
        'demo/primero.xml',
        'demo/segundo.xml',
        'demo/primeroAlumno.xml',
        'demo/segundoAlumno.xml',
        'demo/notas1.xml',
    ],
}

