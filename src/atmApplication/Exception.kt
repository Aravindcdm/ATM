package atmApplication

class InvalidStateException(message: String) : Exception(message)
class CardExpiredException(message: String) : Exception(message)
class MaxPinAttemptsException(message: String) : Exception(message)
class CardNotFoundException(message: String) : Exception(message)
class InsufficientBalanceException(message: String) : Exception(message)
class NegativeAmountException(message: String) : Exception(message)
class AccountNotFoundException(message: String) : Exception(message)