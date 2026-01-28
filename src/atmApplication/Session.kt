package atmApplication

import kotlin.properties.Delegates

object Session {
    var currentUser: User? by Delegates.observable(null) { _, _, new ->
        println(if (new == null) "Logging out" else "${currentUser!!.name} logged in")
    }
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