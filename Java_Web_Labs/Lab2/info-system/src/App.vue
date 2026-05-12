<script setup>
import { ref, onMounted } from "vue";

const machines = ref([]);
const isLoading = ref(true);

const form = ref({
    id: null,
    brand: "",
    modelName: "",
    capacityKg: null,
    price: null,
});
const isEditing = ref(false);

//read
const fetchMachines = async () => {
    try {
        const response = await fetch("api/washing-machines");
        machines.value = await response.json();
    } catch (error) {
        console.error("Помилка при завантаженні:", error);
    } finally {
        isLoading.value = false;
    }
};

//load on startup
onMounted(fetchMachines);

//create and update
const saveMachine = async () => {
    const method = isEditing.value ? "PUT" : "POST";
    try {
        await fetch("api/washing-machines", {
            method: method,
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(form.value),
        });

        //clr
        form.value = {
            id: null,
            brand: "",
            modelName: "",
            capacityKg: null,
            price: null,
        };
        isEditing.value = false;
        await fetchMachines(); //upd
    } catch (error) {
        console.error("Помилка збереження:", error);
    }
};
//del
const deleteMachine = async (id) => {
    try {
        await fetch(`api/washing-machines?id=${id}`, { method: "DELETE" });
        await fetchMachines();
    } catch (error) {
        console.error("Помилка видалення:", error);
    }
};

const editMachine = (machine) => {
    form.value = { ...machine };
    isEditing.value = true;
};

const cancelEdit = () => {
    form.value = {
        id: null,
        brand: "",
        modelName: "",
        capacityKg: null,
        price: null,
    };
    isEditing.value = false;
};
</script>

<template>
    <div class="container">
        <h1>Інформаційна система: Пральні машини</h1>

        <form @submit.prevent="saveMachine" class="crud-form">
            <h3>
                {{ isEditing ? "Редагувати машину" : "Додати нову машину" }}
            </h3>
            <input
                v-model="form.brand"
                placeholder="Бренд (напр. Bosch)"
                required
            />
            <input
                v-model="form.modelName"
                placeholder="Модель (напр. WAX32M40)"
                required
            />
            <input
                type="number"
                v-model="form.capacityKg"
                placeholder="Місткість (кг)"
                required
            />
            <input
                type="number"
                v-model="form.price"
                placeholder="Ціна (грн)"
                required
            />

            <div class="form-buttons">
                <button type="submit" class="btn-save">
                    {{ isEditing ? "Зберегти зміни" : "Додати" }}
                </button>
                <button
                    type="button"
                    v-if="isEditing"
                    @click="cancelEdit"
                    class="btn-cancel"
                >
                    Скасувати
                </button>
            </div>
        </form>

        <div v-if="isLoading">
            <p>Завантаження даних із сервера...</p>
        </div>
        <div v-else-if="machines.length === 0">
            <p>Список порожній. Додайте свою першу пральну машину!</p>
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

                <div class="card-buttons">
                    <button @click="editMachine(machine)" class="btn-edit">
                        Редагувати
                    </button>
                    <button
                        @click="deleteMachine(machine.id)"
                        class="btn-delete"
                    >
                        Видалити
                    </button>
                </div>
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
.crud-form {
    background-color: #eef2f5;
    padding: 15px;
    border-radius: 8px;
    margin-bottom: 20px;
    display: flex;
    flex-direction: column;
    gap: 10px;
}
.crud-form input {
    padding: 8px;
    border: 1px solid #ccc;
    border-radius: 4px;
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
}
button {
    padding: 8px 12px;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    font-weight: bold;
}
.btn-save {
    background-color: #4caf50;
    color: white;
}
.btn-cancel {
    background-color: #9e9e9e;
    color: white;
}
.btn-edit {
    background-color: #2196f3;
    color: white;
    margin-right: 10px;
}
.btn-delete {
    background-color: #f44336;
    color: white;
}
button:hover {
    opacity: 0.9;
}
</style>
