-- Países
CREATE TABLE IF NOT EXISTS pais (
  id SERIAL PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL
);

-- Tipos de festivo (1: Fijo, 2: Puente, 3: Pascua, 4: Pascua + Puente)
CREATE TABLE IF NOT EXISTS tipo_festivo (
  id INT PRIMARY KEY,
  tipo VARCHAR(120) NOT NULL
);

-- Festivo parametrizado por país
-- Para tipo 1 y 2 usar mes/dia; para tipo 3 y 4 usar dias_pascua (offset respecto a Domingo de Pascua)
CREATE TABLE IF NOT EXISTS festivo (
  id SERIAL PRIMARY KEY,
  id_pais INT NOT NULL REFERENCES pais(id) ON DELETE CASCADE,
  nombre VARCHAR(150) NOT NULL,
  dia INT NULL,
  mes INT NULL,
  dias_pascua INT NULL,
  id_tipo_festivo INT NOT NULL REFERENCES tipo_festivo(id),
  CHECK ((id_tipo_festivo IN (1,2) AND dia IS NOT NULL AND mes IS NOT NULL)
      OR (id_tipo_festivo IN (3,4) AND dias_pascua IS NOT NULL))
);

-- Tipos de día del calendario (1: Dia laboral, 2: Fin de semana, 3: Dia festivo)
CREATE TABLE IF NOT EXISTS tipo_dia (
  id INT PRIMARY KEY,
  tipo VARCHAR(120) NOT NULL
);

-- Calendario generado por país y año
CREATE TABLE IF NOT EXISTS calendario (
  id SERIAL PRIMARY KEY,
  fecha DATE NOT NULL,
  id_tipo_dia INT NOT NULL REFERENCES tipo_dia(id),
  descripcion VARCHAR(50) NOT NULL,
  id_pais INT NOT NULL REFERENCES pais(id) ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_calendario_pais_fecha ON calendario (id_pais, fecha);
