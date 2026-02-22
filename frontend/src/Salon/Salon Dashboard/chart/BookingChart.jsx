import React, { useEffect } from 'react'
import { useDispatch, useSelector } from 'react-redux';
import { 
  CartesianGrid, 
  Legend, 
  Line, 
  LineChart, 
  ResponsiveContainer, 
  Tooltip, 
  XAxis, 
  YAxis 
} from 'recharts'
import { fetchBookings } from '../../../Redux/Chart/action';
import Backdrop from '@mui/material/Backdrop';
import CircularProgress from '@mui/material/CircularProgress';

const BookingChart = () => {
    const dispatch = useDispatch();
    const { chart } = useSelector((store) => store);

    useEffect(() => {
        dispatch(fetchBookings(localStorage.getItem("jwt")));
    }, [dispatch]);

    if (chart.bookings?.loading) {
        return (
            <Backdrop open={true}>
                <CircularProgress color="inherit"/>
            </Backdrop>
        );
    }

    const safeData = chart.bookings?.data || [];

    return (
        <div style={{ width: '100%', height: 400, padding: '20px' }}>
            <ResponsiveContainer width="100%" height={350}>
                <LineChart
                    data={safeData}
                    margin={{
                        top: 5,
                        right: 30,
                        left: 0,
                        bottom: 5,
                    }}
                >
                    <XAxis dataKey="daily" />
                    <YAxis />
                    <Tooltip />
                    <Legend />
                    <Line 
                        type="monotone" 
                        dataKey="revenue"
                        stroke="#10b981" 
                        name="Booking" 
                        strokeWidth={3}
                        activeDot={{ r: 8 }}
                    />
                </LineChart>
            </ResponsiveContainer>
        </div>
    )
}

export default BookingChart
