import react.FC
import react.Props
import react.dom.html.ReactHTML.p

@OptIn(ExperimentalJsExport::class)
val App =
    FC<Props> {
        console.log("my-app")
//        val user = UserData("Edward", "White")
        p {
            +"Hello "
//            UserFullName {
//                data = user
//            }
//            +user.fullName()
        }
    }
