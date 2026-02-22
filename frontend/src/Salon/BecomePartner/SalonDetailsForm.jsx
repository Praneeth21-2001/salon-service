import { AddPhotoAlternate, Close } from '@mui/icons-material'
import { CircularProgress, IconButton } from '@mui/material'
import Container from '@mui/material/Container'
import TextField from '@mui/material/TextField'
import Typography from '@mui/material/Typography'
import React, { useState } from 'react'
import { uploadToCloudnary } from '../../util/uploadToCloudnary';
import { LocalizationProvider } from '@mui/x-date-pickers/LocalizationProvider'
import { AdapterDayjs } from '@mui/x-date-pickers/AdapterDayjs';
import { TimePicker } from '@mui/x-date-pickers/TimePicker';
import dayjs from 'dayjs';

const SalonDetailsForm = ({ formik }) => {
  const [uploadImage, setUploadImage] = useState(false);

  const handleImageChange = async (event) => {
    const file = event.target.files[0]
    setUploadImage(true)
    const image = await uploadToCloudnary(file);
    formik.setFieldValue("salonDetails.images", [...formik.values.salonDetails.images, image]);
    setUploadImage(false)
  }

  const handleRemoveImage = (index) => () => {
    const updatedImages = [...formik.values.salonDetails.images]
    updatedImages.splice(index, 1)
    formik.setFieldValue("salonDetails.images", updatedImages)
  }

  return (
    <Container component="main">
      <div className='space-y-5'>
        <Typography className='text-center' variant='h5'>
          Salon Details
        </Typography>
        <form className='space-y-5' onSubmit={formik.handleSubmit}>
          <div className='flex gap-4 flex-wrap'>
            {formik.values.salonDetails.images.map((image, index) =>
              <div className='relative border' key={index}>
                <img className='w-24 h-24 object-cover' src={image} alt="" />
                <IconButton 
                  onClick={handleRemoveImage(index)} 
                  className='' 
                  color='error' 
                  size='small' 
                  sx={{ position: "absolute", top: 0, right: 0 }}
                >
                  <Close sx={{ fontSize: "1rem" }} />
                </IconButton>
              </div>
            )}
            <label className='relative w-24 h-24' htmlFor='fileInput'>
              <span className='w-full h-full cursor-pointer flex items-center justify-center p-3 border rounded-md border-gray-400 relative z-0'>
                <AddPhotoAlternate className='text-gray-700' />
                {uploadImage && (
                  <div className='absolute inset-0 flex justify-center items-center bg-black bg-opacity-50 rounded-md z-10'>
                    <CircularProgress size={24} />
                  </div>
                )}
              </span>
              <input 
                type='file' 
                accept='image/*' 
                id='fileInput' 
                style={{ display: "none" }} 
                onChange={handleImageChange} 
              />
            </label>
          </div>
          
          <TextField
            variant='outlined'
            fullWidth
            name='salonDetails.name'
            id='Salon Name'
            label="Salon Name"
            onChange={formik.handleChange}
            value={formik.values.salonDetails.name}
            required
          />
          
          <LocalizationProvider dateAdapter={AdapterDayjs}>
            <TimePicker
              sx={{ width: "100%" }}
              value={formik.values.salonDetails.openTime}
              onChange={(value) => {
                if (value) {
                  const dayJsValue = dayjs(value);
                  formik.setFieldValue("salonDetails.openTime", dayJsValue);
                  console.log("Open Time:", dayJsValue);
                }
              }}
              label="Select Open Time"
            />
          </LocalizationProvider>
          
          <LocalizationProvider dateAdapter={AdapterDayjs}>
            <TimePicker
              sx={{ width: "100%" }}
              value={formik.values.salonDetails.closeTime}
              onChange={(value) => {
                if (value) {
                  const dayJsValue = dayjs(value);
                  formik.setFieldValue("salonDetails.closeTime", dayJsValue);
                  console.log("Close Time:", dayJsValue);
                }
              }}
              label="Select Close Time"
            />
          </LocalizationProvider>
        </form>
      </div>
    </Container>
  )
}

export default SalonDetailsForm