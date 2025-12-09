document.addEventListener("DOMContentLoaded", () => {

    // -------- TABS PADRE --------
    const tabs = document.querySelectorAll('.parent-tab');
    const contents = document.querySelectorAll('.parent-content');

    tabs.forEach(tab => {
        tab.addEventListener('click', (e) => {
            e.preventDefault();
            const id = tab.dataset.target;
            tabs.forEach(t => t.classList.remove('active'));
            contents.forEach(c => c.classList.add('d-none'));
            tab.classList.add('active');
            const content = document.getElementById(id);
            if (content) content.classList.remove('d-none');
        });
    });

    // subtabs
    const childTabs = document.querySelectorAll('.child-tab');
    const childContents = document.querySelectorAll('.child-content');

    childTabs.forEach(tab => {
        tab.addEventListener('click', (e) => {
            e.preventDefault();
            const id = tab.dataset.target;
            childTabs.forEach(t => t.classList.remove('active'));
            childContents.forEach(c => c.classList.add('d-none'));
            tab.classList.add('active');
            const content = document.getElementById(id);
            if (content) content.classList.remove('d-none');
        });
    });

});
