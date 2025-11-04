// ===================================
// API CONFIGURATION
// ===================================
const API_URL = 'http://localhost:8080/api';

// ===================================
// STATE MANAGEMENT
// ===================================
let currentUser = null;
let authToken = null;
let allCourses = [];
let cart = [];
let purchasedCourses = [];

// ===================================
// INITIALIZATION
// ===================================
window.onload = function() {
    checkAuth();
};

// ===================================
// AUTHENTICATION
// ===================================
function checkAuth() {
    authToken = localStorage.getItem('token');
    const user = localStorage.getItem('user');
    
    if (authToken && user) {
        currentUser = JSON.parse(user);
        updateUserDisplay();
        showPage('home');
        loadData();
    } else {
        showPage('login');
    }
}

function updateUserDisplay() {
    // Update user name
    document.getElementById('user-name').textContent = currentUser.name;
    
    // Update user initial in avatar
    const userInitial = currentUser.name.charAt(0).toUpperCase();
    document.getElementById('user-initial').textContent = userInitial;
}

async function handleLogin(e) {
    e.preventDefault();
    const email = document.getElementById('login-email').value;
    const password = document.getElementById('login-password').value;
    const btn = document.getElementById('login-btn');
    
    btn.disabled = true;
    btn.textContent = 'Logging in...';
    
    try {
        const response = await fetch(`${API_URL}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ email, password })
        });
        
        if (response.ok) {
            const data = await response.json();
            authToken = data.token;
            currentUser = data.user;
            localStorage.setItem('token', data.token);
            localStorage.setItem('user', JSON.stringify(data.user));
            
            updateUserDisplay();
            showPage('home');
            loadData();
        } else {
            alert('Invalid credentials. Please try again.');
        }
    } catch (error) {
        console.error('Login error:', error);
        alert('Login failed. Please check your connection and try again.');
    }
    
    btn.disabled = false;
    btn.textContent = 'Login';
}

async function handleSignup(e) {
    e.preventDefault();
    const name = document.getElementById('signup-name').value;
    const email = document.getElementById('signup-email').value;
    const password = document.getElementById('signup-password').value;
    const btn = document.getElementById('signup-btn');
    
    if (password.length < 6) {
        alert('Password must be at least 6 characters long');
        return;
    }
    
    btn.disabled = true;
    btn.textContent = 'Creating Account...';
    
    try {
        const response = await fetch(`${API_URL}/auth/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ name, email, password })
        });
        
        if (response.ok) {
            const data = await response.json();
            authToken = data.token;
            currentUser = data.user;
            localStorage.setItem('token', data.token);
            localStorage.setItem('user', JSON.stringify(data.user));
            
            updateUserDisplay();
            showPage('home');
            loadData();
        } else {
            alert('Registration failed. Email might already exist.');
        }
    } catch (error) {
        console.error('Signup error:', error);
        alert('Signup failed. Please try again.');
    }
    
    btn.disabled = false;
    btn.textContent = 'Sign Up';
}

function logout() {
    if (confirm('Are you sure you want to logout?')) {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        authToken = null;
        currentUser = null;
        cart = [];
        purchasedCourses = [];
        allCourses = [];
        showPage('login');
    }
}

// ===================================
// PAGE NAVIGATION
// ===================================
function showPage(pageName) {
    // Hide all pages
    document.querySelectorAll('.page').forEach(page => page.classList.add('hidden'));
    
    // Show selected page
    document.getElementById(pageName + '-page').classList.remove('hidden');
    
    const navbar = document.getElementById('navbar');
    const footer = document.getElementById('footer');
    
    // Show/hide navbar and footer based on page
    if (pageName === 'login' || pageName === 'signup') {
        navbar.classList.add('hidden');
        footer.classList.add('hidden');
    } else {
        navbar.classList.remove('hidden');
        footer.classList.remove('hidden');
        
        // Load page-specific content
        if (pageName === 'home') loadFeaturedCourses();
        if (pageName === 'courses') loadAllCourses();
        if (pageName === 'cart') loadCart();
    }
    
    // Scroll to top
    window.scrollTo(0, 0);
}

// ===================================
// DATA LOADING
// ===================================
async function loadData() {
    try {
        const [coursesRes, cartRes, purchasedRes] = await Promise.all([
            fetch(`${API_URL}/courses`),
            fetch(`${API_URL}/cart`, {
                headers: { 'Authorization': `Bearer ${authToken}` }
            }),
            fetch(`${API_URL}/orders/my-courses`, {
                headers: { 'Authorization': `Bearer ${authToken}` }
            })
        ]);
        
        if (coursesRes.ok) allCourses = await coursesRes.json();
        if (cartRes.ok) cart = await cartRes.json();
        if (purchasedRes.ok) purchasedCourses = await purchasedRes.json();
        
        updateCartBadge();
    } catch (error) {
        console.error('Error loading data:', error);
    }
}

