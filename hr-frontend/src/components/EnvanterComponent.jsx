import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getEnvanter, createEnvanter, updateEnvanter } from '../services/EnvanterService'

const EnvanterComponent = () => {

    const [tip, setTip] = useState('');
    const [envanterGirisTarihi, setEnvanterGirisTarihi] = useState('');
    const [marka, setMarka] = useState('');
    const [model, setModel] = useState('');
    const [seriNumarasi, setSeriNumarasi] = useState('');
    const [status, setStatus] = useState('');

    const { id } = useParams();
    const [errors, setErrors] = useState({
        tip: '',
        envanterGirisTarihi: '',
        marka: '',
        model: '',
        seriNumarasi: '',
        status: ''
    });

    const navigator = useNavigate();

    useEffect(() => {
        if (id) {
            getEnvanter(id).then(response => {
                setTip(response.data.tip);
                setEnvanterGirisTarihi(response.data.envanterGirisTarihi);
                setMarka(response.data.marka);
                setModel(response.data.model);
                setSeriNumarasi(response.data.seriNumarasi);
                setStatus(response.data.status);
            }).catch(error => {
                console.error(error);
            });
        }
    }, [id]);

    function saveOrUpdateEnvanter(e) {
        e.preventDefault();

        if (validateForm()) {
            const envanter = { tip, envanterGirisTarihi, marka, model, seriNumarasi, status };

            if (id) {
                updateEnvanter(id, envanter).then(response => {
                    console.log(response.data);
                    navigator('/envanterler');
                }).catch(error => {
                    console.error(error);
                });
            } else {
                createEnvanter(envanter).then(response => {
                    console.log(response.data);
                    navigator('/envanterler');
                }).catch(error => {
                    console.error(error);
                });
            }
        }
    }

    function validateForm() {
        let valid = true;
        const errorCopy = { ...errors };

        if (tip.trim()) {
            errorCopy.tip = '';
        } else {
            errorCopy.tip = 'Zorunlu';
            valid = false;
        }

        if (envanterGirisTarihi.trim()) {
            errorCopy.envanterGirisTarihi = '';
        } else {
            errorCopy.envanterGirisTarihi = 'Zorunlu';
            valid = false;
        }

        if (marka.trim()) {
            errorCopy.marka = '';
        } else {
            errorCopy.marka = 'Zorunlu';
            valid = false;
        }

        if (model.trim()) {
            errorCopy.model = '';
        } else {
            errorCopy.model = 'Zorunlu';
            valid = false;
        }

        if (seriNumarasi.trim()) {
            errorCopy.seriNumarasi = '';
        } else {
            errorCopy.seriNumarasi = 'Zorunlu';
            valid = false;
        }

        if (status.trim()) {
            errorCopy.status = '';
        } else {
            errorCopy.status = 'Zorunlu';
            valid = false;
        }

        setErrors(errorCopy);
        return valid;
    }

    function pageTitle() {
        if (id) {
            return <h2 className='text-center'>Envanter Güncelle</h2>;
        } else {
            return <h2 className='text-center'>Envanter Ekle</h2>;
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
                                <label className='form-label'>Tip:</label>
                                <input
                                    type='text'
                                    placeholder='Envanter Tipi Girin'
                                    name='tip'
                                    value={tip}
                                    className={`form-control ${errors.tip ? 'is-invalid' : ''}`}
                                    onChange={(e) => setTip(e.target.value)}
                                />
                                {errors.tip && <div className='invalid-feedback'>{errors.tip}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>Envanter Giriş Tarihi:</label>
                                <input
                                    type='date'
                                    placeholder='Envanter Giriş Tarihini Girin'
                                    name='envanterGirisTarihi'
                                    value={envanterGirisTarihi}
                                    className={`form-control ${errors.envanterGirisTarihi ? 'is-invalid' : ''}`}
                                    onChange={(e) => setEnvanterGirisTarihi(e.target.value)}
                                />
                                {errors.envanterGirisTarihi && <div className='invalid-feedback'>{errors.envanterGirisTarihi}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>Marka:</label>
                                <input
                                    type='text'
                                    placeholder='Envanter Markasını Girin'
                                    name='marka'
                                    value={marka}
                                    className={`form-control ${errors.marka ? 'is-invalid' : ''}`}
                                    onChange={(e) => setMarka(e.target.value)}
                                />
                                {errors.marka && <div className='invalid-feedback'>{errors.marka}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>Model:</label>
                                <input
                                    type='text'
                                    placeholder='Envanter Modelini Girin'
                                    name='model'
                                    value={model}
                                    className={`form-control ${errors.model ? 'is-invalid' : ''}`}
                                    onChange={(e) => setModel(e.target.value)}
                                />
                                {errors.model && <div className='invalid-feedback'>{errors.model}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>Seri Numarası:</label>
                                <input
                                    type='text'
                                    placeholder='Envanter Seri Numarasını Girin'
                                    name='seriNumarasi'
                                    value={seriNumarasi}
                                    className={`form-control ${errors.seriNumarasi ? 'is-invalid' : ''}`}
                                    onChange={(e) => setSeriNumarasi(e.target.value)}
                                />
                                {errors.seriNumarasi && <div className='invalid-feedback'>{errors.seriNumarasi}</div>}
                            </div>

                            <div className='form-group mb-2'>
                                <label className='form-label'>Durum:</label>
                                <input
                                    type='text'
                                    placeholder='Envanter Durumunu Girin'
                                    name='status'
                                    value={status}
                                    className={`form-control ${errors.status ? 'is-invalid' : ''}`}
                                    onChange={(e) => setStatus(e.target.value)}
                                />
                                {errors.status && <div className='invalid-feedback'>{errors.status}</div>}
                            </div>

                            <button className='btn btn-success' onClick={saveOrUpdateEnvanter}>Kaydet</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default EnvanterComponent;
