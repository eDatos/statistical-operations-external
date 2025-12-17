document.addEventListener("DOMContentLoaded", () => {

    const parentTabs = document.querySelectorAll('.parent-tab');
    const parentContents = document.querySelectorAll('.parent-content');

    parentTabs.forEach(tab => {
        tab.addEventListener('click', (e) => {
            e.preventDefault();
            const id = tab.dataset.target;

            resetParents();
            tab.classList.add('active');

            const content = document.getElementById(id);
            if (content) {
                content.classList.remove('d-none');
                activateFirstChildTab(content);
            }
        });
    });

    document.querySelectorAll('.child-tab').forEach(tab => {
        tab.addEventListener('click', (e) => {
            e.preventDefault();

            const id = tab.dataset.target;
            const parent = tab.closest('.parent-content');

            if (!parent) return;

            resetChildren(parent);

            tab.classList.add('active');
            const content = document.getElementById(id);
            if (content) content.classList.remove('d-none');
        });
    });

    initTabs();

    function initTabs() {
        const activeParent =
            document.querySelector('.parent-tab.active') ||
            document.querySelector('.parent-tab');

        if (!activeParent) return;

        const parentId = activeParent.dataset.target;
        const parentContent = document.getElementById(parentId);

        resetParents();

        activeParent.classList.add('active');
        if (parentContent) {
            parentContent.classList.remove('d-none');
            activateFirstChildTab(parentContent);
        }
    }

    function resetParents() {
        parentTabs.forEach(t => t.classList.remove('active'));
        parentContents.forEach(c => c.classList.add('d-none'));
    }

    function resetChildren(parentContent) {
        parentContent.querySelectorAll('.child-tab')
            .forEach(t => t.classList.remove('active'));

        parentContent.querySelectorAll('.child-content')
            .forEach(c => c.classList.add('d-none'));
    }

    function activateFirstChildTab(parentContent) {

        const childTabs = parentContent.querySelectorAll('.child-tab');
        if (!childTabs.length) return;

        resetChildren(parentContent);

        const firstVisible = Array.from(childTabs).find(tab => {
            const li = tab.closest('li');
            return !li || li.offsetParent !== null;
        });

        if (!firstVisible) return;

        firstVisible.classList.add('active');

        const contentId = firstVisible.dataset.target;
        const content = document.getElementById(contentId);
        if (content) content.classList.remove('d-none');
    }

});
