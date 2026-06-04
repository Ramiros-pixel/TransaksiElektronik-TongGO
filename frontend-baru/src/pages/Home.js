export const renderHome = () => {
  const div = document.createElement('div');
  
  div.innerHTML = `
    <!-- Hero Section -->
    <section class="hero-section">
      <div class="hero-content">
        <h1>Good Food For<br>Good Health</h1>
        <p>Nikmati hidangan lezat dan sehat yang disiapkan khusus untuk Anda. Pesan sekarang tanpa perlu mengantre lama di kasir!</p>
        <div class="hero-buttons">
          <a href="#/pesan" class="btn-primary rounded">Order Now</a>
          <a href="#about-section" class="btn-outline">About Us</a>
        </div>
        <div class="hero-features">
          <div class="hero-feature">
            <div class="hero-feature-icon">
              <svg width="1em" height="1em" viewBox="0 0 24 24" fill="currentColor">
                <path d="M12 2C7.03 2 3 6.03 3 11v1h18v-1c0-4.97-4.03-9-9-9zm0 2c3.86 0 7 3.14 7 7H5c0-3.86 3.14-7 7-7zM11 0h2v2h-2zM2 13h20v2H2z" />
              </svg>
            </div>
            <div>
              <strong>Fast Delivery</strong><br>
              <small>Ke meja Anda segera</small>
            </div>
          </div>
          <div class="hero-feature">
            <div class="hero-feature-icon">🍽️</div>
            <div>
              <strong>Dine In</strong><br>
              <small>Nikmati selagi panas</small>
            </div>
          </div>
        </div>
      </div>
      <div class="hero-image-wrapper">
        <div class="hero-shape"></div>
        <img src="/foto/foto1.jpg" alt="Healthy Food" class="hero-img" style="border-radius: 1rem; object-fit: cover;">
      </div>
    </section>

    <!-- About Section -->
    <section id="about-section" class="about-section">
      <div class="about-images">
        <img src="/foto/foto2.jpg" alt="Food 1" class="about-img" style="border-radius: 1rem; object-fit: cover; height: 200px;">
        <img src="/foto/foto3.jpg" alt="Food 2" class="about-img" style="border-radius: 1rem; object-fit: cover; height: 200px;">
        <img src="/foto/foto4.jpg" alt="Food 3" class="about-img" style="border-radius: 1rem; object-fit: cover; height: 200px;">
      </div>
      <div class="about-content">
        <h3 class="section-subtitle">About our bistro</h3>
        <h2 class="section-title" style="text-align:left; margin-bottom:1rem;">We Are Kantin Saung Mangga</h2>
        <h4 style="margin-bottom:1rem; color:var(--text-light);">The Delicious Story</h4>
        <p style="color:var(--text-light); margin-bottom:1.5rem;">Kantin Saung Mangga menyajikan berbagai hidangan sehat dengan resep turun-temurun. Sistem pemesanan digital ini dikembangkan untuk memudahkan Anda dalam memesan hidangan dari meja Anda.</p>
        
        <div style="display: flex; flex-direction: column; gap: 0.8rem; margin-bottom: 1.5rem;">
          <a href="https://maps.app.goo.gl/47rgWM6BBA8WwiFK9" target="_blank" style="display: flex; align-items: center; gap: 8px; color: var(--text-color); font-weight: 500;">
            📍 Lokasi Kantin Saung Mangga (Google Maps)
          </a>
          <a href="https://www.instagram.com/saungmangga?utm_source=ig_web_button_share_sheet&igsh=ZDNlZDc0MzIxNw==" target="_blank" style="display: flex; align-items: center; gap: 8px; color: var(--text-color); font-weight: 500;">
            📸 Instagram @saungmangga
          </a>
        </div>

        <div style="font-size: 0.85rem; color: var(--text-light); margin-bottom: 2rem; padding: 1rem; background: var(--bg-light); border-radius: 10px; border-left: 4px solid var(--primary-color);">
          <strong>Developed by Q-Tech Space</strong><br/>
          Member: Bagas Ramiro Saputra, Taqii Atallah Diaz, Fadhlan Muhammad Dhafin<br/>
          Institut Teknologi Nasional / ITENAS
        </div>

        <a href="#/pesan" class="btn-primary rounded">Order Now</a>
      </div>
    </section>

    <!-- Services Section -->
    <section id="services-section" class="services-section">
      <div class="service-card">
        <div class="service-icon">📋</div>
        <h3>Your Order</h3>
        <p style="color:var(--text-light); margin-top:1rem;">Pesan makanan dengan mudah melalui sistem scan QR meja.</p>
      </div>
      <div class="service-card">
        <div class="service-icon">
          <svg width="1em" height="1em" viewBox="0 0 24 24" fill="currentColor">
            <path d="M12 2C7.03 2 3 6.03 3 11v1h18v-1c0-4.97-4.03-9-9-9zm0 2c3.86 0 7 3.14 7 7H5c0-3.86 3.14-7 7-7zM11 0h2v2h-2zM2 13h20v2H2z" />
          </svg>
        </div>
        <h3>We Deliver</h3>
        <p style="color:var(--text-light); margin-top:1rem;">Makanan akan langsung diantarkan oleh pelayan ke meja Anda.</p>
      </div>
      <div class="service-card">
        <div class="service-icon">🍔</div>
        <h3>Enjoy Fresh Food</h3>
        <p style="color:var(--text-light); margin-top:1rem;">Nikmati hidangan yang dimasak segar dan berkualitas tinggi.</p>
      </div>
    </section>
  `;
  return div;
};
