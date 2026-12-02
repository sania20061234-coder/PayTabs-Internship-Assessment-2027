# IT Administration, DevOps & Infrastructure
## PayTabs Internship Assessment – 2026

### 1. Project Overview

This project demonstrates the deployment, configuration, security, monitoring and automation of a Linux-based infrastructure environment.

The implementation uses Ubuntu Linux under Windows Subsystem for Linux 2 (WSL2), Nginx for web hosting, Prometheus Node Exporter for system monitoring, Bash for automation and Docker for containerized web deployment.

### 2. Project Objectives

- Configure and secure a Linux environment.
- Implement user management and SSH authentication.
- Configure firewall rules and password policies.
- Deploy a website using Nginx.
- Monitor system resources and Linux services.
- Troubleshoot web server availability issues.
- Automate server health checks using Bash.
- Deploy Nginx through Docker containers.

### 3. Technology Stack

| Technology | Purpose |
|---|---|
| Ubuntu 26.04 | Linux environment |
| WSL2 | Linux virtualization |
| Nginx | Web server |
| OpenSSH | Secure remote access |
| UFW | Firewall management |
| Node Exporter | System monitoring |
| Bash | Automation |
| Docker | Container deployment |

### 4. Infrastructure Architecture

```mermaid
flowchart TD
    A[Client / Web Browser] --> B[Ubuntu Linux - WSL2]
    B --> C[UFW Firewall Rules]
    C --> D[Nginx Web Server - Port 80]
    D --> E[Hosted Website]
    B --> F[Node Exporter - Port 9100]
    F --> G[CPU, Memory, Disk and Network Metrics]
    B --> H[Docker Container]
    H --> I[Nginx Container - Port 8080]
    B --> J[Bash Health Check Script]
```

### 5. Linux Server Setup and Security

#### User Management

Created two Linux users:

- adminuser
- appuser

Granted administrative privileges to adminuser.

Commands:

```bash
sudo adduser adminuser
sudo adduser appuser
sudo usermod -aG sudo adminuser
```

#### SSH Security

Configured SSH authentication and disabled root login.

Configuration:

```text
PermitRootLogin no
PubkeyAuthentication yes
PasswordAuthentication yes
```

Generated an Ed25519 SSH key and configured authorized_keys.

#### Password Policy

Installed PAM password quality module.

```bash
sudo apt install libpam-pwquality -y
```

Configured:

```text
minlen = 12
minclass = 3
maxrepeat = 3
```

#### Firewall Configuration

Configured UFW rules:

```bash
sudo ufw allow 22/tcp
sudo ufw allow 80/tcp
sudo ufw allow 443/tcp
sudo ufw status
```

### 6. Nginx Web Server Deployment

Installed and started Nginx.

```bash
sudo service nginx start
sudo systemctl enable nginx
```

Created the website directory:

```bash
sudo mkdir -p /var/www/paytabs
```

Created the website using HTML and CSS.

Website configuration:

```nginx
server {
    listen 80;
    server_name paytabs.local;

    root /var/www/paytabs;
    index index.html;

    access_log /var/log/nginx/paytabs_access.log;
    error_log /var/log/nginx/paytabs_error.log;

    server_tokens off;

    location / {
        try_files $uri $uri/ =404;
    }

    location ~ /\. {
        deny all;
    }

    add_header X-Content-Type-Options "nosniff" always;
    add_header X-Frame-Options "SAMEORIGIN" always;
    add_header Referrer-Policy "strict-origin-when-cross-origin" always;
}
```

Validated configuration:

```bash
sudo nginx -t
sudo service nginx reload
curl http://localhost
```

Custom hostname test:

```bash
curl -H "Host: paytabs.local" http://localhost
```

Access and error logs:

```bash
sudo tail -n 10 /var/log/nginx/paytabs_access.log
sudo tail -n 10 /var/log/nginx/paytabs_error.log
```

### 7. System Monitoring

Installed Prometheus Node Exporter.

```bash
sudo apt install -y prometheus-node-exporter
sudo systemctl enable --now prometheus-node-exporter
```

Enabled systemd monitoring using:

```text
ARGS="--collector.systemd"
```

Restarted the exporter:

```bash
sudo systemctl restart prometheus-node-exporter
```

Monitoring endpoint:

```text
http://localhost:9100/metrics
```

Monitored metrics include:

- CPU utilization
- Memory utilization
- Disk and filesystem information
- Network traffic
- System uptime
- systemd service states

Checked services:

```bash
systemctl status nginx ssh rsyslog --no-pager
```

### 8. Troubleshooting Scenario

**Scenario:** Website unavailable.

**Problem:** Nginx web server stopped responding.

**Investigation:**

```bash
curl http://localhost
sudo systemctl status nginx --no-pager
sudo journalctl -u nginx -n 10 --no-pager
```

**Root Cause:** Nginx service was intentionally stopped to simulate a service outage.

**Resolution:**

```bash
sudo systemctl start nginx
```

**Validation:**

```bash
curl http://localhost
```

**Result:** Website successfully recovered after restarting Nginx.

### 9. Automated Health Check

Created:

```text
/usr/local/bin/healthcheck.sh
```

The script reports:

- Hostname
- Current date and time
- System uptime
- CPU usage
- Memory usage
- Root disk utilization
- Nginx service status
- Top five memory-consuming processes

Execution:

```bash
sudo chmod +x /usr/local/bin/healthcheck.sh
sudo /usr/local/bin/healthcheck.sh
```

### 10. Docker Nginx Deployment

Installed Docker:

```bash
sudo apt install -y docker.io
sudo systemctl enable --now docker
```

Deployed Nginx:

```bash
sudo docker run -d \
  --name paytabs-nginx \
  -p 8080:80 \
  --restart unless-stopped \
  nginx
```

Verified the container:

```bash
sudo docker ps
```

Tested the web server:

```bash
curl http://localhost:8080
```

#### Docker Concepts

- **Image:** A packaged template used to create containers.
- **Container:** An isolated running instance of an image.
- **Port Mapping:** Connects host port 8080 to container port 80.
- **Restart Policy:** Automatically restarts the container unless it is explicitly stopped.

### 11. Project Validation

| Component | Validation |
|---|---|
| Linux environment | Ubuntu running |
| User management | Users created |
| SSH configuration | Key authentication configured |
| Password policy | PAM policy configured |
| Firewall | UFW rules configured |
| Nginx | Website accessible |
| Custom hostname | Host-header test |
| Node Exporter | Metrics endpoint responding |
| Service monitoring | systemd collector enabled |
| Troubleshooting | Recovery tested |
| Health check | Script executed |
| Docker | Nginx container accessible |

### 12. Conclusion

This project demonstrates practical knowledge of Linux administration, infrastructure security, web server deployment, system monitoring, troubleshooting, shell scripting and containerization.

The implementation provides hands-on experience with essential IT administration and DevOps concepts in a local Ubuntu WSL2 environment.

### 13. Future Enhancements

- Deploy the infrastructure on a cloud-based Linux server.
- Integrate Prometheus and Grafana dashboards.
- Configure automated monitoring alerts.
- Implement scheduled health checks.
- Configure HTTPS using SSL/TLS certificates.
- Introduce CI/CD automation.

---

**Project:** IT Administration, DevOps & Infrastructure  
**Organization:** PayTabs Internship Assessment  
**Year:** 2026
