/* ==================== DASHBOARD ==================== */

// Bouwblok 	Omschrijving 	   			        Kostprijs per eenheid in € 	    Financiëleopbrengst pereenheid 		Aantalbewoners/medewerkers per eenheid 		Punten voor natuur/leefbaarheid per eenheid op schaal 1-10
//    A 	 	Vrijstaand huis - per m3 			        500 				                12% 					                0,005 								    4
//    B 	 	Rijtjeswoning - per m3 				        400 				                8% 					                    0,01 								    6
//    C 	 	Appartement - per m3 				        300 				                12% 					                0,006 								    5
//    D 	 	Bedrijfsgebouw - per m3 			        200 				                15% 					                0,018 								    2
//    E 	 	Park/groen - per m2 				        150 				                0% 					                    n.v.t. 								    10
//    F 	 	Wegen - per m2 					            100 				                5% 					                    n.v.t. 								    8
//    G 	 	parkeerplaatsen - per m2 			        100 				                10% 					                n.v.t. 								    6
//    H 	 	parkeerplaatsen overdekt - per m2 		    1500 				                15% 					                n.v.t. 								    10
// ABC... zijn bouwblokken deze informatie komt vanuit de blackboard
const DASHBOARD_BLOCKS = {
    A: { name: 'Vrijstaand huis',            unit: 'm³', cost: 500,  revenuePercentage: 0.12, persons: 0.005, personType: 'inwoner',   points: 4  },
    B: { name: 'Rijtjeswoning',              unit: 'm³', cost: 400,  revenuePercentage: 0.08, persons: 0.01,  personType: 'inwoner',   points: 6  },
    C: { name: 'Appartement',                unit: 'm³', cost: 300,  revenuePercentage: 0.12, persons: 0.006, personType: 'inwoner',   points: 5  },
    D: { name: 'Bedrijfsgebouw',             unit: 'm³', cost: 200,  revenuePercentage: 0.15, persons: 0.018, personType: 'werknemer', points: 2  },
    E: { name: 'Park/groen',                 unit: 'm²', cost: 150,  revenuePercentage: 0,    persons: 0,     personType: null,        points: 10 },
    F: { name: 'Wegen',                      unit: 'm²', cost: 100,  revenuePercentage: 0.05, persons: 0,     personType: null,        points: 8  },
    G: { name: 'Parkeerplaatsen',            unit: 'm²', cost: 100,  revenuePercentage: 0.1,  persons: 0,     personType: null,        points: 6  },
    H: { name: 'Parkeerplaatsen overdekt',   unit: 'm²', cost: 1500, revenuePercentage: 0.15, persons: 0,     personType: null,        points: 10 }
};

const TOTAL_SPOORDOK_AREA = 275000;

const GOAL_DEFINITIONS = [
    { id: 'residents', label: 'Inwoners',         target: 3000, direction: 'min', unit: ''  },
    { id: 'workers',   label: 'Werkenden',        target: 500,  direction: 'min', unit: ''  },
    { id: 'nature',    label: 'Natuur/groen',     target: 20,   direction: 'min', unit: '%' },
    { id: 'business',  label: 'Bedrijfsgebouwen', target: 20,   direction: 'max', unit: '%' },
    { id: 'parking',   label: 'Parkeerplekken',   target: 4500, direction: 'min', unit: ''  }
];

// Er zijn parkeerplaatsen(m2PerUncoveredParkingSpot) en parkeerplaatsen overdekt(m2PerCoveredParkingSpot) deze informatie komt ook uit Blackboard.
// Parkplaatsen zijn 5*5(width x height) dat is dus = 25m²
// DEFAULT_PARKING_SPOT_VALUES zijn nu de default waarden
const DEFAULT_PARKING_SPOT_VALUES = {uncovered: 25, covered: 25};

// De parkeer-instellingen
const uncoveredParkingSpotInput = document.getElementById('m2-uncovered');
const coveredParkingSpotInput   = document.getElementById('m2-covered');
const greenRoofCheckbox = document.getElementById('green-roof');

