# ISO2-2026-Grupo3C104-Testing-P3

## Enunciado (Problema 3)

Una empresa de domótica agrícola requiere una aplicación que genere recomendaciones sobre el ciclo de riego para invernaderos, en función de la humedad del suelo, la temperatura ambiente, la previsión de lluvia y la franja horaria:

- Si la humedad del suelo es inferior al 20%, la temperatura es superior a 25 ºC y no hay previsión de lluvia en las próximas 24 horas, activar el "Riego Intenso".
- Si la humedad del suelo está entre el 20% y el 40%, la temperatura es superior a 25 ºC y no hay previsión de lluvia, activar el "Riego Ligero".
- Si la humedad del suelo es inferior al 40% pero existe previsión de lluvia inminente, emitir la instrucción "No Regar".
- Si la humedad del suelo es superior al 60% y la temperatura desciende por debajo de los 5 ºC, activar el "Drenaje de Emergencia".
- En la franja de máxima insolación (de 12:00 a 16:00) se pospone cualquier riego, salvo que la humedad sea inferior al 10%, en cuyo caso se activa el "Riego Crítico".

Documentación: [wiki del proyecto](https://github.com/SlowlyFlow9/ISO2-2026-Grupo3C104-Testing-P3/wiki)
