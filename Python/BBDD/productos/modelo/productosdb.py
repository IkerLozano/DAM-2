from modelo.conexion import conectar

def obtener_categoria():

    con = conectar()
    cursor = con.cursor()
    sql="SELECT * FROM categorias"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado

def obtener_marca():
    con = conectar()
    cursor = con.cursor()
    sql="SELECT * FROM marcas"
    cursor.execute(sql)
    resultado = cursor.fetchall()
    return resultado



def obtener_todo():

    con = conectar()
    cursor = con.cursor()
    sql="SELECT p.id, p.producto, p.precio, p.ventas, m.id, c.id, p.wifi, p.bluetooth, p.estado FROM productos p JOIN categorias c ON p.Categoria = c.id JOIN marcas m ON p.marca=m.id;"
    cursor.execute(sql)
    resultado = cursor.fetchall() 
    return resultado



def insertar_registros(producto, precio, ventas, categoria, marca, wifi, bluetooth, estado):
    con = conectar()
    cursor = con.cursor()

    sql = "INSERT INTO productos (Producto, Precio, Ventas, Categoria, Marca, Wifi, Bluetooth, Estado) VALUES (%s,%s,%s,%s,%s,%s,%s,%s)"
    datos = (producto, precio, ventas, categoria, marca, wifi, bluetooth, estado)
    cursor.execute(sql, datos)
    
    con.commit()
