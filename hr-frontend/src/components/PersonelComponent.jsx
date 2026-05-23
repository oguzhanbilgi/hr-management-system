import React, { useEffect, useState } from 'react'
import { createPersonel, getPersonel, updatePersonel } from '../services/PersonelService'
import { useNavigate, useParams } from 'react-router-dom'

const PersonelComponent = () => {

    const [ad, setAd]= useState('')
    const [soyad, setSoyad] = useState('')
    const [cinsiyet, setCinsiyet]= useState('')
    const [tckn, setTckn] = useState('')
    const [medeniDurumu, setMedeniDurumu]= useState('')
    const [sicilNumarasi, setSicilNumarasi] = useState('')
    const [mezuniyetDurumu, setMezuniyetDurumu]= useState('')
    const [mevki, setMevki] = useState('')
    const [gorev, setGorev]= useState('')
    const [calisiyormu, setCalisiyormu] = useState('')
    const [profilFoto, setProfilFoto] = useState('')

    const {id}= useParams();
    const [errors, setErrors] = useState({
        ad: '',
        soyad: '',
        cinsiyet: '',
        tckn: '',
        medeniDurumu: '',
        sicilNumarasi: '',
        mezuniyetDurumu: '',
        mevki: '',
        gorev: '',
        calisiyormu: '',
        profilFoto: ''
    })


    const navigator = useNavigate();

    useEffect(() =>{

        if(id){
            getPersonel(id).then((response) => {
                setAd(response.data.ad);
                setSoyad(response.data.soyad);
                setCinsiyet(response.data.cinsiyet);
                setTckn(response.data.tckn);
                setMedeniDurumu(response.data.medeniDurumu);
                setSicilNumarasi(response.data.sicilNumarasi);
                setMezuniyetDurumu(response.data.mezuniyetDurumu);
                setMevki(response.data.mevki);
                setGorev(response.data.gorev);
                setCalisiyormu(response.data.calisiyormu);
                setProfilFoto(response.data.profilFoto);
                
            }).catch (error => {
                console.error(error);
            })
        }

    }, [id])


    function saveOrUpdatePersonel(e){
        e.preventDefault();

        if(validateForm()){

            const personel = {ad, soyad, cinsiyet, tckn, medeniDurumu, sicilNumarasi, mezuniyetDurumu, mevki, gorev, calisiyormu, profilFoto}
            console.log(personel)


            if(id){
                updatePersonel(id, personel).then((response) =>{
                    console.log(response.data);
                    navigator('/personeller')
                }).catch(error => {
                    console.error(error);
                })
            } else {
                createPersonel(personel).then((response) => {
                    console.log(response.data);
                    navigator('/personeller')
                }).catch(error => {
                    console.error(error);
                })

            }
        }
        

      
    }

    function validateForm(){
        let valid = true;

        const errorCopy = {... errors}

        if(ad.trim){
            errorCopy.ad= '';
        } else {
            errorCopy.ad= 'Zorunlu';
            valid = false;
        }

    if (soyad.trim()) {
        errorCopy.soyad = '';
    } else {
        errorCopy.soyad = 'Zorunlu';
        valid = false;
    }

    if (cinsiyet.trim()) {
        errorCopy.cinsiyet = '';
    } else {
        errorCopy.cinsiyet = 'Zorunlu';
        valid = false;
    }

    if (tckn.trim()) {
        errorCopy.tckn = '';
    } else {
        errorCopy.tckn = 'Zorunlu';
        valid = false;
    }

    if (medeniDurumu.trim()) {
        errorCopy.medeniDurumu = '';
    } else {
        errorCopy.medeniDurumu = 'Zorunlu';
        valid = false;
    }

    if (sicilNumarasi) {
        errorCopy.sicilNumarasi = '';
    } else {
        errorCopy.sicilNumarasi = 'Zorunlu';
        valid = false;
    }

    if (mezuniyetDurumu.trim()) {
        errorCopy.mezuniyetDurumu = '';
    } else {
        errorCopy.mezuniyetDurumu = 'Zorunlu';
        valid = false;
    }

    if (mevki.trim()) {
        errorCopy.mevki = '';
    } else {
        errorCopy.mevki = 'Zorunlu';
        valid = false;
    }

    if (gorev.trim()) {
        errorCopy.gorev = '';
    } else {
        errorCopy.gorev = 'Zorunlu';
        valid = false;
    }

    if (calisiyormu) {
        errorCopy.calisiyormu = '';
    } else {
        errorCopy.calisiyormu = 'Zorunlu';
        valid = false;
    }

    if (profilFoto.trim()) {
        errorCopy.profilFoto = '';
    } else {
        errorCopy.profilFoto = 'Zorunlu';
        valid = false;
    }
    setErrors(errorCopy);

    return valid;
}


    function pageTitle(){
        if(id){
            return <h2 className='text-center'>Personel Güncelle</h2>
        }
        else{
            return <h2 className='text-center'>Personel Ekle</h2>
        }
    }
  return (
    <div className='container'>
        <div className='row'>
            <div className='card col-md-6 offset-md-3 offset-md-3'>
                {
                    pageTitle()
                }
                
                <div className='card-body'>
                    <form>
                        <div className='form-group mb-2'>
                            <label className='form-label'>Ad:</label>
                            <input
                                type='text'
                                placeholder='Personel Adı Girin'
                                name='ad'
                                value={ad}
                                className={`form-control ${errors.ad ? 'is-invalid': '' }`}
                                onChange={(e) => setAd(e.target.value)}

                            >
                            </input>
                            { errors.ad && <div className='invalid-feedback'> {errors.ad} </div>}

                        </div>

                        <div className='form-group mb-2'>
    <label className='form-label'>Soyad:</label>
    <input
        type='text'
        placeholder='Personel Soyadı Girin'
        name='soyad'
        value={soyad}
        className={`form-control ${errors.soyad ? 'is-invalid': '' }`}
        onChange={(e) => setSoyad(e.target.value)}
    />
    { errors.soyad && <div className='invalid-feedback'> {errors.soyad} </div>}
</div>

<div className='form-group mb-2'>
    <label className='form-label'>Cinsiyet:</label>
    <input
        type='text'
        placeholder='Personel Cinsiyeti Girin'
        name='cinsiyet'
        value={cinsiyet}
        className={`form-control ${errors.cinsiyet ? 'is-invalid': '' }`}
        onChange={(e) => setCinsiyet(e.target.value)}
    />
    { errors.cinsiyet && <div className='invalid-feedback'> {errors.cinsiyet} </div>}
</div>

<div className='form-group mb-2'>
    <label className='form-label'>TCKN:</label>
    <input
        type='text'
        placeholder='Personel TCKN Girin'
        name='tckn'
        value={tckn}
        className={`form-control ${errors.tckn ? 'is-invalid': '' }`}
        onChange={(e) => setTckn(e.target.value)}
    />
    { errors.tckn && <div className='invalid-feedback'> {errors.tckn} </div>}
</div>

<div className='form-group mb-2'>
    <label className='form-label'>Medeni Durumu:</label>
    <input
        type='text'
        placeholder='Personel Medeni Durumu Girin'
        name='medeniDurumu'
        value={medeniDurumu}
        className={`form-control ${errors.medeniDurumu ? 'is-invalid': '' }`}
        onChange={(e) => setMedeniDurumu(e.target.value)}
    />
    { errors.medeniDurumu && <div className='invalid-feedback'> {errors.medeniDurumu} </div>}
</div>

<div className='form-group mb-2'>
    <label className='form-label'>Sicil Numarası:</label>
    <input
        type='text'
        placeholder='Personel Sicil Numarası Girin'
        name='sicilNumarasi'
        value={sicilNumarasi}
        className={`form-control ${errors.sicilNumarasi ? 'is-invalid': '' }`}
        onChange={(e) => setSicilNumarasi(e.target.value)}
    />
    { errors.sicilNumarasi && <div className='invalid-feedback'> {errors.sicilNumarasi} </div>}
</div>

<div className='form-group mb-2'>
    <label className='form-label'>Mezuniyet Durumu:</label>
    <input
        type='text'
        placeholder='Personel Mezuniyet Durumu Girin'
        name='mezuniyetDurumu'
        value={mezuniyetDurumu}
        className={`form-control ${errors.mezuniyetDurumu ? 'is-invalid': '' }`}
        onChange={(e) => setMezuniyetDurumu(e.target.value)}
    />
    { errors.mezuniyetDurumu && <div className='invalid-feedback'> {errors.mezuniyetDurumu} </div>}
</div>

<div className='form-group mb-2'>
    <label className='form-label'>Mevki:</label>
    <input
        type='text'
        placeholder='Personel Mevki Girin'
        name='mevki'
        value={mevki}
        className={`form-control ${errors.mevki ? 'is-invalid': '' }`}
        onChange={(e) => setMevki(e.target.value)}
    />
    { errors.mevki && <div className='invalid-feedback'> {errors.mevki} </div>}
</div>

<div className='form-group mb-2'>
    <label className='form-label'>Görev:</label>
    <input
        type='text'
        placeholder='Personel Görev Girin'
        name='gorev'
        value={gorev}
        className={`form-control ${errors.gorev ? 'is-invalid': '' }`}
        onChange={(e) => setGorev(e.target.value)}
    />
    { errors.gorev && <div className='invalid-feedback'> {errors.gorev} </div>}
</div>

<div className='form-group mb-2'>
    <label className='form-label'>Çalışıyor mu?</label>
    <input
        type='text'
        placeholder='Personel Çalışma Durumu Girin'
        name='calisiyormu'
        value={calisiyormu}
        className={`form-control ${errors.calisiyormu ? 'is-invalid': '' }`}
        onChange={(e) => setCalisiyormu(e.target.value)}
    />
    { errors.calisiyormu && <div className='invalid-feedback'> {errors.calisiyormu} </div>}
</div>

<div className='form-group mb-2'>
    <label className='form-label'>Profil Fotoğrafı:</label>
    <input
        type='text'
        placeholder='Profil Fotoğrafı URL Girin'
        name='profilFoto'
        value={profilFoto}
        className={`form-control ${errors.profilFoto ? 'is-invalid': '' }`}
        onChange={(e) => setProfilFoto(e.target.value)}
    />
    { errors.profilFoto && <div className='invalid-feedback'> {errors.profilFoto} </div>}
</div>

<button className='btn btn-success' onClick={saveOrUpdatePersonel}>Ekle</button>
                    </form>

                </div>
            </div>

        </div>

    </div>
  )
}

export default PersonelComponent