import { Box, Grid, LinearProgress, Rating } from '@mui/material'
import React from 'react'

const RatingCard = () => {
  const ratings = [
    { label: 'Excellent', value: 40, color: 'success', count: 12999 },
    { label: 'Very Good', value: 50, color: 'success', count: 10997 },
    { label: 'Good', value: 40, color: 'warning', count: 8999 },
    { label: 'Average', value: 30, color: 'warning', count: 4999 },
    { label: 'Poor', value: 15, color: 'error', count: 1999 }
  ];

  return (
    <div className='border p-5 rounded-md bg-white shadow-sm'>
      <div className='flex items-center space-x-3 pb-10'>
        <Rating 
          readOnly
          value={4.5}
          precision={0.5}
        />
        <p className='opacity-60'>(4,999)</p>
      </div>
      
      <Box>
        {ratings.map(({ label, value, color, count }) => (
          <Grid key={label} container alignItems="center" sx={{ mb: 1.5 }}>
            <Grid item xs={3}>
              <p className='font-medium'>{label}</p>
            </Grid>
            <Grid item xs={7}>
              <LinearProgress 
                sx={{ height: 8, borderRadius: 4 }}
                variant='determinate' 
                value={value} 
                color={color}
              />
            </Grid>
            <Grid item xs={2}>
              <p className='opacity-50 text-sm text-right'>{count}</p>
            </Grid>
          </Grid>
        ))}
      </Box>
    </div>
  )
}

export default RatingCard
