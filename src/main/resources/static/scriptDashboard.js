const checkboxes = document.querySelectorAll('input[name=tagIds]');
const tagBtn = document.querySelector('button#dropdown-btn'); //buat nampilin daftar tag yang bisa dipilih
const dropdownListTag = document.querySelector('div.dropdown-tags');
const terapkanBtn = document.querySelector('button#terapkan-btn');

const chosenTagContainer = document.querySelector('span#checkedTags');
const tagView = chosenTagContainer.querySelector('span#singleChekedTag');


tagBtn.addEventListener('click', (e) => {
    e.stopPropagation();
    dropdownListTag.classList.remove('hidden');
});

dropdownListTag.addEventListener('click', (e)=>{
    e.stopPropagation();
});

document.addEventListener('click', () => {
    dropdownListTag.classList.add('hidden');
});

function tampilkanTagTerpilih() {
    let chosenTags = Array.from(checkboxes)
        .filter(cb => cb.checked);

    const holder = document.querySelector('.dont-show');

    if(chosenTags.length >=1) {
        holder.remove();
    } else {
        holder.add();
    }
    
    chosenTags.forEach(element => {
        const singleTag = document.createElement('span');
        singleTag.id = "singleTagChosen";
        singleTag.textContent = element.nextElementSibling.textContent;
        
        chosenTagContainer.appendChild(singleTag);
    });
}

tampilkanTagTerpilih();
