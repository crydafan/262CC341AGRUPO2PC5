INSERT INTO especialidad (codigo, nombre, costo) VALUES
('CARD', 'Cardiología', 120.00),
('MEDI', 'Medicina General', 80.00)
ON CONFLICT DO NOTHING;

INSERT INTO empleado (codigo, apellidos, nombres, tipo, estado) VALUES
('MED001', 'Quispe Ramos', 'Carlos Alberto', 'MEDICO', 'ACTIVO'),
('ENF001', 'Flores Díaz', 'María Elena', 'ENFERMERA', 'ACTIVO'),
('TEC001', 'Mendoza Vega', 'Luis Miguel', 'TECNICO', 'ACTIVO'),
('CAJ001', 'Paredes Soto', 'Ana Lucía', 'CAJERO', 'ACTIVO')
ON CONFLICT DO NOTHING;

INSERT INTO medico (codigo, cmp, codigo_especialidad) VALUES
('MED001', 'CMP045123', 'CARD')
ON CONFLICT DO NOTHING;

INSERT INTO cajero (codigo, usuario) VALUES
('CAJ001', 'aparedes')
ON CONFLICT DO NOTHING;

INSERT INTO paciente (dni, apellidos, nombres, fecha_nac, sexo, telefono, direccion) VALUES
('71234567', 'Gómez Torres', 'Juan Pablo', '1990-05-14', 'M', '987654321', 'Av. Túpac Amaru 1200')
ON CONFLICT DO NOTHING;

INSERT INTO medicamento (codigo, nombre, precio, stock) VALUES
('MEDC01', 'Paracetamol 500mg', 2.50, 100),
('MEDC02', 'Amoxicilina 500mg', 4.00, 60)
ON CONFLICT DO NOTHING;

INSERT INTO serie (codigo, descripcion, tipo_comprobante, numero_actual, estado) VALUES
('B001', 'Serie Boletas Principal', 'BOLETA', 0, 'ACTIVA'),
('F001', 'Serie Facturas Principal', 'FACTURA', 0, 'ACTIVA')
ON CONFLICT DO NOTHING;
