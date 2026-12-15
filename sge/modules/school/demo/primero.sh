#!/bin/bash
echo "<odoo>"

echo "  <data>"

i=0
while read linea
do

    echo "      <record id='subjectprimero$i' model = 'school.subject'>"
    echo "          <field name = 'name'>$linea</field>"
    echo "          <field name = 'level'>1</field>"
    echo "      </record>"
    let "i=i+1"

done < primero.txt


echo "  </data>"

echo "</odoo>"