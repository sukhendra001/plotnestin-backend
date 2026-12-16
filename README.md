# PlotNestIn Backend - GitHub Link = https://github.com/sukhendra001/plotnestin-frontend

# PlotNestIn Backend (Microservices)

## Services

| Service | Port | Kaam |
|---|---|---|
| api-gateway | 8080 | Ek entry point, routing, CORS |
| config-server | 8888 | Sab services ki settings (config-repo se) |
| discovery-server | 8761 | Eureka, services ko naam se dhundhna |
| auth-service | 8081 | Register, login, JWT |
| project-service | 8082 | Projects, testimonials, favorites |
| lead-service | 8083 | Leads, site visits |

## Start karne ka order
1. config-server
2. discovery-server
3. auth-service, project-service, lead-service
4. api-gateway

## Databases (PostgreSQL)
plotnestin_auth, plotnestin_project, plotnestin_lead
