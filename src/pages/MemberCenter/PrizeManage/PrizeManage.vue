<template>
  <div class="prize-manage-container">
    <div class="header">
      <h2>奖品管理</h2>
      <button @click="showAddModal = true" class="add-btn">添加奖品</button>
    </div>
    <div class="search-bar">
      <input 
        type="text" 
        placeholder="搜索奖品名称"
        v-model="searchQuery"
        @input="searchPrize"
      />
      <button @click="searchPrize">搜索</button>
    </div>
    <div class="prize-list">
      <table>
        <thead>
          <tr>
            <th>奖品ID</th>
            <th>名称</th>
            <th>类型</th>
            <th>积分</th>
            <th>库存</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="prize in filteredPrizes" :key="prize.id">
            <td>{{ prize.id }}</td>
            <td>{{ prize.name }}</td>
            <td>{{ prize.type }}</td>
            <td>{{ prize.points }}</td>
            <td>{{ prize.stock }}</td>
            <td>
              <button @click="editPrize(prize)">编辑</button>
              <button @click="deletePrize(prize)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 奖品编辑/添加弹窗 -->
    <div v-if="showEditModal || showAddModal" class="modal-overlay" @click="closeModal">
      <div class="modal-container" @click.stop>
        <div class="modal-header">
          <h3>{{ showAddModal ? '添加奖品' : '编辑奖品' }}</h3>
          <button class="close-btn" @click="closeModal">×</button>
        </div>
        <div class="modal-body">
          <div class="form-group">
            <label>奖品名称</label>
            <input type="text" v-model="currentPrize.name" required />
          </div>
          <div class="form-group">
            <label>奖品类型</label>
            <select v-model="currentPrize.type">
              <option value="虚拟">虚拟</option>
              <option value="实物">实物</option>
            </select>
          </div>
          <div class="form-group">
            <label>所需积分</label>
            <input type="number" v-model="currentPrize.points" required />>
          </div>
          <div class="form-group">
            <label>库存数量</label>
            <input type="number" v-model="currentPrize.stock" required />>
          </div>
          <div class="form-group">
            <label>奖品描述</label>
            <textarea v-model="currentPrize.description" rows="3"></textarea>
          </div>
        </div>
        <div class="modal-footer">
          <button @click="savePrize">保存</button>
          <button @click="closeModal">取消</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'PrizeManage',
  data () {
    return {
      searchQuery: '',
      showEditModal: false,
      showAddModal: false,
      currentPrize: {},
      prizeList: [
        { id: 1, name: '手机', type: '实物', points: 5000, stock: 10, description: '最新款智能手机' },
        { id: 2, name: '话费充值', type: '虚拟', points: 100, stock: 100, description: '50元话费充值' },
        { id: 3, name: '蓝牙耳机', type: '实物', points: 800, stock: 50, description: '无线蓝牙耳机' },
        { id: 4, name: '电影票', type: '虚拟', points: 200, stock: 200, description: '两张电影票' },
        { id: 5, name: '充电宝', type: '实物', points: 300, stock: 80, description: '便携式充电宝' }
      ]
    }
  },
  computed: {
    filteredPrizes () {
      if (!this.searchQuery) return this.prizeList
      return this.prizeList.filter(prize =>
        prize.name.includes(this.searchQuery)
      )
    },
    isFormValid () {
      return this.currentPrize.name && this.currentPrize.points && this.currentPrize.stock
    }
  },
  methods: {
    searchPrize () {
      // 搜索逻辑
    },
    editPrize (prize) {
      this.currentPrize = Object.assign({}, prize)
      this.showEditModal = true
      this.showAddModal = false
    },
    deletePrize (prize) {
      if (confirm('确定删除该奖品吗？')) {
        const index = this.prizeList.findIndex(item => item.id === prize.id)
        if (index !== -1) {
          this.prizeList.splice(index, 1)
        }
      }
    },
    savePrize () {
      if (this.showAddModal) {
        // 添加奖品
        this.currentPrize.id = Date.now()
        this.prizeList.push(this.currentPrize)
      } else {
        // 编辑奖品
        const index = this.prizeList.findIndex(item => item.id === this.currentPrize.id)
        if (index !== -1) {
          this.prizeList[index] = this.currentPrize
        }
      }
      // 保存到服务器
      console.log('保存奖品:', this.currentPrize)
      this.closeModal()
    },
    closeModal () {
      this.showEditModal = false
      this.showAddModal = false
      this.currentPrize = {}
    }
  }
}
</script>

<style lang="stylus" scoped>
.prize-manage-container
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
  .prize-list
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
          background-color #dc3545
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
</style>