import { Box, Button, InputLabel, Rating, TextField, Alert, CircularProgress } from '@mui/material'
import { useFormik } from 'formik'
import React from 'react'
import { createReview } from '../../Redux/Review/action';
import { useParams } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';

const CreateReviewForm = () => {
  const dispatch = useDispatch();
  const { review } = useSelector((store) => store);
  const { id } = useParams();

  const formik = useFormik({
    initialValues: {
      reviewText: "",
      rating: 0
    },
    onSubmit: (values) => {
      dispatch(createReview({
        salonId: id,
        jwt: localStorage.getItem("jwt"),
        reviewData: values
      }));
      formik.resetForm();  // ✅ Auto clear
    },
  });

  return (
    <Box 
      component="form"
      onSubmit={formik.handleSubmit}
      sx={{ mt: 3 }}
      className='space-y-5 w-full lg:w-1/2'
    >
      <TextField
        fullWidth
        id='reviewText'
        name='reviewText'
        label='Review'
        variant='outlined'
        multiline
        rows={4}
        value={formik.values.reviewText}
        onChange={formik.handleChange}
        placeholder="Share your experience..."
      />

      <div className='space-y-2'>
        <InputLabel>Rating</InputLabel>
        <Rating
          id='rating'
          name='rating'
          value={formik.values.rating}
          onChange={(event, newValue) => formik.setFieldValue("rating", newValue)}
          precision={0.5}
        />
      </div>

      <Button 
        variant='contained' 
        color='primary' 
        type='submit'
        disabled={review.loading}
        startIcon={review.loading ? <CircularProgress size={20} /> : null}
      >
        {review.loading ? 'Submitting...' : 'Submit Review'}
      </Button>

      {review.error && (
        <Alert severity="error" onClose={() => {}}>
          {review.error}
        </Alert>
      )}
    </Box>
  )
}

export default CreateReviewForm