// ABCD.... zijn bouwblokken, bij bouwblok ABCD is elke bouwblok 1m³. Bij EFGH is dat bij elke bouwblok 1m².
// Dus als jij 100 invult bij Vrijstaand huis, zegt de code niet "100 huizen", maar "100 m³ aan vrijstaande huizen"
// Ze zijn nu 0 want je heb nog niks ingevuld.
// Er zijn parkeerplaatsen(m2PerUncoveredParkingSpot) en parkeerplaatsen overdekt(m2PerCoveredParkingSpot) deze informatie komt ook uit Blackboard.
// Parkplaatsen zijn 5*5(width x height) dat is dus = 25m²
const dashboardState = { amounts: createEmptyAmounts(),
    m2PerUncoveredParkingSpot: DEFAULT_PARKING_SPOT_VALUES.uncovered,
    m2PerCoveredParkingSpot: DEFAULT_PARKING_SPOT_VALUES.covered,
    greenRoofOnCoveredParking: true
};

function createEmptyAmounts() {
    return { A: 0, B: 0, C: 0, D: 0, E: 0, F: 0, G: 0, H: 0 };
}

/* ---------- Initialisatie ---------- */
function initDashboard() {
    const tbody = document.getElementById('blocks-tbody');
    if (!tbody) return;

    tbody.innerHTML = '';

    // Bouw de tabelrijen
    Object.keys(DASHBOARD_BLOCKS).forEach(key => {
        const block = DASHBOARD_BLOCKS[key];
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td title="${block.name} — per ${block.unit}">${key}</td>
            <td class="cell-description"     data-block="${key}">${block.name}</td>
            <td><input type="number" class="block-input" data-block="${key}" value="0" min="0" step="100"  title="Vul ${block.unit} in voor ${block.name}"></td>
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
            dashboardState.amounts[input.dataset.block] = parseFloat(input.value) || 0;
            updateDashboard();
        });
    });

    // zorgt dat de velden de defaultwaarden tonen
    if (uncoveredParkingSpotInput) {
        uncoveredParkingSpotInput.value = dashboardState.m2PerUncoveredParkingSpot;
    }
    if (coveredParkingSpotInput) {
        coveredParkingSpotInput.value = dashboardState.m2PerCoveredParkingSpot;
    }

    if (uncoveredParkingSpotInput) uncoveredParkingSpotInput.addEventListener('input', () => {
        dashboardState.m2PerUncoveredParkingSpot = Math.max(1, parseFloat(uncoveredParkingSpotInput.value) || DEFAULT_PARKING_SPOT_VALUES.uncovered);
        updateDashboard();
    });
    if (coveredParkingSpotInput) coveredParkingSpotInput.addEventListener('input', () => {
        dashboardState.m2PerCoveredParkingSpot = Math.max(1, parseFloat(coveredParkingSpotInput.value) || DEFAULT_PARKING_SPOT_VALUES.covered);
        updateDashboard();
    });

    if (greenRoofCheckbox) {
        greenRoofCheckbox.checked = dashboardState.greenRoofOnCoveredParking;
        greenRoofCheckbox.addEventListener('change', () => {
            dashboardState.greenRoofOnCoveredParking = greenRoofCheckbox.checked;
            updateDashboard();
        });
    }

    renderGoals();
    updateDashboard();
}

/* ---------- Berekeningen ---------- */

// Resultaat voor één bouwblok (A t/m H).
class BlockResult {
    constructor(amount, cost, revenue, profit, persons, points) {
        this.amount = amount;
        this.cost = cost;
        this.revenue = revenue;
        this.profit = profit;
        this.persons = persons;
        this.points = points;
    }
}

