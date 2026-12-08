/* ==================== DASHBOARD ==================== */

const DASHBOARD_BLOCKS = {
    A: { name: 'Vrijstaand huis',            unit: 'm³', cost: 500,  revPct: 0.12, persons: 0.005, personType: 'inwoner',   points: 4  },
    B: { name: 'Rijtjeswoning',              unit: 'm³', cost: 400,  revPct: 0.08, persons: 0.01,  personType: 'inwoner',   points: 6  },
    C: { name: 'Appartement',                unit: 'm³', cost: 300,  revPct: 0.12, persons: 0.006, personType: 'inwoner',   points: 5  },
    D: { name: 'Bedrijfsgebouw',             unit: 'm³', cost: 200,  revPct: 0.15, persons: 0.018, personType: 'werknemer', points: 2  },
    E: { name: 'Park/groen',                 unit: 'm²', cost: 150,  revPct: 0,    persons: 0,     personType: null,        points: 10 },
    F: { name: 'Wegen',                      unit: 'm²', cost: 100,  revPct: 0.05, persons: 0,     personType: null,        points: 8  },
    G: { name: 'Parkeerplaatsen',            unit: 'm²', cost: 100,  revPct: 0.1,  persons: 0,     personType: null,        points: 6  },
    H: { name: 'Parkeerplaatsen overdekt',   unit: 'm²', cost: 1500, revPct: 0.15, persons: 0,     personType: null,        points: 10 }
};

const TOTAL_SPOORDOK_AREA = 275000;

const dashboardState = {
    quantities: { A: 0, B: 0, C: 0, D: 0, E: 0, F: 0, G: 0, H: 0 },
    m2PerUncoveredSpot: 25,
    m2PerCoveredSpot: 25
};

