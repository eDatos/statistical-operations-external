"use strict";

document.addEventListener("DOMContentLoaded", function () {
    const container = document.getElementById("subscription-status-container");
    if (container && container.dataset.operationId) {
        const operationId = container.dataset.operationId;
        checkSubscriptionStatus(operationId);
    }
});

function checkSubscriptionStatus(operationCode) {
    const settings = {
        url: window.CONFIGURATION.EXTERNAL_USERS_API_URL + '/api/categories',
        method: "HEAD",
        data: {operationCode: operationCode},
        headers: {
            "api-key": window.CONFIGURATION.API_KEY
        }
    };
    Edatos.UserManagement.prepareRequestWithEdatosAuthenticationToExternalUsers(settings)
        .then(ajaxSettings => {
            $.ajax(ajaxSettings)
                .done(function () {
                    verifyFavorite(operationCode);
                })
                .fail(function (xhr) {
                    $("#subscription-actions").hide();
                });
        });
}

function verifyFavorite(operationCode) {
    const settings = {
        url: window.CONFIGURATION.EXTERNAL_USERS_API_URL + '/api/favorites',
        method: "HEAD",
        data: {operationCode: operationCode},
        headers: {
            "api-key": window.CONFIGURATION.API_KEY
        }
    };

    Edatos.UserManagement.prepareRequestWithEdatosAuthenticationToExternalUsers(settings)
        .then(ajaxSettings => {
            $.ajax(ajaxSettings)
                .done(function () {
                    renderSubscriptionBtn("200", operationCode);
                })
                .fail(function (xhr) {
                    if (xhr.status === 401) {
                        renderSubscriptionBtn("401", operationCode);
                    } else {
                        renderSubscriptionBtn("404", operationCode);
                    }
                });
        });
}


function renderSubscriptionBtn(status, operationCode) {
    const container = document.getElementById("subscription-status-container");
    const actionsContainer = document.getElementById("subscription-actions");
    if (!actionsContainer || !container) return;

    const txtSubscribe = container.dataset.textSubscribe;
    const txtSubscribed = container.dataset.textSubscribed;

    if (status === "200") {
        actionsContainer.innerHTML = `<span class="action-background label-subscribed">
            <i class="fa fa-check"></i>
            <span>${txtSubscribed}</span>
        </span>`;
    } else {
        actionsContainer.innerHTML = `
            <a href="javascript:void(0)" class="action-background" id="btn-subscribe-action">
                <i class="fa-light fa-bell-on"></i>
                <span>${txtSubscribe}</span>
            </a>`;

        const btn = document.getElementById("btn-subscribe-action");
        if (btn) {
            btn.onclick = function () {
                if (status === "401") {
                    showLoginModal();
                } else {
                    performSubscription(operationCode);
                }
            };
        }
    }
}

function showLoginModal() {
    const modal = document.getElementById("login-modal-background");
    const btnConfirm = document.getElementById("confirm-login-button");
    const btnCancel = document.getElementById("cancel-login-button")

    if (modal) {
        modal.classList.remove("invisible");
        btnConfirm.onclick = function () {
            Edatos.UserManagement.login();
        };

        btnCancel.onclick = function () {
            modal.classList.add("invisible");
        };

        modal.onclick = function (event) {
            if (event.target === modal) {
                modal.classList.add("invisible");
            }
        };
    }
}

function performSubscription(operationCode) {
    const settings = {
        url: window.CONFIGURATION.EXTERNAL_USERS_API_URL + '/api/favorites',
        method: "POST",
        dataType: "json",
        contentType: "application/json; charset=utf-8",
        data: JSON.stringify({
            externalOperation: {
                code: operationCode
            }
        }),
        headers: {
            "api-key": window.CONFIGURATION.API_KEY
        }
    };

    Edatos.UserManagement.prepareRequestWithEdatosAuthenticationToExternalUsers(settings)
        .then(ajaxSettings => {
            $.ajax(ajaxSettings)
                .done(function (response) {
                    renderSubscriptionBtn("200", operationCode);
                })
                .fail(function (jqXHR) {
                    renderSubscriptionBtn("404", operationCode);
                });
        });
}