// Volledig resultaat van het dashboard: alle totalen + per blok.
class DashboardResult {
    constructor() {
        this.results = {};

        this.totalCost = 0;
        this.totalRevenue = 0;
        this.totalProfit = 0;

        this.totalResidents = 0;
        this.totalWorkers = 0;
        this.totalPoints = 0;

        this.totalVolume = 0;       // m³ (bebouwing A–D)
        this.totalArea = 0;         // m² (grond E–H)
        this.businessVolume = 0;    // m³ van blok D

        this.naturePercentage = 0;
        this.businessPercentage = 0;

        this.groundParkingSpots = 0;
        this.coveredParkingSpots = 0;
        this.parkingSpots = 0;

        this.usedArea = 0;
        this.remainingArea = 0;
        this.isAreaExceeded = false;
        this.areaOveruse = 0;
    }
}
function calculateDashboard() {
    const amounts = dashboardState.amounts;
    const result = new DashboardResult();

    Object.keys(DASHBOARD_BLOCKS).forEach(key => {
        const block = DASHBOARD_BLOCKS[key];
        const amount = amounts[key] || 0;

        const cost = amount * block.cost;
        const revenue = cost * (1 + block.revenuePercentage);
        const profit = revenue - cost;
        const persons = amount * block.persons;
        const points = amount * block.points;

        result.results[key] = new BlockResult(amount, cost, revenue, profit, persons, points);

        result.totalCost    += cost;
        result.totalRevenue += revenue;
        result.totalProfit  += profit;
        result.totalPoints  += points;

        if (block.personType === 'inwoner') {
            result.totalResidents += persons;
        }
        if (block.personType === 'werknemer') {
            result.totalWorkers += persons;
        }

        if (block.unit === 'm³') {
            result.totalVolume += amount;
        } else {
            result.totalArea += amount;
        }

        // Bewaar specifiek het volume van bedrijfsgebouwen voor de 20% check
        if (key === 'D') {
            result.businessVolume = amount;
        }

    });

    // Doel 3: "natuur/groen is minstens 20% van de oppervlakte".
    if (dashboardState.greenRoofOnCoveredParking) {
        // Groen kan bovenop overdekte parkeerplek
        result.naturePercentage = ((amounts.E + amounts.H) / TOTAL_SPOORDOK_AREA) * 100;
    } else {
        // Alleen groen (E) telt
        result.naturePercentage = (amounts.E / TOTAL_SPOORDOK_AREA) * 100;
    }

    // Doel 4: "max 20% van gehele bebouwing". Alleen volume (A+B+C+D).
    if (result.totalVolume > 0) {
        result.businessPercentage = (result.businessVolume / result.totalVolume) * 100;
    }

    // Doel 5: 4.500 plekken. De gebruiker vult m² in; wij rekenen om naar plekken.
    result.groundParkingSpots = amounts.G / dashboardState.m2PerUncoveredParkingSpot;
    result.coveredParkingSpots = amounts.H / dashboardState.m2PerCoveredParkingSpot;
    result.parkingSpots = result.groundParkingSpots + result.coveredParkingSpots;


    // Gebruikte oppervlakte (E + F + G + H) alleen m^2
    result.usedArea = amounts.E + amounts.F + amounts.G + amounts.H;

    // Controleer of de gebruikte grond de beschikbare oppervlakte overschrijdt
    result.remainingArea = TOTAL_SPOORDOK_AREA - result.usedArea;
    if (result.remainingArea < 0) {
        result.isAreaExceeded = true;
        result.areaOveruse = -result.remainingArea;
    }

    return {
        result
    };
}

/* ---------- UI updates ---------- */
function updateDashboard() {
    const data = calculateDashboard();

    // Update de tabel
    Object.keys(DASHBOARD_BLOCKS).forEach(key => {
        const result = data.results[key];
        document.querySelector(`.cell-cost[data-block="${key}"]`).textContent    = formatEuro(result.cost);
        document.querySelector(`.cell-revenue[data-block="${key}"]`).textContent = formatEuro(result.revenue);
        document.querySelector(`.cell-profit[data-block="${key}"]`).textContent  = formatEuro(result.profit);
        document.querySelector(`.cell-persons[data-block="${key}"]`).textContent = formatNumber(Math.round(result.persons));
        document.querySelector(`.cell-points[data-block="${key}"]`).textContent  = formatNumber(Math.round(result.points));
    });

    // Waarschuwing als er meer grond gebruikt wordt dan beschikbaar
    const areaWarning = document.getElementById('area-warning');
    if (areaWarning) {
        if (data.isAreaExceeded) {
            areaWarning.style.display = 'block';
            areaWarning.textContent =
                'Let op: je gebruikt ' +
                formatNumber(Math.round(data.areaOveruse)) +
                ' m² meer grond dan beschikbaar (' +
                formatNumber(TOTAL_SPOORDOK_AREA) +
                ' m²).';
        } else {
            areaWarning.style.display = 'none';
        }
    }

    // Update de parkeer-samenvatting
    const parkingSummary = document.getElementById('parking-summary');
    if (parkingSummary) {
        const parkingGoal = GOAL_DEFINITIONS.find(goal => goal.id === 'parking');
        const isParkingGoalAchieved = isGoalAchieved(parkingGoal, data.parkingSpots);

        let statusClass = 'goal-not-met';
        let statusSymbol = '✗';
        if (isParkingGoalAchieved) {
            statusClass = 'goal-met';
            statusSymbol = '✓';
        }

        parkingSummary.innerHTML = `
            <div class="parking-total ${statusClass}">
                Totaal: ${formatNumber(Math.round(data.parkingSpots))} / ${formatNumber(parkingGoal.target)} plekken ${statusSymbol}
            </div>
            <div class="parking-breakdown">
                Onoverdekt: ${formatNumber(Math.round(data.groundParkingSpots))} · Overdekt: ${formatNumber(Math.round(data.coveredParkingSpots))}
            </div>`;
    }

    updateGoals(data);
    updateSummary(data);
}

