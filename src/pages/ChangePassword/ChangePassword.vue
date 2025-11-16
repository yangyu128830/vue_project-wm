<template>
  <div class="change-password">
    <header class="header">
      <router-link to="/personal" class="back-btn">
        <i class="iconfont icon-fanhui"></i>
      </router-link>
      <div class="header_title">修改密码</div>
    </header>
    <section class="password-form">
      <div class="form-group">
        <label>旧密码</label>
        <input type="password" v-model="oldPassword" placeholder="请输入旧密码" class="form-control">
      </div>
      <div class="form-group">
        <label>新密码</label>
        <input type="password" v-model="newPassword" placeholder="请输入新密码" class="form-control">
      </div>
      <div class="form-group">
        <label>确认密码</label>
        <input type="password" v-model="confirmPassword" placeholder="请再次输入新密码" class="form-control">
      </div>
      <div class="password-strength" v-if="newPassword">
        <div class="strength-label">密码强度:</div>
        <div class="strength-bar">
          <div class="strength-level" :class="getStrengthClass()" :style="{ width: getStrengthWidth() }"></div>
        </div>
        <div class="strength-text">{{ getStrengthText() }}</div>
      </div>
      <button @click="changePassword" class="submit-btn">确认修改</button>
    </section>
  </div>
</template>

<script>
export default {
  name: 'ChangePassword',
  data() {
    return {
      oldPassword: '',
      newPassword: '',
      confirmPassword: ''
    }
  },
  methods: {
    getStrength() {
      let strength = 0
      if (this.newPassword.length >= 8) strength++
      if (/[a-z]/.test(this.newPassword)) strength++
      if (/[A-Z]/.test(this.newPassword)) strength++
      if (/[0-9]/.test(this.newPassword)) strength++
      if (/[^a-zA-Z0-9]/.test(this.newPassword)) strength++
      return Math.min(strength, 5)
    },
    getStrengthClass() {
      const strength = this.getStrength()
      if (strength <= 2) return 'weak'
      if (strength <= 3) return 'medium'
      return 'strong'
    },
    getStrengthWidth() {
      const strength = this.getStrength()
      return `${strength * 20}%`
    },
    getStrengthText() {
      const strength = this.getStrength()
      if (strength <= 2) return '弱'
      if (strength <= 3) return '中'
      return '强'
    },
    changePassword() {
      if (!this.oldPassword) {
        alert('请输入旧密码')
        return
      }
      if (!this.newPassword) {
        alert('请输入新密码')
        return
      }
      if (this.newPassword.length < 8) {
        alert('密码长度不能小于8位')
        return
      }
      if (this.newPassword !== this.confirmPassword) {
        alert('两次输入的密码不一致')
        return
      }
      // 密码修改逻辑
      alert('密码修改成功')
      this.$router.go(-1)
    }
  }
}
</script>

<style lang="stylus" scoped>
.change-password
  .header
    position relative
    background-color #02a774
    color #fff
    height 45px
    line-height 45px
    text-align center
    font-size 20px
    .back-btn
      position absolute
      left 15px
      top 0
      color #fff
      .icon-fanhui
        font-size 24px
  .password-form
    padding 20px
    background #fff
    .form-group
      margin-bottom 20px
      label
        display block
        margin-bottom 5px
        color #333
      .form-control
        width 100%
        padding 12px
        border 1px solid #ddd
        border-radius 4px
        font-size 16px
    .password-strength
      margin-bottom 20px
      .strength-label
        display block
        margin-bottom 5px
        color #666
      .strength-bar
        height 8px
        background #eee
        border-radius 4px
        .strength-level
          height 100%
          border-radius 4px
          transition width 0.3s
          &.weak
            background #f5222d
          &.medium
            background #faad14
          &.strong
            background #52c41a
      .strength-text
        margin-top 5px
        color #666
        font-size 14px
    .submit-btn
      width 100%
      padding 12px
      background #02a774
      color #fff
      border none
      border-radius 4px
      font-size 18px
</style>