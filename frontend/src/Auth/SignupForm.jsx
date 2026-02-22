import Button from '@mui/material/Button'
import Container from '@mui/material/Container'
import TextField from '@mui/material/TextField'
import Typography from '@mui/material/Typography'
import { useFormik } from 'formik'
import React from 'react'
import { useDispatch } from 'react-redux'
import { useNavigate } from 'react-router-dom'
import { registerUser } from '../Redux/Auth/action'

const SignupForm = () => {
  const dispatch = useDispatch();
  const navigate = useNavigate();

  const formik = useFormik({
    initialValues: {
      fullName: "",
      email: "",
      password: "",
      role: "CUSTOMER"
    },
    onSubmit: (values) => {
      console.log("📤 SUbmitting", values);
      
      // Generate username from fullName
      values.username = values.fullName.toLowerCase().replace(/ /g, '');
      console.log("👤 Username generated:", values.username);
      
      // ✅ PERFECT CALL - passes {userData, navigate}
      dispatch(registerUser({ userData: values, navigate }));
    }
  });

  return (
    <Container component={"main"} maxWidth="xs">
      <div className='space-y-5'>
        <Typography className='text-center' variant='h5'>
          Signup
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
          <Button 
            sx={{ py: "0.8rem" }}  // ✅ Fixed spacing
            fullWidth 
            variant='contained' 
            type='submit'
          >
            Signup
          </Button>
        </form>
      </div>
    </Container>
  );
};

export default SignupForm;
