#!/bin/bash

# ==========================================================
# PAYTABS - LINUX INFRASTRUCTURE HEALTH CHECK
# Purpose : Monitor server health and critical resources
# Platform: Ubuntu Linux
# ==========================================================

# Terminal formatting
BOLD='\033[1m'
BLUE='\033[1;34m'
GREEN='\033[1;32m'
RED='\033[1;31m'
YELLOW='\033[1;33m'
NC='\033[0m'

# System information
HOSTNAME=$(hostname)
DATE=$(date '+%d-%m-%Y %H:%M:%S')
UPTIME=$(uptime -p)

# Resource utilization
CPU_USAGE=$(top -bn1 | awk -F'[, ]+' '/Cpu\(s\)/ {
    for (i=1; i<=NF; i++) {
        if ($i ~ /id/) {
            printf "%.1f%%", 100-$(i-1)
            exit
        }
    }
}')
MEMORY_USAGE=$(free | awk '/Mem:/ {
    printf "%.1f%%", ($3/$2)*100
}')
DISK_USAGE=$(df -h / | awk 'NR==2 {print $5}')

# Nginx service status
NGINX_STATUS=$(systemctl is-active nginx 2>/dev/null || echo "unknown")

# Display report
clear

echo -e "${BLUE}==========================================================${NC}"
echo -e "${BOLD}       PAYTABS LINUX SERVER HEALTH REPORT${NC}"
echo -e "${BLUE}==========================================================${NC}"

echo ""
echo -e "${BOLD}SYSTEM INFORMATION${NC}"
echo "----------------------------------------------------------"
echo "Hostname          : $HOSTNAME"
echo "Report Generated  : $DATE"
echo "System Uptime     : $UPTIME"

echo ""
echo -e "${BOLD}RESOURCE UTILIZATION${NC}"
echo "----------------------------------------------------------"
echo "CPU Usage         : ${CPU_USAGE:-Unavailable}"
echo "Memory Usage      : ${MEMORY_USAGE:-Unavailable}"
echo "Root Disk Usage   : $DISK_USAGE"

echo ""
echo -e "${BOLD}NGINX SERVICE STATUS${NC}"
echo "----------------------------------------------------------"

if [ "$NGINX_STATUS" = "active" ]; then
    echo -e "Nginx Status      : ${GREEN}RUNNING${NC}"
else
    echo -e "Nginx Status      : ${RED}NOT RUNNING${NC}"
fi

echo ""
echo -e "${BOLD}TOP 5 MEMORY-CONSUMING PROCESSES${NC}"
echo "----------------------------------------------------------"
ps -eo pid,comm,%mem,%cpu --sort=-%mem | head -n 6

echo ""
echo -e "${BLUE}==========================================================${NC}"
echo -e "${GREEN}          HEALTH CHECK COMPLETED${NC}"
echo -e "${BLUE}==========================================================${NC}"
