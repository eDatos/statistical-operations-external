'use strict';

function getOperations(succesCallback, errorCallback) {
    $.ajax({
        method: 'GET',
        headers: {
        	"api-key": CONFIGURATION.API_KEY
        },
        url: CONFIGURATION.OPERATIONS_API_URL + '.json?query=DIFFUSION_PUBLICATION_VISIBLE EQ "TRUE"&limit=500',
        success: function(response) {
            succesCallback(response);
        },
        error: function(err) {
            errorCallback(err);
        }
    });
}

function toggleDescriptions(checkbox, descriptionSelector) {
    const descriptions = document.querySelectorAll(descriptionSelector);

    if (descriptions.length === 0) return;

    const show = checkbox.checked;

    descriptions.forEach(desc => {
        desc.style.display = show ? '' : 'none';
    });
}

function copyURI(evt) {
    evt.preventDefault();

    const link = evt.currentTarget;
    const url = link.getAttribute('href');

    navigator.clipboard.writeText(url).then(() => {
        const msg = document.querySelector('.copied-message');
        if (msg) {
            msg.style.display = 'block';
            setTimeout(() => {
                msg.style.display = 'none';
            }, 3000);
        }
    }).catch(() => {
        console.error('Error al copiar la URL al portapapeles');
    });
}


function toggleViewDropdown(label) {
    const dropdown = label.nextElementSibling;
    const isOpen = dropdown.style.display === "block";

    dropdown.style.display = isOpen ? "none" : "block";
    label.classList.toggle("open", !isOpen);
}

function toggleFilterDropdown(label) {
    const dropdown = label.nextElementSibling;
    const isOpen = dropdown.style.display === "block";

    dropdown.style.display = isOpen ? "none" : "block";
    label.classList.toggle("open", !isOpen);
}

document.addEventListener('click', function(e) {
    document.querySelectorAll(".multiselect-custom-view").forEach(wrapper => {
        const label = wrapper.querySelector(".multiselect-view-label");
        const dropdown = wrapper.querySelector(".multiselect-view-dropdown");
        if (!wrapper.contains(e.target)) {
            dropdown.style.display = "none";
            label.classList.remove("open");
        }
    });
    document.querySelectorAll(".multiselect-custom-filter").forEach(wrapper => {
        const label = wrapper.querySelector(".multiselect-filter-label");
        const dropdown = wrapper.querySelector(".multiselect-filter-dropdown");
        if (!wrapper.contains(e.target)) {
            dropdown.style.display = "none";
            label.classList.remove("open");
        }
    });
});

document.addEventListener("DOMContentLoaded", function () {
    const viewDescCheckbox = document.getElementById("viewDescriptionsCheckbox");
    const descriptions = document.querySelectorAll(".operation-description-wrapper");
    if (viewDescCheckbox && descriptions.length) {
        const someVisible = Array.from(descriptions).some(d => d.style.display !== "none");
        viewDescCheckbox.checked = someVisible;
        viewDescCheckbox.addEventListener("change", function () {
            toggleDescriptions(viewDescCheckbox, ".operation-description-wrapper");
        });
    }
});
