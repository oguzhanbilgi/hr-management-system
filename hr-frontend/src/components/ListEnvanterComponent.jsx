import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { listEnvanterler, deleteEnvanter } from '../services/EnvanterService'

const ListEnvanterComponent = () => {

    const [envanterler, setEnvanterler] = useState([]);

    const navigator = useNavigate();

    useEffect(() => {
        getAllEnvanterler();
    }, []);

    function getAllEnvanterler() {
        listEnvanterler().then((response) => {
            setEnvanterler(response.data);
        }).catch(error => {
            console.error(error);
        });
    }

    function addNewEnvanter() {
        navigator('/add-envanter');
    }

    function updateEnvanter(id) {
        navigator(`/edit-envanter/${id}`);
    }

    function removeEnvanter(id) {
        console.log(id);

        deleteEnvanter(id).then((response) => {
            getAllEnvanterler();
        }).catch(error => {
            console.error(error);
        });
    }

    return (
  <div className="container mt-5">
    <h2 className="text-center mb-4">Envanter Listesi</h2>
    <button className="btn btn-primary mb-4" onClick={addNewEnvanter}>
      Envanter Ekle
    </button>
    <div className="row">
      {envanterler.map((envanter) => (
        <div className="col-md-4 mb-4" key={envanter.id}>
          <div className="card h-100 shadow-sm">
            <div className="card-body">
              <h5 className="card-title">{envanter.tip}</h5>
              <p className="card-text">
                <strong>Envanter ID:</strong> {envanter.id}<br />
                <strong>Marka:</strong> {envanter.marka}<br />
                <strong>Model:</strong> {envanter.model}<br />
                <strong>Seri Numarası:</strong> {envanter.seriNumarasi}<br />
                <strong>Giriş Tarihi:</strong> {new Date(envanter.envanterGirisTarihi).toLocaleDateString()}<br />
                <strong>Status:</strong> {envanter.status}
              </p>
              <div className="d-flex justify-content-between">
                <button className="btn btn-info btn-sm" onClick={() => updateEnvanter(envanter.id)}>
                  Güncelle
                </button>
                <button className="btn btn-danger btn-sm" onClick={() => removeEnvanter(envanter.id)}>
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

export default ListEnvanterComponent;
