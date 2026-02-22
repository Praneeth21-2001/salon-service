import React from 'react'
import { Route, Routes } from 'react-router-dom'
import ServiceTables from '../Salon/Services/ServiceTable'
import CreateServicesForm from '../Salon/Services/CreateServicesForm'
import BookingTables from '../Salon/Booking/BookingTable'
import Category from '../Salon/Category/Category'
import TransactionTable from '../Salon/Transaction/TransactionTable'
import Notification from '../Customer/Notification/Notification'
import Payment from '../Salon/Payment/Payment'
import Profile from '../Salon/Profile/Profile'
import HomePage from '../Salon/Salon Dashboard/HomePage'

const SalonRoutes = () => {
  return (
    <Routes>
            <Route path='/' element={<HomePage/>}/>
            <Route path='/services' element={<ServiceTables/>}/>
            <Route path='/add-services' element={<CreateServicesForm/>}/>
            <Route path='/bookings' element={<BookingTables/>}/>
            <Route path='/category' element={<Category/>}/>
            <Route path='/transaction' element={<TransactionTable/>}/>
            <Route path='/notifications' element={<Notification/>}/>
            <Route path='/payment' element={<Payment/>}/>
            <Route path='/account' element={<Profile/>}/>
          </Routes>
  )
}

export default SalonRoutes