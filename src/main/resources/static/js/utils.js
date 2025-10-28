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
