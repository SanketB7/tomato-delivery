import '../App.css';

function Home() {
  const restaurants = [
    {
      name: 'Pizza Palace',
      category: 'Italian • Pizza',
      rating: '4.5',
      emoji: '🍕',
    },
    {
      name: 'Burger House',
      category: 'Fast Food • Burgers',
      rating: '4.3',
      emoji: '🍔',
    },
    {
      name: 'Spice Kitchen',
      category: 'Indian • Meals',
      rating: '4.7',
      emoji: '🍛',
    },
  ];

  return (
    <div className="app">
      <nav className="navbar">
        <h1>Tomato</h1>
        <span>Fresh food, delivered fast.</span>
      </nav>

      <section className="hero">
        <h2>Hungry? We've got you covered.</h2>
        <p>Discover delicious food from restaurants near you.</p>

        <button
          onClick={() =>
            document.getElementById('restaurants').scrollIntoView({
              behavior: 'smooth',
            })
          }
        >
          Explore Restaurants
        </button>
      </section>

      <section id="restaurants" className="restaurants">
        <h2>Popular Restaurants</h2>

        <div className="restaurant-grid">
          {restaurants.map((restaurant) => (
            <div className="restaurant-card" key={restaurant.name}>
              <div className="food-image">{restaurant.emoji}</div>
              <h3>{restaurant.name}</h3>
              <p>{restaurant.category}</p>
              <span>⭐ {restaurant.rating}</span>
            </div>
          ))}
        </div>
      </section>

      <footer>© 2026 Tomato Food Delivery</footer>
    </div>
  );
}

export default Home;