/* ---------- Initialisatie ---------- */
function initDashboard() {
    const tbody = document.getElementById('blocks-tbody');
    if (!tbody) return;

    tbody.innerHTML = '';
    Object.keys(DASHBOARD_BLOCKS).forEach(key => {
        const b = DASHBOARD_BLOCKS[key];
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td title="${b.name} — per ${b.unit}">${key}</td>
            <td><input type="number" class="block-input" data-block="${key}" value="0" min="0" step="1000"></td>
            <td class="cell-cost"     data-block="${key}">€0</td>
            <td class="cell-revenue"  data-block="${key}">€0</td>
            <td class="cell-profit"   data-block="${key}">€0</td>
            <td class="cell-persons"  data-block="${key}">0</td>
            <td class="cell-points"   data-block="${key}">0</td>
        `;
        tbody.appendChild(tr);
    });

    document.querySelectorAll('.block-input').forEach(input => {
        input.addEventListener('input', () => {
            dashboardState.quantities[input.dataset.block] = parseFloat(input.value) || 0;
            updateDashboard();
        });
    });

    const uncov = document.getElementById('m2-uncovered');
    const cov   = document.getElementById('m2-covered');
    if (uncov) uncov.addEventListener('input', () => {
        dashboardState.m2PerUncoveredSpot = Math.max(1, parseFloat(uncov.value) || 25);
        updateDashboard();
    });
    if (cov) cov.addEventListener('input', () => {
        dashboardState.m2PerCoveredSpot = Math.max(1, parseFloat(cov.value) || 25);
        updateDashboard();
    });

    renderGoals();
    updateDashboard();
}

/* ---------- Berekeningen ---------- */
function calculateDashboard() {
    const q = dashboardState.quantities;
    const results = {};
    let totalCost = 0, totalRevenue = 0, totalProfit = 0;
    let totalResidents = 0, totalWorkers = 0, totalPoints = 0;
    let totalVolume = 0, totalArea = 0, businessVolume = 0;
    let weightedPointsSum = 0, weightedPointsQty = 0;

    Object.keys(DASHBOARD_BLOCKS).forEach(key => {
        const b = DASHBOARD_BLOCKS[key];
        const qty = q[key] || 0;
        const cost = qty * b.cost;
        const revenue = cost * (1 + b.revPct);
        const profit = revenue - cost;
        const persons = qty * b.persons;
        const points = qty * b.points;

        results[key] = { qty, cost, revenue, profit, persons, points };

        totalCost    += cost;
        totalRevenue += revenue;
        totalProfit  += profit;
        totalPoints  += points;

        if (b.personType === 'inwoner')   totalResidents += persons;
        if (b.personType === 'werknemer') totalWorkers   += persons;

        if (b.unit === 'm³') totalVolume += qty;
        else                 totalArea   += qty;

        if (key === 'D') businessVolume = qty;

        if (qty > 0) {
            weightedPointsSum += qty * b.points;
            weightedPointsQty += qty;
        }
    });

    const naturePct   = TOTAL_SPOORDOK_AREA > 0 ? (q.E / TOTAL_SPOORDOK_AREA) * 100 : 0;
    const businessPct = totalVolume > 0 ? (businessVolume / totalVolume) * 100 : 0;
    const parkingSpots = (q.G / dashboardState.m2PerUncoveredSpot) + (q.H / dashboardState.m2PerCoveredSpot);
    const avgNatureScore = weightedPointsQty > 0 ? weightedPointsSum / weightedPointsQty : 0;

    return {
        results, totalCost, totalRevenue, totalProfit,
        totalResidents, totalWorkers, totalPoints,
        totalVolume, totalArea, naturePct, businessPct,
        parkingSpots, avgNatureScore,
        usedArea: q.E + q.F + q.G + q.H
    };
}

/* ---------- UI updates ---------- */
function updateDashboard() {
    const data = calculateDashboard();

    Object.keys(DASHBOARD_BLOCKS).forEach(key => {
        const r = data.results[key];
        document.querySelector(`.cell-cost[data-block="${key}"]`).textContent    = formatEuro(r.cost);
        document.querySelector(`.cell-revenue[data-block="${key}"]`).textContent = formatEuro(r.revenue);
        document.querySelector(`.cell-profit[data-block="${key}"]`).textContent  = formatEuro(r.profit);
        document.querySelector(`.cell-persons[data-block="${key}"]`).textContent = formatNumber(Math.round(r.persons));
        document.querySelector(`.cell-points[data-block="${key}"]`).textContent  = formatNumber(Math.round(r.points));
    });

    const parkSummary = document.getElementById('parking-summary');
    if (parkSummary) {
        const gSpots = dashboardState.quantities.G / dashboardState.m2PerUncoveredSpot;
        const hSpots = dashboardState.quantities.H / dashboardState.m2PerCoveredSpot;
        const met = data.parkingSpots >= 4500;
        parkSummary.innerHTML = `
            <div class="parking-total ${met ? 'goal-met' : 'goal-not-met'}">
                Totaal: ${formatNumber(Math.round(data.parkingSpots))} / 4.500 plekken ${met ? '✓' : '✗'}
            </div>
            <div class="parking-breakdown">
                Onoverdekt: ${formatNumber(Math.round(gSpots))} · Overdekt: ${formatNumber(Math.round(hSpots))}
            </div>`;
    }

    updateGoals(data);
    updateSummary(data);
}

function updateGoals(data) {
    const defs = [
        { id: 'residents', current: data.totalResidents, target: 3000, check: v => v >= 3000, fmt: v => formatNumber(Math.round(v)) },
        { id: 'workers',   current: data.totalWorkers,   target: 500,  check: v => v >= 500,  fmt: v => formatNumber(Math.round(v)) },
        { id: 'nature',    current: data.naturePct,      target: 20,   check: v => v >= 20,   fmt: v => v.toFixed(1) + '%' },
        { id: 'business',  current: data.businessPct,    target: 20,   check: v => v <= 20,   fmt: v => v.toFixed(1) + '%' },
        { id: 'parking',   current: data.parkingSpots,   target: 4500, check: v => v >= 4500, fmt: v => formatNumber(Math.round(v)) }
    ];

    defs.forEach(g => {
        const card = document.querySelector(`.goal-card[data-goal="${g.id}"]`);
        if (!card) return;
        const met = g.check(g.current);
        const pct = Math.min(100, (g.current / g.target) * 100);

        card.querySelector('.goal-current').textContent = g.fmt(g.current);
        card.querySelector('.goal-target').textContent  = g.fmt(g.target);
        const fill = card.querySelector('.goal-fill');
        fill.style.width = pct + '%';
        fill.className = 'goal-fill ' + (met ? 'met' : 'not-met');

        const status = card.querySelector('.goal-status');
        status.textContent = met ? '✓' : '✗';
        status.className = 'goal-status ' + (met ? 'met' : 'not-met');

        card.className = 'goal-card ' + (met ? 'met' : 'not-met');
    });
}

function updateSummary(data) {
    const grid = document.getElementById('summary-grid');
    if (!grid) return;

    const items = [
        { label: 'Volume bebouwing',    value: formatNumber(Math.round(data.totalVolume)) + ' m³' },
        { label: 'Oppervlakte voorz.',  value: formatNumber(Math.round(data.totalArea))   + ' m²' },
        { label: 'Gebruikte ruimte',    value: formatNumber(Math.round(data.usedArea))    + ' m²' },
        { label: 'Totale kosten',       value: formatEuro(data.totalCost) },
        { label: 'Totale opbrengst',    value: formatEuro(data.totalRevenue) },
        { label: 'Totale winst',        value: formatEuro(data.totalProfit), highlight: data.totalProfit >= 0 },
        { label: 'Inwoners',            value: formatNumber(Math.round(data.totalResidents)) },
        { label: 'Werknemers',          value: formatNumber(Math.round(data.totalWorkers)) },
        { label: 'Natuurpunten',        value: formatNumber(Math.round(data.totalPoints)) },
        { label: 'Gem. natuurscores',   value: data.avgNatureScore.toFixed(1) + ' / 10' }
    ];

    grid.innerHTML = items.map(i => `
        <div class="summary-card ${i.highlight !== undefined ? (i.highlight ? 'positive' : 'negative') : ''}">
            <div class="summary-label">${i.label}</div>
            <div class="summary-value">${i.value}</div>
        </div>`).join('');
}

function renderGoals() {
    const grid = document.getElementById('goals-grid');
    if (!grid) return;

    const dynamic = [
        { id: 'residents', label: 'Inwoners',         target: '3.000'   },
        { id: 'workers',   label: 'Werkenden',        target: '500'     },
        { id: 'nature',    label: 'Natuur/groen',     target: '20%'     },
        { id: 'business',  label: 'Bedrijfsgebouwen', target: 'max 20%' },
        { id: 'parking',   label: 'Parkeerplekken',   target: '4.500'   }
    ];
    const fixed = [
        { id: 'rail', label: 'Spoorlijnen', value: 'Vast' },
        { id: 'area', label: 'Spoordok',    value: '275.000 m²' }
    ];

    grid.innerHTML =
        dynamic.map(g => `
            <div class="goal-card" data-goal="${g.id}">
                <div class="goal-label">${g.label}</div>
                <div class="goal-values">
                    <span class="goal-current">0</span>
                    <span class="goal-sep">/</span>
                    <span class="goal-target">${g.target}</span>
                </div>
                <div class="goal-bar"><div class="goal-fill" style="width:0%"></div></div>
                <div class="goal-status">✗</div>
            </div>`).join('') +
        fixed.map(g => `
            <div class="goal-card met fixed" data-goal="${g.id}">
                <div class="goal-label">${g.label}</div>
                <div class="goal-values">${g.value}</div>
                <div class="goal-status met">✓</div>
            </div>`).join('');
}

/* ---------- Formatters ---------- */
function formatEuro(v) {
    return new Intl.NumberFormat('nl-NL', {
        style: 'currency', currency: 'EUR',
        notation: 'compact', maximumFractionDigits: 1
    }).format(v);
}

function formatNumber(v, decimals = 0) {
    return new Intl.NumberFormat('nl-NL', {
        minimumFractionDigits: decimals,
        maximumFractionDigits: decimals
    }).format(v);
}

/* ---------- Acties ---------- */
window.resetDashboard = function resetDashboard() {
    dashboardState.quantities = { A: 0, B: 0, C: 0, D: 0, E: 0, F: 0, G: 0, H: 0 };
    document.querySelectorAll('.block-input').forEach(i => i.value = 0);
    updateDashboard();
}

window.loadExample = function loadExample() {
    dashboardState.quantities = {
        A: 20000, B: 100000, C: 320000, D: 30000,
        E: 60000, F: 20000,  G: 40000,  H: 72500
    };
    document.querySelectorAll('.block-input').forEach(i => {
        i.value = dashboardState.quantities[i.dataset.block] || 0;
    });
    updateDashboard();
}

/* ---------- Open/minimize (bestaande functionaliteit behouden) ---------- */
const dashboard = document.getElementById("dashboard");
const dashboardBtn = document.getElementById("dashboard-btn");

window.minimizeDash = function minimizeDash() {
    dashboard.style.display = "none";
    dashboardBtn.style.display = "block";
};

window.openDash = function openDash() {
    dashboard.style.display = "flex";   // ← was "block"
    dashboardBtn.style.display = "none";
    if (!dashboard.dataset.initialized) {
        dashboard.dataset.initialized = "true";
        initDashboard();
    }
};
