<template>
  <div class="cart-control">
    <div class="cart-num">
      <span class="btn minus-btn" :class="{disabled: count <= 1}" @click="reduceCount">-</span>
      <span class="num">{{ count }}</span>
      <span class="btn add-btn" @click="increaseCount">+</span>
    </div>
    <div class="cart-total" v-if="showTotal">
      <span class="total-text">合计：</span>
      <span class="total-price">¥{{ (count * price).toFixed(2) }}</span>
    </div>
  </div>
</template>

<script>
export default {
  name: 'CartControl',
  props: {
    count: {
      type: Number,
      default: 1
    },
    price: {
      type: Number,
      default: 0
    },
    showTotal: {
      type: Boolean,
      default: false
    }
  },
  data () {
    return {
      // 可以添加本地状态如果需要
    }
  },
  methods: {
    increaseCount () {
      this.$emit('update:count', this.count + 1)
      this.$emit('increase')
    },
    reduceCount () {
      if (this.count > 1) {
        this.$emit('update:count', this.count - 1)
        this.$emit('reduce')
      }
    }
  }
}
</script>

<style lang="stylus" scoped>
.cart-control
  display flex
  align-items center
  justify-content space-between

.cart-num
  display flex
  align-items center

.btn
  width 28px
  height 28px
  line-height 28px
  text-align center
  border 1px solid #ddd
  background-color #fff
  cursor pointer
  font-size 16px
  transition background-color 0.3s

  &:hover:not(.disabled)
    background-color #f5f5f5

  &.disabled
    color #ccc
    cursor not-allowed

.minus-btn
  border-radius 4px 0 0 4px

.add-btn
  border-radius 0 4px 4px 0

.num
  width 40px
  height 28px
  line-height 28px
  text-align center
  border-top 1px solid #ddd
  border-bottom 1px solid #ddd
  background-color #fff

.cart-total
  display flex
  align-items center

.total-text
  font-size 14px
  color #666

.total-price
  font-size 16px
  font-weight bold
  color #f5222d
  margin-left 5px
</style>