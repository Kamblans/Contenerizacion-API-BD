-- País
INSERT INTO pais (id, nombre) VALUES (1, 'Colombia')
ON CONFLICT (id) DO NOTHING;

-- Tipos de festivo
INSERT INTO tipo_festivo (id, tipo) VALUES
(1, 'Fijo'),
(2, 'Ley de Puente festivo'),
(3, 'Basado en domingo de Pascua'),
(4, 'Basado en domingo de Pascua y Ley de Puente festivo')
ON CONFLICT (id) DO NOTHING;

-- Tipos de día del calendario
INSERT INTO tipo_dia (id, tipo) VALUES
(1, 'Dia laboral'),
(2, 'Fin de semana'),
(3, 'Dia festivo')
ON CONFLICT (id) DO NOTHING;

-- Festivos Colombia (id_pais = 1)
-- Tipo 1: Fijo; Tipo 2: Puente; Tipo 3: Pascua + offset; Tipo 4: Pascua + offset + Puente
-- Fijos
INSERT INTO festivo (id_pais, nombre, dia, mes, id_tipo_festivo) VALUES
(1, 'Año nuevo', 1, 1, 1),
(1, 'Día del Trabajo', 1, 5, 1),
(1, 'Independencia Colombia', 20, 7, 1),
(1, 'Batalla de Boyacá', 7, 8, 1),
(1, 'Inmaculada Concepción', 8, 12, 1),
(1, 'Navidad', 25, 12, 1);

-- Puente festivo
INSERT INTO festivo (id_pais, nombre, dia, mes, id_tipo_festivo) VALUES
(1, 'Santos Reyes', 6, 1, 2),
(1, 'San José', 19, 3, 2),
(1, 'San Pedro y San Pablo', 29, 6, 2),
(1, 'Asunción de la Virgen', 15, 8, 2),
(1, 'Día de la Raza', 12, 10, 2),
(1, 'Todos los Santos', 1, 11, 2),
(1, 'Independencia de Cartagena', 11, 11, 2);

-- Pascua (offset en días respecto a Domingo de Pascua)
INSERT INTO festivo (id_pais, nombre, dias_pascua, id_tipo_festivo) VALUES
(1, 'Jueves Santo', -3, 3),
(1, 'Viernes Santo', -2, 3),
(1, 'Domingo de Pascua', 0, 3),
(1, 'Ascensión del Señor', 40, 4),
(1, 'Corpus Christi', 61, 4),
(1, 'Sagrado Corazón de Jesús', 68, 4);
