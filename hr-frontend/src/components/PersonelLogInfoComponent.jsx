import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getPersonelLogInfo, createPersonelLogInfo, updatePersonelLogInfo } from '../services/PersonelLogInfoService'

const PersonelLogInfoComponent = () => {
    const [personelId, setPersonelId] = useState('');
    const [iseGirisTarihi, setIseGirisTarihi] = useState('');
    const [iseBasladigiPozisyon, setIseBasladigiPozisyon] = useState('');
    const [iseBasladigiUnvan, setIseBasladigiUnvan] = useState('');
    const [istenAyrilmaTarihi, setIstenAyrilmaTarihi] = useState('');
    const [istenAyrilmaNedeni, setIstenAyrilmaNedeni] = useState('');

    const { id } = useParams(); // URL'den id al
    const [errors, setErrors] = useState({
        personelId: '',
        iseGirisTarihi: '',
        iseBasladigiPozisyon: '',
        iseBasladigiUnvan: '',
        istenAyrilmaTarihi: '',
        istenAyrilmaNedeni: '',
    });

    const navigate = useNavigate();

    useEffect(() => {
        if (id) {
            getPersonelLogInfo(id).then((response) => {
                setPersonelId(response.data.personelId);
                setIseGirisTarihi(response.data.iseGirisTarihi);
                setIseBasladigiPozisyon(response.data.iseBasladigiPozisyon);
                setIseBasladigiUnvan(response.data.iseBasladigiUnvan);
                setIstenAyrilmaTarihi(response.data.istenAyrilmaTarihi);
                setIstenAyrilmaNedeni(response.data.istenAyrilmaNedeni);
            }).catch((error) => {
                console.error(error);
            });
        }
    }, [id]);

    function saveOrUpdatePersonelLogInfo(e) {
        e.preventDefault();

        if (validateForm()) {
            const personelLogInfo = {
                personelId,
                iseGirisTarihi,
                iseBasladigiPozisyon,
                iseBasladigiUnvan,
                istenAyrilmaTarihi,
                istenAyrilmaNedeni
            };
            console.log(personelLogInfo);

            if (id) {
                updatePersonelLogInfo(id, personelLogInfo).then((response) => {
                    console.log(response.data);
                    navigate('/personel_Log_Info');
                }).catch((error) => {
                    console.error(error);
                });
            } else {
                createPersonelLogInfo(personelLogInfo).then((response) => {
                    console.log(response.data);
                    navigate('/personel_log_Info');
                }).catch((error) => {
                    console.error(error);
                });
            }
        }
    }

    function validateForm() {
        let valid = true;
        const errorCopy = { ...errors };

        if (personelId.trim()) {
            errorCopy.personelId = '';
        } else {
            errorCopy.personelId = 'Zorunlu';
            valid = false;
        }

        if (iseGirisTarihi.trim()) {
            errorCopy.iseGirisTarihi = '';
        } else {
            errorCopy.iseGirisTarihi = 'Zorunlu';
            valid = false;
        }

        if (iseBasladigiPozisyon.trim()) {
            errorCopy.iseBasladigiPozisyon = '';
        } else {
            errorCopy.iseBasladigiPozisyon = 'Zorunlu';
            valid = false;
        }

        if (iseBasladigiUnvan.trim()) {
            errorCopy.iseBasladigiUnvan = '';
        } else {
            errorCopy.iseBasladigiUnvan = 'Zorunlu';
            valid = false;
        }

        if (istenAyrilmaTarihi.trim()) {
            errorCopy.istenAyrilmaTarihi = '';
        } else {
            errorCopy.istenAyrilmaTarihi = 'Zorunlu';
            valid = false;
        }

        if (istenAyrilmaNedeni.trim()) {
            errorCopy.istenAyrilmaNedeni = '';
        } else {
            errorCopy.istenAyrilmaNedeni = 'Zorunlu';
            valid = false;
        }

        setErrors(errorCopy);
        return valid;
    }

    function pageTitle() {
        if (id) {
            return <h2 className='text-center'>Personel Log Bilgisi Güncelle</h2>;
        } else {
            return <h2 className='text-center'>Personel Log Bilgisi Ekle</h2>;
        }
    }

    return (
        <div className='container'>
            <div className='row'>
                <div className='card col-md-6 offset-md-3'>
                    {pageTitle()}
                    <div className='card-body'>
                        <form>
                            <div className='form-group mb-2'>
                                <label className='form-label'>Personel ID:</label>
                                <input
                                    type='text'
                                    placeholder='Personel ID Girin'
                                    name='personelId'
                                    value={personelId}
                                    className={`form-control ${errors.personelId ? 'is-invalid' : ''}`}
                                    onChange={(e) => setPersonelId(e.target.value)}
                                />
                                {errors.personelId && <div className='invalid-feedback'>{errors.personelId}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>İşe Giriş Tarihi:</label>
                                <input
                                    type='date'
                                    placeholder='İşe Giriş Tarihini Girin'
                                    name='iseGirisTarihi'
                                    value={iseGirisTarihi}
                                    className={`form-control ${errors.iseGirisTarihi ? 'is-invalid' : ''}`}
                                    onChange={(e) => setIseGirisTarihi(e.target.value)}
                                />
                                {errors.iseGirisTarihi && <div className='invalid-feedback'>{errors.iseGirisTarihi}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>İşe Başladığı Pozisyon:</label>
                                <input
                                    type='text'
                                    placeholder='İşe Başladığı Pozisyonu Girin'
                                    name='iseBasladigiPozisyon'
                                    value={iseBasladigiPozisyon}
                                    className={`form-control ${errors.iseBasladigiPozisyon ? 'is-invalid' : ''}`}
                                    onChange={(e) => setIseBasladigiPozisyon(e.target.value)}
                                />
                                {errors.iseBasladigiPozisyon && <div className='invalid-feedback'>{errors.iseBasladigiPozisyon}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>İşe Başladığı Unvan:</label>
                                <input
                                    type='text'
                                    placeholder='İşe Başladığı Unvanı Girin'
                                    name='iseBasladigiUnvan'
                                    value={iseBasladigiUnvan}
                                    className={`form-control ${errors.iseBasladigiUnvan ? 'is-invalid' : ''}`}
                                    onChange={(e) => setIseBasladigiUnvan(e.target.value)}
                                />
                                {errors.iseBasladigiUnvan && <div className='invalid-feedback'>{errors.iseBasladigiUnvan}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>İşten Ayrılma Tarihi:</label>
                                <input
                                    type='date'
                                    placeholder='İşten Ayrılma Tarihini Girin'
                                    name='istenAyrilmaTarihi'
                                    value={istenAyrilmaTarihi}
                                    className={`form-control ${errors.istenAyrilmaTarihi ? 'is-invalid' : ''}`}
                                    onChange={(e) => setIstenAyrilmaTarihi(e.target.value)}
                                />
                                {errors.istenAyrilmaTarihi && <div className='invalid-feedback'>{errors.istenAyrilmaTarihi}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>İşten Ayrılma Nedeni:</label>
                                <input
                                    type='text'
                                    placeholder='İşten Ayrılma Nedenini Girin'
                                    name='istenAyrilmaNedeni'
                                    value={istenAyrilmaNedeni}
                                    className={`form-control ${errors.istenAyrilmaNedeni ? 'is-invalid' : ''}`}
                                    onChange={(e) => setIstenAyrilmaNedeni(e.target.value)}
                                />
                                {errors.istenAyrilmaNedeni && <div className='invalid-feedback'>{errors.istenAyrilmaNedeni}</div>}
                            </div>

                            <button className='btn btn-success' onClick={saveOrUpdatePersonelLogInfo}>Kaydet</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    );
}

export default PersonelLogInfoComponent;
