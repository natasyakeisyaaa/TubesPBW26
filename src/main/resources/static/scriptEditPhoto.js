// Buka tutup halaman popup
const tombolBukaPopup = document.getElementById('hapusSubmit');
const popupHapus = document.querySelector('.popupAll');
const tombolBatal = document.getElementById('batalHapus');

tombolBukaPopup.addEventListener('click', () => {
    popupHapus.style.display = 'flex';
});

tombolBatal.addEventListener('click', () => {
    popupHapus.style.display = 'none';
});

popupHapus.addEventListener('click', event => {
    if (event.target === popupHapus) {
        popupHapus.style.display = 'none';
    }
});

// Deklarasi variabel
const uploadInput = document.getElementById('uploadPhoto');
const editForm = uploadInput.closest('form');

const previewImage = document.querySelector('.preview img');
const fileName = document.getElementById('fileName');
const fileWarning = document.getElementById('fileWarning');

const description = document.getElementById('deskripsiMemori');
const charCount = document.getElementById('charCount');
const descWarning = document.getElementById('descWarning');

const checkboxes = document.querySelectorAll('input[name="tagIds"]');
const chosenTagContainer = document.getElementById('checkedTags');
const holder = document.querySelector('.tag-placeholder');
const tagWarning = document.getElementById('tagWarning');

const MAX_SIZE = 10 * 1024 * 1024;

const fotoAwal = previewImage.src;
const namaAwal = fileName.textContent;

// Validasi ukuran foto
uploadInput.addEventListener('change', function () {
    let file = this.files[0];

    document.querySelectorAll('.server-error').forEach(el => el.remove());
    fileWarning.hidden = true;

    if (file && file.size > MAX_SIZE) {
        fileWarning.textContent = 'Ukuran foto maksimal 10 MB';
        fileWarning.hidden = false;
        this.value = '';
        file = null;
    }

    previewImage.src = file ? URL.createObjectURL(file) : fotoAwal;
    fileName.textContent = file ? file.name : namaAwal;
});

// Deskripsi memori
function hitungKarakter() {
    charCount.textContent = description.value.length + ' / 120';

    charCount.classList.toggle(
        'limit-reached',
        description.value.length >= 120
    );
}

description.addEventListener('input', hitungKarakter);

description.addEventListener('input', () => {
    document.querySelectorAll('.server-error').forEach(el => el.remove());
    if (description.value.trim()) {
        descWarning.hidden = true;
    }
});

// Memilih tag
function tampilkanWarning(pesan) {
    tagWarning.textContent = pesan;
    tagWarning.hidden = !pesan;
}

function tagTerpilih() {
    return Array.from(checkboxes).filter(cb => cb.checked);
}

function tampilkanTagTerpilih() {
    const chosen = tagTerpilih();
    chosenTagContainer.innerHTML = '';
    holder.hidden = chosen.length > 0;

    chosen.forEach(cb => {
        const singleTag = document.createElement('span');
        singleTag.classList.add('singleTagChosen');
        singleTag.textContent = cb.nextElementSibling.textContent;
        chosenTagContainer.appendChild(singleTag);
    });
}

checkboxes.forEach(checkbox => {
    checkbox.addEventListener('change', function () {
        document.querySelectorAll('.server-error').forEach(el => el.remove());
        if (tagTerpilih().length > 3) {
            this.checked = false;
            tampilkanWarning('Hanya boleh memilih maksimal 3 tag');
        } else {
            tampilkanWarning('');
        }
        tampilkanTagTerpilih();
    });
});

// Cek apakah form sudah sesuai
editForm.addEventListener('submit', event => {
    const descKosong = !description.value.trim();
    const tagKosong = tagTerpilih().length < 1;

    descWarning.textContent = 'Deskripsi tidak boleh kosong';
    descWarning.hidden = !descKosong;

    tampilkanWarning(
        tagKosong ? 'Harus memilih minimal 1 tag' : ''
    );

    if (descKosong || tagKosong) {
        event.preventDefault();
    }
});

hitungKarakter();
tampilkanTagTerpilih();