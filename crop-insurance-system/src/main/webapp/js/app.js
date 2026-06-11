// PMFBY Crop Insurance - Main Application Script

// API Configuration
const API_BASE = '/crop-insurance/api';

// Page content templates
const pages = {
    dashboard: {
        title: 'Dashboard',
        load: loadDashboard
    },
    'submit-claim': {
        title: 'Submit Claim',
        load: loadSubmitClaimForm
    },
    'track-claim': {
        title: 'Track Claim',
        load: loadTrackClaimForm
    },
    assessments: {
        title: 'Assessments',
        load: loadAssessments
    },
    settlements: {
        title: 'Settlements',
        load: loadSettlements
    },
    analytics: {
        title: 'Analytics',
        load: loadAnalytics
    }
};

// Main page loader
function loadPage(pageName) {
    const page = pages[pageName];
    if (page && page.load) {
        page.load();
        document.title = `${page.title} - PMFBY Crop Insurance`;
    }
}

// Initialize app on page load
document.addEventListener('DOMContentLoaded', function() {
    loadPage('dashboard');
});

// Dashboard content
function loadDashboard() {
    const content = `
        <div class="card">
            <h2 class="card-title">Dashboard</h2>
            <p class="card-subtitle">Overview of crop insurance claims management</p>
        </div>

        <div class="grid">
            <div class="grid-item">
                <h3>📊 Total Claims</h3>
                <div class="value" id="total-claims">0</div>
                <div class="label">Claims submitted</div>
            </div>
            <div class="grid-item">
                <h3>✅ Paid Claims</h3>
                <div class="value" id="paid-claims">0</div>
                <div class="label">Successfully settled</div>
            </div>
            <div class="grid-item">
                <h3>⏳ Pending Claims</h3>
                <div class="value" id="pending-claims">0</div>
                <div class="label">Awaiting assessment</div>
            </div>
            <div class="grid-item">
                <h3>💰 Total Payout</h3>
                <div class="value" id="total-payout">₹0</div>
                <div class="label">Amount paid to farmers</div>
            </div>
        </div>

        <div class="card">
            <h3 class="card-title">System Performance</h3>
            <div class="grid">
                <div>
                    <strong>Average Processing Time:</strong>
                    <p id="avg-processing">Loading...</p>
                </div>
                <div>
                    <strong>Settlement Rate:</strong>
                    <p id="settlement-rate">Loading...</p>
                </div>
            </div>
        </div>

        <div class="card">
            <h3 class="card-title">Recent Activities</h3>
            <p>System ready for claim processing. Click "Submit Claim" to begin.</p>
        </div>
    `;

    document.getElementById('content-area').innerHTML = content;
    fetchDashboardData();
}

function fetchDashboardData() {
    // Fetch statistics from API
    fetch(`${API_BASE}/claim-stats?action=statistics`)
        .then(response => response.json())
        .then(data => {
            document.getElementById('total-claims').textContent = data.totalClaims || 0;
            document.getElementById('paid-claims').textContent = data.paidClaims || 0;
            document.getElementById('pending-claims').textContent = data.pendingClaims || 0;
            const totalPaid = data.totalPaidAmount ? `₹${data.totalPaidAmount}` : '₹0';
            document.getElementById('total-payout').textContent = totalPaid;
        })
        .catch(error => console.log('Using demo data:', error));

    // Fetch average processing days
    fetch(`${API_BASE}/claim-stats?action=avgProcessing`)
        .then(response => response.json())
        .then(data => {
            const days = data.averageProcessingDays || 5;
            document.getElementById('avg-processing').textContent = `${days} days`;
        })
        .catch(error => console.log('Error:', error));
}

// Submit Claim Form
function loadSubmitClaimForm() {
    const content = `
        <div class="card">
            <h2 class="card-title">Submit New Claim</h2>
            <p class="card-subtitle">File a claim for crop loss</p>
        </div>

        <div class="card">
            <form id="claim-form">
                <div class="form-group">
                    <label for="farmer-id">Farmer ID *</label>
                    <input type="number" id="farmer-id" required placeholder="Enter farmer ID">
                </div>

                <div class="form-group">
                    <label for="policy-id">Policy ID *</label>
                    <input type="number" id="policy-id" required placeholder="Enter policy ID">
                </div>

                <div class="form-group">
                    <label for="loss-type">Type of Loss *</label>
                    <select id="loss-type" required>
                        <option value="">Select loss type</option>
                        <option value="DROUGHT">Drought</option>
                        <option value="FLOOD">Flood</option>
                        <option value="HAIL">Hail</option>
                        <option value="PEST">Pest Infestation</option>
                        <option value="DISEASE">Disease</option>
                        <option value="FIRE">Fire</option>
                        <option value="OTHER">Other</option>
                    </select>
                </div>

                <div class="form-group">
                    <label for="loss-description">Loss Description *</label>
                    <textarea id="loss-description" required placeholder="Describe the loss in detail..."></textarea>
                </div>

                <div class="form-group">
                    <label for="estimated-loss">Estimated Loss Percentage (%) *</label>
                    <input type="number" id="estimated-loss" required min="0" max="100" placeholder="Enter percentage">
                </div>

                <div class="btn-group">
                    <button type="submit" class="btn btn-primary">Submit Claim</button>
                    <button type="reset" class="btn btn-secondary">Clear Form</button>
                </div>
            </form>

            <div id="submit-message"></div>
        </div>
    `;

    document.getElementById('content-area').innerHTML = content;

    document.getElementById('claim-form').addEventListener('submit', function(e) {
        e.preventDefault();
        submitClaim();
    });
}

