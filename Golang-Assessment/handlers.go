package main

import (
	"encoding/json"
	"net/http"
	"strings"
)

func transactionHandler(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		http.Error(w, "Method not allowed", http.StatusMethodNotAllowed)
		return
	}

	var req TransactionRequest

	if err := json.NewDecoder(r.Body).Decode(&req); err != nil {
		http.Error(w, "Invalid JSON", http.StatusBadRequest)
		return
	}

	tx, err := processTransaction(req)

	w.Header().Set("Content-Type", "application/json")

	if err != nil {
		http.Error(w, err.Error(), http.StatusBadRequest)
		return
	}

	json.NewEncoder(w).Encode(map[string]interface{}{
		"status":  "SUCCESS",
		"respCode": "00",
		"transaction": tx,
		"balance": cards[req.CardNumber].Balance,
	})
}

func balanceHandler(w http.ResponseWriter, r *http.Request) {
	cardNumber := strings.TrimPrefix(r.URL.Path, "/api/card/balance/")

	mu.Lock()
	card, exists := cards[cardNumber]

	if !exists {
		mu.Unlock()
		http.Error(w, "Card not found", http.StatusNotFound)
		return
	}

	balance := card.Balance
	mu.Unlock()

	w.Header().Set("Content-Type", "application/json")
	json.NewEncoder(w).Encode(map[string]interface{}{
		"cardNumber": cardNumber,
		"balance": balance,
	})
}

func historyHandler(w http.ResponseWriter, r *http.Request) {
	cardNumber := strings.TrimPrefix(r.URL.Path, "/api/card/transactions/")

	mu.Lock()
	var history []Transaction

	for _, tx := range transactions {
		if tx.CardNumber == cardNumber {
			history = append(history, tx)
		}
	}
	mu.Unlock()

	w.Header().Set("Content-Type", "application/json")
	json.NewEncoder(w).Encode(history)
}