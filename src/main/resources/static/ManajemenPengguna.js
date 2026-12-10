const popup = document.getElementById("popupHapus");
const formHapus = document.getElementById("formHapusPengguna");

document.querySelectorAll(".delete-button").forEach(btn => {
    btn.onclick = () => {
        document.getElementById("namaPengguna").textContent = btn.dataset.nama;
        document.getElementById("usernamePengguna").textContent = btn.dataset.username;
        document.getElementById("jumlahMemori").textContent = btn.dataset.memori;
        formHapus.action = `/admin/pengguna/${btn.dataset.id}/delete`;
        popup.classList.add("aktif");
    };
});

["tutupPopup", "batalPopup"].forEach(id => {
    document.getElementById(id).onclick = () => popup.classList.remove("aktif");
});