<template>
  <div class="prize-manage">
    <header class="header">
      <router-link to="/member-center" class="back-btn">
        <i class="iconfont icon-fanhui"></i>
      </router-link>
      <div class="header_title">奖品管理</div>
    </header>
    <section class="prize-list">
      <div v-for="prize in prizeList" :key="prize.id" class="prize-item">
        <div class="prize-info">
          <div class="prize-name">{{ prize.name }}</div>
          <div class="prize-level">
            适用等级: {{ prize.levels.join(', ') }}
          </div>
          <div class="prize-description">{{ prize.description }}</div>
        </div>
        <div class="prize-action">
          <button @click="editPrize(prize)" class="edit-btn">编辑</button>
          <button @click="deletePrize(prize)" class="delete-btn">删除</button>
        </div>
      </div>
    </section>
    <button @click="addPrize" class="add-btn">
      <i class="iconfont icon-jiahao"></i> 添加奖品
    </button>
    <!-- 编辑奖品弹窗 -->
    <div v-if="showEditModal" class="modal">
      <div class="modal-content">
        <div class="modal-header">
          <h3>编辑奖品</h3>
          <button @click="showEditModal = false" class="close-btn">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>奖品名称</label>
            <input type="text" v-model="currentPrize.name" class="form-control">
          </div>
          <div class="form-group">
            <label>适用等级</label>
            <div class="level-checkboxes">
              <label v-for="level in allLevels" :key="level.value">
                <input type="checkbox" v-model="currentPrize.levels" :value="level.label">
                {{ level.label }}
              </label>
            </div>
          </div>
          <div class="form-group">
            <label>奖品描述</label>
            <textarea v-model="currentPrize.description" class="form-control"></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button @click="savePrize" class="save-btn">保存</button>
          <button @click="showEditModal = false" class="cancel-btn">取消</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PrizeManage',
  data() {
    return {
      prizeList: [
        { id: 1, name: '豪华大礼包', levels: ['优秀'], description: '等级优秀会员专享豪华大礼包' },
        { id: 2, name: '精美小礼品', levels: ['优秀', '良好'], description: '等级优秀和良好会员专享精美小礼品' },
        { id: 3, name: '积分兑换券', levels: ['优秀', '良好', '一般'], description: '等级优秀、良好和一般会员专享积分兑换券' },
        { id: 4, name: '参与奖', levels: ['优秀', '良好', '一般', '较差'], description: '所有会员均可领取参与奖' }
      ],
      showEditModal: false,
      currentPrize: {},
      allLevels: [
        { value: 'excellent', label: '优秀' },
        { value: 'good', label: '良好' },
        { value: 'general', label: '一般' },
        { value: 'poor', label: '较差' }
      ]
    }
  },
  methods: {
    editPrize(prize) {
      this.currentPrize = JSON.parse(JSON.stringify(prize))
      this.showEditModal = true
    },
    deletePrize(prize) {
      const index = this.prizeList.findIndex(item => item.id === prize.id)
      if (index !== -1) {
        this.prizeList.splice(index, 1)
      }
    },
    addPrize() {
      this.currentPrize = { id: Date.now(), name: '', levels: [], description: '' }
      this.showEditModal = true
    },
    savePrize() {
      const index = this.prizeList.findIndex(item => item.id === this.currentPrize.id)
      if (index !== -1) {
        this.prizeList[index] = this.currentPrize
      } else {
        this.prizeList.push(this.currentPrize)
      }
      this.showEditModal = false
    }
  }
}
</script>

<style lang="stylus" scoped>
.prize-manage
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
  .prize-list
    margin 10px 0
    background #fff
    .prize-item
      display flex
      justify-content space-between
      align-items flex-start
      padding 15px 20px
      border-bottom 1px solid #f1f1f1
      &:last-child
        border-bottom none
      .prize-name
        font-size 18px
        font-weight bold
        margin-bottom 5px
      .prize-level
        color #666
        margin-bottom 5px
      .prize-description
        color #999
        font-size 14px
      .prize-action
        margin-left 15px
        .edit-btn
          margin-bottom 5px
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
          .level-checkboxes
            display flex
            flex-wrap wrap
            label
              margin-right 15px
              margin-bottom 5px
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