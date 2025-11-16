<template>
  <div class="member-center">
    <HeaderTop></HeaderTop>
    <div class="member-content">
      <div class="member-info">
        <div class="avatar">
          <img src="../../assets/default-avatar.png" alt="">
        </div>
        <div class="user-info">
          <h3>{{ userInfo.username }}</h3>
          <p>积分：{{ userInfo.points }}</p>
        </div>
      </div>
      <div class="member-menu">
        <div class="menu-item">
          <i class="iconfont icon-dingdan"></i>
          <span>我的订单</span>
          <i class="iconfont icon-arrow-right"></i>
        </div>
        <div class="menu-item">
          <i class="iconfont icon-jifen"></i>
          <span>积分管理</span>
          <i class="iconfont icon-arrow-right"></i>
        </div>
        <div class="menu-item">
          <i class="iconfont icon-huiyuan"></i>
          <span>会员等级</span>
          <i class="iconfont icon-arrow-right"></i>
        </div>
        <div class="menu-item">
          <i class="iconfont icon-setting"></i>
          <span>账户设置</span>
          <i class="iconfont icon-arrow-right"></i>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import HeaderTop from '../../components/HeaderTop/HeaderTop.vue'

import { mapState } from 'vuex'

export default {
  components: {
    HeaderTop
  },
  computed: {
    ...mapState(['userInfo'])
  }
}
</script>

<style lang="stylus" scoped>
.member-center
  .member-content
    padding 20px
    .member-info
      display flex
      align-items center
      margin-bottom 30px
      .avatar
        width 80px
        height 80px
        border-radius 50%
        overflow hidden
        margin-right 20px
        img
          width 100%
          height 100%
      .user-info
        h3
          margin 0
          font-size 24px
          margin-bottom 10px
        p
          margin 0
          color #666
    .member-menu
      .menu-item
        display flex
        justify-content space-between
        align-items center
        padding 15px 0
        border-bottom 1px solid #eee
        i:first-child
          font-size 20px
          margin-right 10px
        span
          flex 1
        i:last-child
          color #999
</style>
