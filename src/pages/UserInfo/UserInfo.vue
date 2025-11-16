<template>
  <div class="user-info">
    <header class="header">
      <router-link to="/personal" class="back-btn">
        <i class="iconfont icon-fanhui"></i>
      </router-link>
      <div class="header_title">个人信息</div>
      <button @click="saveUserInfo" class="save-btn">保存</button>
    </header>
    <section class="info-content">
      <div class="avatar-section">
        <div class="avatar-container">
          <img :src="user.avatar" alt="头像" class="avatar-img">
          <input type="file" @change="handleAvatarUpload" class="avatar-upload" ref="avatarUpload">
          <div class="avatar-upload-btn" @click="triggerAvatarUpload">
            <i class="iconfont icon-camera"></i>
          </div>
        </div>
      </div>
      <div class="form-section">
        <div class="form-group">
          <label>昵称</label>
          <div class="name-input-group">
            <input type="text" v-model="user.name" placeholder="请输入昵称" class="form-control">
            <button @click="getAINickname" class="ai-btn">AI推荐</button>
          </div>
        </div>
        <div class="form-group">
          <label>手机号</label>
          <input type="text" v-model="user.phone" readonly class="form-control readonly">
        </div>
        <div class="form-group">
          <label>微信</label>
          <div class="bind-group">
            <input type="text" v-model="user.wechat" placeholder="未绑定" class="form-control">
            <button @click="bindWechat" class="bind-btn">{{ user.wechat ? '已绑定' : '绑定' }}</button>
          </div>
        </div>
        <div class="form-group">
          <label>邮箱</label>
          <div class="bind-group">
            <input type="email" v-model="user.email" placeholder="未绑定" class="form-control">
            <button @click="bindEmail" class="bind-btn">{{ user.email ? '已绑定' : '绑定' }}</button>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script>
export default {
  name: 'UserInfo',
  data () {
    return {
      user: {
        avatar: 'https://via.placeholder.com/100',
        name: '测试用户',
        phone: '13800138000',
        wechat: '',
        email: ''
      }
    }
  },
  methods: {
    triggerAvatarUpload () {
      this.$refs.avatarUpload.click()
    },
    handleAvatarUpload (e) {
      // 头像上传逻辑
      const file = e.target.files[0]
      if (file) {
        const reader = new FileReader()
        reader.onload = (event) => {
          this.user.avatar = event.target.result
        }
        reader.readAsDataURL(file)
      }
    },
    getAINickname () {
      // AI推荐昵称逻辑
      const nicknames = [
        '阳光男孩', '快乐女孩', '吃货达人', '运动健将', '文艺青年',
        '技术大牛', '旅行爱好者', '音乐迷', '电影达人', '美食家'
      ]
      const randomIndex = Math.floor(Math.random() * nicknames.length)
      this.user.name = nicknames[randomIndex]
      alert('AI推荐昵称: ' + this.user.name)
    },
    bindWechat () {
      if (this.user.wechat) {
        // 解绑微信逻辑
        this.user.wechat = ''
        alert('微信已解绑')
      } else {
        // 绑定微信逻辑
        this.user.wechat = 'wechat_' + Date.now()
        alert('微信绑定成功')
      }
    },
    bindEmail () {
      if (this.user.email) {
        // 解绑邮箱逻辑
        this.user.email = ''
        alert('邮箱已解绑')
      } else {
        // 绑定邮箱逻辑
        this.user.email = 'user_' + Date.now() + '@example.com'
        alert('邮箱绑定成功')
      }
    },
    saveUserInfo () {
      // 保存用户信息逻辑
      alert('个人信息保存成功')
      this.$router.go(-1)
    }
  }
}
</script>

<style lang="stylus" scoped>
.user-info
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
    .save-btn
      position absolute
      right 15px
      top 0
      background none
      border none
      color #fff
      font-size 16px
  .info-content
    background #fff
  .avatar-section
    padding 30px 0
    text-align center
    .avatar-container
      position relative
      display inline-block
      .avatar-img
        width 100px
        height 100px
        border-radius 50%
        border 3px solid #eee
      .avatar-upload
        display none
      .avatar-upload-btn
        position absolute
        bottom 0
        right 0
        width 30px
        height 30px
        background #02a774
        color #fff
        border-radius 50%
        display flex
        justify-content center
        align-items center
        cursor pointer
        .icon-camera
          font-size 16px
  .form-section
    padding 0 20px 20px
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
      .readonly
        background #f5f5f5
        color #999
      .name-input-group
        display flex
        .ai-btn
          margin-left 10px
          padding 0 15px
          background #1890ff
          color #fff
          border none
          border-radius 4px
      .bind-group
        display flex
        .bind-btn
          margin-left 10px
          padding 0 15px
          background #02a774
          color #fff
          border none
          border-radius 4px
</style>