package main

import (
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"strings"
	"sync"
	"time"
)

var mu sync.Mutex

var cards = map[string]*Card{
	"4000000000000001": {
		CardNumber: "4000000000000001",
		CardHolder: "Test Customer",
		PinHash:    hashPIN("1234"),
		Balance:    1000,
		Status:     "ACTIVE",
	},
}

var transactions []Transaction

func hashPIN(pin string) string {
	hash := sha256.Sum256([]byte(pin))
	return hex.EncodeToString(hash[:])
}

func processTransaction(req TransactionRequest) (Transaction, error) {
	mu.Lock()
	defer mu.Unlock()

	card, exists := cards[req.CardNumber]
	if !exists {
		return Transaction{}, fmt.Errorf("05: card not found")
	}

	if card.Status != "ACTIVE" {
		return Transaction{}, fmt.Errorf("card is blocked")
	}

	if hashPIN(req.PIN) != card.PinHash {
		return Transaction{}, fmt.Errorf("06: invalid PIN")
	}

	if req.Amount <= 0 {
		return Transaction{}, fmt.Errorf("amount must be greater than zero")
	}

	transactionType := strings.ToUpper(req.Type)

	if transactionType != "WITHDRAW" && transactionType != "TOPUP" {
		return Transaction{}, fmt.Errorf("invalid transaction type")
	}

	if transactionType == "WITHDRAW" {
		if card.Balance < req.Amount {
			return Transaction{}, fmt.Errorf("99: insufficient balance")
		}
		card.Balance -= req.Amount
	} else {
		card.Balance += req.Amount
	}

	tx := Transaction{
		TransactionID: fmt.Sprintf("TXN%d", time.Now().UnixNano()),
		CardNumber:    req.CardNumber,
		Type:          transactionType,
		Amount:        req.Amount,
		Status:        "SUCCESS",
		Timestamp:     time.Now(),
	}

	transactions = append(transactions, tx)

	return tx, nil
}