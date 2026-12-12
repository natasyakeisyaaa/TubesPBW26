// Variabel 
const uploadInput = document.getElementById('uploadPhoto');
const previewImage = document.getElementById('previewImage');
const previewText = document.getElementById('previewText');
const fileName = document.getElementById('fileName');
const fileWarning = document.getElementById('fileWarning');

const description = document.getElementById('deskripsiMemori');
const charCount = document.getElementById('charCount');
const descWarning = document.getElementById('descWarning');

const checkboxes = document.querySelectorAll('input[name="tagIds"]');
const chosenTagContainer = document.getElementById('checkedTags');
const holder = document.querySelector('.tag-placeholder');
const tagWarning = document.getElementById('tagWarning');

const uploadForm = document.getElementById('uploadForm');

const MAX_SIZE = 10 * 1024 * 1024;

// Validasi Foto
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

    previewImage.hidden = !file;
    previewText.hidden = file;
    fileName.textContent = file ? file.name : '';

    if (file) {
        previewImage.src = URL.createObjectURL(file);
    }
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

// Cek apakah isi form sudah sesuai
description.addEventListener('input', () => {
    if (description.value.trim()) {
        descWarning.hidden = true;
    }
});

uploadForm.addEventListener('submit', event => {
    const fotoKosong = !uploadInput.files.length;
    const descKosong = !description.value.trim();
    const tagKosong = tagTerpilih().length < 1;

    fileWarning.textContent = 'Pilih foto terlebih dahulu';
    fileWarning.hidden = !fotoKosong;

    descWarning.textContent = 'Deskripsi tidak boleh kosong';
    descWarning.hidden = !descKosong;

    tampilkanWarning(
        tagKosong ? 'Harus memilih minimal 1 tag' : ''
    );

    //gagal kirim kalau salah satu kosong
    if (fotoKosong || descKosong || tagKosong) {
        event.preventDefault();
    }
});

hitungKarakter();
tampilkanTagTerpilih();
