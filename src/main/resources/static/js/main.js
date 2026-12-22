(function () {
    var path = location.pathname.replace(/\/+$/, '') || '/';
    document.querySelectorAll('.navbar-pizza a.nav-link[href]').forEach(function (a) {
        var href = a.getAttribute('href').split('?')[0].replace(/\/+$/, '') || '/';
        var active = href === path || (href !== '/' && path.indexOf(href + '/') === 0);
        if (active) {
            a.classList.add('active');
            a.setAttribute('aria-current', 'page');
        }
    });
})();

document.addEventListener('click', function (e) {
    var btn = e.target.closest('[data-qty-step]');
    if (!btn) return;

    var box = btn.closest('.qty');
    var input = box.querySelector('.qty-input');
    var min = parseInt(input.min || '1', 10);
    var max = parseInt(input.max || '99', 10);
    var next = (parseInt(input.value, 10) || min) + parseInt(btn.dataset.qtyStep, 10);

    input.value = Math.min(max, Math.max(min, next));
    input.dispatchEvent(new Event('change', {bubbles: true}));
});

function syncQty(box) {
    var input = box.querySelector('.qty-input');
    var minus = box.querySelector('[data-qty-step="-1"]');
    var plus = box.querySelector('[data-qty-step="1"]');
    var min = parseInt(input.min || '1', 10);
    var max = parseInt(input.max || '99', 10);
    var value = parseInt(input.value, 10) || min;

    if (minus) minus.disabled = value <= min;
    if (plus) plus.disabled = value >= max;
}

document.querySelectorAll('.qty').forEach(syncQty);

document.addEventListener('change', function (e) {
    var input = e.target.closest('.qty-input');
    if (!input) return;

    var min = parseInt(input.min || '1', 10);
    var max = parseInt(input.max || '99', 10);
    input.value = Math.min(max, Math.max(min, parseInt(input.value, 10) || min));

    syncQty(input.closest('.qty'));

    if (input.hasAttribute('data-autosubmit') && input.form) {
        input.form.submit();
    }
});