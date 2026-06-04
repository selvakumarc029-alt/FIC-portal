(function () {
    const form = document.getElementById("quizForm");
    if (!form) return;

    const cards = Array.from(document.querySelectorAll(".question-card"));
    const prevBtn = document.getElementById("prevBtn");
    const nextBtn = document.getElementById("nextBtn");
    const submitBtn = document.getElementById("submitBtn");
    const timerEl = document.getElementById("timer");
    const progressEl = document.getElementById("quizProgress");
    const storageKey = "fic-quiz-autosave";
    let index = 0;
    let submitted = false;
    let remaining = Number(form.dataset.duration || 30) * 60;

    function restoreAnswers() {
        const saved = JSON.parse(localStorage.getItem(storageKey) || "{}");
        Object.entries(saved).forEach(([name, value]) => {
            const input = form.querySelector(`input[name="${name}"][value="${value}"]`);
            if (input) input.checked = true;
        });
    }

    function saveAnswers() {
        const data = {};
        form.querySelectorAll("input[type='radio']:checked").forEach(input => data[input.name] = input.value);
        localStorage.setItem(storageKey, JSON.stringify(data));
        updateProgress();
    }

    function updateProgress() {
        const answered = form.querySelectorAll("input[type='radio']:checked").length;
        const pct = cards.length === 0 ? 0 : Math.round((answered / cards.length) * 100);
        progressEl.style.width = pct + "%";
        progressEl.textContent = pct + "%";
    }

    function showCard(nextIndex) {
        index = Math.max(0, Math.min(nextIndex, cards.length - 1));
        cards.forEach((card, cardIndex) => card.classList.toggle("active", cardIndex === index));
        prevBtn.disabled = index === 0;
        nextBtn.classList.toggle("d-none", index === cards.length - 1);
        submitBtn.classList.toggle("d-none", index !== cards.length - 1);
        updateProgress();
    }

    function drawTimer() {
        const minutes = Math.floor(remaining / 60).toString().padStart(2, "0");
        const seconds = (remaining % 60).toString().padStart(2, "0");
        timerEl.textContent = `${minutes}:${seconds}`;
        timerEl.classList.toggle("warning", remaining <= 300);
    }

    form.querySelectorAll("input[type='radio']").forEach(input => input.addEventListener("change", saveAnswers));
    prevBtn.addEventListener("click", () => showCard(index - 1));
    nextBtn.addEventListener("click", () => showCard(index + 1));
    form.addEventListener("submit", function (event) {
        if (submitted) {
            event.preventDefault();
            return;
        }
        submitted = true;
        localStorage.removeItem(storageKey);
        submitBtn.disabled = true;
    });

    restoreAnswers();
    showCard(0);
    drawTimer();
    setInterval(function () {
        if (submitted) return;
        remaining -= 1;
        drawTimer();
        if (remaining <= 0) {
            submitted = true;
            form.submit();
        }
    }, 1000);
})();
