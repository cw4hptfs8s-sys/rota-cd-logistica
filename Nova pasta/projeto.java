
// Troca de abas
const homeTab = document.getElementById('home-tab');
const clientesTab = document.getElementById('clientes-tab');
const homeSection = document.getElementById('home-section');
const clientesSection = document.getElementById('clientes-section');

homeTab.addEventListener('click', () => switchTab(homeTab, homeSection));
clientesTab.addEventListener('click', () => switchTab(clientesTab, clientesSection));

function switchTab(tab, section) {
    document.querySelectorAll('nav a').forEach(a => a.classList.remove('active'));
    tab.classList.add('active');

    document.querySelectorAll('.tab-content').forEach(s => s.classList.remove('active'));
    section.classList.add('active');
}

// Lógica de clientes
const addBtn = document.getElementById('add-btn');
const enderecoInput = document.getElementById('endereco');
const listaClientes = document.getElementById('lista-clientes');
const limparBtn = document.getElementById('limpar-btn');

// Carregar clientes salvos
let clientes = JSON.parse(localStorage.getItem('clientes')) || [];

function salvarClientes() {
    localStorage.setItem('clientes', JSON.stringify(clientes));
}

function renderClientes() {
    listaClientes.innerHTML = '';
    clientes.forEach((c, i) => {
        const li = document.createElement('li');
        li.innerHTML = `<span>${c}</span> <button onclick="removerCliente(${i})">Excluir</button>`;
        listaClientes.appendChild(li);
    });
}

function removerCliente(i) {
    clientes.splice(i, 1);
    salvarClientes();
    renderClientes();
}

addBtn.addEventListener('click', () => {
    const endereco = enderecoInput.value.trim();
    if (endereco) {
        clientes.push(endereco);
        salvarClientes();
        renderClientes();
        enderecoInput.value = '';
    } else {
        alert('Por favor, digite um endereço válido.');
    }
});

limparBtn.addEventListener('click', () => {
    if (confirm('Tem certeza que deseja remover todos os clientes?')) {
        clientes = [];
        salvarClientes();
        renderClientes();
    }
});

// Inicializa
renderClientes();
