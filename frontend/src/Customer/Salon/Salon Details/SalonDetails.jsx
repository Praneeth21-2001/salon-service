import React, { useEffect, useState } from 'react'
import SalonDetail from './SalonDetail'
import { Button, Divider } from '@mui/material'
import SalonServiceDetails from './SalonServiceDetails'
import Review from '../../Review/Review'
import CreateReviewForm from '../../Review/CreateReviewForm'
import { useParams } from 'react-router-dom'
import { useDispatch } from 'react-redux'
import { fetchSalonById } from '../../../Redux/Salon/action'

const tabs = [
  { name: "All Services" },
  { name: "Reviews" },
  { name: "Create Review" }
]

const SalonDetails = () => {
  // use index for active tab
  const [activeTab, setActiveTab] = useState(0)

  const handleActiveTab = (index) => () => setActiveTab(index)

  

  


  return (
    <div className='px-5 lg:px-20'>
      <SalonDetail />
      <div className='space-y-4'>
        <div className='flex gap-2'>
          {tabs.map((tab, index) => (
            <Button
              key={tab.name}
              onClick={handleActiveTab(index)}
              variant={index === activeTab ? "contained" : "outlined"}
            >
              {tab.name}
            </Button>
          ))}
        </div>
        <Divider />
      </div>

      {/* Tab content based on index */}
      <div className='mt-4'>
        {activeTab === 0 && (
          <div>
            <SalonServiceDetails/>
          </div>
        )}

        {activeTab === 1 && (
          <div>
            <Review/>
          </div>
        )}

        {activeTab === 2 && (
          <div className='flex justify-center'>
            <CreateReviewForm/>
          </div>
          
        )}
      </div>
    </div>
  )
}

export default SalonDetails
