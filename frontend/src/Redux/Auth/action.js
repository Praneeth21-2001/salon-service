import axios from "axios";
import {
  GET_USER_FAILURE,
  GET_USER_REQUEST,
  GET_USER_SUCCESS,
  LOGIN_FAILURE,
  LOGIN_REQUEST,
  LOGIN_SUCCESS,
  REGISTER_FAILURE,
  REGISTER_REQUEST,
  REGISTER_SUCCESS,
  LOGOUT,
} from "./actionTypes";

import { API_BASE_URL } from "../../config/api";

export const registerUser =
  ({ userData, navigate }) =>
  async (dispatch) => {
    // ✅ FIXED: destructuring
    dispatch({ type: REGISTER_REQUEST });
    console.log("🔄 REGISTER REQUEST:", userData);

    try {
      const response = await axios.post(
        `${API_BASE_URL}/auth/signup`,
        userData
      );
      const user = response.data;
      console.log("✅ REGISTER RESPONSE:", user); // ← JWT SHOWS HERE!

      if (user?.jwt) {
        localStorage.setItem("jwt", user.jwt);
        console.log("💾 JWT STORED:", user.jwt.substring(0, 20) + "...");
        navigate("/"); // ✅ Now works!
      }

      dispatch({ type: REGISTER_SUCCESS, payload: user });
    } catch (error) {
      console.error(
        "❌ REGISTER ERROR:",
        error.response?.data || error.message
      );
      dispatch({
        type: REGISTER_FAILURE,
        payload: error.response?.data?.message || error.message,
      });
    }
  };

export const loginUser =
  ({ userData, navigate }) =>
  async (dispatch) => {
    // ✅ FIXED: destructuring
    dispatch({ type: LOGIN_REQUEST });
    console.log("🔄 LOGIN REQUEST:", userData);

    try {
      const response = await axios.post(`${API_BASE_URL}/auth/login`, userData);
      const user = response.data;
      console.log("✅ LOGIN RESPONSE:", user);

      if (user?.jwt) {
        localStorage.setItem("jwt", user.jwt);
        console.log("💾 JWT STORED:", user.jwt.substring(0, 20) + "...");

        if (user?.role === "ROLE_ADMIN") {
          navigate("/admin");
        } else if (user?.role === "ROLE_SALON_OWNER") {
          navigate("/salon-dashboard");
        } else {
          navigate("/");
        }
      }

      dispatch({ type: LOGIN_SUCCESS, payload: user });
    } catch (error) {
      console.error("❌ LOGIN ERROR:", error.response?.data || error.message);
      dispatch({
        type: LOGIN_FAILURE,
        payload: error.response?.data?.message || error.message,
      });
    }
  };

export const getUser = (token) => async (dispatch) => {
  dispatch({ type: GET_USER_REQUEST });

  try {
    const response = await axios.get(`${API_BASE_URL}/api/users/profile`, {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    });

    const user = response.data;
    dispatch({ type: GET_USER_SUCCESS, payload: user });
    console.log("req user", user);
  } catch (error) {
    const errorMessage = error.message;
    dispatch({ type: GET_USER_FAILURE, payload: errorMessage });
  }
};

export const logout = () => async (dispatch) => {
  dispatch({ type: LOGOUT });
  localStorage.clear();
};
