import React, { useEffect, useState } from 'react';
import { deletePersonelLogInfo, listPersonelLogInfos } from '../services/PersonelLogInfoService'; 
import { useNavigate } from 'react-router-dom';

const ListPersonelLogInfoComponent = () => {
    const [personelLogInfos, setPersonelLogInfos] = useState([]);

    const navigate = useNavigate();

    useEffect(() => {
        getAllPersonelLogInfos();
    }, []);

    function getAllPersonelLogInfos() {
        listPersonelLogInfos().then((response) => {
            setPersonelLogInfos(response.data);
        }).catch((error) => {
            console.error(error);
        });
    }

    function addNewPersonelLogInfo() {
        navigate('/add-personel_Log_Info');
    }

    function updatePersonelLogInfo(id) {
        navigate(`/edit-personel_Log_Info/${id}`);
    }

    function removePersonelLogInfo(id) {
        console.log(id);

        deletePersonelLogInfo(id).then((response) => {
            getAllPersonelLogInfos();
        }).catch((error) => {
            console.error(error);
        });
    }

    return (
       <div className="container mt-5">
            <h2 className="text-center mb-4">Personel Log Bilgileri Listesi</h2>
            <button className="btn btn-primary mb-4" onClick={addNewPersonelLogInfo}>
                Personel Log Bilgisi Ekle
            </button>
            <div className="row">
                {personelLogInfos.map((logInfo) => (
                    <div className="col-md-4 mb-4" key={logInfo.id}>
                        <div className="card h-100 shadow-sm">
                            <div className="card-body">
                                <h5 className="card-title">Personel ID: {logInfo.personelId}</h5>
                                <p className="card-text">
                                    <strong>İşe Giriş Tarihi:</strong> {new Date(logInfo.iseGirisTarihi).toLocaleDateString()}<br />
                                    <strong>İşe Başladığı Pozisyon:</strong> {logInfo.iseBasladigiPozisyon}<br />
                                    <strong>İşe Başladığı Unvan:</strong> {logInfo.iseBasladigiUnvan}<br />
                                    <strong>İşten Ayrılma Tarihi:</strong> {logInfo.istenAyrilmaTarihi ? new Date(logInfo.istenAyrilmaTarihi).toLocaleDateString() : 'N/A'}<br />
                                    <strong>İşten Ayrılma Nedeni:</strong> {logInfo.istenAyrilmaNedeni || 'N/A'}
                                </p>
                                <div className="d-flex justify-content-between">
                                    <button className="btn btn-info btn-sm" onClick={() => updatePersonelLogInfo(logInfo.id)}>
                                        Güncelle
                                    </button>
                                    <button className="btn btn-danger btn-sm" onClick={() => removePersonelLogInfo(logInfo.id)}>
                                        Sil
                                    </button>
                                </div>
                            </div>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
}

export default ListPersonelLogInfoComponent;
