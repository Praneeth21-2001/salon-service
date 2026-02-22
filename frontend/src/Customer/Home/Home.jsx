import React from 'react'
import Banner from './Banner'
import HomeServiceCart from './HomeServiceCart'
import { services } from '../../Data/services'
import SalonList from '../Salon/SalonList'

const Home = () => {
  return (
    <div className='space-y-20'>
        <section>
            <Banner/>
        </section>
        <section className='space-y-10 lg:space-y-0 lg:flex items-center gap-5 px-20'>
          <div className='w-full lg:w-1/2'>
            <h1 className='text-2xl font-semibold pb-9'>What are you looking for, Bestie?</h1>
            <div className='flex flex-wrap justify-center items-center gap-5'>
              {
                services.map((item)=><HomeServiceCart key={item.id} item={item}/>)
              }
            </div>
          
          </div>
          <div className='w-full lg:w-1/2 border grid gap-3 grid-cols-2 grid-rows-12 h-[45vh] md:h-[90vh]'>
            <div className='row-span-7'>
              <img className='h-full w-full rounded-md' src="https://serviceninjas.in/wp-content/uploads/2021/07/Screenshot-2021-07-03-at-1.54.37-PM.png" alt="" />

            </div>
            <div className='row-span-5'>
              <img className='h-full w-full rounded-md' src="https://www.shutterstock.com/image-photo/client-satisfaction-cheerful-woman-short-260nw-2317963787.jpg" alt="" />

            </div>
            <div className='row-span-7'>
              <img className='h-full w-full rounded-md' src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQwRH3U2ROREqCyfdQMYRMP5ne4JT2IFKPnhg&s" alt="" />

            </div>
            <div className='row-span-5'>
              <img className='h-full w-full rounded-md' src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSL7uw-K63FSnvTLaUFt_Uq4deLjY6NsnS9gw&s" alt="" />

            </div>

            </div>
        </section>
        <section className='px-20'>
          <h1 className='text-3xl font-bold pb-10'>Book Your Favorite Salon</h1>
          <SalonList/>

        </section>
    </div>
  )
}

export default Home