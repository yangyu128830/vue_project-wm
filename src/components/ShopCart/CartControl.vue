<template>
  <div class="cart-control">
    <button @click="reduceCount" class="cart-decrease"></button>
    <span class="cart-count">{{ food.count }}</span>
    <button @click="addCount" class="cart-increase"></button>
  </div>
</template>

<script>
export default {
  props: {
    food: Object
  },
  methods: {
    addCount() {
      if (!this.food.count) {
        // 如果food中没有count属性，先初始化
        this.$set(this.food, 'count', 0)
      }
      this.food.count++
      this.$emit('add', this.food)
    },
    reduceCount() {
      if (this.food.count > 0) {
        this.food.count--
        this.$emit('reduce', this.food)
      }
    }
  }
}
</script>

<style lang="stylus" scoped>
.cart-control
  display: flex
  align-items: center
  .cart-decrease, .cart-increase
    width: 26px
    height: 26px
    border: 1px solid #ccc
    border-radius: 50%
    display: flex
    justify-content: center
    align-items: center
    font-size: 12px
    color: #666
    cursor: pointer
  .cart-decrease::before
    content: "-"
  .cart-increase::before
    content: '+'
  .cart-count
    width: 30px
    text-align: center
    font-size: 14px
    margin: 0 5px
</style>