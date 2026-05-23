import React from 'react'
import { NavLink } from 'react-router-dom'
import { isUserLoggedIn, logout } from '../services/AuthService'
import { useNavigate } from 'react-router-dom'


const HeaderComponent = () => {

    const isAuth = isUserLoggedIn();

    const navigator = useNavigate();

    function handleLogout(){
        logout();
        navigator('/login')
    }

  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-primary">
  
  <button className="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
    <span className="navbar-toggler-icon"></span>
  </button>
  <div className="collapse navbar-collapse" id="navbarNav">
    <ul className="navbar-nav d-flex justify-content-center flex-grow-1">
      {isAuth && (
        <>
          <li className="nav-item">
            <NavLink className="nav-link" to="/personeller">
              <h3 className="d-inline">Personel Yönetimi</h3>
            </NavLink>
          </li>
          <li className="nav-item">
            <NavLink className="nav-link" to="/envanterler">
              <h3 className="d-inline">Envanter Yönetimi</h3>
            </NavLink>
          </li>
          <li className="nav-item">
            <NavLink className="nav-link" to="/personel_Log_Infos">
              <h3 className="d-inline">Zimmet Yönetimi</h3>
            </NavLink>
          </li>
        </>
      )}
    </ul>
    <ul className="navbar-nav">
      {!isAuth ? (
        <>
          <li className="nav-item">
            <NavLink className="nav-link" to="/login">
              <h3 className="d-inline">Giriş</h3>
            </NavLink>
          </li>
          <li className="nav-item">
            <NavLink className="nav-link" to="/register">
              <h3 className="d-inline">Kayıt</h3>
            </NavLink>
          </li>
        </>
      ) : (
        <li className="nav-item">
          <NavLink className="nav-link" to="/login" onClick={handleLogout}>
            <h3 className="d-inline">Çıkış</h3>
          </NavLink>
        </li>
      )}
    </ul>
  </div>
</nav>


  )
}

export default HeaderComponent