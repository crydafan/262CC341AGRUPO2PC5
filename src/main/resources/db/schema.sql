CREATE TABLE IF NOT EXISTS especialidad (
    codigo VARCHAR(4) PRIMARY KEY,
    nombre VARCHAR(60) NOT NULL,
    costo NUMERIC(10, 2) NOT NULL
);

CREATE TABLE IF NOT EXISTS empleado (
    codigo VARCHAR(6) PRIMARY KEY,
    apellidos VARCHAR(60) NOT NULL,
    nombres VARCHAR(60) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    estado VARCHAR(10) NOT NULL
);

CREATE TABLE IF NOT EXISTS medico (
    codigo VARCHAR(6) PRIMARY KEY REFERENCES empleado(codigo),
    cmp VARCHAR(10) NOT NULL UNIQUE,
    codigo_especialidad VARCHAR(4) NOT NULL REFERENCES especialidad(codigo)
);

CREATE TABLE IF NOT EXISTS cajero (
    codigo VARCHAR(6) PRIMARY KEY REFERENCES empleado(codigo),
    usuario VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS horario_medico (
    id SERIAL PRIMARY KEY,
    codigo_medico VARCHAR(6) NOT NULL REFERENCES medico(codigo),
    dia_semana VARCHAR(10) NOT NULL,
    hora_inicio TIME NOT NULL,
    hora_fin TIME NOT NULL
);

CREATE TABLE IF NOT EXISTS paciente (
    dni VARCHAR(8) PRIMARY KEY,
    apellidos VARCHAR(60) NOT NULL,
    nombres VARCHAR(60) NOT NULL,
    fecha_nac DATE,
    sexo VARCHAR(1),
    telefono VARCHAR(15),
    direccion VARCHAR(120)
);

CREATE TABLE IF NOT EXISTS historia_clinica (
    numero SERIAL PRIMARY KEY,
    fecha_apertura DATE NOT NULL,
    observaciones VARCHAR(200),
    dni_paciente VARCHAR(8) NOT NULL UNIQUE REFERENCES paciente(dni)
);

CREATE TABLE IF NOT EXISTS cita (
    numero VARCHAR(12) PRIMARY KEY,
    fecha_hora TIMESTAMP NOT NULL,
    estado VARCHAR(15) NOT NULL,
    dni_paciente VARCHAR(8) NOT NULL REFERENCES paciente(dni),
    codigo_medico VARCHAR(6) NOT NULL REFERENCES medico(codigo),
    codigo_especialidad VARCHAR(4) NOT NULL REFERENCES especialidad(codigo)
);

CREATE TABLE IF NOT EXISTS registro_atencion (
    numero VARCHAR(12) PRIMARY KEY,
    fecha DATE NOT NULL,
    diagnostico VARCHAR(200),
    tratamiento VARCHAR(200),
    numero_historia INTEGER NOT NULL REFERENCES historia_clinica(numero),
    numero_cita VARCHAR(12) NOT NULL UNIQUE REFERENCES cita(numero)
);

CREATE TABLE IF NOT EXISTS receta (
    numero VARCHAR(12) PRIMARY KEY,
    fecha DATE NOT NULL,
    indicaciones VARCHAR(200),
    numero_cita VARCHAR(12) NOT NULL UNIQUE REFERENCES cita(numero)
);

CREATE TABLE IF NOT EXISTS medicamento (
    codigo VARCHAR(6) PRIMARY KEY,
    nombre VARCHAR(60) NOT NULL,
    precio NUMERIC(10, 2) NOT NULL,
    stock INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS detalle_receta (
    id SERIAL PRIMARY KEY,
    numero_receta VARCHAR(12) NOT NULL REFERENCES receta(numero),
    codigo_medicamento VARCHAR(6) NOT NULL REFERENCES medicamento(codigo),
    cantidad INTEGER NOT NULL,
    dosis VARCHAR(60)
);

CREATE TABLE IF NOT EXISTS orden_entrega_medicamento (
    numero VARCHAR(12) PRIMARY KEY,
    fecha TIMESTAMP NOT NULL,
    numero_receta VARCHAR(12) NOT NULL UNIQUE REFERENCES receta(numero),
    codigo_tecnico VARCHAR(6) NOT NULL REFERENCES empleado(codigo)
);

CREATE TABLE IF NOT EXISTS orden_atencion (
    numero VARCHAR(12) PRIMARY KEY,
    fecha_hora TIMESTAMP NOT NULL,
    motivo VARCHAR(120),
    estado VARCHAR(15) NOT NULL,
    dni_paciente VARCHAR(8) NOT NULL REFERENCES paciente(dni),
    codigo_medico VARCHAR(6) NOT NULL REFERENCES medico(codigo),
    codigo_enfermera VARCHAR(6) NOT NULL REFERENCES empleado(codigo)
);

CREATE TABLE IF NOT EXISTS deuda_por_pagar (
    numero VARCHAR(12) PRIMARY KEY,
    concepto VARCHAR(12) NOT NULL,
    monto NUMERIC(10, 2) NOT NULL,
    fecha_generacion TIMESTAMP NOT NULL,
    estado VARCHAR(10) NOT NULL,
    dni_paciente VARCHAR(8) NOT NULL REFERENCES paciente(dni)
);

CREATE TABLE IF NOT EXISTS serie (
    codigo VARCHAR(4) PRIMARY KEY,
    descripcion VARCHAR(60) NOT NULL,
    tipo_comprobante VARCHAR(10) NOT NULL,
    numero_actual INTEGER NOT NULL,
    estado VARCHAR(10) NOT NULL
);

CREATE TABLE IF NOT EXISTS pago (
    numero VARCHAR(12) PRIMARY KEY,
    fecha TIMESTAMP NOT NULL,
    monto NUMERIC(10, 2) NOT NULL,
    medio_pago VARCHAR(12) NOT NULL,
    numero_deuda VARCHAR(12) NOT NULL REFERENCES deuda_por_pagar(numero)
);

CREATE TABLE IF NOT EXISTS comprobante_pago (
    id SERIAL PRIMARY KEY,
    numero INTEGER NOT NULL,
    codigo_serie VARCHAR(4) NOT NULL REFERENCES serie(codigo),
    fecha TIMESTAMP NOT NULL,
    monto NUMERIC(10, 2) NOT NULL,
    tipo VARCHAR(10) NOT NULL,
    estado VARCHAR(10) NOT NULL,
    motivo_anulacion VARCHAR(120),
    numero_deuda VARCHAR(12) NOT NULL REFERENCES deuda_por_pagar(numero),
    codigo_cajero VARCHAR(6) NOT NULL REFERENCES cajero(codigo)
);

CREATE TABLE IF NOT EXISTS caja (
    numero SERIAL PRIMARY KEY,
    fecha_apertura TIMESTAMP NOT NULL,
    fecha_cierre TIMESTAMP,
    monto_inicial NUMERIC(10, 2) NOT NULL,
    monto_final NUMERIC(10, 2),
    estado VARCHAR(10) NOT NULL,
    codigo_cajero VARCHAR(6) NOT NULL REFERENCES cajero(codigo)
);

CREATE TABLE IF NOT EXISTS movimiento_caja (
    numero SERIAL PRIMARY KEY,
    tipo VARCHAR(10) NOT NULL,
    monto NUMERIC(10, 2) NOT NULL,
    fecha TIMESTAMP NOT NULL,
    numero_caja INTEGER NOT NULL REFERENCES caja(numero),
    id_comprobante INTEGER REFERENCES comprobante_pago(id)
);
