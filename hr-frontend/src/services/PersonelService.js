import axios from "axios";
import { getToken } from "./AuthService";

const REST_API_BASE_URL = 'http://localhost:8080/api/personeller';

// Add a request interceptor
axios.interceptors.request.use(function (config) {
   
    config.headers['Authorization'] = getToken()

    return config;
  }, function (error) {
    // Do something with request error
    return Promise.reject(error);
  });

export const listPersoneller = () => axios.get(REST_API_BASE_URL);

export const createPersonel = (personel) => axios.post(REST_API_BASE_URL, personel);

export const getPersonel =(personeId) => axios.get(REST_API_BASE_URL + '/' + personeId)

export const updatePersonel =(personelId, personel) => axios.put(REST_API_BASE_URL + '/' + personelId, personel);
  
export const deletePersonel = (personeId) => axios.delete(REST_API_BASE_URL + '/' + personeId);
