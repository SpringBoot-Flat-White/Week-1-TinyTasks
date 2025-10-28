/**
 * TinyTasks Frontend - Vanilla JavaScript
 * Handles API communication and DOM manipulation
 */

const API_BASE_URL = 'http://localhost:8080/api/todos';

// DOM Elements
const taskForm = document.getElementById('taskForm');
const taskInput = document.getElementById('taskInput');
const errorMessage = document.getElementById('errorMessage');
const tasksContainer = document.getElementById('tasksContainer');
const totalTasksEl = document.getElementById('totalTasks');
const completedTasksEl = document.getElementById('completedTasks');

/**
 * Initialize the application
 */
function init() {
    loadTasks();
    taskForm.addEventListener('submit', handleAddTask);
}

/**
 * Load all tasks from the API
 */
async function loadTasks() {
    try {
        const response = await fetch(API_BASE_URL);
        if (!response.ok) throw new Error('Failed to load tasks');

        const tasks = await response.json();
        renderTasks(tasks);
        updateStats(tasks);
        clearError();
    } catch (error) {
        console.error('Error loading tasks:', error);
        showError('Failed to load tasks. Ensure the backend is running on http://localhost:8080');
    }
}

/**
 * Render tasks to the DOM
 */
function renderTasks(tasks) {
    if (tasks.length === 0) {
        tasksContainer.innerHTML = `
            <div class="p-6 text-center text-gray-500">
                <p>No tasks yet. Add one to get started!</p>
            </div>
        `;
        return;
    }

    tasksContainer.innerHTML = tasks.map(task => `
        <div class="p-4 flex items-center justify-between hover:bg-gray-50 transition">
            <div class="flex items-center gap-3 flex-1">
                <input 
                    type="checkbox" 
                    ${task.done ? 'checked' : ''} 
                    onchange="toggleTask(${task.id})"
                    class="w-5 h-5 text-blue-500 rounded cursor-pointer"
                >
                <span class="text-gray-800 ${task.done ? 'line-through text-gray-400' : ''}">
                    ${escapeHtml(task.title)}
                </span>
            </div>
            <button 
                onclick="deleteTask(${task.id})" 
                class="text-red-500 hover:text-red-700 font-semibold transition"
            >
                Delete
            </button>
        </div>
    `).join('');
}

/**
 * Update statistics
 */
function updateStats(tasks) {
    const total = tasks.length;
    const completed = tasks.filter(t => t.done).length;

    totalTasksEl.textContent = total;
    completedTasksEl.textContent = completed;
}

/**
 * Handle adding a new task
 */
async function handleAddTask(event) {
    event.preventDefault();
    const title = taskInput.value.trim();

    if (!title) {
        showError('Title is required');
        return;
    }

    try {
        const response = await fetch(API_BASE_URL, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({ title }),
        });

        if (!response.ok) {
            const error = await response.json();
            showError(error.error || 'Failed to create task');
            return;
        }

        taskInput.value = '';
        clearError();
        loadTasks();
    } catch (error) {
        console.error('Error creating task:', error);
        showError('Failed to create task');
    }
}

/**
 * Toggle task completion status
 */
async function toggleTask(id) {
    try {
        const response = await fetch(`${API_BASE_URL}/${id}/toggle`, {
            method: 'PUT',
        });

        if (!response.ok) {
            const error = await response.json();
            showError(error.error || 'Failed to toggle task');
            return;
        }

        loadTasks();
    } catch (error) {
        console.error('Error toggling task:', error);
        showError('Failed to toggle task');
    }
}

/**
 * Delete a task
 */
async function deleteTask(id) {
    if (!confirm('Are you sure you want to delete this task?')) {
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/${id}`, {
            method: 'DELETE',
        });

        if (!response.ok) {
            const error = await response.json();
            showError(error.error || 'Failed to delete task');
            return;
        }

        loadTasks();
    } catch (error) {
        console.error('Error deleting task:', error);
        showError('Failed to delete task');
    }
}

/**
 * Show error message
 */
function showError(message) {
    errorMessage.textContent = message;
    errorMessage.classList.remove('hidden');
}

/**
 * Clear error message
 */
function clearError() {
    errorMessage.textContent = '';
    errorMessage.classList.add('hidden');
}

/**
 * Escape HTML to prevent XSS
 */
function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

// Start the app when DOM is ready
document.addEventListener('DOMContentLoaded', init);
