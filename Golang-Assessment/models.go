package main

import "time"

type Card struct {
	CardNumber string  "json:\"cardNumber\""
	CardHolder string  "json:\"cardHolder\""
	PinHash    string  "json:\"-\""
	Balance    float64 "json:\"balance\""
	Status     string  "json:\"status\""
}

type Transaction struct {
	TransactionID string    "json:\"transactionId\""
	CardNumber    string    "json:\"cardNumber\""
	Type          string    "json:\"type\""
	Amount        float64   "json:\"amount\""
	Status        string    "json:\"status\""
	Timestamp     time.Time "json:\"timestamp\""
}

type TransactionRequest struct {
	CardNumber string  "json:\"cardNumber\""
	PIN        string  "json:\"pin\""
	Type       string  "json:\"type\""
	Amount     float64 "json:\"amount\""
}