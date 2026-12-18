#!/bin/bash
#en la variable $1 se le pasa un numero de asignatura
#
compruebaSiEsta(){

    if[ $1 -eq 100 ]
        then
        #Vacia el array al ser alumno nuevo
        hanSalida=()
        echo "alumno nuevo"

    else
        for((k=0; k<${#hanSalido[@]};k++))
        do
            if[ ${hanSalido[$k]} -eq $1 ]
            then
                #la asignatura ya esta
                echo "ya esta"
                return 7
            fi
            
        done
        hanSalida[$k]=$1

    fi

}



echo "<odoo>"
echo "  <data>"


i=0
while [ 500 -gt $i ]
do

    j=0 
    n_asignaturas=$(echo $(($RANDOM%4+3)))
    #reseteo las asignatura
    compruebaSiEsta 100

    while [ $j -le $n_asignaturas ]
    do

        nota=$(echo $(($RANDOM%11)))
        echo "      <record id='note$i-$j' model='school.subject'>"
        echo "          <field name='note'>$nota</field>"
        echo "          <field name='student_id' eval='ref("studentprimero$i")'></field>"
        asign=$(echo $(($RANDOM%14)))
        compruebaSiEsta $n_asig
        while [ $? -eq ]
        #si devulve 7
            asign=$(echo $(($RANDOM%14)))
            compruebaSiEsta $n_asig
            echo "          <field name="subject_id" eval='ref("subjectprimero$asign")'></field>"
        done
        echo "      </record>"
        
        echo""
        let "j=j+1"

    done
    echo ""
    let "i=i+1"

done

echo "  </data>"
echo "</odoo>"