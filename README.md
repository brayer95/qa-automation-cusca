# QA Automation Prueba Tecnica

Proyecto de automatización para pruebas UI y API.

## ¿Qué incluye?
- Pruebas de formulario de contacto
- Login y validación de carrito de compras
- Pruebas API con ReqRes
- Page Object Model (POM)
- Selenium + TestNG + RestAssured

## Estructura principal
```text
src/
├── main/java/com/cuscatlan/
│   ├── config/
│   ├── driver/
│   ├── pages/
│   └── utils/
└── test/java/com/cuscatlan/
    ├── api/
    ├── base/
    └── ui/
```

## Como ejecutar
```bash
mvn test
```

## Casos de prueba cubiertos
- Contact Us: formulario vacío y envío exitoso
- Login: credenciales inválidas
- Carrito: flujo completo con cálculo de total
- API: GET positivo y negativo

## Usuario usado en tests
- Email: test12@prueba.com
- Password: Password123!

## Reportes
Los reportes se generan en:
```text
target/surefire-reports/
```

## Detalle de la distribucion del proyecto
1. POM para las páginas
2. BaseTest para setup/teardown
3. Tests para el negocio
4. Utils para cálculos y reportes