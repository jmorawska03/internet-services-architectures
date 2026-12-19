# Etap budowania
FROM node:26-alpine AS build
WORKDIR /app
COPY package*.json .
RUN npm install
COPY . .
RUN npm run build

FROM nginx:alpine
# Wykorzystanie pilku z etapu budowania
COPY --from=build /app/dist/frontend/browser /usr/share/nginx/html
COPY nginx.conf.template /etc/nginx/templates/default.conf.template
# Konterner z gateway-service, inner Docker network
ENV API_URL=http://gateway-service:8080
EXPOSE 80
