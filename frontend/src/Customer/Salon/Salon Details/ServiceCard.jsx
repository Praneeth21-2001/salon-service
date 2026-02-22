import { FiberManualRecord, AddShoppingCart } from '@mui/icons-material'
import { Button } from '@mui/material'
import React from 'react'

const ServiceCard = ({ item, onSelect, onRemove }) => {
  return (
    <div className='w-full bg-white p-6 rounded-xl shadow-sm hover:shadow-lg transition-all border'>
      <div className='flex items-start justify-between gap-5'>
        <div className='space-y-2 flex-1'>
          <h1 className='text-xl font-bold text-gray-800'>{item.name}</h1>
          <p className='text-gray-500 text-sm leading-relaxed'>{item.description}</p>
          <div className='flex items-center gap-2 text-sm'>
            <span className='font-semibold text-lg text-green-600'>₹{item.price}</span>
            <FiberManualRecord sx={{ fontSize: "8px", color: "gray" }} />
            <span className='text-gray-500'>{item.duration} mins</span>
          </div>
        </div>
        <div className='flex flex-col gap-3 items-end'>
          <img 
            className='w-28 h-28 object-cover rounded-lg shadow-md' 
            src={item.image || '/api/placeholder/112/112'} 
            alt={item.name}
          />
          <Button 
            onClick={()=>onSelect(item)}
            fullWidth 
            variant='outlined' 
            size='small'
            startIcon={<AddShoppingCart />}
            sx={{ py: 0.8 }}
          >
            Add
          </Button>
        </div>
      </div>
    </div>
  )
}

export default ServiceCard
