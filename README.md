# Jenkins Demo App — Premium DevOps Dashboard UI

**#buildwithvinit** · Built by **Vinit Shimpi**
[LinkedIn](https://www.linkedin.com/in/vinit-shimpi-7a432b436/) ·
[GitHub](https://github.com/vinitshimpi4-cell)

A premium dark Spring Boot dashboard that proves the full Jenkins CI/CD
pipeline live: the page itself shows every pipeline stage green, the pod
hostname serving the request, app version, Java version and NodePort.

## Project structure

```
jenkins-demo-app-ui/
├── README.md
└── jenkins-pipeline-project-files/      <- pipeline auto-finds pom.xml + Dockerfile here
    ├── pom.xml                          <- Spring Boot 3, Java 21, artifact jenkins-demo-app
    ├── Dockerfile                       <- eclipse-temurin:21-jre-alpine, COPY target/*.jar
    └── src/main/
        ├── java/com/buildwithvinit/JenkinsDemoApp.java
        └── resources/application.properties
```

The structure matches the original project layout, so the auto-find
pipeline script works without any change: it searches for `pom.xml`,
builds there with Maven, then searches for `Dockerfile` and builds the
image from that same folder — the jar is exactly where `COPY target/*.jar`
expects it.

## Endpoints

| Path | What it shows |
|---|---|
| `/` | Premium dashboard — pipeline stages, pod hostname, version |
| `/health` | `{"status":"UP", ...}` for probes / checks |
| `/info` | App name, version, hostname, Java version as JSON |

## Use it in the Jenkins pipeline

1. Push this repo to GitHub.
2. In your pipeline script (or the
   [Jenkins Pipeline Script Generator](https://vinitshimpi4-cell.github.io/jenkins-script-generator/)),
   change **only the Git repo URL** to this repo. Branch stays `main`.
3. Everything else stays the same — tool names, `docker-cred`,
   SonarQube server, image name `vinitshimpi/jenkins-demo-app:latest`,
   Kubernetes Deployment/Service, NodePort `30080`.
4. **Build Now.** Stages: Checkout → Maven Build → SonarQube Analysis →
   Quality Gate → Docker Build & Push → Deploy to Kubernetes.
5. Open `http://<EC2-PUBLIC-IP>:30080` — the new dashboard is live.
   Refresh a few times: the hostname changes between the 2 replicas,
   which proves Kubernetes load balancing.

> Prerequisites (same as before): SonarQube webhook
> `http://<JENKINS-IP>:8080/sonarqube-webhook/`, Docker Hub credential ID
> in Jenkins, Jenkins user kubeconfig at `/var/lib/jenkins/.kube/config`,
> Security Group inbound `30080` open.

## Run locally (optional)

```bash
cd jenkins-pipeline-project-files
mvn clean package -DskipTests
java -jar target/jenkins-demo-app-1.0.0.jar
# open http://localhost:8080
```

## Tech stack

Jenkins · Maven · SonarQube · Docker · Kubernetes (kubeadm) · AWS EC2 ·
Spring Boot 3 · Java 21

---
#buildwithvinit
