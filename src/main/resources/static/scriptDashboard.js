const checkboxes = document.querySelectorAll('input[name=tagIds]');
const tagBtn = document.querySelector('button#dropdown-btn'); //buat nampilin daftar tag yang bisa dipilih
const dropdownListTag = document.querySelector('div.dropdown-tags');
const chosenTagContainer = document.querySelector('span#checkedTags');

tagBtn.addEventListener('click', (e) => {
    e.stopPropagation();
    dropdownListTag.hidden=false;
});

dropdownListTag.addEventListener('click', (e)=>{
    e.stopPropagation();
});

document.addEventListener('click', () => {
    dropdownListTag.hidden=true;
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
