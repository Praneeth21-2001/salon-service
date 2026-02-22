import Button from '@mui/material/Button'
import Container from '@mui/material/Container'
import TextField from '@mui/material/TextField'
import Typography from '@mui/material/Typography'
import React from 'react'

const OwnerDetailsForm = ({formik}) => {
  return (
    <Container component={"main"}>
      <div className='space-y-5'>
        <Typography className='text-center' variant='h5'>
          Owner Details
        </Typography>
        <form className='space-y-5' onSubmit={formik.handleSubmit}>
          <TextField
            variant='outlined'
            fullWidth
            name='fullName'
            id='fullName'
            label="Full Name"
            onChange={formik.handleChange}
            value={formik.values.fullName}
            required
          />
          <TextField
            variant='outlined'
            fullWidth
            name='email'
            id='email'
            label="Email Address"
            type="email"
            onChange={formik.handleChange}
            value={formik.values.email}
            required
          />
          <TextField
            variant='outlined'
            fullWidth
            name='password'
            id='password'
            label="Password"
            type='password'
            onChange={formik.handleChange}
            value={formik.values.password}
            required
          />
        </form>
      </div>
    </Container>
  )
}

export default OwnerDetailsForm