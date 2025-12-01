window.addEventListener('load', fetchTodos)

const todoForm = document.getElementById("todo-form");

todoForm.addEventListener('submit', onSubmit);


async function onSubmit(formObject) {
    formObject.preventDefault();
    const description = todoForm.querySelector('input').value;

    if (description == '') {
        alert('form is empty')
        return;
    }

    const todo = { description }

    const response = await fetch('http://localhost:8080/todos', {
        method: 'POST',
        body: JSON.stringify(todo),
        headers: {
            "content-type": "application/json"
        }
    })

    if (response.status != 201) {
        alert("Something went wrong");
    }

    fetchTodos()
}


async function fetchTodos() {
    const response = await fetch("http://localhost:8080/todos");
    if (response.status != 200) {
        alert("Something went wrong");
        return
    }

    const todos = await response.json();

    const boxBody = document.querySelector('.box .body');
    
    let contents = '';
    
    todos.forEach(todo => {
        console.log(`hello`);
        
        contents += `<div class="content-box">
                <div class="radio-box">
                    <input type="checkbox">
                </div>
                <div class="content">${todo.description}</div>
            </div>`;
    });

    boxBody.innerHTML = contents;
}