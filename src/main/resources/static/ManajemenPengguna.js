const popup = document.getElementById("popupHapus");

document.querySelectorAll(".delete-button").forEach(btn => {
    btn.onclick = () => {
        document.getElementById("namaPengguna").textContent = btn.dataset.nama;
        document.getElementById("usernamePengguna").textContent = btn.dataset.username;
        document.getElementById("jumlahMemori").textContent = btn.dataset.memori;
        popup.classList.add("aktif");
    };
});

["tutupPopup", "batalPopup"].forEach(id => {
    document.getElementById(id).onclick = () => popup.classList.remove("aktif");
});