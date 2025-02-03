import {UserData} from "common-module";
import {FC} from "react"

export interface UserProps {
    data: UserData,
}

const UserFullName: FC<UserProps> = ({data}) => {
    return <span>{data.getFullName()}</span>
}

export default UserFullName;
