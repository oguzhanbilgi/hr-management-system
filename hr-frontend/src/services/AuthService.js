import axios from "axios";


const AUTH_REST_API_BASE_URL = 'http://localhost:8080/api/auth'

export  const registerAPICall = (registerObj) => axios.post(AUTH_REST_API_BASE_URL + '/register' ,registerObj);

export const loginAPICall = (usernameOrEmail, password ) => axios.post(AUTH_REST_API_BASE_URL + '/login', {usernameOrEmail, password});

export const storeToken = (token) => localStorage.setItem("token", token);

export const getToken = () => localStorage.getItem("token");

export const saveLoggedInUser = (usernameOrEmail) => sessionStorage.setItem("authenticatedUser", usernameOrEmail);

export const isUserLoggedIn = () => {

    const usernameOrEmail = sessionStorage.getItem("authenticatedUser");

    if(usernameOrEmail== null){
        return false;
    

    }       
    else {
        return true;
    }
}

export const getLoggedInUser = () => {

    const usernameOrEmail = sessionStorage.getItem("authenticatedUser");
    return usernameOrEmail;

}

export const logout = () =>{
    localStorage.clear();
    sessionStorage.clear();
    
}


