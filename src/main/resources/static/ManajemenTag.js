const hapus = document.getElementById("popupHapus");
const tambah = document.getElementById("popupTambah");
const input = document.getElementById("namaTag");
const btnTambah = document.getElementById("konfirmasiTambah");

document.querySelectorAll(".delete-button").forEach(btn => {
    btn.onclick = () => {
        document.getElementById("judulHapus").textContent = `Hapus tag "${btn.dataset.tag}"?`;
        document.getElementById("memoriHapus").textContent = btn.dataset.memori;
        hapus.classList.add("aktif");
    };
});

document.getElementById("bukaTambah").onclick = () => {
    input.value = "";
    btnTambah.disabled = true;
    tambah.classList.add("aktif");
};

["tutupHapus", "batalHapus"].forEach(id => {
    document.getElementById(id).onclick = () => hapus.classList.remove("aktif");
});
["tutupTambah", "batalTambah"].forEach(id => {
    document.getElementById(id).onclick = () => tambah.classList.remove("aktif");
});
