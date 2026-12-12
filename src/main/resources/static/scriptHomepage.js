const prevBtn = document.querySelector("#prev-slideshow");
const nextBtn = document.querySelector("#next-slideshow");

const slides = document.querySelectorAll(".slideshow-pic");
let index = 0;

function tamplikanSlide (n) {
    if(n >= slides.length) {
        index = 0;
    } else if (n < 0) {
        index = slides.length-1;
    }
    else {
        index = n;
    }

    slides.forEach(s => s.classList.remove('active'));

    slides[index].classList.add('active');
}

prevBtn.addEventListener("click", () => tamplikanSlide(index-1));
nextBtn.addEventListener("click", () => tamplikanSlide(index+1));
