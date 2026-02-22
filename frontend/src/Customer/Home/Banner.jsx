import React from 'react'

const Banner = () => {
  return (
    <div className='w-full relative h-[80vh]'>  
      <video
        className='w-full h-full object-cover'
        muted
        autoPlay
        loop  
        playsInline  
        src='https://booksy-public.s3.amazonaws.com/horizontal_.webm'
      />
      <div className='textpart absolute flex flex-col items-center justify-center inset-0 text-white z-20 space-y-3 px-5'>
        <h1 className='text-5xl font-bold'>Be Your Self</h1>
        <p className='text-slate-400 text-2xl text-center font-semibold'>Discover and Book Beauty, Wellness Near You</p>
        <input 
          className='border-none bg-white rounded-md py-4 w-[15rem] md:w-[33rem] outline-none text-black px-5 shadow-lg'
          type="text" 
          placeholder='Search Salon Service.........'
          aria-label="Search salons and services"  // ✅ Accessibility
        />
      </div>
    </div>
  )
}

export default Banner
