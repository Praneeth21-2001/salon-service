import { PROCESS_PAYMENT_FAILURE, PROCESS_PAYMENT_REQUEST, PROCESS_PAYMENT_SUCCESS } from "./actionTypes";
import api from "../../config/api";

export const paymentSuccessAction = ({paymentId,paymentLinkId, jwt}) =>
    async(dispatch)=> {
  dispatch({ type: PROCESS_PAYMENT_REQUEST });

  try {
    const response = await api.patch("/api/payments/proceed", null, {
      headers: { Authorization: `Bearer ${jwt}` },
      params:{paymentId,paymentLinkId},
    });

    dispatch({
      type: PROCESS_PAYMENT_SUCCESS,
      payload:response.data,
        
    });
    console.log("Payment success", response.data);
  } catch (error) {
    console.log("Payment failed", error);
    dispatch({
      type: PROCESS_PAYMENT_FAILURE,
      payload: error.response? error.response.data : error.message,
    });
  }
};
