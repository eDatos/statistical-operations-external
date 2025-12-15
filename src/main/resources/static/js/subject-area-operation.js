"use strict";

function loadPage(page) {
    const container = document.getElementById("operations-container");
    const subjectId = container.dataset.subjectId;

    const featured = document.getElementById("filterFeaturedCheckbox").checked;
    const newness = document.getElementById("filterNewnessCheckbox").checked;
    const size = container.dataset.size;

    const params = new URLSearchParams();
    params.append("page", page);
    params.append("size", size);
    if (featured) params.append("featured", true);
    if (newness) params.append("newness", true);

    $.ajax({
        method: "GET",
        headers: {
            "api-key": CONFIGURATION.API_KEY
        },
        url: window.location.origin + `/operations/subject-area/${subjectId}?${params}`
    })
        .done(response => {
            const html = $("<div>").html(response);

            // Refresh operations list
            const newListHtml = html.find(".subject-area-operations-list").html();
            const operationsList = document.querySelector(".subject-area-operations-list");
            operationsList.innerHTML = newListHtml;

            // Descriptions visibility state
            const viewDescCheckbox = document.getElementById("viewDescriptionsCheckbox");
            if (viewDescCheckbox) {
                toggleDescriptions(viewDescCheckbox, ".operation-description-wrapper");
            }

            // Refresh pagination
            const newPagination = html.find("#pagination-wrapper").html();
            document.getElementById("pagination-wrapper").innerHTML = newPagination;

            // Refresh total operations
            const totalFiltered = html.find(".operations-count span#totalElements").text();
            document.querySelector(".operations-count #totalElements").textContent = totalFiltered;

            // Show empty operations message if list is empty
            const emptyWrapper = document.querySelector(".empty-results-wrapper");
            const hasItems = operationsList.querySelectorAll("li.subject-area-operation-item").length > 0;
            emptyWrapper.style.display = hasItems ? 'none' : 'flex';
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

document.addEventListener("change", function (e) {
    if (e.target.id === "filterNewnessCheckbox" ||
        e.target.id === "filterFeaturedCheckbox") {
        loadPage(0);
    }
});
