new Vue({
    el: '#app',
    data: {
        pokemonA: '',
        pokemonB: '',
        result: null,
        error: null,
    },
    methods: {
        battle() {
            if (!this.pokemonA || !this.pokemonB) {
                  this.error = "Please enter both Pokémon names!";
                  return;
            }

            axios.get('/attack', {
                params: {
                    pokemonA: this.pokemonA,
                    pokemonB: this.pokemonB
                }
            })
            .then(response => {
                this.result = response.data;
                this.error = null; // Clear any previous errors
            })
            .catch(error => {
                console.error("There was an error in the battle!", error);
                this.error = "Error during battle. Please try again.";
            });
        }
    }
});

