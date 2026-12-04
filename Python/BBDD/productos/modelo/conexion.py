import mysql.connector

def conectar():

    try:
        return mysql.connector.connect(
            host="localhost",
            port=3306,
            user="root",
            password="1234",
            database="productos"
        )
    except mysql.connector.Error as error:
        print(error)