package atmApplication

object Session {
    var currentUser: User? = null
        private set
    var card: Card? = null
        private set

    fun login(card: Card) {
        currentUser = card.account.user
        this.card = card
    }

    fun eject() {
        currentUser = null
        card = null
    }
}