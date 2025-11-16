<template>
  <div class="register-container">
    <div class="register-content">
      <h2>用户注册</h2>
      <div class="form-group">
        <label for="username">用户名</label>
        <input type="text" id="username" v-model="username" placeholder="请输入用户名">
        <div v-if="usernameError" class="error-message">{{ usernameError }}</div>
      </div>
      <div class="form-group">
        <label for="password">密码</label>
        <input type="password" id="password" v-model="password" placeholder="请输入密码">
        <div v-if="passwordError" class="error-message">{{ passwordError }}</div>
      </div>
      <div class="form-group">
        <label for="confirmPassword">确认密码</label>
        <input type="password" id="confirmPassword" v-model="confirmPassword" placeholder="请确认密码">
        <div v-if="confirmPasswordError" class="error-message">{{ confirmPasswordError }}</div>
      </div>
      <div class="form-group">
        <label for="email">邮箱</label>
        <input type="email" id="email" v-model="email" placeholder="请输入邮箱">
        <div v-if="emailError" class="error-message">{{ emailError }}</div>
      </div>
      <div class="form-group">
        <label for="phone">手机号</label>
        <input type="tel" id="phone" v-model="phone" placeholder="请输入手机号">
        <div v-if="phoneError" class="error-message">{{ phoneError }}</div>
      </div>
      <div class="form-group">
        <label for="address">地址</label>
        <input type="text" id="address" v-model="address" placeholder="请输入地址">
      </div>
      <div class="form-group">
        <label for="birthday">生日</label>
        <input type="date" id="birthday" v-model="birthday">
      </div>
      <div class="form-group">
        <label for="gender">性别</label>
        <select id="gender" v-model="gender">
          <option value="">请选择性别</option>
          <option value="male">男</option>
          <option value="female">女</option>
        </select>
      </div>
      <button @click="register" class="register-btn">注册</button>
      <div class="login-link">
        已有账号？<router-link to="/login">立即登录</router-link>
      </div>
    </div>
  </div>
</template>

<script>
import { reqRegister } from '../../api'

export default {
  name: 'Register',
  data () {
    return {
      username: '',
      password: '',
      confirmPassword: '',
      email: '',
      phone: '',
      address: '',
      birthday: '',
      gender: '',
      usernameError: '',
      passwordError: '',
      confirmPasswordError: '',
      emailError: '',
      phoneError: '',
      loading: false
    }
  },
  methods: {
    async register () {
      // 表单验证
      if (!this.validateForm()) {
        return
      }
      
      try {
        this.loading = true
        // 注册逻辑
        const response = await reqRegister(this.phone, this.password, '123456') // 暂时使用固定验证码
        if (response) {
          alert('注册成功！')
          this.$router.push('/login')
        } else {
          alert('注册失败！')
        }
      } catch (error) {
        console.error('注册失败:', error)
        alert('注册失败，请稍后重试！')
      } finally {
        this.loading = false
      }
    },
    validateForm () {
      let isValid = true

      // 用户名验证
      if (!this.username) {
        this.usernameError = '用户名不能为空'
        isValid = false
      } else if (this.username.length < 6 || this.username.length > 20) {
        this.usernameError = '用户名长度必须在6-20个字符之间'
        isValid = false
      } else {
        this.usernameError = ''
      }

      // 密码验证
      if (!this.password) {
        this.passwordError = '密码不能为空'
        isValid = false
      } else if (this.password.length < 8) {
        this.passwordError = '密码长度不能少于8个字符'
        isValid = false
      } else {
        this.passwordError = ''
      }

      // 确认密码验证
      if (!this.confirmPassword) {
        this.confirmPasswordError = '确认密码不能为空'
        isValid = false
      } else if (this.confirmPassword !== this.password) {
        this.confirmPasswordError = '两次输入的密码不一致'
        isValid = false
      } else {
        this.confirmPasswordError = ''
      }

      // 邮箱验证
      if (this.email && !this.isValidEmail(this.email)) {
        this.emailError = '请输入有效的邮箱地址'
        isValid = false
      } else {
        this.emailError = ''
      }

      // 手机号验证
      if (this.phone && !this.isValidPhone(this.phone)) {
        this.phoneError = '请输入有效的手机号'
        isValid = false
      } else {
        this.phoneError = ''
      }

      return isValid
    },
    isValidEmail (email) {
      const emailReg = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/
      return emailReg.test(email)
    },
    isValidPhone (phone) {
      const phoneReg = /^1[3-9]\d{9}$/
      return phoneReg.test(phone)
    }
  }
}
</script>

<style lang="stylus" scoped>
.register-container
  display flex
  justify-content center
  align-items center
  min-height 100vh
  background-color #f5f7fa

.register-content
  width 100%
  max-width 400px
  padding 20px
  background-color #fff
  border-radius 8px
  box-shadow 0 2px 10px rgba(0, 0, 0, 0.1)

  h2
    text-align center
    color #333
    margin-bottom 20px

.form-group
  margin-bottom 20px

  label
    display block
    margin-bottom 5px
    color #666
    font-size 14px

  input, select
    width 100%
    height 40px
    padding 10px
    border 1px solid #ddd
    border-radius 4px
    font-size 14px

    &:focus
      outline none
      border-color #02a774

.error-message
  color #f5222d
  font-size 12px
  margin-top 5px

.register-btn
  width 100%
  height 45px
  background-color #02a774
  color #fff
  border none
  border-radius 4px
  font-size 16px
  cursor pointer

  &:hover
    background-color #029166

.login-link
  text-align center
  margin-top 15px
  font-size 14px
  color #666

  a
    color #02a774
    text-decoration none

    &:hover
      text-decoration underline
</style>