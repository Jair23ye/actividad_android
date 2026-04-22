package com.example.ej26cardexroom.data.local

import kotlinx.coroutines.flow.Flow

class CardexRepository(
    private val materiaDao: MateriaDao,
    private val cardexDao: CardexDao
) {

    val materias: Flow<List<MateriaEntity>> = materiaDao.getAllMaterias()
    val materiasFaltantes: Flow<List<MateriaEntity>> = materiaDao.getMateriasFaltantes()
    val creditosAprobados: Flow<Int> = cardexDao.getCreditosAprobados()
    val promedio: Flow<Double> = cardexDao.getPromedio()

    fun getRegistros(): Flow<List<CardexDetalle>> = cardexDao.getAllDetalles()

    fun getRegistrosBySemestre(semestre: Int): Flow<List<CardexDetalle>> =
        cardexDao.getDetallesBySemestre(semestre)

    fun getCreditosBySemestre(semestre: Int): Flow<Int> = materiaDao.getCreditosBySemestre(semestre)
    val creditosFaltantes: Flow<Int> = materiaDao.getCreditosFaltantes()

    suspend fun insertRegistro(registro: CardexEntity) = cardexDao.insert(registro)
    suspend fun updateRegistro(registro: CardexEntity) = cardexDao.update(registro)
    suspend fun deleteRegistro(registro: CardexEntity) = cardexDao.delete(registro)
    suspend fun getRegistroById(id: Int) = cardexDao.getById(id)

    suspend fun seedMateriasSiNecesario() {
        // Para asegurar que se actualicen las materias con las de la imagen,
        // podrías llamar a materiaDao.deleteAll() antes de insertar,
        // pero ten en cuenta que esto borraría las materias actuales.
        // Si quieres que solo se ejecute una vez si está vacío:
        if (materiaDao.countMaterias() == 0) {
            materiaDao.insertAll(
                listOf(
                    // Semestre 1
                    MateriaEntity("ACF0901", "Cálculo Diferencial", 5, 1),
                    MateriaEntity("AED1285", "Fundamentos de Programación", 5, 1),
                    MateriaEntity("ACA0907", "Taller de Ética", 4, 1),
                    MateriaEntity("AEF1041", "Matemáticas Discretas", 5, 1),
                    MateriaEntity("SCH1024", "Taller de Administración", 4, 1),
                    MateriaEntity("ACC0906", "Fundamentos de Investigación", 4, 1),
                    MateriaEntity("TUT0115", "Tutoría 1", 0, 1),

                    // Semestre 2
                    MateriaEntity("ACF0902", "Cálculo Integral", 5, 2),
                    MateriaEntity("AED1286", "Programación Orientada a Objetos", 5, 2),
                    MateriaEntity("AEC1008", "Contabilidad Financiera", 4, 2),
                    MateriaEntity("AEC1058", "Química", 4, 2),
                    MateriaEntity("ACF0903", "Álgebra Lineal", 5, 2),
                    MateriaEntity("SCF1006", "Física General", 5, 2),
                    MateriaEntity("ACD0908", "Desarrollo Sustentable", 5, 2),
                    MateriaEntity("TUT0215", "Tutoría 2", 0, 2),

                    // Semestre 3
                    MateriaEntity("ACF0904", "Cálculo Vectorial", 5, 3),
                    MateriaEntity("AED1026", "Estructura de Datos", 5, 3),
                    MateriaEntity("SCA1026", "Taller de Sistemas Operativos", 4, 3),
                    MateriaEntity("SCC1013", "Investigación de Operaciones", 5, 3),
                    MateriaEntity("AEF1031", "Fundamentos de Bases de Datos", 5, 3),
                    MateriaEntity("SCD1018", "Principios Eléctricos y Aplicaciones Digitales", 5, 3),
                    MateriaEntity("AEF1052", "Probabilidad y Estadística", 5, 3),

                    // Semestre 4
                    MateriaEntity("ACF0905", "Ecuaciones Diferenciales", 5, 4),
                    MateriaEntity("SCC1017", "Métodos Numéricos", 5, 4),
                    MateriaEntity("SCD1027", "Tópicos Avanzados de Programación", 5, 4),
                    MateriaEntity("SCA1025", "Taller de Bases de Datos", 4, 4),
                    MateriaEntity("SCD1022", "Simulación", 5, 4),
                    MateriaEntity("SCD1003", "Arquitectura de Computadoras", 5, 4),
                    MateriaEntity("AEC1034", "Fundamentos de Telecomunicaciones", 4, 4),

                    // Semestre 5
                    MateriaEntity("AEB1055", "Programación Web", 5, 5),
                    MateriaEntity("SCD1021", "Redes de Computadoras", 5, 5),
                    MateriaEntity("AEC1061", "Sistemas Operativos", 4, 5),
                    MateriaEntity("SCC1007", "Fundamentos de Ingeniería de Software", 5, 5),
                    MateriaEntity("SCB1001", "Administración de Bases de Datos", 5, 5),
                    MateriaEntity("SCD1015", "Lenguajes y Autómatas I", 5, 5),

                    // Semestre 6
                    MateriaEntity("SCD1016", "Lenguajes y Autómatas II", 5, 6),
                    MateriaEntity("SCD1004", "Conmutación y Enrutamiento en Redes de Datos", 5, 6),
                    MateriaEntity("SCC1005", "Cultura Empresarial", 5, 6),
                    MateriaEntity("SCD1011", "Ingeniería de Software", 5, 6),
                    MateriaEntity("SCC1014", "Lenguajes de Interfaz", 5, 6),
                    MateriaEntity("SCC1010", "Graficación", 5, 6),

                    // Semestre 7
                    MateriaEntity("ACA0909", "Taller de Investigación I", 4, 7),
                    MateriaEntity("SCA1002", "Administración de Redes", 4, 7),
                    MateriaEntity("SCC1019", "Programación Lógica y Funcional", 5, 7),
                    MateriaEntity("SCC1023", "Sistemas Programables", 5, 7),
                    MateriaEntity("SCG1009", "Gestión de Proyectos de Software", 5, 7),
                    MateriaEntity("SMD2301", "Programación de Proyectos y Planes Tecnológicos", 5, 7),
                    MateriaEntity("SMD2302", "E-Business", 5, 7),

                    // Semestre 8
                    MateriaEntity("ACA0910", "Taller de Investigación II", 4, 8),
                    MateriaEntity("SCC1012", "Inteligencia Artificial", 5, 8),
                    MateriaEntity("SMD2303", "Programación de Dispositivos Móviles para iOS", 5, 8),
                    MateriaEntity("SMD2304", "Programación de Dispositivos Móviles para Android", 5, 8),
                    MateriaEntity("SMD2305", "Desarrollo Web Avanzado", 5, 8),

                    // Semestre 9
                    MateriaEntity("50", "Actividades Complementarias", 5, 9),
                    MateriaEntity("SERV.SOC", "Servicio Social", 10, 9),
                    MateriaEntity("RESIDSC", "Residencia Professional", 20, 9)
                )
            )
        }
    }
    suspend fun seedCardexEjemplo() {
        if (cardexDao.countRegistros() == 0) {
            cardexDao.insertAll(listOf(
                // Semestre 1 - 2022
                CardexEntity(materiaClave = "ACF0901", semestreCursado = 1, anio = 2022, periodo = "Enero-Junio",      calificacion = 85),
                CardexEntity(materiaClave = "AED1285", semestreCursado = 1, anio = 2022, periodo = "Enero-Junio",      calificacion = 90),
                CardexEntity(materiaClave = "ACA0907", semestreCursado = 1, anio = 2022, periodo = "Enero-Junio",      calificacion = 78),
                CardexEntity(materiaClave = "AEF1041", semestreCursado = 1, anio = 2022, periodo = "Enero-Junio",      calificacion = 88),
                CardexEntity(materiaClave = "SCH1024", semestreCursado = 1, anio = 2022, periodo = "Enero-Junio",      calificacion = 92),
                CardexEntity(materiaClave = "ACC0906", semestreCursado = 1, anio = 2022, periodo = "Enero-Junio",      calificacion = 80),

                // Semestre 2 - 2022
                CardexEntity(materiaClave = "ACF0902", semestreCursado = 2, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 75),
                CardexEntity(materiaClave = "AED1286", semestreCursado = 2, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 88),
                CardexEntity(materiaClave = "AEC1008", semestreCursado = 2, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 83),
                CardexEntity(materiaClave = "AEC1058", semestreCursado = 2, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 70),
                CardexEntity(materiaClave = "ACF0903", semestreCursado = 2, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 91),
                CardexEntity(materiaClave = "SCF1006", semestreCursado = 2, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 77),

                // Semestre 3 - 2023
                CardexEntity(materiaClave = "ACF0904", semestreCursado = 3, anio = 2023, periodo = "Enero-Junio",      calificacion = 82),
                CardexEntity(materiaClave = "AED1026", semestreCursado = 3, anio = 2023, periodo = "Enero-Junio",      calificacion = 95),
                CardexEntity(materiaClave = "SCA1026", semestreCursado = 3, anio = 2023, periodo = "Enero-Junio",      calificacion = 79),
                CardexEntity(materiaClave = "SCC1013", semestreCursado = 3, anio = 2023, periodo = "Enero-Junio",      calificacion = 86),
                CardexEntity(materiaClave = "AEF1031", semestreCursado = 3, anio = 2023, periodo = "Enero-Junio",      calificacion = 90),
                CardexEntity(materiaClave = "SCD1018", semestreCursado = 3, anio = 2023, periodo = "Enero-Junio",      calificacion = 73),

                // Semestre 4 - 2023
                CardexEntity(materiaClave = "ACF0905", semestreCursado = 4, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 88),
                CardexEntity(materiaClave = "SCC1017", semestreCursado = 4, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 76),
                CardexEntity(materiaClave = "SCD1027", semestreCursado = 4, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 93),
                CardexEntity(materiaClave = "SCA1025", semestreCursado = 4, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 81),
                CardexEntity(materiaClave = "SCD1022", semestreCursado = 4, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 87),

                // Semestre 5 - 2024
                CardexEntity(materiaClave = "AEB1055", semestreCursado = 5, anio = 2024, periodo = "Enero-Junio",      calificacion = 91),
                CardexEntity(materiaClave = "SCD1021", semestreCursado = 5, anio = 2024, periodo = "Enero-Junio",      calificacion = 84),
                CardexEntity(materiaClave = "AEC1061", semestreCursado = 5, anio = 2024, periodo = "Enero-Junio",      calificacion = 78),
                CardexEntity(materiaClave = "SCC1007", semestreCursado = 5, anio = 2024, periodo = "Enero-Junio",      calificacion = 96),

                // Semestre 6 - 2024
                CardexEntity(materiaClave = "SCD1016", semestreCursado = 6, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 88),
                CardexEntity(materiaClave = "SCD1004", semestreCursado = 6, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 79),
                CardexEntity(materiaClave = "SCC1005", semestreCursado = 6, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 85),
                CardexEntity(materiaClave = "SCD1011", semestreCursado = 6, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 92),
                CardexEntity(materiaClave = "SCC1014", semestreCursado = 6, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 76),
                CardexEntity(materiaClave = "SCC1010", semestreCursado = 6, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 83),

// Semestre 7 - 2025
                CardexEntity(materiaClave = "ACA0909", semestreCursado = 7, anio = 2025, periodo = "Enero-Junio", calificacion = 90),
                CardexEntity(materiaClave = "SCA1002", semestreCursado = 7, anio = 2025, periodo = "Enero-Junio", calificacion = 84),
                CardexEntity(materiaClave = "SCC1019", semestreCursado = 7, anio = 2025, periodo = "Enero-Junio", calificacion = 78),
                CardexEntity(materiaClave = "SCC1023", semestreCursado = 7, anio = 2025, periodo = "Enero-Junio", calificacion = 86),
                CardexEntity(materiaClave = "SCG1009", semestreCursado = 7, anio = 2025, periodo = "Enero-Junio", calificacion = 91),
                CardexEntity(materiaClave = "SMD2301", semestreCursado = 7, anio = 2025, periodo = "Enero-Junio", calificacion = 88),
                CardexEntity(materiaClave = "SMD2302", semestreCursado = 7, anio = 2025, periodo = "Enero-Junio", calificacion = 82),

// Semestre 8 - 2025
                CardexEntity(materiaClave = "ACA0910", semestreCursado = 8, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 87),
                CardexEntity(materiaClave = "SCC1012", semestreCursado = 8, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 93),
                CardexEntity(materiaClave = "SMD2303", semestreCursado = 8, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 80),
                CardexEntity(materiaClave = "SMD2304", semestreCursado = 8, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 95),
                CardexEntity(materiaClave = "SMD2305", semestreCursado = 8, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 88),
            ))
        }
    }



}


