'use strict';

function getFilteredOperations(featured, newness, successCallback, errorCallback) {
    const params = new URLSearchParams();
    if (featured) params.append('featured', true);
    if (newness) params.append('newness', true);

    const subjectList = document.querySelector(".subject-area-operations-list");
    const subjectNestedId = document.querySelector(".subject-area-operations-list").dataset.subjectId;

    $.ajax({
        method: "GET",
        url: `/operations/subject-area/${subjectNestedId}?${params}`,
    })
        .done(response => {
            const html = $("<div>").html(response);
            const updatedListContent = html.find(".subject-area-operations-list").html();

            if (updatedListContent !== undefined) {
                subjectList.innerHTML = updatedListContent;
                successCallback && successCallback(updatedListContent);
            }
        })
        .fail(err => {
            errorCallback && errorCallback(err);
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

document.addEventListener("change", function(e) {
    if (e.target.id === "filterNewnessCheckbox" || e.target.id === "filterFeaturedCheckbox") {
        getFilteredOperations(
            document.getElementById("filterFeaturedCheckbox").checked,
            document.getElementById("filterNewnessCheckbox").checked
        );
    }
});
