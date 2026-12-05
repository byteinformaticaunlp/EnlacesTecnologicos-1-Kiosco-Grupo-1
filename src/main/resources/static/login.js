/* Comportamiento de la pantalla de ingreso (demostración).
   El HTML y el CSS funcionan solos; este archivo solo les da vida.
   TODO: reemplazar validar() por una llamada a la API de login. */
(() => {
    const PIN_LARGO = 4;
    const form = document.getElementById('form-login');
    const campoNombre = document.getElementById('campo-nombre');
    const campoPin = document.getElementById('campo-pin')

    const $ = (s) => document.querySelector(s);
    const lugares = document.querySelectorAll('.pin__lugar');
    let actual = null;
    let pin = '';

    function mensaje(texto, tipo = '') {
        const m = $('#mensaje');
        m.textContent = texto;
        m.className = 'mensaje ' + tipo;
    }

    function pintarPin() {
        lugares.forEach((l, i) => l.classList.toggle('lleno', i < pin.length));
    }

    function elegirUsuario(id) {
        actual = id;
        pin = '';
        pintarPin();
        mensaje('');
        document.querySelectorAll('.usuario').forEach((b) =>
            b.setAttribute('aria-pressed', String(b.dataset.usuario === id)));
    }

    function agregar(digito) {
        if (!actual) return mensaje('Elegí tu usuario primero', 'error');
        if (pin.length >= PIN_LARGO) return;
        pin += digito;
        pintarPin();
        if (pin.length === PIN_LARGO) validar();
    }

    function borrar() {
        pin = pin.slice(0, -1);
        pintarPin();
    }

    function validar() {
        campoNombre.value = actual;
        campoPin.value = pin;

        form.submit();
    }

    document.querySelectorAll('.usuario').forEach((b) =>
        b.addEventListener('click', () => elegirUsuario(b.dataset.usuario)));

    $('#teclado').addEventListener('click', (e) => {
        const t = e.target.closest('[data-tecla]');
        if (t) agregar(t.dataset.tecla);
    });

    $('#borrar').addEventListener('click', borrar);

    document.addEventListener('keydown', (e) => {
        if ($('#pantalla-ingreso').hidden) return;
        if (/^[0-9]$/.test(e.key)) agregar(e.key);
        else if (e.key === 'Backspace') borrar();
    });
})();