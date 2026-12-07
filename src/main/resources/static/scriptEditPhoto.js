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