function updateCartBadge() {
    const badge = document.getElementById('cart-count');
    if (cart.length > 0) {
        badge.textContent = cart.length;
        badge.classList.remove('hidden');
    } else {
        badge.classList.add('hidden');
    }
}

// ===================================
// COURSE DISPLAY
// ===================================
function loadFeaturedCourses() {
    const container = document.getElementById('featured-courses');
    if (allCourses.length > 0) {
        container.innerHTML = allCourses.slice(0, 3).map(course => createCourseCard(course)).join('');
    } else {
        container.innerHTML = '<p>Loading courses...</p>';
    }
}

function loadAllCourses() {
    const loadingDiv = document.getElementById('courses-loading');
    const container = document.getElementById('all-courses');
    
    loadingDiv.style.display = 'flex';
    
    setTimeout(() => {
        if (allCourses.length > 0) {
            container.innerHTML = allCourses.map(course => createCourseCard(course)).join('');
        } else {
            container.innerHTML = '<p>No courses available.</p>';
        }
        loadingDiv.style.display = 'none';
    }, 500);
}

function createCourseCard(course) {
    const isPurchased = purchasedCourses.some(c => c.id === course.id);
    const isInCart = cart.some(c => c.id === course.id);
    
    let buttonHTML;
    if (isPurchased) {
        buttonHTML = '<button class="btn-cart btn-purchased">✓ Purchased</button>';
    } else if (isInCart) {
        buttonHTML = '<button class="btn-cart btn-in-cart">In Cart</button>';
    } else {
        buttonHTML = `<button class="btn-cart btn-add-cart" onclick="addToCart(${course.id})">Add to Cart</button>`;
    }
    
    return `
        <div class="course-card">
            <img src="${course.image}" alt="${course.title}">
            <div class="course-card-content">
                <div class="course-category">${course.category}</div>
                <h3>${course.title}</h3>
                <p class="course-instructor">${course.instructor}</p>
                <div class="course-meta">
                    <div class="course-rating">★ ${course.rating}</div>
                    <div class="course-students">${course.students.toLocaleString()} students</div>
                </div>
                <div class="course-price">$${course.price}</div>
                ${buttonHTML}
            </div>
        </div>
    `;
}

