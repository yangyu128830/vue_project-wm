<template>
  <div class="point-manage-container">
    <div class="header">
      <h2>积分管理</h2>
    </div>
    <div class="search-bar">
      <input 
        type="text" 
        placeholder="搜索会员姓名或手机号" 
        v-model="searchQuery"
        @input="searchMember"
      />
      <button @click="searchMember">搜索</button>
    </div>
    <div class="point-list">
      <table>
        <thead>
          <tr>
            <th>会员ID</th>
            <th>姓名</th>
            <th>手机号</th>
            <th>积分</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="member in filteredMembers" :key="member.id">
            <td>{{ member.id }}</td>
            <td>{{ member.name }}</td>
            <td>{{ member.phone }}</td>
            <td>{{ member.points }}</td>
            <td>
              <button @click="editPoints(member)">编辑积分</button>
              <button @click="viewPointHistory(member)">积分历史</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 积分编辑弹窗 -->
    <div v-if="showEditModal" class="modal-overlay" @click="closeEditModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>编辑积分</h3>
          <button class="close-btn" @click="closeEditModal">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>会员姓名</label>
            <input type="text" v-model="currentMember.name" readonly />
          </div>
          <div class="form-group">
            <label>当前积分</label>
            <input type="number" v-model="currentMember.points" readonly />
          </div>
          <div class="form-group">
            <label>调整类型</label>
            <select v-model="pointChangeType">
              <option value="add">增加</option>
              <option value="subtract">减少</option>
            </select>
          </div>
          <div class="form-group">
            <label>调整积分</label>
            <input type="number" v-model="pointChangeValue" />
          </div>
          <div class="form-group">
            <label>调整原因</label>
            <textarea v-model="pointChangeReason" rows="3"></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button @click="savePoints">保存</button>
          <button @click="closeEditModal">取消</button>
        </div>
      </div>
    </div>

    <!-- 积分历史弹窗 -->
    <div v-if="showPointHistoryModal" class="modal-overlay" @click="closePointHistoryModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>积分历史</h3>
          <button class="close-btn" @click="closePointHistoryModal">×</button>
        </div>
        <div class="modal-body">
          <table class="point-history-table">
            <thead>
              <tr>
                <th>日期</th>
                <th>类型</th>
                <th>积分</th>
                <th>原因</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="history in pointHistory" :key="history.id">
                <td>{{ history.date }}</td>
                <td>{{ history.type }}</td>
                <td>{{ history.points }}</td>
                <td>{{ history.reason }}</td>
              </tr>
            </tbody>
          </table>
        </div>
        <div class="modal-footer">
          <button @click="closePointHistoryModal">关闭</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PointManage',
  data () {
    return {
      searchQuery: '',
      showEditModal: false,
      showPointHistoryModal: false,
      currentMember: {},
      pointChangeType: 'add',
      pointChangeValue: 0,
      pointChangeReason: '',
      pointHistory: [],
      memberList: [
        { id: 1, name: '张三', phone: '13800138000', points: 500 },
        { id: 2, name: '李四', phone: '13800138001', points: 800 },
        { id: 3, name: '王五', phone: '13800138002', points: 1200 },
        { id: 4, name: '赵六', phone: '13800138003', points: 300 },
        { id: 5, name: '孙七', phone: '13800138004', points: 2000 }
      ]
    }
  },
  computed: {
    filteredMembers () {
      if (!this.searchQuery) return this.memberList
      return this.memberList.filter(member =>
        member.name.includes(this.searchQuery) || member.phone.includes(this.searchQuery)
      )
    }
  },
  methods: {
    searchMember () {
      // 搜索逻辑
    },
    editPoints (member) {
      this.currentMember = Object.assign({}, member)
      this.pointChangeValue = 0
      this.pointChangeReason = ''
      this.showEditModal = true
    },
    savePoints () {
      if (this.pointChangeType === 'add') {
        this.currentMember.points += parseInt(this.pointChangeValue)
      } else {
        this.currentMember.points -= parseInt(this.pointChangeValue)
      }
      // 保存到服务器
      console.log('保存积分:', this.currentMember)
      console.log('调整记录:', {
        type: this.pointChangeType,
        value: this.pointChangeValue,
        reason: this.pointChangeReason
      })
      this.showEditModal = false
    },
    closeEditModal () {
      this.showEditModal = false
    },
    viewPointHistory (member) {
      // 模拟积分历史数据
      this.pointHistory = [
        { id: 1, date: '2024-05-15', type: '增加', points: 100, reason: '购买商品' },
        { id: 2, date: '2024-05-10', type: '减少', points: 50, reason: '兑换奖品' },
        { id: 3, date: '2024-05-05', type: '增加', points: 200, reason: '邀请好友' }
      ]
      this.showPointHistoryModal = true
    },
    closePointHistoryModal () {
      this.showPointHistoryModal = false
    }
  }
}
</script>

<style lang="stylus" scoped>
.point-manage-container
  margin 0 20px
  .header
    margin-bottom 20px
    h2
      font-size 24px
      margin 0
  .search-bar
    display flex
    margin-bottom 20px
    input
      flex 1
      padding 10px
      border 1px solid #ccc
      border-radius 4px
      margin-right 10px
    button
      padding 0 20px
      background-color #007bff
      color #fff
      border none
      border-radius 4px
      cursor pointer
  .point-list
    table
      width 100%
      border-collapse collapse
      th, td
        padding 12px
        border-bottom 1px solid #eee
      th
        text-align left
        background-color #f5f5f5
      button
        margin-right 10px
        padding 5 15px
        border none
        border-radius 4px
        cursor pointer
        &:first-child
          background-color #28a745
          color #fff
        &:last-child
          background-color #17a2b8
          color #fff

.modal-overlay
  position fixed
  top 0
  left 0
  right 0
  bottom 0
  background-color rgba(0, 0, 0, 0.5)
  display flex
  justify-content center
  align-items center

.modal-container
  width 500px
  max-width 90%
  background-color #fff
  border-radius 8px
  padding 20px

.modal-header
  display flex
  justify-content space-between
  align-items center
  margin-bottom 20px
  h3
    margin 0
  .close-btn
    background none
    border none
    font-size 24px
    cursor pointer

.modal-body
  margin-bottom 20px
  .form-group
    margin-bottom 15px
    label
      display block
      margin-bottom 5px
      font-weight bold
    input, select, textarea
      width 100%
      padding 8px
      border 1px solid #ccc
      border-radius 4px

.modal-footer
  display flex
  justify-content flex-end
  button
    margin-left 10px
    padding 8 20px
    border none
    border-radius 4px
    cursor pointer
    &:first-child
      background-color #007bff
      color #fff
    &:last-child
      background-color #6c757d
      color #fff

.point-history-table
  width 100%
  border-collapse collapse
  th, td
    padding 8px
    border-bottom 1px solid #eee
  th
    text-align left
    background-color #f5f5f5
</style>