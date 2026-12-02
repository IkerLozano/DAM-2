from modelo.conexion import conectar


def obtener_piezas(self):
    con =conectar()
    cursor = con.cursor()
    sql="select * from piezas join tipo on tipo.Id=piezas.tipo"
    cursor.execute(sql)
    resultado=cursor.fetchall()
    return resultado


def obtener_tipos(self):
    con = conectar()
    cursor = con.cursor()
    sql="select Tipo from tipo"
    cursor.execute(sql)
    resultado=cursor.fetchall()
    return resultado


