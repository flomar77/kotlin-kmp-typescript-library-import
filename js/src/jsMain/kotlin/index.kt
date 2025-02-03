@file:Suppress("ktlint:standard:filename")

import react.create
import react.dom.client.createRoot
import web.dom.document

fun main() {
    val root = document.getElementById("root")!!
    createRoot(root).render(App.create())
}
