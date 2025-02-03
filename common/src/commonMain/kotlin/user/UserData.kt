package user

import kotlin.js.ExperimentalJsExport
import kotlin.js.JsExport

@JsExport
@ExperimentalJsExport
data class UserData(
    val firstName: String,
    val lastName: String,
) {
    fun getFullName() = "$firstName $lastName"
}