function updateGoals(data) {

    const currentValues = {
        residents: data.totalResidents,
        workers:   data.totalWorkers,
        nature:    data.naturePercentage,
        business:  data.businessPercentage,
        parking:   data.parkingSpots
    };

    GOAL_DEFINITIONS.forEach(goal => {
        const card = document.querySelector(`.goal-card[data-goal="${goal.id}"]`);
        if (!card) return;

        const currentValue = currentValues[goal.id];
        const isAchieved = isGoalAchieved(goal, currentValue);
        const barWidth = Math.min(100, (currentValue / goal.target) * 100);

        card.querySelector('.goal-current').textContent = formatGoalValue(goal, currentValue);
        card.querySelector('.goal-target').textContent  = formatGoalValue(goal, goal.target);

        const fill = card.querySelector('.goal-fill');
        fill.style.width = barWidth + '%';

        const status = card.querySelector('.goal-status');

        if (isAchieved) {
            fill.className = 'goal-fill met';
            status.textContent = '✓';
            status.className = 'goal-status met';
            card.className = 'goal-card met';
        } else {
            fill.className = 'goal-fill not-met';
            status.textContent = '✗';
            status.className = 'goal-status not-met';
            card.className = 'goal-card not-met';
        }
    });
}

function isGoalAchieved(goal, value) {
    if (goal.direction === 'max') {
        return value <= goal.target;
    }
    return value >= goal.target;
}

function formatGoalValue(goal, value) {
    if (goal.unit === '%') {
        return value.toFixed(1) + '%';
    }
    return formatNumber(Math.round(value));
}

function updateSummary(data) {
    const grid = document.getElementById('summary-grid');
    if (!grid) return;

    const usedAreaItem = {
        label: 'Gebruikte ruimte',
        value: formatNumber(Math.round(data.usedArea)) + ' / ' + formatNumber(TOTAL_SPOORDOK_AREA) + ' m²'
    };
    if (data.isAreaExceeded) {
        usedAreaItem.highlight = false;   // rood
    }

    const summaryItems = [
        { label: 'Volume bebouwing',    value: formatNumber(Math.round(data.totalVolume)) + ' m³' },
        { label: 'Oppervlakte voorz.',  value: formatNumber(Math.round(data.totalArea))   + ' m²' },
        usedAreaItem,
        { label: 'Totale kosten',       value: formatEuro(data.totalCost) },
        { label: 'Totale opbrengst',    value: formatEuro(data.totalRevenue) },
        { label: 'Totale winst',        value: formatEuro(data.totalProfit), highlight: data.totalProfit >= 0 },
        { label: 'Inwoners',            value: formatNumber(Math.round(data.totalResidents)) },
        { label: 'Werknemers',          value: formatNumber(Math.round(data.totalWorkers)) },
        { label: 'Natuurpunten',        value: formatNumber(Math.round(data.totalPoints)) }
    ];

    let htmlString = '';

    summaryItems.forEach(item => {
        let summaryCard = 'summary-card';

        // Als er een highlight property bestaat in het item:
        if (item.highlight !== undefined) {
            if (item.highlight) {
                summaryCard += ' positive'; // Groen
            } else {
                summaryCard += ' negative'; // Rood
            }
        }

        htmlString += `
            <div class="${summaryCard}">
                <div class="summary-label">${item.label}</div>
                <div class="summary-value">${item.value}</div>
            </div>`;
    });

    grid.innerHTML = htmlString;
}

