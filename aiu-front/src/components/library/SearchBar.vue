
<script>
    export default {
      name: 'SearchBar',
      data () {
        return {
          keywords: '',
          books: [],
          cardLoading: []
        }
      },
      methods: {
        searchClick () {
          this.$emit('onSearch')
        }
      }
    }
</script>

<style scoped>

</style>
