# Guía de Despliegue en AWS (CloudFormation)

Este documento describe los pasos necesarios para desplegar la aplicación `btg-fund-management-backend` en AWS utilizando la infraestructura como código proporcionada.

## Requisitos Previos

- **AWS CLI** instalado y configurado con permisos de Administrador.
- **Docker** instalado localmente.
- Un repositorio en **Amazon ECR** para almacenar la imagen de la aplicación.

## Paso 1: Construcción de la Imagen Docker

Desde la raíz del proyecto, ejecuta:

```bash
docker build -t btg-fund-backend .
```

## Paso 2: Subir la Imagen a Amazon ECR

1. Abre la consola de AWS y crea un repositorio ECR llamado `btg-fund-backend` (o usa uno existente).
2. Autentica tu cliente Docker en el registro:
   ```bash
   aws ecr get-login-password --region <TU_REGION> | docker login --username AWS --password-stdin <ID_CUENTA>.dkr.ecr.<TU_REGION>.amazonaws.com
   ```
3. Etiqueta y sube la imagen:
   ```bash
   docker tag btg-fund-backend:latest <ID_CUENTA>.dkr.ecr.<TU_REGION>.amazonaws.com/btg-fund-backend:latest
   docker push <ID_CUENTA>.dkr.ecr.<TU_REGION>.amazonaws.com/btg-fund-backend:latest
   ```

## Paso 3: Despliegue de la Infraestructura con CloudFormation

Ejecuta el siguiente comando para crear todo el stack (VPC, DynamoDB, ECS, Load Balancer):

```bash
aws cloudformation deploy \
  --template-file template.yaml \
  --stack-name btg-fund-management-stack \
  --parameter-overrides ImageUrl=<SU_ID_CUENTA>.dkr.ecr.<SU_REGION>.amazonaws.com/btg-fund-backend:latest \
  --capabilities CAPABILITY_IAM
```

## Paso 4: Obtener la URL del Servicio

Una vez finalizado el despliegue (puede tardar unos 10-15 minutos), puedes obtener la URL pública del Load Balancer:

```bash
aws cloudformation describe-stacks \
  --stack-name btg-fund-management-stack \
  --query "Stacks[0].Outputs[?OutputKey=='ServiceUrl'].OutputValue" \
  --output text
```

---

## Notas Adicionales

- **Costo**: El uso de ECS Fargate y Application Load Balancer puede generar cargos en tu cuenta de AWS. Las tablas de DynamoDB están en modo `PAY_PER_REQUEST` para minimizar costos iniciales.
- **Salud del Servicio**: El stack está configurado para puerto **8080** internamente y **80** externamente.
- **Base de Datos**: Las tablas `users`, `funds` y `transactions` se crean automáticamente con los índices requeridos por el código.
