package user

data class UserData(
    val firstName: String,
    val lastName: String,
) {
    fun fullName() = "$firstName $lastName"
}
