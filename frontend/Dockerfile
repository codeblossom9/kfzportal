# Stage 1: mit Node die Angular-App bauen
FROM node:24-alpine AS build
WORKDIR /app

# Erst nur package.json und package-lock.json: npm ci läuft nur neu,
# wenn sich die Abhängigkeiten ändern.
COPY package.json package-lock.json ./
RUN npm ci

COPY . .
RUN npm run build

# Stage 2: nur nginx und die fertigen Dateien, ohne Node und Quellcode
FROM nginx:stable-alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY --from=build /app/dist/frontend/browser /usr/share/nginx/html
EXPOSE 80
