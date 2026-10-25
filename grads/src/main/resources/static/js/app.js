document.addEventListener('click', function (e) {
    var t = e.target.closest('[data-action]');
    if (!t) return;
    var app = document.getElementById('app');
    if (t.dataset.action === 'menu') app.classList.toggle('menu-open');
    if (t.dataset.action === 'rail') {
        app.classList.toggle('rail');
        try { localStorage.setItem('grads-rail', app.classList.contains('rail') ? '1' : '0'); } catch (err) {}
    }
});

(function () {
    try {
        if (localStorage.getItem('grads-rail') === '1') {
            document.getElementById('app').classList.add('rail');
        }
    } catch (err) {}
})();

function showToast(msg) {
    var el = document.getElementById('toast');
    el.textContent = msg;
    el.classList.add('show');
    setTimeout(function () { el.classList.remove('show'); }, 2200);
}
