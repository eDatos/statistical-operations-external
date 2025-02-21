'use strict';

function getOperations(succesCallback, errorCallback) {
    $.ajax({
        method: 'GET',
        url: CONFIGURATION.OPERATIONS_API_URL + '.json?query=DIFFUSION_PUBLICATION_VISIBLE EQ "TRUE"&limit=500',
        success: function(response) {
            succesCallback(response);
        },
        error: function(err) {
            errorCallback(err);
        }
    });
}
