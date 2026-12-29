import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getCurrentUser, logoutUser } from '../services/authService';

function Dashboard() {
  const navigate = useNavigate();

  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    const fetchUser = async () => {
      try {
        const userData = await getCurrentUser();
        setUser(userData);
      } catch (err) {
        logoutUser();
        navigate('/login', { replace: true });
      } finally {
        setLoading(false);
      }
    };

    fetchUser();
  }, [navigate]);

  const handleLogout = () => {
    logoutUser();
    navigate('/login', { replace: true });
  };

  if (loading) {
    return <h2>Loading your dashboard...</h2>;
  }

  if (error) {
    return <p>{error}</p>;
  }

  return (
    <div className="dashboard">
      <nav className="navbar">
        <h1>Tomato</h1>
        <button onClick={handleLogout}>Logout</button>
      </nav>

      <section className="dashboard-content">
        <h2>Welcome to Tomato!</h2>

        {user && (
          <>
            <p>Email: {user.email}</p>
            <p>Role: {user.roles?.join(', ')}</p>
          </>
        )}

        <h3>What would you like to eat today?</h3>
        <p>Your food ordering dashboard will be available here.</p>
      </section>
    </div>
  );
}

export default Dashboard;