<script setup>
import { ref, onMounted } from "vue";

const machines = ref([]);

onMounted(async () => {
    try {
        const response = await fetch("/api/washing-machines");
        machines.value = await response.json();
    } catch (error) {
        console.error("err", error);
    }
});
</script>

<template>
    <div class="container">
        <h1>Інформаційна система: Пральні машини</h1>

        <div v-if="machines.length === 0">
            <p>Завантаження даних...</p>
        </div>

        <ul v-else class="machine-list">
            <li
                v-for="machine in machines"
                :key="machine.id"
                class="machine-card"
            >
                <h2>{{ machine.brand }} {{ machine.modelName }}</h2>
                <p><strong>Місткість:</strong> {{ machine.capacityKg }} кг</p>
                <p><strong>Ціна:</strong> {{ machine.price }} грн</p>
            </li>
        </ul>
    </div>
</template>

<style scoped>
.container {
    font-family: Arial, sans-serif;
    max-width: 600px;
    margin: 0 auto;
    padding: 20px;
}
.machine-list {
    list-style-type: none;
    padding: 0;
}
.machine-card {
    border: 1px solid #ccc;
    border-radius: 8px;
    padding: 15px;
    margin-bottom: 10px;
    background-color: #f9f9f9;
    color: #333;
}
</style>
