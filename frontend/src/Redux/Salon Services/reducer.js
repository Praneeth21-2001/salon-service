import {
  CREATE_SERVICE_REQUEST,
  CREATE_SERVICE_SUCCESS,
  CREATE_SERVICE_FAILURE,
  UPDATE_SERVICE_REQUEST,
  UPDATE_SERVICE_SUCCESS,
  UPDATE_SERVICE_FAILURE,
  FETCH_SERVICES_BY_SALON_REQUEST,
  FETCH_SERVICES_BY_SALON_SUCCESS,
  FETCH_SERVICES_BY_SALON_FAILURE,
  FETCH_SERVICE_BY_ID_REQUEST,
  FETCH_SERVICE_BY_ID_SUCCESS,
  FETCH_SERVICE_BY_ID_FAILURE,
} from "./actionTypes";

const initialState = {
  services: [],
  service: null,
  loading: false,
  error: null,
};

const serviceReducer = (state = initialState, action) => {
  switch (action.type) {
    // CREATE SERVICE
    case CREATE_SERVICE_REQUEST:
      return { ...state, loading: true, error: null };
    case CREATE_SERVICE_SUCCESS:
      return {
        ...state,
        loading: false,
        services: [...state.services, action.payload],
        error: null,
      };
    case CREATE_SERVICE_FAILURE:
      return { ...state, loading: false, error: action.payload };

    // UPDATE SERVICE
    case UPDATE_SERVICE_REQUEST:
      return { ...state, loading: true, error: null };
    case UPDATE_SERVICE_SUCCESS:
      return {
        ...state,
        loading: false,
        services: state.services.map((service) =>
          service.id === action.payload.id ? action.payload : service
        ),
        service: action.payload,
        error: null,
      };
    case UPDATE_SERVICE_FAILURE:
      return { ...state, loading: false, error: action.payload };

    // FETCH SERVICES BY SALON
    case FETCH_SERVICES_BY_SALON_REQUEST:
      return { ...state, loading: true, error: null };
    case FETCH_SERVICES_BY_SALON_SUCCESS:
      return {
        ...state,
        loading: false,
        services: action.payload,
        error: null,
      };
    case FETCH_SERVICES_BY_SALON_FAILURE:
      return { ...state, loading: false, services: [], error: action.payload };

    // FETCH SERVICE BY ID
    case FETCH_SERVICE_BY_ID_REQUEST:
      return { ...state, loading: true, error: null };
    case FETCH_SERVICE_BY_ID_SUCCESS:
      return { ...state, loading: false, service: action.payload, error: null };
    case FETCH_SERVICE_BY_ID_FAILURE:
      return { ...state, loading: false, service: null, error: action.payload };

    default:
      return state;
  }
};

export { serviceReducer };
