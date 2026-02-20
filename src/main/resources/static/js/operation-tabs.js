document.addEventListener("DOMContentLoaded", () => {

    const parentTabs = document.querySelectorAll('.parent-tab');
    const parentContents = document.querySelectorAll('.parent-content');

    parentTabs.forEach(tab => {
        tab.addEventListener('click', (e) => {
            e.preventDefault();
            if (tab.classList.contains('disabled')) return;

            const id = tab.dataset.target;

            resetParents();
            tab.classList.add('active');

            const content = document.getElementById(id);
            if (content) {
                content.classList.remove('d-none');
                activateFirstChildTab(content);
            }
            
            const sectionMenu = content.querySelector('.section-menu');
            if (!sectionMenu) return;
            resizeContentMenu(sectionMenu);
        });
    });

    document.querySelectorAll('.child-tab').forEach(tab => {
        tab.addEventListener('click', (e) => {
            e.preventDefault();

            if (tab.classList.contains('disabled')) return;

            const id = tab.dataset.target;
            const parent = tab.closest('.subsection-tab');

            if (!parent) return;

            resetChildren(parent);

            tab.classList.add('active');
            const content = document.getElementById(id);
            if (content) content.classList.remove('d-none');
        });
    });

    initTabs();

    function initTabs() {

        const firstEnabledParent = Array.from(parentTabs)
            .find(tab => !tab.classList.contains('disabled'));

        if (!firstEnabledParent) return;

        resetParents();

        firstEnabledParent.classList.add('active');
        const parentContent = document.getElementById(firstEnabledParent.dataset.target);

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

        const firstEnabledChild = Array.from(childTabs).find(tab => {
            const li = tab.closest('li');
            return !tab.classList.contains('disabled') &&
                (!li || li.offsetParent !== null);
        });

        if (!firstEnabledChild) return;

        firstEnabledChild.classList.add('active');
        const content = document.getElementById(firstEnabledChild.dataset.target);
        if (content) content.classList.remove('d-none');
    }
    
    function resizeContentMenu(sectionMenu) {
    	const menu = sectionMenu.querySelector('.nav');
    	const content = sectionMenu.querySelector('.table-metadatas');
    	
    	content.style.maxHeight = `${menu.offsetHeight}px`;
	}

});
