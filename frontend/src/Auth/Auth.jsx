import React from 'react'
import { useLocation, useNavigate } from 'react-router-dom'
import SignupForm from './SignupForm';
import LoginForm from './LoginForm';
import { Button } from '@mui/material';

const Auth = () => {
  const location = useLocation();
  const navigate = useNavigate();
  
  return (
    <div className='flex justify-center items-center h-[95vh]'>
      <div className='shadow-lg p-5'>
        {location.pathname === "/register" ? (  // ✅ Strict ===
          <>
            <SignupForm/>
            <div className='text-center pt-5'>
              Already Have an Account 
              <Button onClick={() => navigate("/login")}>Login</Button>
            </div>
          </>
        ) : (
          <>
            <LoginForm/>
            <div className='text-center pt-5'>
              Don't Have an Account 
              <Button onClick={() => navigate("/register")}>Signup</Button>
            </div>
          </>
        )}
      </div>
    </div>
  )
}

export default Auth
