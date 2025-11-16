<template>
  <div class="change-password">
    <header class="header">
      <div class="header-container">
        <div class="header-back">
          <i class="iconfont icon-arrow-left"></i>
        </div>
        <div class="header-title">修改密码</div>
        <div class="header-right"></div>
      </div>
    </header>
    <div class="content">
      <div class="form-group">
        <label for="oldPassword">旧密码</label>
        <input 
          type="password" 
          id="oldPassword" 
          v-model="oldPassword" 
          placeholder="请输入旧密码"
          class="form-input"
        />
      </div>
      <div class="form-group">
        <label for="newPassword">新密码</label>
        <input 
          type="password" 
          id="newPassword" 
          v-model="newPassword" 
          placeholder="请输入新密码"
          class="form-input"
        />
      </div>
      <div class="form-group">
        <label for="confirmPassword">确认新密码</label>
        <input
          type="password"
          id="confirmPassword"
          v-model="confirmPassword"
          placeholder="请再次输入新密码"
          class="form-input"
        />
      </div>
      <button 
        class="save-btn" 
        @click="savePassword" 
        :disabled="!isFormValid"
      >
        保存修改
      </button>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ChangePassword',
  data () {
    return {
      oldPassword: '',
      newPassword: '',
      confirmPassword: ''
    }
  },
  computed: {
    isFormValid () {
      return this.oldPassword && this.newPassword && this.confirmPassword && this.newPassword === this.confirmPassword
    }
  },
  methods: {
    savePassword () {
      // 这里可以添加密码修改的API调用
      alert('密码修改成功！')
      // 重置表单
      this.oldPassword = ''
      this.newPassword = ''
      this.confirmPassword = ''
    }
  }
}
</script>

<style lang="stylus" scoped>
.change-password
  display flex
  flex-direction column
  height 100vh
  background-color #f5f5f5

.header
  background-color #fff
  box-shadow 0 2px 10px rgba(0, 0, 0, 0.1)

.header-container
  display flex
  align-items center
  justify-content space-between
  padding 0 15px
  height 45px

.header-back
  font-size 20px
  color #666
  cursor pointer

.header-title
  font-size 18px
  font-weight 600
  color #333

.header-right
  width 45px

.content
  flex 1
  padding 20px

.form-group
  margin-bottom 20px

label
  display block
  margin-bottom 8px
  font-size 14px
  color #333
  font-weight 500

.form-input
  width 100%
  height 40px
  padding 0 15px
  border 1px solid #ddd
  border-radius 4px
  font-size 14px
  outline none
  transition border-color 0.3s
  &:focus
    border-color #02a774

.save-btn
  width 100%
  height 45px
  background-color #02a774
  color #fff
  border none
  border-radius 4px
  font-size 16px
  cursor pointer
  transition background-color 0.3s
  &:disabled
    background-color #ccc
    cursor not-allowed
  &:hover:not(:disabled)
    background-color #029063
</style>