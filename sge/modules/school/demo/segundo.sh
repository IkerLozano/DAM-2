#!/bin/bash
echo "<odoo>"

echo "  <data>"

i=0
while read linea
do

    echo "      <record id='subjectsegundo$i' model = 'school.subject'>"
    echo "          <field name = 'name'>$linea</field>"
    echo "          <field name = 'level'>2</field>"
    echo "      </record>"
    let "i=i+1"

done < segundo.txt


echo "  </data>"

echo "</odoo>"