const tombolBukaPopup = document.getElementById("hapusSubmit");
const popupHapus = document.querySelector(".popupAll");
const tombolBatal = document.getElementById("batalHapus");

tombolBukaPopup.addEventListener("click", function () {
    popupHapus.style.display = "flex";
});


tombolBatal.addEventListener("click", function () {
    popupHapus.style.display = "none";
});

popupHapus.addEventListener("click", function (event) {
    if (event.target === popupHapus) {
        popupHapus.style.display = "none";
    }
});

const uploadInput = document.getElementById('uploadPhoto');
const previewImage = document.getElementById('previewImage');
const previewText = document.getElementById('previewText');
const fileName = document.getElementById('fileName');

uploadInput.addEventListener('change', function () {
    const file = this.files[0];

    if (file) {
        const imageURL = URL.createObjectURL(file);

        previewImage.src = imageURL;
        previewImage.hidden = false;
        previewText.hidden = true;

        fileName.textContent = file.name;
    }
    else {
        previewImage.hidden = true;
        previewText.hidden = false;
        fileName.textContent = '';
    }
});

// Untuk bagian check banyaknya tag 
const checkboxes = document.querySelectorAll('input[name="tagIds"]');
const chosenTagContainer = document.getElementById('checkedTags');
const holder = document.querySelector('.tag-placeholder');
const tagWarning = document.getElementById('tagWarning');
const editForm = document.querySelector('form');

function tampilkanWarning(pesan) {
    tagWarning.textContent = pesan;
    tagWarning.hidden = false;
}

function sembunyikanWarning() {
    tagWarning.textContent = '';
    tagWarning.hidden = true;
}

function tampilkanTagTerpilih() {
    let chosenTags = Array.from(checkboxes).filter(cb => cb.checked);

    chosenTagContainer.innerHTML = '';

    if (chosenTags.length >= 1) {
        holder.hidden = true;
    }
    else {
        holder.hidden = false;
    }

    chosenTags.forEach(element => {
        const singleTag = document.createElement('span');
        singleTag.classList.add('singleTagChosen');
        singleTag.textContent = element.nextElementSibling.textContent;

        chosenTagContainer.appendChild(singleTag);
    });
}

checkboxes.forEach(checkbox => {
    checkbox.addEventListener('change', function () {
        let jumlahTag = Array.from(checkboxes).filter(cb => cb.checked).length;

        if (jumlahTag > 3) {
            this.checked = false;
            tampilkanWarning('Hanya boleh memilih maksimal 3 tag');
        }
        else {
            sembunyikanWarning();
        }

        tampilkanTagTerpilih();
    });
});

editForm.addEventListener('submit', function (event) {
    let jumlahTag = Array.from(checkboxes).filter(cb => cb.checked).length;

    if (jumlahTag < 1) {
        event.preventDefault();
        tampilkanWarning('Harus memilih minimal 1 tag');
    }
});

tampilkanTagTerpilih();

const description = document.getElementById('deskripsiMemori');
const charCount = document.getElementById('charCount');

function hitungKarakter() {
    charCount.textContent = description.value.length + ' / 120';
}
description.addEventListener('input', hitungKarakter);
hitungKarakter();