function submitClaim() {
    const farmerId = document.getElementById('farmer-id').value;
    const policyId = document.getElementById('policy-id').value;
    const lossType = document.getElementById('loss-type').value;
    const description = document.getElementById('loss-description').value;
    const estimatedLoss = document.getElementById('estimated-loss').value;

    const params = new URLSearchParams({
        action: 'submitClaim',
        farmerId: farmerId,
        policyId: policyId,
        lossType: lossType,
        description: description,
        estimatedLoss: estimatedLoss
    });

    fetch(`${API_BASE}/claim`, {
        method: 'POST',
        body: params
    })
    .then(response => response.json())
    .then(data => {
        const messageDiv = document.getElementById('submit-message');
        if (data.success) {
            messageDiv.innerHTML = `<div class="alert alert-success">✓ ${data.message}<br>Claim ID: ${data.claimId}</div>`;
            document.getElementById('claim-form').reset();
            setTimeout(() => {
                messageDiv.innerHTML = '';
            }, 5000);
        } else {
            messageDiv.innerHTML = `<div class="alert alert-error">✗ ${data.message}</div>`;
        }
    })
    .catch(error => {
        document.getElementById('submit-message').innerHTML = 
            `<div class="alert alert-error">✗ Error: ${error.message}</div>`;
    });
}

// Track Claim Form
function loadTrackClaimForm() {
    const content = `
        <div class="card">
            <h2 class="card-title">Track Your Claim</h2>
            <p class="card-subtitle">Check the status of your claim</p>
        </div>

        <div class="card">
            <div class="form-group">
                <label for="track-farmer-id">Enter Farmer ID</label>
                <input type="number" id="track-farmer-id" placeholder="Enter your farmer ID">
            </div>
            <button class="btn btn-primary" onclick="searchClaims()">Search Claims</button>
        </div>

        <div id="claims-results"></div>
    `;

    document.getElementById('content-area').innerHTML = content;
}

function searchClaims() {
    const farmerId = document.getElementById('track-farmer-id').value;
    if (!farmerId) {
        alert('Please enter a farmer ID');
        return;
    }

    fetch(`${API_BASE}/claims?action=byFarmer&farmerId=${farmerId}`)
        .then(response => response.json())
        .then(claims => {
            displayClaimsTable(claims);
        })
        .catch(error => {
            document.getElementById('claims-results').innerHTML = 
                `<div class="alert alert-error">Error loading claims: ${error.message}</div>`;
        });
}

function displayClaimsTable(claims) {
    if (!claims || claims.length === 0) {
        document.getElementById('claims-results').innerHTML = 
            '<div class="alert alert-info">No claims found for this farmer.</div>';
        return;
    }

    let html = '<div class="card"><h3 class="card-title">Your Claims</h3><table class="table"><thead><tr>' +
        '<th>Claim ID</th><th>Claim Number</th><th>Loss Type</th><th>Status</th><th>Date</th></tr></thead><tbody>';

    claims.forEach(claim => {
        const statusBadge = getStatusBadge(claim.status);
        html += `<tr>
            <td>${claim.claimId}</td>
            <td>${claim.claimNumber}</td>
            <td>${claim.lossType}</td>
            <td>${statusBadge}</td>
            <td>${claim.claimDate}</td>
        </tr>`;
    });

    html += '</tbody></table></div>';
    document.getElementById('claims-results').innerHTML = html;
}

function getStatusBadge(status) {
    const badgeMap = {
        'SUBMITTED': '<span class="badge badge-info">Submitted</span>',
        'PENDING_ASSESSMENT': '<span class="badge badge-warning">Pending Assessment</span>',
        'ASSESSED': '<span class="badge badge-warning">Assessed</span>',
        'APPROVED': '<span class="badge badge-success">Approved</span>',
        'PAID': '<span class="badge badge-success">Paid</span>',
        'REJECTED': '<span class="badge badge-danger">Rejected</span>'
    };
    return badgeMap[status] || status;
}

// Assessments Page
function loadAssessments() {
    const content = `
        <div class="card">
            <h2 class="card-title">Loss Assessments</h2>
            <p class="card-subtitle">Manage crop loss assessments</p>
            <button class="btn btn-primary" onclick="loadPendingClaims()">Load Pending Claims</button>
        </div>
        <div id="assessments-content"></div>
    `;

    document.getElementById('content-area').innerHTML = content;
    loadPendingClaims();
}

