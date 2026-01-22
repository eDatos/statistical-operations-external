document.addEventListener("DOMContentLoaded", () => {

	const sectionMenus = document.querySelectorAll('.section-menu');
	sectionMenus.forEach(sectionMenu => {
	
		const menuItems = sectionMenu.querySelectorAll('.menu-item');
		const content = sectionMenu.querySelector('.table-metadatas');
		const menu = sectionMenu.querySelector('.nav');
		
		menuItems.forEach(item => {
			item.addEventListener('click', e => {
				e.preventDefault();
			
				if (item.classList.contains('disabled')) return;
			
				const id = item.dataset.target || item.hash.substring(1);
				const sectionContent = content.querySelector(`#${id}`);
			
				removeActiveItems();
			
				item.classList.add('active');
			
				const contentRect = content.getBoundingClientRect();
				const sectionRect = sectionContent.getBoundingClientRect();
			
				const scrollTop = sectionRect.top - contentRect.top + content.scrollTop;
				content.scrollTo({
					top: scrollTop,
					behavior: 'smooth'
				});
			});
		});
		activeFirstEnabledItem();
		const syncHeight = () => {
    		content.style.maxHeight = `${menu.offsetHeight}px`;
    	};
    	syncHeight();
    	window.addEventListener('resize', syncHeight);
    	
    	function removeActiveItems() {
        	menuItems.forEach(t => t.classList.remove('active'));
    	}
		
		function activeFirstEnabledItem() {
			const firstEnabledItem = Array.from(menuItems).find(item => !item.classList.contains('disabled'));
			if (!firstEnabledItem) return;
			firstEnabledItem.classList.add('active');
		}
	});
});
