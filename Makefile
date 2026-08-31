.PHONY: help install backend frontend test build run docker-up clean

help:
	@echo "DomainVerse – Multi-Domain Platform"
	@echo "  make install    - Install frontend deps"
	@echo "  make backend    - Run Spring Boot backend"
	@echo "  make frontend   - Run Vite frontend dev server"
	@echo "  make test       - Run backend unit tests"
	@echo "  make build      - Build backend jar + frontend dist"
	@echo "  make docker-up  - Build and run via Docker"
	@echo "  make clean      - Clean build artifacts"

install:
	cd frontend && npm install

backend:
	cd backend && mvn spring-boot:run

frontend:
	cd frontend && npm run dev

test:
	cd backend && mvn test

build:
	cd backend && mvn -DskipTests package
	cd frontend && npm run build

docker-up:
	docker build -t domainverse-backend --target backend .
	docker run -p 8080:8080 --name domainverse-api domainverse-backend

clean:
	cd backend && mvn clean
	rm -rf frontend/dist frontend/node_modules/.vite
