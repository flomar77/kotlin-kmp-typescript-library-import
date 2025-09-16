@file:Suppress("ktlint:standard:filename")

import react.create
import react.dom.client.createRoot
import web.dom.ElementId
import web.dom.document

fun main() {
    val root = document.getElementById(ElementId("root"))!!
    createRoot(root).render(App.create())
}
