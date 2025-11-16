<template>
  <div class="member-center">
    <header class="header">
      <div class="header_title">会员中心</div>
    </header>
    <section class="member-menu">
      <router-link to="/member-center/point-manage" class="menu-item">
        <i class="iconfont icon-jifen"></i>
        <span>会员积分管理</span>
        <i class="iconfont icon-jiantou1"></i>
      </router-link>
      <router-link to="/member-center/prize-manage" class="menu-item">
        <i class="iconfont icon-gift"></i>
        <span>奖品管理</span>
        <i class="iconfont icon-jiantou1"></i>
      </router-link>
    </section>
  </div>
</template>

<script>
export default {
  name: 'MemberCenter'
}
</script>

<style lang="stylus" scoped>
.member-center
  .header
    background-color #02a774
    color #fff
    height 45px
    line-height 45px
    text-align center
    font-size 20px
  .member-menu
    margin-top 10px
    background #fff
    .menu-item
      display flex
      align-items center
      padding 15px 20px
      border-bottom 1px solid #f1f1f1
      color #333
      &:last-child
        border-bottom none
      .iconfont
        margin-right 15px
        font-size 24px
      span
        flex 1
      .icon-jiantou1
        margin-left 15px
        color #bbb
        font-size 12px
</style>