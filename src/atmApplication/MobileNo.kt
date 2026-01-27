package atmApplication
@JvmInline
value class MobileNumber(val mobileNo: String) {
    init {
        require(mobileNo.all { it in '0'..'9' }) { "Enter valid mobile number" }
        require(mobileNo.length == 10) { "Enter valid mobile number" }
    }
}