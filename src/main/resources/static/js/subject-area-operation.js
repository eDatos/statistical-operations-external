'use strict';

function toggleDescriptions(checkbox, descriptionSelector) {
    const descriptions = document.querySelectorAll(descriptionSelector);

    if (descriptions.length === 0) return;

    const show = checkbox.checked;

    descriptions.forEach(desc => {
        desc.style.display = show ? '' : 'none';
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
