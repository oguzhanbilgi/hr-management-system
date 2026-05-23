import React, {useEffect, useState} from 'react'
import { deletePersonel, listPersoneller} from '../services/PersonelService'
import { useNavigate } from 'react-router-dom'

const ListPersonelComponent = () => {

    const [personeller, setPersoneller] = useState([])

    const navigator = useNavigate();

    useEffect(() => {
        getAllPersoneller();
    }, [])

    function getAllPersoneller(){
        listPersoneller().then((response) => {
            setPersoneller(response.data);
        }).catch(error =>{
            console.error(error);
        } )
    }

    function addNewPersonel(){
        navigator('/add-personel')
    }

    function updatePersonel(id) {
        navigator(`/edit-personel/${id}`)
    }

    function removePersonel(id){
        console.log(id);

        deletePersonel(id).then((response) => {
            getAllPersoneller();
        }).catch(error=> {
            console.error(error);
        })
    }



    return (
        <div className="container mt-5">
          <h2 className="text-center mb-4">Personel Listesi</h2>
          
          <button className="btn btn-primary mb-4" onClick={addNewPersonel}>
            Personel Ekle
          </button>
          <div className="row">
            {personeller.map((personel) => (
              <div className="col-md-4 mb-4" key={personel.id}>
                <div className="card h-100 shadow-sm">
                  <div className="card-body">
                    <h5 className="card-title">{personel.ad} {personel.soyad}</h5>
                    <p className="card-text">
                      <strong>TCKN:</strong> {personel.tckn}<br />
                      <strong>Mevki:</strong> {personel.mevki}
                    </p>
                    <div className="d-flex justify-content-between">
                      <button className="btn btn-info btn-sm" onClick={() => updatePersonel(personel.id)}>
                        Güncelle
                      </button>
                      <button className="btn btn-danger btn-sm" onClick={() => removePersonel(personel.id)}>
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

export default ListPersonelComponent