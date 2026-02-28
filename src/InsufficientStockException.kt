package model

/*
  Custom exception used when requested quantity
  exceeds available stock.

  Instead of printing error inside service layer,
  I throw this exception and handle it in main.
*/

class InsufficientStockException(
    message: String
) : Exception(message)