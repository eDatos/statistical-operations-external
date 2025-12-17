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

document.querySelectorAll('#operation-id').forEach(tag => {
	const id = tag.dataset.id;
	
	$.ajax({
		method: 'GET',
		headers: {
			"api-key": CONFIGURATION.API_KEY
		},
		url: CONFIGURATION.OPERATIONS_API_URL + '/' + id + '/families.json'
	})
	.done(response => {
		if (response.total === 0) {
			$('#operation-families').remove();
		} else {
			let html = '';
			$.each(response.family, function (index, family) {
				html += `
					<span class="operation-description">
						${family.id}
					</span>
				`;
			});
			
			$('#families').html(html);
		}
	});
});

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
