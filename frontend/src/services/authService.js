
import api from './api';

// Register a new customer
export const registerUser = async (userData) => {
    const response = await api.post(
        '/api/users/register',
        userData
    );

    return response.data;
};

// Login existing customer
export const loginUser = async (credentials) => {
    const response = await api.post(
        '/api/auth/login',
        credentials
    );

    // Save JWT token
    localStorage.setItem('token', response.data.token);

    return response.data;
};

// Get currently authenticated user
export const getCurrentUser = async () => {
    const response = await api.get('/api/auth/me');

    return response.data;
};

// Logout
export const logoutUser = () => {
    localStorage.removeItem('token');
};
