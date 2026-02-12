const API_BASE = '/api/scheduler';

// State Management
let appState = {
    isEnabled: false
};

// DOM Elements
const elements = {
    statusDot: document.querySelector('.status-dot'),
    statusText: document.querySelector('.status-text'),
    btnToggle: document.getElementById('btnToggle'),
    btnTrigger: document.getElementById('btnTrigger'),
    btnRefresh: document.getElementById('btnRefresh'),
    valFixedRate: document.getElementById('valFixedRate'),
    valCron: document.getElementById('valCron'),
    historyContainer: document.getElementById('historyContainer'),
    historyCount: document.getElementById('historyCount')
};

// Initialize
document.addEventListener('DOMContentLoaded', () => {
    initEventListeners();
    fetchStatus();
    fetchHistory();

    // Auto-refresh every 5 seconds
    setInterval(fetchHistory, 5000);
});

function initEventListeners() {
    elements.btnRefresh.addEventListener('click', () => {
        fetchStatus();
        fetchHistory();
        showToast('اطلاعات بروزرسانی شد', 'info');
    });

    elements.btnToggle.addEventListener('click', toggleScheduler);
    elements.btnTrigger.addEventListener('click', manualTrigger);
}

// --- API Calls ---

async function fetchStatus() {
    try {
        const response = await fetch(`${API_BASE}/status`);
        if (!response.ok) throw new Error('خطا در ارتباط با سرور');

        const data = await response.json();
        updateStatusUI(data);
    } catch (error) {
        console.error(error);
        elements.statusText.textContent = 'قطع ارتباط';
        elements.statusDot.className = 'status-dot inactive';
    }
}

async function toggleScheduler() {
    try {
        const newState = !appState.isEnabled;
        const response = await fetch(`${API_BASE}/toggle`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ enabled: newState })
        });

        const data = await response.json();
        if (data.success) {
            fetchStatus(); // Refresh status from server
            showToast(data.message, 'success');
        }
    } catch (error) {
        showToast('خطا در تغییر وضعیت', 'error');
    }
}

async function manualTrigger() {
    try {
        const response = await fetch(`${API_BASE}/trigger`, { method: 'POST' });
        const data = await response.json();

        if (data.success) {
            showToast('دستور اجرا ارسال شد', 'success');
            setTimeout(fetchHistory, 1000); // Wait a bit then refresh history
        }
    } catch (error) {
        showToast('خطا در اجرای دستور', 'error');
    }
}

async function fetchHistory() {
    try {
        const response = await fetch(`${API_BASE}/history`);
        const data = await response.json();
        renderHistory(data);
    } catch (error) {
        console.error('History Error', error);
    }
}

// --- UI Updates ---

function updateStatusUI(data) {
    appState.isEnabled = data.enabled;

    // Update Badge
    if (data.enabled) {
        elements.statusDot.className = 'status-dot active';
        elements.statusText.textContent = 'فعال و در حال اجرا';
    } else {
        elements.statusDot.className = 'status-dot inactive';
        elements.statusText.textContent = 'غیرفعال';
    }

    // Update Configs
    elements.valFixedRate.textContent = data.fixedRate ? `${data.fixedRate} ms` : '-';
    elements.valCron.textContent = data.cronExpression || '-';
}

function renderHistory(items) {
    elements.historyCount.textContent = `${items.length} رکورد`;
    elements.historyContainer.innerHTML = '';

    if (items.length === 0) {
        elements.historyContainer.innerHTML = '<div class="empty-state">هنوز اجرایی ثبت نشده است</div>';
        return;
    }

    // Show latest first
    const sortedItems = [...items].reverse();

    sortedItems.forEach(item => {
        const div = document.createElement('div');
        div.className = `history-item ${item.status === 'SUCCESS' ? 'success' : 'failed'}`;

        const date = new Date(item.executionTime).toLocaleTimeString('fa-IR');

        div.innerHTML = `
            <div>
                <span class="history-msg">${item.status === 'SUCCESS' ? '✅' : '❌'} ${item.message}</span>
            </div>
            <span class="history-time">${date}</span>
        `;
        elements.historyContainer.appendChild(div);
    });
}

// --- Utilities ---

function showToast(message, type = 'info') {
    const container = document.getElementById('toastContainer');
    const toast = document.createElement('div');
    toast.className = `toast ${type}`;
    toast.textContent = message;

    container.appendChild(toast);

    // Remove after 3 seconds
    setTimeout(() => {
        toast.style.opacity = '0';
        setTimeout(() => toast.remove(), 300);
    }, 3000);
}
