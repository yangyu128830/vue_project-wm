<template>
  <div class="shopcart" :class="{ 'shopcart--select' : selectFoods?.length, 'shopcart--full' : isShow }"><div class="shopcart__content">
      <div class="shopcart__footer">
          <div class="shopcart__pay" @click="toPay">
            <span class="shopcart__pay--text">¥{{ totalPrice?.toFixed(2) }}</span>
          </div>
          <div class="shopcart__submit" @click="submitOrder">
            <span class="shopcart__submit--text">提交订单</span>
          </div>
        </div>
      <div class="shopcart__body">
        <div class="shopcart__body--header">
          <div class="shopcart__body--title">购物车</div>
          <div class="shopcart__body--clear" @click="clearCart">清空</div>
        </div>
        <div class="shopcart__body--content">
          <ul class="shopcart__body--list">
            <li class="shopcart__body--item" v-for="(food, index) in cartFoods" :key="index">
              <div class="shopcart__body--item-left">
                <img class="shopcart__body--item-image" :src="food?.image" alt="">
                <div class="shopcart__body--item-info">
                  <div class="shopcart__body--item-name">{{ food?.name }}</div>
                  <div class="shopcart__body--item-price">¥{{ food?.price?.toFixed(2) }}</div>
                </div>
              </div>
              <div class="shopcart__body--item-right">
                <CartControl :food="food" />
              </div>
            </li>
          </ul>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { MessageBox, Toast } from 'mint-ui'
import CartControl from './CartControl.vue'
import { reqSubmitOrder } from '../../api/index.js'

export default {
  name: 'ShopCart',
  components: {
    CartControl
  },
  data () {
    return {
      isShow: false
    }
  },
  computed: {
    shopInfo () {
      return this.$store.state.shopInfo || {}
    },
    cartFoods () {
      return this.$store.getters.cartFoods || []
    },
    totalCount () {
      return this.$store.getters.totalCount || 0
    },
    totalPrice () {
      return this.$store.getters.totalPrice || 0
    },
    selectFoods () {
      return this.$store.getters.selectFoods || []
    },
    selectCount () {
      return this.$store.getters.selectCount || 0
    },
    selectPrice () {
      return this.$store.getters.selectPrice || 0
    }
  },
  methods: {
    toggleShow () {
      if (this.totalCount) {
        this.isShow = !this.isShow
      }
    },
    clearCart () {
      MessageBox.confirm('确定清空购物车？').then(action => {
        this.$store.dispatch('clearCart')
      }, () => {})
    },
    submitOrder () {
      if (this.totalPrice >= (this.shopInfo.minPrice || 0) && this.totalCount > 0) {
        // 提交订单到后端
        const order = {
          userId: this.$store.state.userInfo.id || 1, // 默认用户ID
          foods: this.cartFoods.map(food => ({
            name: food?.name || '',
            price: food?.price || 0,
            count: food?.count || 0
          })),
          totalPrice: this.totalPrice
        }
        reqSubmitOrder(order)
          .then(result => {
            if (result.code === 0) {
              Toast('订单提交成功')
              // 清空购物车
              this.$store.dispatch('clearCart')
              // 跳转到订单页面
              this.$router.push('/order')
            } else {
              Toast('订单提交失败，请重试')
            }
          })
          .catch(error => {
            Toast('订单提交失败，请重试')
          })
      }
    }
  }
}
</script>

<style lang="stylus" rel="stylesheet/stylus" scoped>
  @import "../../common/stylus/mixins.styl"

  .shopcart
    position fixed
    left 0
    bottom 0
    z-index 50
    width 100%
    height 48px
    .content
      display flex
      justify-content space-between
      align-items center
      padding 0 10px
      background-color #42b983
      .select-all
        display flex
        align-items center
        color #fff
        .icon-select
          font-size 20px
          margin-right 5px
        .text
          font-size 14px
      .total
        display flex
        align-items center
        color #fff
        .price
          font-size 18px
          margin-right 5px
        .count
          font-size 12px
      .submit
        padding 0 20px
        height 48px
        line-height 48px
        background-color #ff5722
        color #fff
        font-size 14px
        cursor pointer
        &:disabled
          background-color #ccc
          cursor not-allowed
    .shopcart__content
      position relative
    .shopcart__footer
      display flex
      justify-content space-between
      align-items center
      padding 0 10px
      height 48px
      background-color #42b983
      .shopcart__pay
        display flex
        align-items center
        color #fff
        .shopcart__pay--text
          font-size 18px
      .shopcart__submit
        padding 0 20px
        height 48px
        line-height 48px
        background-color #ff5722
        color #fff
        font-size 14px
        cursor pointer
        &:disabled
          background-color #ccc
          cursor not-allowed
    .shopcart__body
      position absolute
      bottom 48px
      left 0
      right 0
      background-color #fff
      border-radius 4px 4px 0 0
      box-shadow 0 -5px 10px rgba(0, 0, 0, 0.1)
      .shopcart__body--header
        display flex
        justify-content space-between
        align-items center
        padding 10px
        border-bottom 1px solid #eee
        .shopcart__body--title
          font-size 16px
          font-weight bold
        .shopcart__body--clear
          color #ff5722
          font-size 14px
          cursor pointer
      .shopcart__body--content
        max-height 300px
        overflow-y auto
        .shopcart__body--list
          padding 0
          margin 0
          list-style none
        .shopcart__body--item
          display flex
          justify-content space-between
          align-items center
          padding 10px
          border-bottom 1px solid #eee
          .shopcart__body--item-left
            display flex
            align-items center
            .shopcart__body--item-image
              width 60px
              height 60px
              margin-right 10px
              border-radius 4px
            .shopcart__body--item-info
              .shopcart__body--item-name
                font-size 14px
                margin-bottom 5px
              .shopcart__body--item-price
                font-size 16px
                color #ff5722
          .shopcart__body--item-right
            .cart-control
              display flex
              align-items center
              .cart-control--btn
                width 28px
                height 28px
                line-height 28px
                text-align center
                font-size 18px
                border 1px solid #eee
                cursor pointer
                &.cart-control--btn-minus
                  border-right none
                  border-radius 4px 0 0 4px
                &.cart-control--btn-plus
                  border-left none
                  border-radius 0 4px 4px 0
              .cart-control--count
                width 36px
                height 28px
                line-height 28px
                text-align center
                font-size 14px
                border 1px solid #eee
  .shopcart--select
    .shopcart__footer
      .shopcart__submit
        background-color #42b983
  .shopcart--full
    .shopcart__body
      display block
</style>
