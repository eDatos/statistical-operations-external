'use strict';

function getOperations(succesCallback, errorCallback) {
    $.ajax({
        method: 'GET',
        url: CONFIGURATION.OPERATIONS_API_URL + '.json?limit=500',
        success: function(response) {
            succesCallback(response);
        },
        error: function(err) {
            errorCallback(err);
        }
    });
}
