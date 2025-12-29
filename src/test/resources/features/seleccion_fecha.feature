#language: es
  Característica: Seleccion de fecha en un campo de entrada con calendario emergente

    Como usuario de la aplicacion
    Quiero seleccionar una fecha desde un calendario emergente en el campo de entrada
    Para evitar errores al ingresar fechas manualmente

    Antecedentes:
        Dado que el usuario se encuentra en la pagina de seleccion de fechas

      @SeleccionFechaMesDiferente
      Escenario: Seleccionar una fecha en un mes diferente al actual
        Cuando el usuario abre el calendario emergente en el campo de entrada de fecha
        Y el usuario navega al mes anterior en el calendario
        Y el usuario selecciona el dia 15 del mes
        Entonces la fecha deberia reflejarse correctamente en el campo de entrada

      @ModificacionFecha
      Escenario: Modificar la fecha seleccionada en el campo de entrada
        Cuando el usuario abre el calendario emergente en el campo de entrada de fecha
        Y el usuario navega al mes anterior en el calendario
        Y el usuario selecciona el dia 15 del mes
        Y el usuario modifica la seleccion al dia 20 del mismo mes
        Entonces la fecha deberia reflejarse correctamente en el campo de entrada

