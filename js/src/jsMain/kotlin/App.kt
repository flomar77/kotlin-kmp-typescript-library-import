import MyLibrary.UserFullName
import react.FC
import react.Props
import react.dom.html.ReactHTML.p
import user.UserData

@OptIn(ExperimentalJsExport::class)
val App =
    FC<Props> {
        val user = UserData("Edward", "White")
        p {
            +"Hello "
            UserFullName {
                data = user
            }
        }
    }