// ===================================
// CART MANAGEMENT
// ===================================
async function addToCart(courseId) {
    try {
        const response = await fetch(`${API_URL}/cart/add`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${authToken}`
            },
            body: JSON.stringify({ courseId })
        });
        
        if (response.ok) {
            await loadData();
            loadAllCourses();
            loadFeaturedCourses();
            alert('✓ Course added to cart!');
        } else {
            alert('Failed to add course to cart.');
        }
    } catch (error) {
        console.error('Error adding to cart:', error);
        alert('Failed to add course to cart.');
    }
}

async function removeFromCart(courseId) {
    if (!confirm('Remove this course from cart?')) return;
    
    try {
        const response = await fetch(`${API_URL}/cart/remove/${courseId}`, {
            method: 'DELETE',
            headers: { 'Authorization': `Bearer ${authToken}` }
        });
        
        if (response.ok) {
            await loadData();
            loadCart();
        } else {
            alert('Failed to remove course from cart.');
        }
    } catch (error) {
        console.error('Error removing from cart:', error);
        alert('Failed to remove course from cart.');
    }
}

function loadCart() {
    const container = document.getElementById('cart-content');
    
    if (cart.length === 0) {
        container.innerHTML = `
            <div class="empty-cart">
                <div class="empty-cart-icon">🛒</div>
                <h2>Your cart is empty</h2>
                <p style="color: #6b7280; margin: 1rem 0 2rem;">Start adding courses to your cart!</p>
                <button class="btn-hero" onclick="showPage('courses')">Browse Courses</button>
            </div>
        `;
        return;
    }
    
    const subtotal = cart.reduce((sum, course) => sum + parseFloat(course.price), 0);
    const tax = subtotal * 0.1;
    const total = subtotal + tax;
    
    container.innerHTML = `
        <div class="cart-container">
            <div>
                ${cart.map(course => `
                    <div class="cart-item">
                        <img src="${course.image}" alt="${course.title}">
                        <div class="cart-item-info">
                            <div class="cart-item-title">${course.title}</div>
                            <p style="color: #6b7280; font-size: 0.875rem;">${course.instructor}</p>
                        </div>
                        <div style="text-align: right;">
                            <div class="cart-item-price">$${course.price}</div>
                            <button class="btn-remove" onclick="removeFromCart(${course.id})">Remove</button>
                        </div>
                    </div>
                `).join('')}
            </div>
            <div>
                <div class="order-summary">
                    <h2>Order Summary</h2>
                    <div class="summary-row">
                        <span>Subtotal (${cart.length} courses)</span>
                        <span>$${subtotal.toFixed(2)}</span>
                    </div>
                    <div class="summary-row">
                        <span>Tax (10%)</span>
                        <span>$${tax.toFixed(2)}</span>
                    </div>
                    <div class="summary-row summary-total">
                        <span>Total</span>
                        <span style="color: #2563eb;">$${total.toFixed(2)}</span>
                    </div>
                    <button class="btn-primary" onclick="proceedToPayment()" style="margin-top: 1.5rem;">
                        Proceed to Checkout
                    </button>
                </div>
            </div>
        </div>
    `;
}

// ===================================
// PAYMENT PROCESSING (FAKE)
// ===================================
function proceedToPayment() {
    const container = document.getElementById('cart-content');
    const subtotal = cart.reduce((sum, course) => sum + parseFloat(course.price), 0);
    const tax = subtotal * 0.1;
    const total = subtotal + tax;
    
    container.innerHTML = `
        <div class="cart-container">
            <div>
                <div class="payment-form">
                    <h3>💳 Payment Information</h3>
                    <p style="color: #6b7280; margin-bottom: 1.5rem;">Complete your purchase securely</p>
                    <form onsubmit="processPayment(event)">
                        <div class="form-group">
                            <label>Card Number</label>
                            <input type="text" value="4111 1111 1111 1111" placeholder="1234 5678 9012 3456" required>
                        </div>
                        <div class="form-group">
                            <label>Cardholder Name</label>
                            <input type="text" value="${currentUser.name}" placeholder="John Doe" required>
                        </div>
                        <div class="form-row">
                            <div class="form-group">
                                <label>Expiry Date</label>
                                <input type="text" value="12/25" placeholder="MM/YY" required>
                            </div>
                            <div class="form-group">
                                <label>CVV</label>
                                <input type="text" value="123" placeholder="123" required>
                            </div>
                        </div>
                        <button type="submit" class="btn-primary" id="pay-btn">
                            Pay $${total.toFixed(2)}
                        </button>
                        <button type="button" class="btn-primary" onclick="loadCart()" style="margin-top: 1rem; background: #6b7280;">
                            Back to Cart
                        </button>
                    </form>
                </div>
            </div>
            <div>
                <div class="order-summary">
                    <h2>Order Summary</h2>
                    <div class="summary-row">
                        <span>Subtotal (${cart.length} courses)</span>
                        <span>$${subtotal.toFixed(2)}</span>
                    </div>
                    <div class="summary-row">
                        <span>Tax (10%)</span>
                        <span>$${tax.toFixed(2)}</span>
                    </div>
                    <div class="summary-row summary-total">
                        <span>Total</span>
                        <span style="color: #2563eb;">$${total.toFixed(2)}</span>
                    </div>
                </div>
            </div>
        </div>
    `;
}

async function processPayment(e) {
    e.preventDefault();
    const btn = document.getElementById('pay-btn');
    
    btn.disabled = true;
    btn.innerHTML = '<div class="spinner" style="margin: 0 auto; width: 20px; height: 20px;"></div>';
    
    // Simulate payment processing delay
    setTimeout(async () => {
        try {
            const response = await fetch(`${API_URL}/orders/checkout`, {
                method: 'POST',
                headers: { 'Authorization': `Bearer ${authToken}` }
            });
            
            if (response.ok) {
                // Show success modal
                showSuccessModal();
                
                // Reload data
                await loadData();
                
                // Redirect to courses page after 2 seconds
                setTimeout(() => {
                    hideSuccessModal();
                    showPage('courses');
                }, 2000);
            } else {
                alert('Checkout failed. Please try again.');
                btn.disabled = false;
                btn.textContent = 'Pay Now';
            }
        } catch (error) {
            console.error('Checkout error:', error);
            alert('Checkout failed. Please try again.');
            btn.disabled = false;
            btn.textContent = 'Pay Now';
        }
    }, 2000);
}

function showSuccessModal() {
    const modal = document.getElementById('success-modal');
    modal.classList.add('show');
}

function hideSuccessModal() {
    const modal = document.getElementById('success-modal');
    modal.classList.remove('show');
}

// ===================================
// UTILITY FUNCTIONS
// ===================================
function formatPrice(price) {
    return `$${parseFloat(price).toFixed(2)}`;
}

function formatNumber(num) {
    return num.toLocaleString();
}

// Close modal when clicking outside
window.onclick = function(event) {
    const modal = document.getElementById('success-modal');
    if (event.target === modal) {
        hideSuccessModal();
    }
}