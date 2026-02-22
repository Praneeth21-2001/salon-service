import {
  CREATE_BOOKING_REQUEST,
  CREATE_BOOKING_SUCCESS,
  CREATE_BOOKING_FAILURE,
  FETCH_CUSTOMER_BOOKINGS_REQUEST,
  FETCH_CUSTOMER_BOOKINGS_SUCCESS,
  FETCH_CUSTOMER_BOOKINGS_FAILURE,
  FETCH_SALON_BOOKINGS_REQUEST,
  FETCH_SALON_BOOKINGS_SUCCESS,
  FETCH_SALON_BOOKINGS_FAILURE,
  FETCH_BOOKING_BY_ID_REQUEST,
  FETCH_BOOKING_BY_ID_SUCCESS,
  FETCH_BOOKING_BY_ID_FAILURE,
  UPDATE_BOOKING_STATUS_REQUEST,
  UPDATE_BOOKING_STATUS_SUCCESS,
  UPDATE_BOOKING_STATUS_FAILURE,
  GET_SALON_REPORT_REQUEST,
  GET_SALON_REPORT_SUCCESS,
  GET_SALON_REPORT_FAILURE,
} from "./actionTypes";
import api from "../../config/api";

const API_BASE_URL = "/api/bookings";

export const createBooking =
  ({ jwt, salonId, bookingData }) =>
  async (dispatch) => {
    dispatch({ type: CREATE_BOOKING_REQUEST });

    try {
      const { data } = await api.post(API_BASE_URL, bookingData, {

        headers: {
          Authorization: `Bearer ${jwt}`,
        },
        params: {
          salonId,
          paymentMethod: "RAZORPAY",
        },
        
      });
      console.log("create booking", data);
      window.location.href = data.payment_link_url;
      

      dispatch({ type: CREATE_BOOKING_SUCCESS, payload: data });
    } catch (error) {
      console.log("create Booking error:", error);
      dispatch({ type: CREATE_BOOKING_FAILURE, payload: error.message });
    }
  };

export const fetchCustomerBookings = (jwt) => async (dispatch) => {
  dispatch({ type: FETCH_CUSTOMER_BOOKINGS_REQUEST });

  try {
    const { data } = await api.get(`${API_BASE_URL}/customer`, {
      headers: {
        Authorization: `Bearer ${jwt}`,
      },
    });

    console.log("customer bookings:", data);
    dispatch({ type: FETCH_CUSTOMER_BOOKINGS_SUCCESS, payload: data.data });
  } catch (error) {
    console.log("error:", error);
    dispatch({ type: FETCH_CUSTOMER_BOOKINGS_FAILURE, payload: error.message });
  }
};

export const fetchSalonBookings =
  ({ jwt }) =>
  async (dispatch) => {
    dispatch({ type: FETCH_SALON_BOOKINGS_REQUEST });

    try {
      const { data } = await api.get(`${API_BASE_URL}/salon`, {
        headers: {
          Authorization: `Bearer ${jwt}`,
        },
      });

      console.log("salon bookings:", data);
      dispatch({ type: FETCH_SALON_BOOKINGS_SUCCESS, payload: data });
    } catch (error) {
      console.log("fetch salon bookings error:", error);
      dispatch({ type: FETCH_SALON_BOOKINGS_FAILURE, payload: error.message });
    }
  };

export const fetchBookingById = (bookingId) => async (dispatch) => {
  dispatch({ type: FETCH_BOOKING_BY_ID_REQUEST });

  try {
    const { data } = await api.get(`${API_BASE_URL}/${bookingId}`);
    dispatch({ type: FETCH_BOOKING_BY_ID_SUCCESS, payload: data });
  } catch (error) {
    dispatch({ type: FETCH_BOOKING_BY_ID_FAILURE, payload: error.message });
  }
};

export const updateBookingStatus =
  ({ bookingId, status, jwt }) =>
  async (dispatch) => {
    dispatch({ type: UPDATE_BOOKING_STATUS_REQUEST });

    try {
      const { data } = await api.put(
        `${API_BASE_URL}/${bookingId}/status`,
        null,
        {
          params: { status },
          headers: {
            Authorization: `Bearer ${jwt}`,
          },
        }
      );

      console.log("status:", data);
      dispatch({ type: UPDATE_BOOKING_STATUS_SUCCESS, payload: data });
    } catch (error) {
      console.log("update booking status error:", error);
      dispatch({ type: UPDATE_BOOKING_STATUS_FAILURE, payload: error.message });
    }
  };

export const getSalonReport = (jwt) => async (dispatch) => {
  dispatch({ type: GET_SALON_REPORT_REQUEST });

  try {
    const response = await api.get("/api/bookings/report", {
      headers: {
        Authorization: `Bearer ${jwt}`,
      },
    });

    console.log("bookings report:", response.data);
    dispatch({
      type: GET_SALON_REPORT_SUCCESS,
      payload: response.data,
    });
  } catch (error) {
    console.log("error:", error);
    dispatch({
      type: GET_SALON_REPORT_FAILURE,
      payload: error.response?.data || error.message,
    });
  }
};
