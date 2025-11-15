<template>
  <div>
    <section class="order">
      <HeaderTop title="订单列表"/>
      <section v-if="!userInfo._id" class="order_no_login">
        <img src="./images/person.png">
        <h3>登录后查看外卖订单</h3>
        <button @click="$router.push('/login')">立即登陆</button>
      </section>
      <section v-else class="order_list">
        <div v-for="order in orders" :key="order.id" class="order_item">
          <div class="order_header">
            <span class="order_status">{{order.status}}</span>
            <span class="order_time">{{order.createTime}}</span>
          </div>
          <div class="order_goods">
            <div v-for="food in order.foods" :key="food.name" class="food_item">
              <span>{{food.name}}</span>
              <span>{{food.count}}份</span>
              <span>¥{{food.price * food.count}}</span>
            </div>
          </div>
          <div class="order_footer">
            <span class="total_price">总金额：¥{{order.totalPrice}}</span>
            <button class="order_btn">查看详情</button>
          </div>
        </div>
        <div v-if="orders.length === 0" class="no_orders">
          <h3>暂无订单记录</h3>
        </div>
      </section>
    </section>
  </div>
</template>

<script>
import HeaderTop from '../../components/HeaderTop/HeaderTop.vue'
import {mapState} from 'vuex'
import {reqOrders} from '../../api'
export default {
  components: {
    HeaderTop
  },
  computed: {
    ...mapState(['userInfo'])
  },
  data () {
    return {
      orders: []
    }
  },
  mounted () {
    this.loadOrders()
  },
  methods: {
    async loadOrders () {
      if (this.userInfo._id) {
        const result = await reqOrders(this.userInfo._id)
        if (result.code === 0) {
          this.orders = result.data
        }
      }
    }
  }
}
</script>

<style lang="stylus" rel="stylesheet/stylus">
  @import "../../common/stylus/mixins.styl"
  .order  //订单
    width 100%
    .header
      background-color #02a774
      position fixed
      z-index 100
      left 0
      top 0
      width 100%
      height 45px
      .header_search
        position absolute
        left 15px
        top 50%
        transform translateY(-50%)
        width 10%
        height 50%
        .icon-sousuo
          font-size 25px
          color #fff
      .header_title
        position absolute
        top 50%
        left 50%
        transform translate(-50%, -50%)
        width 50%
        color #fff
        text-align center
        .header_title_text
          font-size 20px
          color #fff
          display block
      .header_login
        font-size 14px
        color #fff
        position absolute
        right 15px
        top 50%
        transform translateY(-50%)
        .header_login_text
          color #fff
    .order_no_login
      padding-top 140px
        width 60%

      margin 0 auto
      text-align center
      >img
        display block
        width 100%
        height 30%
      >h3
        padding 10px 0
        font-size 17px
        color #6a6a6a
      >button
        display inline-block
        background #02a774
        font-size 14px
        color #fff
        border 0
        outline none
        border-radius 5px
        padding 10px 20px
    .order_list
      margin-top 45px
      .order_item
        border-bottom 1px solid #eee
        padding 10px
      .order_header
        display flex
        justify-content space-between
        align-items center
        margin-bottom 10px
        .order_status
          color #02a774
          font-weight bold
        .order_time
          color #999
      .order_goods
        .food_item
          display flex
          justify-content space-between
          align-items center
          margin-bottom 5px
      .order_footer
        display flex
        justify-content space-between
        align-items center
        margin-top 10px
        .total_price
          color #f00
          font-weight bold
        .order_btn
          background #02a774
          color #fff
          border 0
          outline none
          border-radius 3px
          padding 5px 10px
      .no_orders
        text-align center
        padding 50px 0
        color #999
</style>
