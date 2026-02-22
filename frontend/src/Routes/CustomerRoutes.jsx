import React from 'react'
import Navbar from '../Customer/Navbar/Navbar'
import { Route, Routes } from 'react-router-dom'
import Notification from '../Customer/Notification/Notification'
import Bookings from '../Customer/Booking/Bookings'
import SalonDetails from '../Customer/Salon/Salon Details/SalonDetails'
import Home from '../Customer/Home/Home'
import NotFound from '../PageNotFound/NotFound'
import PaymentSuccess from '../Customer/Payment/PaymentSuccess'

const CustomerRoutes = () => {
  return (
    <div className='pb-20'>
        <Navbar/>
        <Routes>
        <Route path='/' element={<Home/>}/>
        <Route path='/notifications' element={<Notification/>}/>
        <Route path='/bookings' element={<Bookings/>}/>
        <Route path='/salon/:id' element={<SalonDetails/>}/>
        <Route path='/payment-success/:id' element={<PaymentSuccess/>}/>
        <Route path='*' element={<NotFound/>}/>
      </Routes>
    </div>
  )
}

export default CustomerRoutes