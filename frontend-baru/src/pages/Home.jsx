import { Link } from 'react-router-dom';

function Home() {

  return (
    <>
      {/* Hero Section */}
      <section className="hero-section">
        <div className="hero-content">
          <h1>Good Food For<br />Good Health</h1>
          <p>Nikmati hidangan lezat dan sehat yang disiapkan khusus untuk Anda. Pesan sekarang tanpa perlu mengantre lama di kasir!</p>
          <div className="hero-buttons">
            <Link to="/pesan" className="btn-primary rounded">Order Now</Link>
            <a href="#about-section" className="btn-outline">About Us</a>
          </div>
          <div className="hero-features">
            <div className="hero-feature">
              <div className="hero-feature-icon">
                <svg width="1em" height="1em" viewBox="0 0 24 24" fill="currentColor">
                  <path d="M12 2C7.03 2 3 6.03 3 11v1h18v-1c0-4.97-4.03-9-9-9zm0 2c3.86 0 7 3.14 7 7H5c0-3.86 3.14-7 7-7zM11 0h2v2h-2zM2 13h20v2H2z" />
                </svg>
              </div>
              <div>
                <strong>Fast Delivery</strong><br />
                <small>Ke meja Anda segera</small>
              </div>
            </div>
            <div className="hero-feature">
              <div className="hero-feature-icon">
                <svg width="1em" height="1em" viewBox="0 0 24 24" fill="currentColor">
                  <path d="M11 9H9V2H7v7H5V2H3v7c0 2.12 1.66 3.88 3.75 3.99V22h2.5v-9.01C11.34 12.88 13 11.12 13 9V2h-2v7zm5-7v15h-2v5h2v-5h2V2h-2z" />
                </svg>
              </div>
              <div>
                <strong>Dine In</strong><br />
                <small>Nikmati selagi panas</small>
              </div>
            </div>
          </div>
        </div>
        <div className="hero-image-wrapper">
          <div className="hero-shape"></div>
          <img src="/foto/foto1.jpg" alt="Hero Food" className="hero-img" style={{ borderRadius: '1rem', objectFit: 'cover' }} />
        </div>
      </section>

      {/* About Section */}
      <section id="about-section" className="about-section">
        <div className="about-images">
          <img 
            src="/foto/foto2.jpg" 
            alt="About Kantin Saung Mangga" 
            className="about-img" 
            style={{ width: '100%', height: '400px', borderRadius: '1rem', objectFit: 'cover' }} 
          />
        </div>
        <div className="about-content">
          <h3 className="section-subtitle">About our bistro</h3>
          <h2 className="section-title" style={{ textAlign: 'left', marginBottom: '1rem' }}>We Are Kantin Saung Mangga</h2>
          <h4 style={{ marginBottom: '1rem', color: 'var(--text-light)' }}>The Delicious Story</h4>
          <p style={{ color: 'var(--text-light)', marginBottom: '1.5rem' }}>Kantin Saung Mangga menyajikan berbagai hidangan sehat dan Lezat. Sistem pemesanan digital ini dikembangkan oleh Mahasiswa ITENAS untuk memudahkan Anda dalam memesan hidangan dari meja Anda.</p>
          
          <div style={{ display: 'flex', flexDirection: 'column', gap: '0.8rem', marginBottom: '1.5rem' }}>
            <a href="https://maps.app.goo.gl/47rgWM6BBA8WwiFK9" target="_blank" rel="noreferrer" style={{ display: 'flex', alignItems: 'center', gap: '8px', color: 'var(--text-color)', fontWeight: '500' }}>
              Lokasi Kantin Saung Mangga (Google Maps)
            </a>
            <a href="https://www.instagram.com/saungmangga?utm_source=ig_web_button_share_sheet&igsh=ZDNlZDc0MzIxNw==" target="_blank" rel="noreferrer" style={{ display: 'flex', alignItems: 'center', gap: '8px', color: 'var(--text-color)', fontWeight: '500' }}>
              Instagram @saungmangga
            </a>
          </div>

          <div style={{ fontSize: '0.85rem', color: 'var(--text-light)', marginBottom: '2rem', padding: '1rem', background: 'var(--bg-light)', borderRadius: '10px', borderLeft: '4px solid var(--primary-color)' }}>
            <strong>Developed by Q-Tech Space</strong><br/>
            Member: Bagas Ramiro Saputra, Taqii Atallah Diaz, Fadhlan Muhammad Dhafin<br/>
            Institut Teknologi Nasional / ITENAS
          </div>

          <Link to="/pesan" className="btn-primary rounded">Order Now</Link>
        </div>
      </section>

      {/* Services Section */}
      <section id="services-section" className="services-section">
        <div className="service-card">
          <div className="service-icon">
            <svg width="1em" height="1em" viewBox="0 0 24 24" fill="currentColor">
              <path d="M19 3h-4.18C14.4 1.84 13.3 1 12 1c-1.3 0-2.4.84-2.82 2H5c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V5c0-1.1-.9-2-2-2zm-7 0c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1zm2 14H7v-2h7v2zm3-4H7v-2h10v2zm0-4H7V7h10v2z" />
            </svg>
          </div>
          <h3>Your Order</h3>
          <p style={{ color: 'var(--text-light)', marginTop: '1rem' }}>Pesan makanan dengan mudah melalui sistem scan QR meja.</p>
        </div>
        <div className="service-card">
          <div className="service-icon">
            <svg width="1em" height="1em" viewBox="0 0 24 24" fill="currentColor">
              <path d="M12 2C7.03 2 3 6.03 3 11v1h18v-1c0-4.97-4.03-9-9-9zm0 2c3.86 0 7 3.14 7 7H5c0-3.86 3.14-7 7-7zM11 0h2v2h-2zM2 13h20v2H2z" />
            </svg>
          </div>
          <h3>We Deliver</h3>
          <p style={{ color: 'var(--text-light)', marginTop: '1rem' }}>Makanan akan langsung diantarkan oleh pelayan ke meja Anda.</p>
        </div>
        <div className="service-card">
          <div className="service-icon">
            <svg width="1em" height="1em" viewBox="0 0 24 24" fill="currentColor">
              <path d="M12 17.27L18.18 21l-1.64-7.03L22 9.24l-7.19-.61L12 2 9.19 8.63 2 9.24l5.46 4.73L5.82 21z" />
            </svg>
          </div>
          <h3>Enjoy Fresh Food</h3>
          <p style={{ color: 'var(--text-light)', marginTop: '1rem' }}>Nikmati hidangan yang dimasak segar dan berkualitas tinggi.</p>
        </div>
      </section>
    </>
  );
}

export default Home;
