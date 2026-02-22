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
import { fetchEarnings } from '../../../Redux/Chart/action';
import CircularProgress from '@mui/material/CircularProgress';
import Backdrop from '@mui/material/Backdrop';

const EarningChart = () => {
    const dispatch = useDispatch();
    const { chart } = useSelector((store) => store);

    useEffect(() => {
        dispatch(fetchEarnings(localStorage.getItem("jwt")));
    }, [dispatch]);

    if (chart.earnings?.loading) {
        return (
            <Backdrop open={true}>
                <CircularProgress color="inherit"/>
            </Backdrop>
        );
    }

    const safeData = chart.earnings?.data || [];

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
                    <XAxis dataKey="name" />
                    <YAxis />
                    <Tooltip />
                    <Legend />
                    <Line 
                        type="monotone" 
                        dataKey="revenue"
                        stroke="#10b981" 
                        name="Revenue" 
                        strokeWidth={3}
                        activeDot={{ r: 8 }}
                    />
                </LineChart>
            </ResponsiveContainer>
        </div>
    )
}

export default EarningChart
