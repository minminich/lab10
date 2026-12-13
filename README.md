# Лабораторная 10. Университетская информационная система

- `src` – код на Java
- `tools` – обратный инжиниринг (диаграмма классов по коду)
- `diagrams` – диаграммы, сделаны в PlantUML (`.puml` и `.png`)

## Запуск

    javac -encoding UTF-8 -d out src/*.java
    java -Dstdout.encoding=UTF-8 -cp out Main --echo < input.txt

## Скрины выполнения
![](screenshot1.png)
![](screenshot2.png)
![](screenshot3.png)

## Диаграммы
![](diagrams/1_use_case.png)
![](diagrams/2_class_design.png)
![](diagrams/3_class_reverse.png)
![](diagrams/4_sequence.png)
![](diagrams/5_activity.png)
