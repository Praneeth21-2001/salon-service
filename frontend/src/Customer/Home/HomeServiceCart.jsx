import React from 'react'

const HomeServiceCart = ({item}) => {
  return (
    <div className='flex justify-center items-center flex-col gap-4 rounded-lg p-5 bg-slate-100 w-32 h-48 hover:shadow-lg transition-shadow cursor-pointer group'>
      <img 
        className='w-20 h-20 rounded-full object-cover group-hover:scale-105 transition-transform' 
        src={item.image} 
        alt={item.name}
      />
      <h3 className='text-center font-medium text-gray-800'>{item.name}</h3>
    </div>
  )
}

export default HomeServiceCart
