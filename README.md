# Caso Netafim – AgroFlow Platform - EB 

### Github User
    Dela050406
### AgroFlow

    Cuenta con dos endpoints

    - GET /api/v1/water-stations
    - POST /api/v1/supply-orders
    
    Estos siguen una estructura DDD, en la cual se recurre a bounded context para poder hacer que el negocio sea agnostico a la tecnologia a emplear
    es por ello que separamos por diversas capas como Domain, Infraestructura, Application e Interfaces