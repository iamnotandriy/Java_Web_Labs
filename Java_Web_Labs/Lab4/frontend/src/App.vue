<script setup>
import { ref, onMounted } from "vue";
import axios from "axios"; // Підключаємо Axios

const games = ref([]);
const form = ref({ name: "", description: "", imageUrl: "" });

// GET-запит (отримання даних) [cite: 166-167]
const fetchGames = async () => {
    try {
        const response = await axios.get("http://localhost:8080/api/items");
        games.value = response.data;
    } catch (error) {
        console.error("Помилка завантаження", error);
    }
};

// POST-запит (додавання даних) [cite: 168-169]
const addGame = async () => {
    try {
        const response = await axios.post(
            "http://localhost:8080/api/items",
            form.value,
        );
        games.value.push(response.data); // Додаємо нову гру в масив
        form.value = { name: "", description: "", imageUrl: "" }; // Очищаємо форму
    } catch (error) {
        console.error("Помилка додавання", error);
    }
};

// DELETE-запит (видалення гри)
const deleteGame = async (id) => {
    try {
        await axios.delete(`http://localhost:8080/api/items/${id}`);
        // Видаляємо гру з локального масиву після успішного видалення на сервері
        games.value = games.value.filter((game) => game.id !== id);
    } catch (error) {
        console.error("Помилка видалення", error);
    }
};

// Завантажуємо ігри при відкритті сторінки
onMounted(fetchGames);
</script>

<template>
    <div class="container">
        <h1>Довідник комп'ютерних ігор</h1>

        <form @submit.prevent="addGame" class="game-form">
            <h3>Додати нову гру</h3>
            <input
                v-model="form.name"
                placeholder="Назва гри (напр. Half-Life 2)"
                required
            />
            <input
                v-model="form.imageUrl"
                placeholder="Посилання на картинку (URL)"
                required
            />
            <textarea
                v-model="form.description"
                placeholder="Опис гри..."
                required
                rows="3"
            ></textarea>
            <button type="submit" class="btn-add">Додати до бази</button>
        </form>

        <div v-if="games.length === 0" class="empty-state">
            <p>База даних порожня. Додайте першу гру!</p>
        </div>

        <div class="games-grid">
            <div v-for="game in games" :key="game.id" class="game-card">
                <img :src="game.imageUrl" :alt="game.name" class="game-image" />
                <div class="game-info">
                    <h2>{{ game.name }}</h2>
                    <p>{{ game.description }}</p>
                    <button @click="deleteGame(game.id)" class="btn-delete">
                        Видалити
                    </button>
                </div>
            </div>
        </div>
    </div>
</template>

<style scoped>
.container {
    font-family: Arial, sans-serif;
    max-width: 900px;
    margin: 0 auto;
    padding: 20px;
}
h1 {
    text-align: center;
    color: #333;
}

.game-form {
    background-color: #1e1e24;
    color: white;
    padding: 20px;
    border-radius: 8px;
    display: flex;
    flex-direction: column;
    gap: 10px;
    margin-bottom: 30px;
}
.game-form input,
.game-form textarea {
    padding: 10px;
    border: none;
    border-radius: 4px;
    font-family: inherit;
}
.btn-add {
    background-color: #4caf50;
    color: white;
    border: none;
    padding: 10px;
    cursor: pointer;
    border-radius: 4px;
    font-weight: bold;
}
.btn-add:hover {
    background-color: #45a049;
}

.empty-state {
    text-align: center;
    font-size: 1.2rem;
    color: #666;
}

.games-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
    gap: 20px;
}
.game-card {
    background-color: #f9f9f9;
    border-radius: 8px;
    overflow: hidden;
    box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
    display: flex;
    flex-direction: column;
}
.game-image {
    width: 100%;
    height: 200px;
    object-fit: cover;
}
.game-info {
    padding: 15px;
    flex-grow: 1;
    display: flex;
    flex-direction: column;
}
.game-info h2 {
    margin: 0 0 10px 0;
    font-size: 1.4rem;
    color: #222;
}
.game-info p {
    margin: 0 0 15px 0;
    color: #555;
    flex-grow: 1;
}
.btn-delete {
    background-color: #e74c3c;
    color: white;
    border: none;
    padding: 8px;
    cursor: pointer;
    border-radius: 4px;
    font-weight: bold;
    margin-top: auto;
}
.btn-delete:hover {
    background-color: #c0392b;
}
</style>
