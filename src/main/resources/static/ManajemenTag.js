const hapus = document.getElementById("popupHapus");
const tambah = document.getElementById("popupTambah");
const input = document.getElementById("namaTag");
const btnTambah = document.getElementById("konfirmasiTambah");
const formHapus = document.getElementById("formHapusTag");
const pesanError = document.getElementById("pesanError");

document.querySelectorAll(".delete-button").forEach(btn => {
    btn.onclick = () => {
        document.getElementById("judulHapus").textContent = `Hapus tag "${btn.dataset.tag}"?`;
        document.getElementById("memoriHapus").textContent = btn.dataset.memori;
        formHapus.action = `/admin/tag/${btn.dataset.id}/delete`;
        hapus.classList.add("aktif");
    };
});

document.getElementById("bukaTambah").onclick = () => {
    input.value = "";
    btnTambah.disabled = true;
    pesanError.classList.remove("tampil");
    tambah.classList.add("aktif");
};

input.oninput = () => {
    btnTambah.disabled = input.value.trim().length === 0;
    pesanError.classList.remove("tampil");
};

["tutupHapus", "batalHapus"].forEach(id => {
    document.getElementById(id).onclick = () => hapus.classList.remove("aktif");
});
["tutupTambah", "batalTambah"].forEach(id => {
    document.getElementById(id).onclick = () => tambah.classList.remove("aktif");
});
