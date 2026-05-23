

import './App.css'
import FooterComponent from './components/FooterComponent'
import HeaderComponent from './components/HeaderComponent'
import ListPersonelComponent from './components/ListPersonelComponent'
import ListPersonelLogInfoComponent from './components/ListPersonelLogInfoComponent'
import ListEnvanterComponent from './components/ListEnvanterComponent'
import PersonelComponent from './components/PersonelComponent'
import PersonelLogInfoComponent from './components/PersonelLogInfoComponent'
import EnvanterComponent from './components/EnvanterComponent'
import {BrowserRouter, Routes, Route, Navigate} from 'react-router-dom'
import RegisterComponent from './components/RegisterComponent'
import LoginComponent from './components/LoginComponent'
import { isUserLoggedIn } from './services/AuthService'

function App() {

  function AuthenticatedRoute({children}){

     const isAuth = isUserLoggedIn();

     if(isAuth){
      return children;
     }

     return <Navigate to="/" />

  }


  return (
    <>
    <BrowserRouter>
      <HeaderComponent/>
      <Routes>
       {/* // http://localhost:3000*/}
          <Route path='/' element= { <LoginComponent /> }></Route>
          {/* // http://localhost:3000/personeller */}
          <Route path='/personeller' element= { <AuthenticatedRoute> <ListPersonelComponent /> </AuthenticatedRoute>}></Route>
          {/* // http://localhost:3000/add-personel */}
          <Route path='/add-personel' element = {<AuthenticatedRoute><PersonelComponent/></AuthenticatedRoute>  }></Route>
          {/* // http://localhost:3000/update-personel/1*/}
          <Route path='/edit-personel/:id' element = { <AuthenticatedRoute><PersonelComponent/></AuthenticatedRoute>  }></Route>
          {/* // http://localhost:3000/envanterler */}
          <Route path='/envanterler' element= { <AuthenticatedRoute><ListEnvanterComponent/></AuthenticatedRoute> }></Route>
          {/* // http://localhost:3000/add-envanter */}
          <Route path='/add-envanter' element = {<AuthenticatedRoute><EnvanterComponent/></AuthenticatedRoute>  }></Route>
          {/* // http://localhost:3000/update-envanter/1*/}
          <Route path='/edit-envanter/:id' element = {<AuthenticatedRoute><EnvanterComponent/></AuthenticatedRoute> }></Route>
           {/* // http://localhost:3000/personel_Log_Infos */}
          <Route path='/personel_Log_Infos' element= { <AuthenticatedRoute><ListPersonelLogInfoComponent/></AuthenticatedRoute>  }></Route>
          {/* // http://localhost:3000/add-personel_Log_Info */}
          <Route path='/add-personel_Log_Info' element = {<AuthenticatedRoute><PersonelLogInfoComponent/></AuthenticatedRoute> }></Route>
          {/* // http://localhost:3000/update-personel_Log_Info/1*/}
          <Route path='/edit-personel_Log_Info/:id' element = { <AuthenticatedRoute><PersonelLogInfoComponent/></AuthenticatedRoute> }></Route>
          {/* // http://localhost:3000/register */}
          <Route path='/register'element={<RegisterComponent/>}></Route>
          {/* // http://localhost:3000/login */}
          <Route path='/login'element={<LoginComponent/>}></Route>
          
      </Routes>
     <FooterComponent/>
    </BrowserRouter>
      
    </>
  )
}

export default App
