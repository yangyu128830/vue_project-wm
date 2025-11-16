<template>
  <div class="point-manage">
    <header class="header">
      <router-link to="/member-center" class="back-btn">
        <i class="iconfont icon-fanhui"></i>
      </router-link>
      <div class="header_title">会员积分管理</div>
    </header>
    <section class="search-bar">
      <input type="text" v-model="searchQuery" placeholder="搜索会员" class="search-input">
      <button @click="searchMember" class="search-btn">
        <i class="iconfont icon-search"></i>
      </button>
    </section>
    <section class="point-list">
      <div v-for="member in memberList" :key="member.id" class="member-item">
        <div class="member-info">
          <div class="member-name">{{ member.name }}</div>
          <div class="member-phone">{{ member.phone }}</div>
          <div class="member-level" :class="'level-' + member.level">
            {{ member.levelText }}
          </div>
        </div>
        <div class="member-points">
          <div class="points-value">{{ member.points }}分</div>
          <div class="points-action">
            <button @click="editPoints(member)" class="edit-btn">编辑</button>
            <button @click="deletePoints(member)" class="delete-btn">删除</button>
          </div>
        </div>
      </div>
    </section>
    <button @click="addMember" class="add-btn">
      <i class="iconfont icon-jiahao"></i> 添加会员
    </button>
    <!-- 编辑积分弹窗 -->
    <div v-if="showEditModal" class="modal">
      <div class="modal-content">
        <div class="modal-header">
          <h3>编辑积分</h3>
          <button @click="showEditModal = false" class="close-btn">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>会员姓名</label>
            <input type="text" v-model="currentMember.name" readonly class="form-control">
          </div>
          <div class="form-group">
            <label>积分</label>
            <input type="number" v-model="currentMember.points" class="form-control">
          </div>
        </div>
        <div class="modal-footer">
          <button @click="savePoints" class="save-btn">保存</button>
          <button @click="showEditModal = false" class="cancel-btn">取消</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PointManage',
  data() {
    return {
      searchQuery: '',
      memberList: [
        { id: 1, name: '张三', phone: '13800138001', points: 95, level: 'excellent', levelText: '优秀' },
        { id: 2, name: '李四', phone: '13800138002', points: 85, level: 'good', levelText: '良好' },
        { id: 3, name: '王五', phone: '13800138003', points: 75, level: 'general', levelText: '一般' },
        { id: 4, name: '赵六', phone: '13800138004', points: 55, level: 'poor', levelText: '较差' }
      ],
      showEditModal: false,
      currentMember: {}
    }
  },
  methods: {
    searchMember() {
      // 搜索功能实现
    },
    editPoints(member) {
      this.currentMember = JSON.parse(JSON.stringify(member))
      this.showEditModal = true
    },
    deletePoints(member) {
      // 删除功能实现
      const index = this.memberList.findIndex(item => item.id === member.id)
      if (index !== -1) {
        this.memberList.splice(index, 1)
      }
    },
    addMember() {
      // 添加会员功能实现
    },
    savePoints() {
      // 保存积分功能实现
      // 更新会员等级
      const points = this.currentMember.points
      if (points >= 90) {
        this.currentMember.level = 'excellent'
        this.currentMember.levelText = '优秀'
      } else if (points >= 80) {
        this.currentMember.level = 'good'
        this.currentMember.levelText = '良好'
      } else if (points >= 60) {
        this.currentMember.level = 'general'
        this.currentMember.levelText = '一般'
      } else {
        this.currentMember.level = 'poor'
        this.currentMember.levelText = '较差'
      }
      
      // 更新列表
      const index = this.memberList.findIndex(item => item.id === this.currentMember.id)
      if (index !== -1) {
        this.memberList[index] = this.currentMember
      }
      this.showEditModal = false
    }
  }
}
</script>

<style lang="stylus" scoped>
.point-manage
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
  .search-bar
    display flex
    padding 10px
    background #fff
    .search-input
      flex 1
      padding 8px 15px
      border 1px solid #ddd
      border-radius 20px
      margin-right 10px
    .search-btn
      width 40px
      height 40px
      border none
      background #02a774
      color #fff
      border-radius 50%
      .icon-search
        font-size 20px
  .point-list
    margin 10px 0
    background #fff
    .member-item
      display flex
      justify-content space-between
      align-items center
      padding 15px 20px
      border-bottom 1px solid #f1f1f1
      &:last-child
        border-bottom none
      .member-level
        display inline-block
        padding 2px 8px
        border-radius 4px
        font-size 12px
        color #fff
        margin-top 5px
        &.level-excellent
          background #52c41a
        &.level-good
          background #1890ff
        &.level-general
          background #faad14
        &.level-poor
          background #f5222d
      .member-points
        text-align right
        .points-value
          font-size 20px
          font-weight bold
          color #f90
        .points-action
          margin-top 5px
          .edit-btn
            margin-right 5px
            padding 3px 8px
            background #1890ff
            color #fff
            border none
            border-radius 3px
            font-size 12px
          .delete-btn
            padding 3px 8px
            background #f5222d
            color #fff
            border none
            border-radius 3px
            font-size 12px
  .add-btn
    position fixed
    bottom 70px
    right 20px
    width 60px
    height 60px
    border none
    background #02a774
    color #fff
    border-radius 50%
    font-size 14px
    box-shadow 0 2px 10px rgba(0,0,0,0.2)
    z-index 100
    .icon-jiahao
      font-size 24px
      margin-bottom 5px
  .modal
    position fixed
    top 0
    left 0
    width 100%
    height 100%
    background rgba(0,0,0,0.5)
    display flex
    justify-content center
    align-items center
    z-index 200
    .modal-content
      background #fff
      width 90%
      max-width 400px
      border-radius 8px
      .modal-header
        display flex
        justify-content space-between
        align-items center
        padding 15px
        border-bottom 1px solid #eee
        h3
          margin 0
        .close-btn
          border none
          background none
          font-size 24px
          color #999
      .modal-body
        padding 15px
        .form-group
          margin-bottom 15px
          label
            display block
            margin-bottom 5px
            color #333
          .form-control
            width 100%
            padding 8px
            border 1px solid #ddd
            border-radius 4px
      .modal-footer
        display flex
        justify-content flex-end
        padding 15px
        border-top 1px solid #eee
        .save-btn
          margin-right 10px
          padding 8px 15px
          background #02a774
          color #fff
          border none
          border-radius 4px
        .cancel-btn
          padding 8px 15px
          background #fff
          color #333
          border 1px solid #ddd
          border-radius 4px
</style>