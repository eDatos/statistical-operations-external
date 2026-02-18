"use strict";

function loadPage(page) {
    const container = document.getElementById("operations-container");
    const subjectId = container.dataset.subjectId;
    const featured = document.getElementById("filterFeaturedCheckbox").checked;
    const newness = document.getElementById("filterNewnessCheckbox").checked;
    const size = container.dataset.size;
    const viewDescCheckbox = document.getElementById("viewDescriptionsCheckbox");

    const params = new URLSearchParams();
    params.append("page", page);
    params.append("size", size);
    if (featured) params.append("featured", true);
    if (newness) params.append("newness", true);

    $.ajax({
        method: "GET",
        url: CONFIGURATION.CONTEXT_PATH + `/operations/subject-area/${subjectId}?${params}`
    })
        .done(response => {
            const html = $("<div>").html(response);

            // Refresh operations list
            const newListHtml = html.find(".subject-area-operations-list").html();
            const operationsList = document.querySelector(".subject-area-operations-list");
            operationsList.innerHTML = newListHtml;

            // Descriptions visibility state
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

            if (viewDescCheckbox) {
                updateDescriptionsCheckboxState();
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

function updateDescriptionsCheckboxState() {
    const viewDescCheckbox = document.getElementById("viewDescriptionsCheckbox");
    if (!viewDescCheckbox) return;

    const descriptions = document.querySelectorAll(".operation-description-wrapper");
    if (descriptions.length === 0) return;
    viewDescCheckbox.checked = Array.from(descriptions).some(d => {
        const display = d.style.display;
        return display === "" || display === "block";
    }) ;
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
        updateDescriptionsCheckboxState();
        viewDescCheckbox.addEventListener("change", function () {
            toggleDescriptions(viewDescCheckbox, ".operation-description-wrapper");
        });
    }

    document.addEventListener("click", function(e) {
        if (e.target.closest(".pagination a") && !e.target.closest(".pagination a").classList.contains("disabled")) {
            e.preventDefault();
            const href = e.target.closest("a").getAttribute("href");
            const pageMatch = href.match(/page=(\d+)/);
            if (pageMatch) {
                loadPage(parseInt(pageMatch[1]));
            }
        }
    });
});

document.addEventListener("change", function (e) {
    if (e.target.id === "filterAllCheckbox") {
        if (e.target.checked) {
            document.getElementById("filterFeaturedCheckbox").checked = false;
            document.getElementById("filterNewnessCheckbox").checked = false;
            setTimeout(() => { e.target.checked = false; }, 400);
            loadPage(0);
        }
    }
    if (e.target.id === "filterNewnessCheckbox" || e.target.id === "filterFeaturedCheckbox") {
        loadPage(0);
    }
});