function renderGoals() {
    const grid = document.getElementById('goals-grid');
    if (!grid) return;

    // Bouw de dynamische doelen uit GOAL_DEFINITIONS
    const dynamic = GOAL_DEFINITIONS.map(goal => {
        let targetText = formatGoalValue(goal, goal.target);
        if (goal.direction === 'max') {
            targetText = 'max ' + targetText;
        }
        return {
            id: goal.id,
            label: goal.label,
            target: targetText
        };
    });

    const fixed = [
        { id: 'rail', label: 'Spoorlijnen', value: 'Vast' },
        { id: 'area', label: 'Spoordok',    value: '275.000 m²' }
    ];

    grid.innerHTML =
        dynamic.map(goal => `
            <div class="goal-card" data-goal="${goal.id}">
                <div class="goal-label">${goal.label}</div>
                <div class="goal-values">
                    <span class="goal-current">0</span>
                    <span class="goal-sep">/</span>
                    <span class="goal-target">${goal.target}</span>
                </div>
                <div class="goal-bar">
                    <div class="goal-fill" style="width:0%"></div>
                </div>
                <div class="goal-status">✗</div>
            </div>`
        ).join('') +
        fixed.map(goal => `
            <div class="goal-card met fixed" data-goal="${goal.id}">
                <div class="goal-label">${goal.label}</div>
                <div class="goal-values">${goal.value}</div>
                <div class="goal-status met">✓</div>
            </div>`
        ).join('');
}

/* ---------- Formatters ---------- */
function formatEuro(value) {
    return new Intl.NumberFormat('nl-NL', {
        style: 'currency', currency: 'EUR',
        notation: 'compact', maximumFractionDigits: 1
    }).format(value);
}

function formatNumber(value, decimals = 0) {
    return new Intl.NumberFormat('nl-NL', {
        minimumFractionDigits: decimals,
        maximumFractionDigits: decimals
    }).format(value);
}
function resetParking() {
    dashboardState.m2PerUncoveredParkingSpot = DEFAULT_PARKING_SPOT_VALUES.uncovered;
    dashboardState.m2PerCoveredParkingSpot   = DEFAULT_PARKING_SPOT_VALUES.covered;

    if (uncoveredParkingSpotInput) {
        uncoveredParkingSpotInput.value = DEFAULT_PARKING_SPOT_VALUES.uncovered;
    }
    if (coveredParkingSpotInput)   {
        coveredParkingSpotInput.value   = DEFAULT_PARKING_SPOT_VALUES.covered;
    }

    dashboardState.greenRoofOnCoveredParking = true;
    if (greenRoofCheckbox) {
        greenRoofCheckbox.checked = true;
    }
}

/* ---------- Acties ---------- */
// Zet bouwblokken op 0 en parkeerinstellingen terug naar de defaults, en herberekent.
window.resetDashboard = function resetDashboard() {
    dashboardState.amounts = createEmptyAmounts();
    document.querySelectorAll('.block-input').forEach(i => i.value = 0);
    resetParking();
    updateDashboard();
}

// vult de state met een realistische configuratie (ca. 3.100 inwoners, 540 werknemers, 60.000 m² groen, 4.500 parkeerplekken),
// synchroniseert de invoervelden met de state, en herberekent.
// Alles springt naar groen.
window.loadExample = function loadExample() {
    dashboardState.amounts = {
        A: 20000, B: 100000, C: 320000, D: 30000,
        E: 60000, F: 20000,  G: 40000,  H: 72500
    };
    document.querySelectorAll('.block-input').forEach(i => {
        i.value = dashboardState.amounts[i.dataset.block] || 0;
    });
    resetParking(); // parkeerinstellingen gaat naar default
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
    dashboard.style.display = "flex";
    dashboardBtn.style.display = "none";
    if (!dashboard.dataset.initialized) {
        dashboard.dataset.initialized = "true";
        initDashboard();
    }
};
