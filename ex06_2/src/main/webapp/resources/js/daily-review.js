(function () {
    'use strict';
    const links = Array.from(document.querySelectorAll('[data-review-meal]'));
    links.forEach(link => link.addEventListener('click', event => {
        if (event.ctrlKey || event.metaKey || event.shiftKey || event.altKey) return;
        event.preventDefault();
        links.forEach(item => {
            const selected = item === link;
            item.setAttribute('aria-current', String(selected));
            document.getElementById('daily-panel-' + item.dataset.reviewMeal).hidden = !selected;
        });
        history.replaceState(null, '', link.href);
    }));
    Array.prototype.forEach.call(document.querySelectorAll('.daily-remove-review'), function (form) {
        form.addEventListener('submit', function (event) {
            if (!window.confirm('오늘의 학식 리뷰를 삭제할까요?')) event.preventDefault();
        });
    });
}());
