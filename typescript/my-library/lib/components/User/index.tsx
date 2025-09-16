import {FC} from "react"

export interface UserData {
    firstName: string,
    lastName: string,
}

export interface UserProps {
    data: UserData,
}

const UserFullName: FC<UserProps> = ({data}) => {
    return <span>{data.firstName} {data.lastName}</span>
}

export default UserFullName;
