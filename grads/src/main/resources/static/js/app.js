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

//App-dialog - add and delete form
var appDialog = document.getElementById('app-dialog');

function openAppDialog(btn){
    var editing = !!btn;
    var d = editing ? btn.dataset : {};
    var base = appDialog.dataset.base;
    var form = document.getElementById('app-form');
    var sel = document.getElementById('universityId');

    document.getElementById('dlg-title').textContent = editing ? 'Edit application' : 'Add application';
    form.setAttribute('action', editing ? base + '/' + d.id + '/update' : base + '/add');

    // university picker in add mode, read-only name in edit mode
    document.getElementById('uni-add').hidden = editing;
    document.getElementById('uni-edit').hidden = !editing;
    sel.disabled = editing;
    sel.required = !editing;
    sel.value = '';
    document.getElementById('newuni').hidden = true;
    document.getElementById('newName').required = false;
    document.getElementById('uni-static').textContent =
        editing ? (d.university + (d.program ? ' : ' + d.program: '')) : '';

    document.getElementById('f-status').value = d.status || 'not_started';
    document.getElementById('f-route').value = d.route || '';
    document.getElementById('openingDate').value = d.opening || '';
    document.getElementById('deadline').value = d.deadline || '';
    document.getElementById('f-fee').value = d.fee || '';
    document.getElementById('deadline').min = d.opening || '';

    var del = document.getElementById('btn-delete');
    del.hidden = !editing;
    if (editing) document.getElementById('delete-form').setAttribute('action', base + '/' + d.id + '/delete');

    document.getElementById('app').classList.remove('menu-open');
    appDialog.showModal();
}

document.addEventListener('click', function (e){
    var t = e.target.closest('[data-action]');

    if (t) {
        if (t.dataset.action === 'add-app') openAppDialog(null);
        if (t.dataset.action ==='edit-app') openAppDialog(t);
        if (t.dataset.action === 'dlg-close') appDialog.close();
    }
    if (e.target === appDialog) appDialog.close(); //clicking on the backdrop
});

document.getElementById('universityId').addEventListener('change', function (){
   var isNew = this.value === 'new';
   document.getElementById('newuni').hidden = !isNew;
   document.getElementById('newName').required = isNew;
});

document.getElementById('openingDate').addEventListener('change', function(){
    document.getElementById('deadline').min = this.value || '';
});
