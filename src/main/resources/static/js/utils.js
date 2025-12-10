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

function copyURI(evt) {
    evt.preventDefault();

    const link = evt.currentTarget;
    const url = link.getAttribute('href');

    navigator.clipboard.writeText(url).then(() => {
        const container = link.closest('.element-link-actions');
        const msg = container.querySelector('.copied-message');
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
