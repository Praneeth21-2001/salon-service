import React, { useEffect } from 'react'
import { useDispatch, useSelector } from 'react-redux';
import { useParams } from 'react-router-dom';
import { fetchSalonById } from '../../../Redux/Salon/action';
import { getCategoriesBySalon } from '../../../Redux/Category/action';

const SalonDetail = () => {
  const { id } = useParams();
  const dispatch = useDispatch();
  const { salon } = useSelector(store => store);
  
  // ✅ YOUR PERFECT useEffect
  useEffect(() => {
    if (id) {
      dispatch(fetchSalonById(id));
      dispatch(getCategoriesBySalon({
        jwt: localStorage.getItem("jwt"),
        salonId: id,
      }));
    }
  }, [id, dispatch]); // ✅ Added dispatch

  // ✅ MY SAFETY: Safe image access
  const safeImages = salon.salon?.images || [];
  
  return (
    <div className='space-y-5 mb-20'>
      <section className='grid grid-cols-2 gap-3'>
        <div className='col-span-2'>
          <img 
            className='w-full rounded-md h-[15rem] object-cover' 
            src={safeImages[0] || '/api/placeholder/600/300'} 
            alt="Salon main view"
          />
        </div>
        <div className='col-span-1'>
          <img 
            className='w-full rounded-md h-[15rem] object-cover' 
            src={safeImages[1] || '/api/placeholder/300/300'} 
            alt="Salon gallery"
          />
        </div>
        <div className='col-span-1'>
          <img 
            className='w-full rounded-md h-[15rem] object-cover' 
            src={safeImages[2] || '/api/placeholder/300/300'} 
            alt="Salon gallery"
          />
        </div>
      </section>
      
      <section className='space-y-3 p-4 bg-white rounded-lg shadow-sm border'>
        <h1 className='font-bold text-3xl text-gray-800'>
          {salon.salon?.name || 'Loading salon...'}
        </h1>
        <p className='text-gray-600 text-lg'>{salon.salon?.address || 'Address loading...'}</p>
        <p className='text-lg'>
          <strong>Timing:</strong> 
          {salon.salon?.openTime || '?'} - {salon.salon?.closeTime || '?'}
        </p>
      </section>
    </div>
  )
}

export default SalonDetail
