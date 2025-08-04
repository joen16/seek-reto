# Reto tecnico SEEK

### Iniciar App
docker-compose up --build

### Remover contenedores
docker-compose down -v

###GCP
docker build -t gcr.io/jrojas-seek/reto-seek:latest .
gcloud auth configure-docker
docker push gcr.io/jrojas-seek/reto-seek:latest
gcloud run deploy reto-seek --image gcr.io/jrojas-seek/reto-seek:latest --platform managed --region us-central1 --allow-unauthenticated