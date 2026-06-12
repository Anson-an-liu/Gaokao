// 高考志愿填报系统 - 公共JavaScript

// API基础URL
const API_BASE_URL = 'http://localhost:8080/api';

// 工具函数
const Utils = {
    // 获取token
    getToken() {
        return localStorage.getItem('token');
    },

    // 设置token
    setToken(token) {
        localStorage.setItem('token', token);
    },

    // 移除token
    removeToken() {
        localStorage.removeItem('token');
    },

    // 检查是否已登录
    isLoggedIn() {
        return !!this.getToken();
    },

    // 获取用户信息
    getUser() {
        const userStr = localStorage.getItem('user');
        return userStr ? JSON.parse(userStr) : null;
    },

    // 设置用户信息
    setUser(user) {
        localStorage.setItem('user', JSON.stringify(user));
    },

    // 清除用户信息
    clearUser() {
        localStorage.removeItem('user');
    },

    // 退出登录
    logout() {
        this.removeToken();
        this.clearUser();
        window.location.href = '/pages/login.html';
    },

    // 格式化日期
    formatDate(dateStr) {
        if (!dateStr) return '-';
        const date = new Date(dateStr);
        return date.toLocaleDateString('zh-CN');
    },

    // 格式化日期时间
    formatDateTime(dateStr) {
        if (!dateStr) return '-';
        const date = new Date(dateStr);
        return date.toLocaleString('zh-CN');
    },

    // 防抖函数
    debounce(func, wait) {
        let timeout;
        return function executedFunction(...args) {
            const later = () => {
                clearTimeout(timeout);
                func(...args);
            };
            clearTimeout(timeout);
            timeout = setTimeout(later, wait);
        };
    },

    // 节流函数
    throttle(func, limit) {
        let inThrottle;
        return function(...args) {
            if (!inThrottle) {
                func.apply(this, args);
                inThrottle = true;
                setTimeout(() => inThrottle = false, limit);
            }
        };
    }
};

// API请求封装
const api = {
    // 通用请求方法
    async request(url, options = {}) {
        const token = Utils.getToken();
        const headers = {
            'Content-Type': 'application/json',
            ...options.headers
        };

        if (token) {
            headers['Authorization'] = `Bearer ${token}`;
        }

        try {
            const response = await fetch(`${API_BASE_URL}${url}`, {
                ...options,
                headers
            });

            const data = await response.json();

            if (response.status === 401) {
                Utils.logout();
                throw new Error('登录已过期，请重新登录');
            }

            if (!response.ok) {
                throw new Error(data.message || '请求失败');
            }

            return data;
        } catch (error) {
            console.error('API请求错误:', error);
            throw error;
        }
    },

    // GET请求
    async get(url, params = {}) {
        const queryString = new URLSearchParams(params).toString();
        const fullUrl = queryString ? `${url}?${queryString}` : url;
        return this.request(fullUrl);
    },

    // POST请求
    async post(url, data = {}) {
        return this.request(url, {
            method: 'POST',
            body: JSON.stringify(data)
        });
    },

    // PUT请求
    async put(url, data = {}) {
        return this.request(url, {
            method: 'PUT',
            body: JSON.stringify(data)
        });
    },

    // DELETE请求
    async delete(url) {
        return this.request(url, {
            method: 'DELETE'
        });
    }
};

// 认证相关API
const authAPI = {
    login(data) {
        return api.post('/auth/login', data);
    },

    register(data) {
        return api.post('/auth/register', data);
    }
};

// 用户相关API
const userAPI = {
    getProfile() {
        return api.get('/user/profile');
    },

    updateProfile(data) {
        return api.put('/user/profile', data);
    },

    updateScore(data) {
        return api.put('/user/score', data);
    }
};

// 院校相关API
const universityAPI = {
    getList(params) {
        return api.get('/universities', params);
    },

    getById(id) {
        return api.get(`/universities/${id}`);
    },

    search(name) {
        return api.get('/universities/search', { name });
    }
};

// 专业相关API
const majorAPI = {
    getList(params) {
        return api.get('/majors', params);
    },

    getById(id) {
        return api.get(`/majors/${id}`);
    },

    search(name) {
        return api.get('/majors/search', { name });
    }
};

