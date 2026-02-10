# 5G Service Platform – Observability (Monitoring)

Standard microservice observability layout: Prometheus (metrics), Grafana (dashboards), optional Alertmanager and Jaeger (tracing).

## Directory layout

```
monitoring/
├── prometheus/
│   ├── prometheus.yml         # Scrape config when apps run on host (host.docker.internal)
│   ├── prometheus.docker.yml  # Scrape config when all services in Docker (service names)
│   ├── 5g-platform-scrape-configs.yml  # Snippet to add to existing Prometheus
│   └── rules/                 # Alert rules (optional)
├── grafana/
│   └── provisioning/
│       ├── datasources/       # Prometheus datasource
│       └── dashboards/        # Dashboard JSONs and provider config
├── run-jaeger.sh             # Start Jaeger with OTLP on 4317/4318 (run from project root)
├── README.md
```

## Usage

- **Full stack (all services + monitoring in Docker):** use root `docker-compose.yml`; it mounts `prometheus.docker.yml` and Grafana provisioning.
- **Monitoring only (apps on host):** use `docker-compose.monitoring.yml`; it mounts `prometheus.yml` (host targets) and Grafana provisioning.
- **Existing Prometheus:** copy jobs from `prometheus/5g-platform-scrape-configs.yml` into your `scrape_configs`.

## Ports

| Component  | Port  |
|-----------|-------|
| Prometheus | 7001 |
| Grafana    | 7002 |

## Jaeger (tracing)

Jaeger runs separately. Services send traces via OTLP:

- **Apps on host:** `http://localhost:4318/v1/traces` (set via `management.opentelemetry.tracing.export.otlp.endpoint` in `application.yaml` — **Spring Boot 4** uses this property; the old `management.otlp.tracing.endpoint` was removed).
- **Apps in Docker:** `http://host.docker.internal:4318/v1/traces` (set in `application-docker.yml` when `SPRING_PROFILES_ACTIVE=docker`). Ensure the compose stack has `extra_hosts: ["host.docker.internal:host-gateway"]` so containers can reach the host.

**Jaeger must accept OTLP:** use Jaeger 1.35+ with OTLP receiver enabled (HTTP port 4318, gRPC 4317). Example:

```bash
docker run -d --name jaeger -p 16686:16686 -p 4317:4317 -p 4318:4318 \
  jaegertracing/all-in-one:1.61 --collector.otlp.http.host-port=:4318 --collector.otlp.grpc.host-port=:4317
```

**When you run Spring Boot apps on your local machine (not in Docker):**

- Your apps already use `http://localhost:4318/v1/traces` from `application.yaml` (no profile needed). No config change required.
- **Checklist so services show up in Jaeger:**
  1. **Start Jaeger with OTLP HTTP on 4318** (if you use Docker only for Jaeger):
     ```bash
     docker run -d --name jaeger -p 16686:16686 -p 4317:4317 -p 4318:4318 \
       jaegertracing/all-in-one:1.61 --collector.otlp.http.host-port=:4318 --collector.otlp.grpc.host-port=:4317
     ```
  2. **Confirm nothing else is using port 4318** on your machine.
  3. **Start your apps** (e.g. `./start-services.sh` or from IDE). Do **not** set `SPRING_PROFILES_ACTIVE=docker` when running locally.
  4. **Send some requests** through the API (e.g. call the gateway or a backend). Traces are sent on activity.
  5. **Open Jaeger UI** at http://localhost:16686 → Service dropdown should list your app names (e.g. `auth-service`, `apiGateway`, `connectivityService`). Select one and click “Find Traces”.

**If services still do not appear in the UI:**

1. **Run Jaeger with OTLP explicitly:** From project root run `./monitoring/run-jaeger.sh` (or the docker run command above).
2. **Check port 4318:** `curl -v http://localhost:4318/v1/traces` (405 is OK – endpoint is up).
3. **Service name:** Each app must have `spring.application.name` in its `application.yaml`; that value appears in Jaeger.
4. **Generate traffic:** Call your APIs (e.g. through the gateway). Then in Jaeger UI select a service and click "Find Traces".
5. **Optional debug:** In an app's `application.yaml` add `logging.level.io.opentelemetry=DEBUG`, restart, and check logs for OTLP export or errors.
