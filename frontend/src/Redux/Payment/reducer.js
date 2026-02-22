import { PROCESS_PAYMENT_FAILURE, PROCESS_PAYMENT_REQUEST, PROCESS_PAYMENT_SUCCESS } from "./actionTypes";

const initialState = {
  loading: false,
  success: null,
  error: null,
};

const processedPaymentReducer = (state = initialState, action) => {
  switch (action.type) {
    case PROCESS_PAYMENT_REQUEST:
      return {
        ...state,
        loading: true,
        success: null,
        error: null,
      };

    case PROCESS_PAYMENT_SUCCESS:
      return {
        ...state,
        loading: false,
        success: action.payload, // "true" or "false"
        error: null,
      };

    case PROCESS_PAYMENT_FAILURE:
      return {
        ...state,
        loading: false,
        success: false,
        error: action.payload,
      };

    default:
      return state;
  }
};

export { processedPaymentReducer };