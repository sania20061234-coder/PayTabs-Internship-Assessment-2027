package main

import (
	"log"
	"net/http"
)

func main() {
	http.HandleFunc("/api/transaction", transactionHandler)
	http.HandleFunc("/api/card/balance/", balanceHandler)
	http.HandleFunc("/api/card/transactions/", historyHandler)

	log.Println("PayTabs Transaction Engine running on http://localhost:8080")

	log.Fatal(http.ListenAndServe(":8080", nil))
}