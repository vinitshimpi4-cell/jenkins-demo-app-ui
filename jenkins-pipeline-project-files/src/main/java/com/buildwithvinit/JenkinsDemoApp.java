package com.buildwithvinit;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class JenkinsDemoApp {

    @Value("${app.version:1.0.0}")
    private String version;

    public static void main(String[] args) {
        SpringApplication.run(JenkinsDemoApp.class, args);
    }

    private String hostname() {
        String env = System.getenv("HOSTNAME");
        if (env != null && !env.isBlank()) {
            return env;
        }
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (Exception e) {
            return "unknown-pod";
        }
    }

    @GetMapping(value = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> health() {
        return Map.of("status", "UP", "app", "jenkins-demo-app", "version", version);
    }

    @GetMapping(value = "/info", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> info() {
        return Map.of(
                "app", "jenkins-demo-app",
                "version", version,
                "hostname", hostname(),
                "java", System.getProperty("java.version"),
                "builtBy", "#buildwithvinit");
    }

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm:ss a"));
        return PAGE
                .replace("__HOSTNAME__", hostname())
                .replace("__VERSION__", version)
                .replace("__JAVA__", System.getProperty("java.version"))
                .replace("__TIME__", now);
    }

    private static final String PAGE = """
            <!DOCTYPE html>
            <html lang="en">
            <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Jenkins CI/CD Live — #buildwithvinit</title>
            <style>
              * { margin:0; padding:0; box-sizing:border-box; font-family:'Segoe UI',system-ui,-apple-system,sans-serif; }
              body { background:#0B0F1E; color:#E8ECF8; min-height:100vh; overflow-x:hidden; }
              body::before { content:''; position:fixed; inset:0; pointer-events:none;
                background:radial-gradient(700px 420px at 15% -5%,rgba(59,130,246,.28),transparent 60%),
                           radial-gradient(700px 420px at 90% 0%,rgba(168,85,247,.22),transparent 60%),
                           radial-gradient(600px 400px at 50% 110%,rgba(34,197,94,.14),transparent 60%); }
              .wrap { position:relative; max-width:1080px; margin:0 auto; padding:42px 22px 56px; }
              .badge { display:inline-flex; align-items:center; gap:8px; padding:7px 16px; border-radius:999px;
                background:rgba(34,197,94,.12); border:1px solid rgba(34,197,94,.45); color:#4ADE80;
                font-size:13px; font-weight:700; letter-spacing:.14em; text-transform:uppercase; }
              .dot { width:9px; height:9px; border-radius:50%; background:#22C55E; box-shadow:0 0 12px #22C55E; animation:pulse 1.6s infinite; }
              @keyframes pulse { 0%,100%{opacity:1} 50%{opacity:.35} }
              h1 { font-size:clamp(38px,6vw,64px); line-height:1.05; margin:22px 0 12px; font-weight:800; }
              h1 .grad { background:linear-gradient(92deg,#60A5FA,#A78BFA,#34D399);
                -webkit-background-clip:text; background-clip:text; color:transparent; }
              .sub { color:#9AA6C7; font-size:clamp(15px,2.2vw,19px); max-width:720px; line-height:1.6; }
              .grid { display:grid; grid-template-columns:repeat(auto-fit,minmax(150px,1fr)); gap:14px; margin:34px 0; }
              .stat { background:rgba(255,255,255,.045); border:1px solid rgba(255,255,255,.1);
                border-radius:18px; padding:18px; backdrop-filter:blur(8px); }
              .stat small { display:block; color:#8B96B8; font-size:11px; font-weight:700;
                letter-spacing:.16em; text-transform:uppercase; margin-bottom:8px; }
              .stat b { font-size:17px; word-break:break-all; }
              .card { background:rgba(255,255,255,.045); border:1px solid rgba(255,255,255,.1);
                border-radius:24px; padding:28px; backdrop-filter:blur(8px); margin-bottom:22px; }
              .card h2 { font-size:20px; margin-bottom:20px; }
              .pipe { display:flex; flex-wrap:wrap; align-items:stretch; gap:0; }
              .stage { flex:1 1 120px; text-align:center; padding:18px 8px; border-radius:16px;
                background:rgba(34,197,94,.07); border:1px solid rgba(34,197,94,.3); }
              .stage .tick { width:38px; height:38px; margin:0 auto 10px; border-radius:50%;
                background:linear-gradient(135deg,#22C55E,#16A34A); color:#fff; font-size:19px;
                display:flex; align-items:center; justify-content:center; box-shadow:0 6px 18px rgba(34,197,94,.4); }
              .stage b { display:block; font-size:14px; margin-bottom:4px; }
              .stage span { color:#8B96B8; font-size:12px; }
              .arrow { align-self:center; color:#3B82F6; font-size:20px; padding:0 5px; }
              .chips { display:flex; flex-wrap:wrap; gap:10px; }
              .chip { padding:9px 17px; border-radius:999px; font-size:14px; font-weight:600;
                background:rgba(59,130,246,.12); border:1px solid rgba(96,165,250,.4); color:#BFDBFE; }
              .chip:nth-child(2){background:rgba(168,85,247,.12);border-color:rgba(192,132,252,.4);color:#E9D5FF}
              .chip:nth-child(3){background:rgba(34,197,94,.1);border-color:rgba(74,222,128,.4);color:#BBF7D0}
              .chip:nth-child(4){background:rgba(249,115,22,.1);border-color:rgba(251,146,60,.4);color:#FED7AA}
              .chip:nth-child(5){background:rgba(236,72,153,.1);border-color:rgba(244,114,182,.4);color:#FBCFE8}
              .chip:nth-child(6){background:rgba(20,184,166,.1);border-color:rgba(45,212,191,.4);color:#99F6E4}
              footer { display:flex; flex-wrap:wrap; gap:14px; align-items:center; justify-content:space-between;
                padding-top:8px; color:#8B96B8; font-size:14px; }
              footer .brand { color:#E8ECF8; font-weight:800; font-size:17px; }
              footer a { color:#60A5FA; text-decoration:none; font-weight:700; margin-left:18px; }
              footer a:hover { text-decoration:underline; }
              @media (max-width:640px){ .arrow{display:none} .stage{flex:1 1 42%} }
            </style>
            </head>
            <body>
            <div class="wrap">
              <span class="badge"><span class="dot"></span> Live on Kubernetes</span>
              <h1>Jenkins CI/CD<br><span class="grad">Deployed Successfully</span></h1>
              <p class="sub">Code se cluster tak — checkout, Maven build, SonarQube quality gate,
              Docker image aur Kubernetes deploy, sab ek hi automated pipeline se. Ye page usi
              pipeline ka live proof hai.</p>

              <div class="grid">
                <div class="stat"><small>Pod / Hostname</small><b>__HOSTNAME__</b></div>
                <div class="stat"><small>App Version</small><b>v__VERSION__</b></div>
                <div class="stat"><small>Java</small><b>__JAVA__</b></div>
                <div class="stat"><small>Replicas</small><b>2 Running</b></div>
                <div class="stat"><small>NodePort</small><b>30080</b></div>
                <div class="stat"><small>Served At</small><b>__TIME__</b></div>
              </div>

              <div class="card">
                <h2>Pipeline Stages — All Green</h2>
                <div class="pipe">
                  <div class="stage"><div class="tick">&#10003;</div><b>Checkout</b><span>GitHub</span></div>
                  <div class="arrow">&#8594;</div>
                  <div class="stage"><div class="tick">&#10003;</div><b>Build</b><span>Maven + JDK 21</span></div>
                  <div class="arrow">&#8594;</div>
                  <div class="stage"><div class="tick">&#10003;</div><b>SonarQube</b><span>Code Analysis</span></div>
                  <div class="arrow">&#8594;</div>
                  <div class="stage"><div class="tick">&#10003;</div><b>Quality Gate</b><span>Passed</span></div>
                  <div class="arrow">&#8594;</div>
                  <div class="stage"><div class="tick">&#10003;</div><b>Docker</b><span>Build &amp; Push</span></div>
                  <div class="arrow">&#8594;</div>
                  <div class="stage"><div class="tick">&#10003;</div><b>Kubernetes</b><span>Deploy</span></div>
                </div>
              </div>

              <div class="card">
                <h2>Tech Stack</h2>
                <div class="chips">
                  <span class="chip">Jenkins</span><span class="chip">Maven</span>
                  <span class="chip">SonarQube</span><span class="chip">Docker</span>
                  <span class="chip">Kubernetes</span><span class="chip">AWS EC2</span>
                  <span class="chip">Spring Boot 3</span><span class="chip">Java 21</span>
                </div>
              </div>

              <footer>
                <span class="brand">#buildwithvinit</span>
                <span>Built by Vinit Shimpi
                  <a href="https://www.linkedin.com/in/vinit-shimpi-7a432b436/" target="_blank" rel="noopener">LinkedIn</a>
                  <a href="https://github.com/vinitshimpi4-cell" target="_blank" rel="noopener">GitHub</a>
                </span>
              </footer>
            </div>
            </body>
            </html>
            """;
}
