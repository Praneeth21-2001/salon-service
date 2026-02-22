import Button from '@mui/material/Button'
import Container from '@mui/material/Container'
import TextField from '@mui/material/TextField'
import Typography from '@mui/material/Typography'
import { useFormik } from 'formik'
import React from 'react'
import { useDispatch } from 'react-redux'
import { loginUser } from '../Redux/Auth/action'
import { useNavigate } from 'react-router-dom'

const LoginForm = () => {
  const dispatch = useDispatch();
  const navigate = useNavigate();

  const formik = useFormik({
    initialValues: {
      email: "",
      password: "",
    },
    onSubmit: (values) => {
      console.log("📤 SUbmitting", values);
      // ✅ CRITICAL FIX: userData not data
      dispatch(loginUser({ userData: values, navigate }));
    }
  });

  return (
    <Container component={"main"} maxWidth="xs">
      <div className='space-y-5'>
        <Typography className='text-center' variant='h5'>
          Login
        </Typography>
        <form className='space-y-5' onSubmit={formik.handleSubmit}>
          <TextField
            variant='outlined'
            fullWidth
            name='email'
            id='email'
            label="Email Address"
            type="email"  // ✅ Added type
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
            Login
          </Button>
        </form>
      </div>
    </Container>
  );
};

export default LoginForm;
