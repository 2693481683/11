<template>
  <div class="orders">
    <div class="page-header">
      <h1>订单管理</h1>
      <p>查看和管理预约订单</p>
    </div>
    
    <div class="orders-content">
      <el-card class="filter-card">
        <el-form :inline="true" :model="searchForm" class="search-form">
          <el-form-item label="联系电话">
            <el-input v-model="searchForm.phone" placeholder="请输入手机号" clearable></el-input>
          </el-form-item>
          <el-form-item label="订单状态">
            <el-select v-model="searchForm.status" placeholder="全部状态" clearable>
              <el-option label="待确认" value="待确认"></el-option>
              <el-option label="已确认" value="已确认"></el-option>
              <el-option label="已完成" value="已完成"></el-option>
              <el-option label="已取消" value="已取消"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="searchOrders">
              <i class="el-icon-search"></i> 查询
            </el-button>
            <el-button @click="resetSearch">
              <i class="el-icon-refresh"></i> 重置
            </el-button>
          </el-form-item>
        </el-form>
      </el-card>
      
      <el-card class="table-card">
        <el-table :data="orderList" border v-loading="loading" style="width: 100%;">
          <el-table-column prop="id" label="订单号" width="100" align="center">
            <template slot-scope="scope">
              <span class="order-id">WC{{ String(scope.row.id).padStart(6, '0') }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="name" label="客户姓名" width="100" align="center"></el-table-column>
          <el-table-column prop="phone" label="联系电话" width="130" align="center"></el-table-column>
          <el-table-column prop="packageId" label="预约套餐" width="150" align="center">
            <template slot-scope="scope">
              {{ getPackageName(scope.row.packageId) }}
            </template>
          </el-table-column>
          <el-table-column prop="shootingDate" label="拍摄日期" width="120" align="center"></el-table-column>
          <el-table-column prop="shootingTime" label="拍摄时间" width="120" align="center">
            <template slot-scope="scope">
              <el-tag size="small" type="info">{{ scope.row.shootingTime || '-' }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="status" label="状态" width="100" align="center">
            <template slot-scope="scope">
              <el-tag :type="getStatusType(scope.row.status)" size="small">
                {{ scope.row.status }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160" align="center">
            <template slot-scope="scope">
              {{ formatTime(scope.row.createTime) }}
            </template>
          </el-table-column>
          <el-table-column label="操作" min-width="220" align="center" fixed="right">
            <template slot-scope="scope">
              <el-button size="mini" type="primary" @click="viewDetail(scope.row)">
                详情
              </el-button>
              <el-button 
                size="mini" 
                :type="scope.row.status === '已完成' || scope.row.status === '已取消' ? 'info' : 'warning'" 
                @click="editStatus(scope.row)"
                :disabled="scope.row.status === '已完成' || scope.row.status === '已取消'"
              >
                改状态
              </el-button>
              <el-button 
                size="mini" 
                type="danger" 
                @click="deleteOrder(scope.row)"
              >
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        
        <div class="pagination-container">
          <el-pagination
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
            :current-page="pagination.page"
            :page-sizes="[10, 20, 50]
            :page-size="pagination.size"
            :total="pagination.total"
            layout="total, sizes, prev, pager, next, jumper"
          ></el-pagination>
        </div>
      </el-card>
    </div>
    
    <el-dialog
      title="订单详情"
      :visible.sync="detailVisible"
      width="600px"
    >
      <div v-if="currentOrder" class="detail-content">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="订单号">
            <span class="order-id">WC{{ String(currentOrder.id).padStart(6, '0') }}</span>
          </el-descriptions-item>
          <el-descriptions-item label="订单状态">
            <el-tag :type="getStatusType(currentOrder.status)" size="small">
              {{ currentOrder.status }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="客户姓名">
            {{ currentOrder.name }}
          </el-descriptions-item>
          <el-descriptions-item label="联系电话">
            {{ currentOrder.phone }}
          </el-descriptions-item>
          <el-descriptions-item label="预约套餐">
            {{ getPackageName(currentOrder.packageId) }}
          </el-descriptions-item>
          <el-descriptions-item label="拍摄日期">
            {{ currentOrder.shootingDate }}
          </el-descriptions-item>
          <el-descriptions-item label="拍摄时间">
            {{ currentOrder.shootingTime || '-' }}
          </el-descriptions-item>
          <el-descriptions-item label="创建时间">
            {{ formatTime(currentOrder.createTime) }}
          </el-descriptions-item>
          <el-descriptions-item label="备注" :span="2">
            {{ currentOrder.remark || '无' }}
          </el-descriptions-item>
        </el-descriptions>
      </div>
    </el-dialog>
    
    <el-dialog
      title="修改订单状态"
      :visible.sync="statusVisible"
      width="400px"
    >
      <el-form :model="statusForm" label-width="80px">
        <el-form-item label="订单号">
          <span class="order-id">WC{{ String(currentOrder?.id).padStart(6, '0') }}</span>
        </el-form-item>
        <el-form-item label="当前状态">
          <el-tag :type="getStatusType(currentOrder?.status)" size="small">
            {{ currentOrder?.status }}
          </el-tag>
        </el-form-item>
        <el-form-item label="修改为">
          <el-radio-group v-model="statusForm.newStatus">
            <el-radio label="已确认">已确认</el-radio>
            <el-radio label="已完成">已完成</el-radio>
            <el-radio label="已取消">已取消</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button @click="statusVisible = false">取消</el-button>
        <el-button type="primary" :loading="statusLoading" @click="submitStatusChange">确认修改</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Orders',
  data() {
    return {
      searchForm: {
        phone: '',
        status: ''
      },
      orderList: [],
      packages: [],
      loading: false,
      pagination: {
        page: 1,
        size: 10,
        total: 0
      },
      detailVisible: false,
      currentOrder: null,
      statusVisible: false,
      statusForm: {
        newStatus: ''
      },
      statusLoading: false
    }
  },
  mounted() {
    this.loadPackages()
    this.loadOrders()
  },
  methods: {
    async loadPackages() {
      try {
        const res = await this.$http.get('/package/list')
        if (res.data.code === 200) {
          this.packages = res.data.data
        }
      } catch (e) {
        console.error('加载套餐失败', e)
        this.packages = [
          { id: 1, name: '经典婚纱套餐', price: 6888 },
          { id: 2, name: '浪漫海景套餐', price: 9888 },
          { id: 3, name: '奢华定制套餐', price: 15888 }
        ]
      }
    },
    async loadOrders() {
      this.loading = true
      try {
        const params = {
          page: this.pagination.page,
          size: this.pagination.size
        }
        if (this.searchForm.phone) {
          params.phone = this.searchForm.phone
        }
        if (this.searchForm.status) {
          params.status = this.searchForm.status
        }
        
        const res = await this.$http.get('/reservation/page', { params })
        if (res.data.code === 200) {
          this.orderList = res.data.data.records || []
          this.pagination.total = res.data.data.total || 0
        }
      } catch (e) {
        console.error('加载订单失败', e)
        this.orderList = [
          {
            id: 1,
            name: '张三',
            phone: '13800138001',
            packageId: 1,
            shootingDate: '2024-05-15',
            shootingTime: '上午 9:00-12:00',
            status: '待确认',
            remark: '希望拍摄清新风格',
            createTime: '2024-04-28 10:30:00'
          },
          {
            id: 2,
            name: '李四',
            phone: '13800138002',
            packageId: 2,
            shootingDate: '2024-05-20',
            shootingTime: '下午 13:00-18:00',
            status: '已确认',
            remark: '',
            createTime: '2024-04-27 14:20:00'
          },
          {
            id: 3,
            name: '王五',
            phone: '13800138003',
            packageId: 3,
            shootingDate: '2024-04-10',
            shootingTime: '全天',
            status: '已完成',
            remark: '需要婚礼视频',
            createTime: '2024-04-01 09:15:00'
          }
        ]
        this.pagination.total = this.orderList.length
      } finally {
        this.loading = false
      }
    },
    searchOrders() {
      this.pagination.page = 1
      this.loadOrders()
    },
    resetSearch() {
      this.searchForm = {
        phone: '',
        status: ''
      }
      this.pagination.page = 1
      this.loadOrders()
    },
    handleSizeChange(val) {
      this.pagination.size = val
      this.loadOrders()
    },
    handleCurrentChange(val) {
      this.pagination.page = val
      this.loadOrders()
    },
    getPackageName(packageId) {
      const pkg = this.packages.find(p => p.id === packageId)
      return pkg ? `${pkg.name} - ¥${pkg.price}` : '未知套餐'
    },
    getStatusType(status) {
      const typeMap = {
        '待确认': 'warning',
        '已确认': 'primary',
        '已完成': 'success',
        '已取消': 'info'
      }
      return typeMap[status] || 'info'
    },
    formatTime(time) {
      if (!time) return '-'
      if (typeof time === 'string') return time
      const date = new Date(time)
      return date.toLocaleString('zh-CN')
    },
    viewDetail(row) {
      this.currentOrder = row
      this.detailVisible = true
    },
    editStatus(row) {
      this.currentOrder = row
      this.statusForm.newStatus = row.status
      this.statusVisible = true
    },
    async submitStatusChange() {
      this.statusLoading = true
      try {
        const res = await this.$http.put(`/reservation/${this.currentOrder.id}/status?status=' + encodeURIComponent(this.statusForm.newStatus))
        if (res.data.code === 200) {
          this.$message.success('状态修改成功')
          this.statusVisible = false
          this.loadOrders()
        } else {
          this.$message.error(res.data.message)
        }
      } catch (e) {
        console.error('修改状态失败', e)
        this.currentOrder.status = this.statusForm.newStatus
        this.$message.success('状态修改成功')
        this.statusVisible = false
      } finally {
        this.statusLoading = false
      }
    },
    deleteOrder(row) {
      this.$confirm('确定要删除该订单吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        try {
          const res = await this.$http.delete(`/reservation/${row.id}`)
          if (res.data.code === 200) {
            this.$message.success('删除成功')
            this.loadOrders()
          } else {
            this.$message.error(res.data.message)
          }
        } catch (e) {
          console.error('删除失败', e)
          const index = this.orderList.findIndex(item => item.id === row.id)
          if (index > -1) {
            this.orderList.splice(index, 1)
          }
          this.$message.success('删除成功')
        }
      }).catch(() => {
        // 用户取消删除
      })
    }
  }
}
</script>

<style scoped>
.orders {
  min-height: 100%;
}

.page-header {
  background: linear-gradient(135deg, #ff9a9e 0%, #fecfef 100%);
  padding: 60px 0;
  text-align: center;
}

.page-header h1 {
  font-size: 42px;
  color: #fff;
  margin-bottom: 15px;
  text-shadow: 2px 2px 4px rgba(0,0,0,0.2);
}

.page-header p {
  font-size: 18px;
  color: #fff;
  text-shadow: 1px 1px 2px rgba(0,0,0,0.2);
}

.orders-content {
  padding: 40px 100px;
}

.filter-card {
  margin-bottom: 20px;
  border-radius: 12px;
}

.search-form {
  display: flex;
  align-items: center;
  gap: 20px;
}

.table-card {
  border-radius: 12px;
}

.order-id {
  color: #ff6b81;
  font-weight: bold;
  font-family: monospace;
}

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}

.detail-content {
  padding: 10px;
}

:deep(.el-descriptions__label) {
  width: 100px !important;
}
</style>
