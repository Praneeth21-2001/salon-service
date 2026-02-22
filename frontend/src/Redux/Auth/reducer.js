import {
  REGISTER_REQUEST,
  REGISTER_SUCCESS,
  REGISTER_FAILURE,
  LOGIN_REQUEST,
  LOGIN_SUCCESS,
  LOGIN_FAILURE,
  GET_USER_REQUEST,
  GET_USER_SUCCESS,
  GET_USER_FAILURE,
  LOGOUT,
} from "./actionTypes";

const initialState = {
  user: null,
  isLoading: false,
  error: null,
  customers: [],
  jwt: null,
};

const authReducer = (state = initialState, action) => {
  switch (action.type) {
    // Loading states
    case REGISTER_REQUEST:
    case LOGIN_REQUEST:
    case GET_USER_REQUEST:
      return { ...state, isLoading: true, error: null };

    // Success states
    case REGISTER_SUCCESS:
    case LOGIN_SUCCESS:
      return {
        ...state,
        isLoading: false,
        user: action.payload.user || action.payload, // ✅ Store full user
        jwt: action.payload?.jwt || action.payload?.token, // ✅ Handle jwt/token
        error: null,
      };

    case GET_USER_SUCCESS:
      return {
        ...state,
        isLoading: false,
        user: action.payload,
        error: null,
      };

    // Error states
    case REGISTER_FAILURE:
    case LOGIN_FAILURE:
    case GET_USER_FAILURE:
      return {
        ...state,
        isLoading: false,
        user: null,
        jwt: null,
        error: action.payload,
      };

    // Logout
    case LOGOUT:
      localStorage.removeItem("jwt");
      return {
        ...state,
        user: null,
        jwt: null,
        error: null,
      };

    default:
      return state;
  }
};

export  { authReducer }; // ✅ Default export for store.js
