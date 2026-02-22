import React, { useEffect } from 'react'
import SalonCard from './SalonCard'
import { fetchSalon } from '../../Redux/Salon/action';
import { useDispatch, useSelector } from 'react-redux';

const SalonList = () => {
  const dispatch = useDispatch();
  const {auth,salon} = useSelector(store=>store)

  useEffect(()=>{
    dispatch(fetchSalon())
  },[auth.jwt])
  return (
    <div className='flex gap-5 flex-wrap'>
        {salon.salons.map((item)=><SalonCard item={item}/>)}
    </div>
  )
}

export default SalonList