function loadPendingClaims() {
    fetch(`${API_BASE}/claims?action=pending`)
        .then(response => response.json())
        .then(claims => {
            displayPendingClaims(claims);
        })
        .catch(error => console.log('Error:', error));
}

function displayPendingClaims(claims) {
    if (!claims || claims.length === 0) {
        document.getElementById('assessments-content').innerHTML = 
            '<div class="card"><p>No pending claims for assessment.</p></div>';
        return;
    }

    let html = '<div class="card"><h3>Pending Claims for Assessment</h3><table class="table"><thead><tr>' +
        '<th>Claim ID</th><th>Farmer ID</th><th>Loss Type</th><th>Loss %</th><th>Action</th></tr></thead><tbody>';

    claims.forEach(claim => {
        html += `<tr>
            <td>${claim.claimId}</td>
            <td>${claim.farmerId}</td>
            <td>${claim.lossType}</td>
            <td>${claim.estimatedLossPercentage || 'N/A'}%</td>
            <td><button class="btn btn-primary" onclick="assessClaim(${claim.claimId})">Assess</button></td>
        </tr>`;
    });

    html += '</tbody></table></div>';
    document.getElementById('assessments-content').innerHTML = html;
}

function assessClaim(claimId) {
    const assessorName = prompt('Enter assessor name:');
    if (!assessorName) return;

    const lossPercentage = prompt('Enter assessed loss percentage:');
    if (!lossPercentage) return;

    // Update claim status to ASSESSED
    const params = new URLSearchParams({
        action: 'updateStatus',
        claimId: claimId,
        status: 'ASSESSED'
    });

    fetch(`${API_BASE}/claim`, {
        method: 'POST',
        body: params
    })
    .then(response => response.json())
    .then(data => {
        if (data.success) {
            alert('Claim assessed successfully!');
            loadPendingClaims();
        }
    });
}

// Settlements Page
function loadSettlements() {
    const content = `
        <div class="card">
            <h2 class="card-title">Claim Settlements</h2>
            <p class="card-subtitle">Process and track claim settlements</p>
            <button class="btn btn-primary" onclick="loadAssessedClaims()">Load Assessed Claims</button>
        </div>
        <div id="settlements-content"></div>
    `;

    document.getElementById('content-area').innerHTML = content;
    loadAssessedClaims();
}

function loadAssessedClaims() {
    // Placeholder for loading assessed claims
    document.getElementById('settlements-content').innerHTML = 
        '<div class="card"><p>Settlement management interface ready.</p></div>';
}

// Analytics Page
function loadAnalytics() {
    const content = `
        <div class="card">
            <h2 class="card-title">Analytics & Reports</h2>
            <p class="card-subtitle">System performance metrics and insights</p>
        </div>

        <div class="grid">
            <div class="grid-item">
                <h3>Claims Processing</h3>
                <div id="claims-chart">
                    <p>Chart loading...</p>
                </div>
            </div>
            <div class="grid-item">
                <h3>Settlement Status</h3>
                <div id="settlement-chart">
                    <p>Chart loading...</p>
                </div>
            </div>
        </div>

        <div class="card">
            <h3>Key Metrics</h3>
            <ul style="list-style: none; padding: 0;">
                <li style="padding: 8px; border-bottom: 1px solid #eee;">📈 Claims Submitted: <strong id="metric-submitted">0</strong></li>
                <li style="padding: 8px; border-bottom: 1px solid #eee;">✅ Claims Approved: <strong id="metric-approved">0</strong></li>
                <li style="padding: 8px; border-bottom: 1px solid #eee;">💰 Total Payout: <strong id="metric-payout">₹0</strong></li>
                <li style="padding: 8px;">⏱️ Avg Processing: <strong id="metric-processing">0 days</strong></li>
            </ul>
        </div>
    `;

    document.getElementById('content-area').innerHTML = content;
    fetchAnalytics();
}

function fetchAnalytics() {
    fetch(`${API_BASE}/claim-stats?action=statistics`)
        .then(response => response.json())
        .then(data => {
            document.getElementById('metric-submitted').textContent = data.totalClaims || 0;
            document.getElementById('metric-approved').textContent = data.paidClaims || 0;
            document.getElementById('metric-payout').textContent = 
                data.totalPaidAmount ? `₹${data.totalPaidAmount}` : '₹0';
        })
        .catch(error => console.log('Error:', error));

    fetch(`${API_BASE}/claim-stats?action=avgProcessing`)
        .then(response => response.json())
        .then(data => {
            document.getElementById('metric-processing').textContent = 
                `${data.averageProcessingDays || 0} days`;
        })
        .catch(error => console.log('Error:', error));
}

// Utility function to format currency
function formatCurrency(amount) {
    return new Intl.NumberFormat('en-IN', {
        style: 'currency',
        currency: 'INR'
    }).format(amount);
}
