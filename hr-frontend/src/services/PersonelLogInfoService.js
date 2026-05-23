import axios from "axios";


const REST_API_BASE_URL = 'http://localhost:8080/api/personel_Log_Infos'; 



export const listPersonelLogInfos = () => axios.get(REST_API_BASE_URL);


export const createPersonelLogInfo = (personelLogInfo) => axios.post(REST_API_BASE_URL, personelLogInfo);


export const getPersonelLogInfo = (personelLogInfoId) => axios.get(`${REST_API_BASE_URL}/${personelLogInfoId}`);


export const updatePersonelLogInfo = (personelLogInfoId, personelLogInfo) => axios.put(`${REST_API_BASE_URL}/${personelLogInfoId}`, personelLogInfo);


export const deletePersonelLogInfo = (personelLogInfoId) => axios.delete(`${REST_API_BASE_URL}/${personelLogInfoId}`);
