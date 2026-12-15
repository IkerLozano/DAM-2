#!/bin/bash
echo "<odoo>"

echo "  <data>"

i=0

while read linea
do

   
    nombre=$(echo $linea | cut -d ',' -f1)
    apellido=$(echo $linea | cut -d ',' -f2)
    genero=$(echo $linea | cut -d ',' -f3)
    nacimiento=$(echo $linea | cut -d ',' -f4)
    estado=$(echo $linea | cut -d ',' -f5)
    

    echo "      <record id='sutudentprimero$i' model = 'school.student'>"
    echo "          <field name = 'name'>$nombre</field>"
    echo "          <field name = 'surname'>$apellido</field>"
    echo "          <field name = 'gender'>$genero</field>"
    echo "          <field name = 'birthDay'>$nacimiento</field>"
    echo "          <field name = 'state'>$estado</field>"
    echo "          <field name = 'level'>1</field>"
    echo "      </record>"
    let "i=i+1"

done < AlumnosPrimero.csv


echo "  </data>"

echo "</odoo>"