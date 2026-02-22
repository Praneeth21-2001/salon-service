import React, { useEffect } from 'react'
import ReviewCard from './ReviewCard'
import { Divider } from '@mui/material'
import RatingCard from './RatingCard'
import { useParams } from 'react-router-dom'
import { fetchReviews } from '../../Redux/Review/action'
import { useDispatch, useSelector } from 'react-redux'

const Review = () => {
  const dispatch = useDispatch();
  const { review } = useSelector((store) => store);
  const { id } = useParams();

  useEffect(() => {
    dispatch(fetchReviews({
      salonId: id,
      jwt: localStorage.getItem("jwt"),
    }));
  }, [id, dispatch]);

  if (review.loading) {
    return <div className='pt-10'>Loading reviews...</div>;
  }

  return (
    <div className='pt-10 flex flex-col lg:flex-row gap-20 px-5 md:px-10'>
      <section className='w-full md:w-1/2 lg:w-[40%] space-y-2'>
        <h1 className='font-semibold text-lg pb-4'>Review & Rating</h1>
        <RatingCard/>
      </section>
      
      <section className='w-full md:w-1/2 lg:w-[60%]'>
        <div className='mt-10'>
          {review.reviews?.length > 0 ? (
            <div className='space-y-5'>
              {review.reviews.map((item) => (
                <div key={item.id} className='space-y-4'>
                  <ReviewCard item={item} />
                  <Divider />
                </div>
              ))}
            </div>
          ) : (
            <p className='text-gray-500 text-center py-10'>No reviews yet. Be the first to review!</p>
          )}
        </div>
      </section>
    </div>
  )
}

export default Review