// 志愿表相关API
const wishlistAPI = {
    getList() {
        return api.get('/wishlists');
    },

    getById(id) {
        return api.get(`/wishlists/${id}`);
    },

    create(data) {
        return api.post('/wishlists', data);
    },

    update(id, data) {
        return api.put(`/wishlists/${id}`, data);
    },

    delete(id) {
        return api.delete(`/wishlists/${id}`);
    },

    addItem(wishlistId, data) {
        return api.post(`/wishlists/${wishlistId}/items`, data);
    },

    removeItem(wishlistId, itemId) {
        return api.delete(`/wishlists/${wishlistId}/items/${itemId}`);
    },

    getItems(wishlistId) {
        return api.get(`/wishlists/${wishlistId}/items`);
    }
};

// 预测相关API
const predictionAPI = {
    analyze(data) {
        return api.post('/prediction/analyze', data);
    },

    getHistory() {
        return api.get('/prediction/history');
    },

    getRecommendations() {
        return api.get('/prediction/recommendations');
    }
};

// Toast通知
const Toast = {
    container: null,

    init() {
        if (!this.container) {
            this.container = document.createElement('div');
            this.container.className = 'toast-container';
            document.body.appendChild(this.container);
        }
    },

    show(message, type = 'info', duration = 3000) {
        this.init();

        const toast = document.createElement('div');
        toast.className = `toast toast-${type}`;
        toast.innerHTML = `
            <span>${message}</span>
        `;

        this.container.appendChild(toast);

        setTimeout(() => {
            toast.style.animation = 'slideIn 0.3s ease reverse';
            setTimeout(() => toast.remove(), 300);
        }, duration);
    },

    success(message) {
        this.show(message, 'success');
    },

    error(message) {
        this.show(message, 'error');
    },

    warning(message) {
        this.show(message, 'warning');
    }
};

// 模态框
const Modal = {
    show(modalId) {
        const modal = document.getElementById(modalId);
        if (modal) {
            modal.classList.add('active');
            document.body.style.overflow = 'hidden';
        }
    },

    hide(modalId) {
        const modal = document.getElementById(modalId);
        if (modal) {
            modal.classList.remove('active');
            document.body.style.overflow = '';
        }
    },

    hideAll() {
        document.querySelectorAll('.modal-overlay').forEach(modal => {
            modal.classList.remove('active');
        });
        document.body.style.overflow = '';
    }
};

// 加载状态
const Loading = {
    overlay: null,

    show() {
        if (!this.overlay) {
            this.overlay = document.createElement('div');
            this.overlay.className = 'loading-overlay';
            this.overlay.innerHTML = '<div class="loading-spinner"></div>';
            document.body.appendChild(this.overlay);
        }
        this.overlay.style.display = 'flex';
    },

    hide() {
        if (this.overlay) {
            this.overlay.style.display = 'none';
        }
    }
};

// 初始化导航栏
function initNavbar() {
    const navbar = document.querySelector('.navbar');
    if (!navbar) return;

    const user = Utils.getUser();
    const isLoggedIn = Utils.isLoggedIn();

    // 更新导航栏状态
    const authButtons = navbar.querySelector('.navbar-actions');
    if (authButtons) {
        if (isLoggedIn && user) {
            authButtons.innerHTML = `
                <span class="text-white">欢迎，${user.realName || user.username}</span>
                <a href="/pages/profile.html" class="btn btn-outline btn-sm">个人中心</a>
                <button onclick="Utils.logout()" class="btn btn-secondary btn-sm">退出</button>
            `;
        } else {
            authButtons.innerHTML = `
                <a href="/pages/login.html" class="btn btn-outline btn-sm">登录</a>
                <a href="/pages/register.html" class="btn btn-primary btn-sm">注册</a>
            `;
        }
    }

    // 高亮当前页面
    const currentPath = window.location.pathname;
    const navLinks = navbar.querySelectorAll('.navbar-nav a');
    navLinks.forEach(link => {
        if (link.getAttribute('href') === currentPath) {
            link.classList.add('active');
        }
    });
}

// 页面加载完成后初始化
document.addEventListener('DOMContentLoaded', () => {
    initNavbar();
});

// 导出全局变量
window.Utils = Utils;
window.api = api;
window.authAPI = authAPI;
window.userAPI = userAPI;
window.universityAPI = universityAPI;
window.majorAPI = majorAPI;
window.wishlistAPI = wishlistAPI;
window.predictionAPI = predictionAPI;
window.Toast = Toast;
window.Modal = Modal;
window.Loading = Loading;
