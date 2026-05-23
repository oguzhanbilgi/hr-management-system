import axios from "axios";


const REST_API_BASE_URL = 'http://localhost:8080/api/envanterler'; // API base URL'nizi güncelleyin



export const listEnvanterler = () => axios.get(REST_API_BASE_URL);

export const createEnvanter = (envanter) => axios.post(REST_API_BASE_URL, envanter);

export const getEnvanter = (envanterId) => axios.get(`${REST_API_BASE_URL}/${envanterId}`);

export const updateEnvanter = (envanterId, envanter) => axios.put(`${REST_API_BASE_URL}/${envanterId}`, envanter);

export const deleteEnvanter = (envanterId) => axios.delete(`${REST_API_BASE_URL}/${envanterId}`);
