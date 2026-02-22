import React, { useEffect, useState } from 'react';
import CategoryCard from './CategoryCard';
import ServiceCard from './ServiceCard';
import { Button, Divider, Modal } from '@mui/material';
import { RemoveShoppingCart, ShoppingCart } from '@mui/icons-material';
import SelectedServiceList from './SelectedServiceList';
import { useParams } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { fetchServicesBySalon } from '../../../Redux/Salon Services/action';  // ✅ Correct path
import { createBooking } from '../../../Redux/Booking/action';
import { LocalizationProvider } from '@mui/x-date-pickers/LocalizationProvider';
import { AdapterDayjs } from '@mui/x-date-pickers/AdapterDayjs';
import { DateTimePicker } from '@mui/x-date-pickers/DateTimePicker';


// const style = {
//   position: 'absolute',
//   top: '50%',
//   left: '50%',
//   transform: 'translate(-50%, -50%)',
//   width: 400,
//   bgcolor: 'background.paper',
//   border: '2px solid #000',
//   boxShadow: 24,
//   p: 4,
// };


const SalonServiceDetails = () => {
  const [selectedCategory, setSelectedCategory] = useState(null);
  const [open,setOpen] = useState(false)
  const [bookingData,setBookingData] = useState({
    services:[],
    time:null
  })
  const { id } = useParams();
  const dispatch = useDispatch();
  
  // ✅ FIXED SELECTORS
  const { services, loading, error } = useSelector(store => store.service);
  const categories = useSelector(store => store.category?.categories || []);

  console.log('🔍 fetchServicesBySalon:', fetchServicesBySalon);
  const testAction = fetchServicesBySalon({salonId:'test',jwt:'test',categoryId:null});
  console.log('🔍 Test action result:', testAction({dispatch: () => {}}));

  const handleCategoryClick = (category) => () => {
    setSelectedCategory(category.id);
  };

  const handleSelectService = (service)=>{
    setBookingData((prevState)=>({
      ...prevState,
      services: [prevState.services, service],
    }))
  }

  const handleRemoveService=(id)=>{
    
    setBookingData((prevState)=>({
      ...prevState,
      services: prevState.services.filter((service)=>service.id !== id),
    }))

    
  }

  // ✅ FIXED useEffect - No infinite loop
  useEffect(() => {
    dispatch(fetchServicesBySalon({
      salonId: id,
      jwt: localStorage.getItem('jwt'),
      categoryId: null,  // Load all services first
    }));
  }, [id, dispatch]);

  const handleModalClose=()=>setOpen(false);
  const handleOpenModal=()=>setOpen(true);

  

  useEffect(() => {
    if (selectedCategory) {
      dispatch(fetchServicesBySalon({
        salonId: id,
        jwt: localStorage.getItem('jwt'),
        categoryId: selectedCategory,
      }));
    }
  }, [selectedCategory, id, dispatch]);

  const handleBooking=()=>{
    const serviceIds = bookingData.services.map((service)=>service.id);
    dispatch(createBooking({
      jwt:localStorage.getItem("jwt"),
      salonId:id,
      bookingData:{serviceIds,startTime:bookingData.time},
    }))

  }

  

  return (
    <div className='lg:flex gap-5 h-[90vh] mt-10'>
      {/* Categories */}
      <section className='space-y-5 border-r lg:w-[25%] pr-5'>
        {categories.map((item) => (
          <CategoryCard
            key={item.id}
            selectedCategory={selectedCategory}
            item={item}
            handleCategoryClick={handleCategoryClick(item)}
          />
        ))}
      </section>
      
      {/* Services */}
      <section className='space-y-2 lg:w-[50%] px-5 lg:px-20 overflow-y-auto'>
        {loading ? (
          <div>Loading services...</div>
        ) : error ? (
          <div>Error: {error}</div>
        ) : services?.length > 0 ? (
          services.map((item) => (
            <div key={item.id} className='space-y-4'>
              <ServiceCard onSelect={handleSelectService} onRemove={handleRemoveService} item={item} />
              <Divider />
            </div>
          ))
        ) : (
          <div>No services available</div>
        )}
      </section>
      
      {/* Cart */}
      <section className='lg:w-[25%]'>
        <div className='border rounded-md p-5'>
          {true ? (
            <div>
              <div className='flex items-center gap-2'>
                <ShoppingCart sx={{fontSize:"30px", color:"green"}} />
                <h1 className='font-thin text-sm'>Selected Services</h1>
              </div>
              <SelectedServiceList selectedServices={bookingData.services} onRemove={handleRemoveService}/>
              <Button onClick={handleOpenModal} sx={{py:".7rem"}} fullWidth variant='contained'>
                Book Now
              </Button>
            </div>
          ) : (
            <div className='flex flex-col gap-3 items-center justify-center'>
              <RemoveShoppingCart sx={{fontSize:"30px", color:"green"}} />
              <h1>Not Selected</h1>
            </div>
          )}
        </div>
      </section>
      <Modal open={open}
      onClose={handleModalClose}>
      aria-labelledby="modal-modal-title"
      aria-describedby="modal-modal-description"
        <div className='absolute top-1/2 left-1/2 transform -translate-x-1/2
        -translate-y-1/2 w-[300px] lg:w-[600px] bg-secondary-color shadow-lg lg:flex gap-5 p-4'>
          <div className='w-[50%] border-r pr-5'>
            <h1 className='text-xl font-semibold'>Time Slot Not Available</h1>

          </div>
          <div className='space-y-5'>
          <SelectedServiceList
          onRemove={handleRemoveService}
          selectedServices={bookingData.services}/>

          <LocalizationProvider fullWidth dateAdapter={AdapterDayjs}>
            <DateTimePicker
            sx={{width:"100%"}}
            fullWidth
            onChange={(value)=>{
              if(value){
                const localDate = value.format("YYYY-MM-DDTHH:mm:ss");
                setBookingData((prevState)=>({
                  ...prevState,
                  time: localDate,
                }))
              }
            }}
            label="Select Time Slot"/>
          </LocalizationProvider>
        </div>
        <Button fullWidth variant='outlined' onClick={handleBooking}>
          Book
        </Button>

        </div>
        

      </Modal>
    </div>
  );
};

export default SalonServiceDetails;
