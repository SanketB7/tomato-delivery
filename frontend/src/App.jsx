
import './App.css'

function App() {
  return (
    <div className="app">
      <nav className="navbar">
        <h1>Tomato</h1>
        <span>Fresh food, delivered fast.</span>
      </nav>

      <section className="hero">
        <h2>Hungry? We've got you covered.</h2>
        <p>Discover delicious food from restaurants near you.</p>
        <button onClick={() => document.getElementById('restaurants').scrollIntoView({ behavior: 'smooth' })}>
          Explore Restaurants
        </button>
      </section>

      <section id="restaurants" className="restaurants">
        <h2>Popular Restaurants</h2>

        <div className="restaurant-grid">
          <div className="restaurant-card">
            <div className="food-image">🍕</div>
            <h3>Pizza Palace</h3>
            <p>Italian • Pizza</p>
            <span>⭐ 4.5</span>
          </div>

          <div className="restaurant-card">
            <div className="food-image">🍔</div>
            <h3>Burger House</h3>
            <p>Fast Food • Burgers</p>
            <span>⭐ 4.3</span>
          </div>

          <div className="restaurant-card">
            <div className="food-image">🍛</div>
            <h3>Spice Kitchen</h3>
            <p>Indian • Meals</p>
            <span>⭐ 4.7</span>
          </div>
        </div>
      </section>

      <footer>© 2026 Tomato Food Delivery</footer>
    </div>
  )
}

export default App
