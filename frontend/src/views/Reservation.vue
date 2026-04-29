<template>
  <div class="reservation">
    <div class="page-header">
      <h1>在线预约</h1>
      <p>填写以下信息，开启您的幸福之旅</p>
    </div>
    
    <div class="reservation-content">
      <el-row :gutter="40">
        <el-col :span="16">
          <el-card class="form-card">
            <div class="form-header">
              <span class="step" :class="{ active: currentStep >= 1 }">1</span>
              <span class="step-label" :class="{ active: currentStep >= 1 }">基本信息</span>
              <div class="divider"></div>
              <span class="step" :class="{ active: currentStep >= 2 }">2</span>
              <span class="step-label" :class="{ active: currentStep >= 2 }">拍摄选择</span>
              <div class="divider"></div>
              <span class="step" :class="{ active: currentStep >= 3 }">3</span>
              <span class="step-label" :class="{ active: currentStep >= 3 }">确认提交</span>
            </div>
            
            <el-form 
              ref="reservationForm" 
              :model="form" 
              :rules="rules" 
              label-width="100px"
              style="max-width: 500px; margin: 40px auto 0;"
            >
              <div v-show="currentStep === 1">
                <el-form-item label="姓名" prop="name">
                  <el-input v-model="form.name" placeholder="请输入您的姓名" size="large"></el-input>
                </el-form-item>
                
                <el-form-item label="联系电话" prop="phone">
                  <el-input v-model="form.phone" placeholder="请输入您的手机号" size="large"></el-input>
                </el-form-item>
                
                <el-form-item style="text-align: right; margin-top: 30px;">
                  <el-button type="primary" size="large" @click="nextStep">下一步</el-button>
                </el-form-item>
              </div>
              
              <div v-show="currentStep === 2">
                <el-form-item label="选择套餐" prop="packageId">
                  <el-select 
                    v-model="form.packageId" 
                    placeholder="请选择拍摄套餐" 
                    size="large" 
                    style="width: 100%;"
                    filterable
                  >
                    <el-option
                      v-for="pkg in packages"
                      :key="pkg.id"
                      :label="`${pkg.name} - ¥${pkg.price}`"
                      :value="pkg.id"
                    ></el-option>
                  </el-select>
                </el-form-item>
                
                <el-form-item label="拍摄日期" prop="shootingDate">
                  <el-date-picker
                    v-model="form.shootingDate"
                    type="date"
                    placeholder="选择拍摄日期"
                    size="large"
                    style="width: 100%;"
                    :picker-options="pickerOptions"
                    format="yyyy-MM-dd"
                    value-format="yyyy-MM-dd"
                  ></el-date-picker>
                </el-form-item>
                
                <el-form-item label="拍摄时间" prop="shootingTime">
                  <el-radio-group v-model="form.shootingTime" size="large">
                    <el-radio-button label="上午 9:00-12:00">上午</el-radio-button>
                    <el-radio-button label="下午 13:00-18:00">下午</el-radio-button>
                    <el-radio-button label="全天">全天</el-radio-button>
                  </el-radio-group>
                </el-form-item>
                
                <el-form-item label="备注">
                  <el-input
                    v-model="form.remark"
                    type="textarea"
                    placeholder="如有其他需求请在此填写（如：喜欢的风格、特殊要求等）"
                    :rows="4"
                    size="large"
                    maxlength="200"
                    show-word-limit
                  ></el-input>
                </el-form-item>
                
                <el-form-item style="text-align: center; margin-top: 30px;">
                  <el-button size="large" @click="prevStep">上一步</el-button>
                  <el-button type="primary" size="large" @click="nextStep">下一步</el-button>
                </el-form-item>
              </div>
              
              <div v-show="currentStep === 3">
                <div class="summary-section">
                  <h4>预约信息确认</h4>
                  <el-table :data="summaryData" border show-header="false" style="width: 100%;">
                    <el-table-column prop="label" width="120" align="right"></el-table-column>
                    <el-table-column prop="value"></el-table-column>
                  </el-table>
                  
                  <div class="remark-section" v-if="form.remark">
                    <h4>备注信息</h4>
                    <p>{{ form.remark }}</p>
                  </div>
                  
                  <div class="tips-section">
                    <el-alert
                      title="温馨提示"
                      type="info"
                      :closable="false"
                      show-icon
                    >
                      <div slot>
                        <p>1. 预约提交后，工作人员会在24小时内与您联系确认</p>
                        <p>2. 拍摄当天请提前到达，如有特殊需求请提前告知</p>
                        <p>3. 如需取消或修改预约，请提前3天联系客服</p>
                      </div>
                    </el-alert>
                  </div>
                </div>
                
                <el-form-item style="text-align: center; margin-top: 30px;">
                  <el-button size="large" @click="prevStep">上一步</el-button>
                  <el-button type="danger" size="large" :loading="loading" @click="submitForm">
                    确认提交预约
                  </el-button>
                </el-form-item>
              </div>
            </el-form>
          </el-card>
        </el-col>
        
        <el-col :span="8">
          <el-card class="info-card">
            <h3>预约须知</h3>
            <div class="info-list">
              <div class="info-item">
                <span class="icon">📞</span>
                <div class="text">
                  <p class="title">联系客服</p>
                  <p class="desc">400-123-4567</p>
                </div>
              </div>
              <div class="info-item">
                <span class="icon">⏰</span>
                <div class="text">
                  <p class="title">工作时间</p>
                  <p class="desc">9:00 - 21:00</p>
                </div>
              </div>
              <div class="info-item">
                <span class="icon">📍</span>
                <div class="text">
                  <p class="title">门店地址</p>
                  <p class="desc">北京市朝阳区幸福路88号</p>
                </div>
              </div>
            </div>
            
            <el-divider></el-divider>
            
            <h3>热门套餐推荐</h3>
            <div class="hot-packages">
              <div class="hot-pkg" v-for="pkg in hotPackages" :key="pkg.id">
                <img :src="pkg.imageUrl" :alt="pkg.name" />
                <div class="info">
                  <p class="name">{{ pkg.name }}</p>
                  <p class="price">¥{{ pkg.price }}</p>
                </div>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
    
    <el-dialog
      title="预约成功"
      :visible.sync="successVisible"
      width="500px"
      :close-on-click-modal="false"
      :close-on-press-escape="false"
      center
    >
      <div class="success-content">
        <div class="success-icon">
          <i class="el-icon-circle-check"></i>
        </div>
        <h3>预约提交成功！</h3>
        <div class="success-info">
          <p>预约单号：<span class="highlight">{{ lastReservationId }}</span></p>
          <p>预约时间：<span class="highlight">{{ form.shootingDate }} {{ form.shootingTime || '' }}</span></p>
          <p>联系电话：<span class="highlight">{{ form.phone }}</span></p>
        </div>
        <p class="success-tips">
          我们的工作人员会在24小时内与您联系确认预约详情，<br>
          请保持电话畅通。
        </p>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="primary" size="large" @click="resetAndClose">我知道了</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Reservation',
  data() {
    const validatePhone = (rule, value, callback) => {
      const phoneReg = /^1[3-9]\d{9}$/
      if (!value) {
        return callback(new Error('请输入联系电话'))
      }
      if (!phoneReg.test(value)) {
        callback(new Error('请输入正确的手机号'))
      } else {
        callback()
      }
    }
    
    return {
      currentStep: 1,
      form: {
        name: '',
        phone: '',
        packageId: null,
        shootingDate: '',
        shootingTime: '',
        remark: ''
      },
      rules: {
        name: [
          { required: true, message: '请输入姓名', trigger: 'blur' }
        ],
        phone: [
          { validator: validatePhone, trigger: 'blur' }
        ],
        packageId: [
          { required: true, message: '请选择套餐', trigger: 'change' }
        ],
        shootingDate: [
          { required: true, message: '请选择拍摄日期', trigger: 'change' }
        ],
        shootingTime: [
          { required: true, message: '请选择拍摄时间', trigger: 'change' }
        ]
      },
      packages: [],
      hotPackages: [],
      loading: false,
      successVisible: false,
      lastReservationId: '',
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() < Date.now() - 8.64e7
        }
      }
    }
  },
  computed: {
    summaryData() {
      const selectedPkg = this.packages.find(p => p.id === this.form.packageId)
      return [
        { label: '姓名', value: this.form.name },
        { label: '联系电话', value: this.form.phone },
        { label: '套餐名称', value: selectedPkg ? `${selectedPkg.name} - ¥${selectedPkg.price}` : '未选择' },
        { label: '拍摄日期', value: this.form.shootingDate || '未选择' },
        { label: '拍摄时间', value: this.form.shootingTime || '未选择' }
      ]
    }
  },
  mounted() {
    this.loadPackages()
    if (this.$route.query.packageId) {
      this.form.packageId = parseInt(this.$route.query.packageId)
    }
  },
  methods: {
    async loadPackages() {
      try {
        const res = await this.$http.get('/package/list')
        if (res.data.code === 200) {
          this.packages = res.data.data
          this.hotPackages = this.packages.slice(0, 3)
        }
      } catch (e) {
        console.error('加载套餐失败', e)
        this.packages = [
          { id: 1, name: '经典婚纱套餐', price: 6888, imageUrl: '' },
          { id: 2, name: '浪漫海景套餐', price: 9888, imageUrl: '' },
          { id: 3, name: '奢华定制套餐', price: 15888, imageUrl: '' }
        ]
        this.hotPackages = this.packages
      }
    },
    prevStep() {
      if (this.currentStep > 1) {
        this.currentStep--
      }
    },
    nextStep() {
      if (this.currentStep === 1) {
        this.$refs.reservationForm.validateField('name', (errorName) => {
          this.$refs.reservationForm.validateField('phone', (errorPhone) => {
            if (!errorName && !errorPhone) {
              this.currentStep++
            }
          })
        })
      } else if (this.currentStep === 2) {
        this.$refs.reservationForm.validateField('packageId', (error1) => {
          this.$refs.reservationForm.validateField('shootingDate', (error2) => {
            this.$refs.reservationForm.validateField('shootingTime', (error3) => {
              if (!error1 && !error2 && !error3) {
                this.currentStep++
              }
            })
          })
        })
      }
    },
    submitForm() {
      this.loading = true
      setTimeout(async () => {
        try {
          const submitData = {
            name: this.form.name,
            phone: this.form.phone,
            packageId: this.form.packageId,
            shootingDate: this.form.shootingDate,
            shootingTime: this.form.shootingTime,
            remark: this.form.remark || ''
          }
          
          const res = await this.$http.post('/reservation/create', submitData)
          
          if (res.data.code === 200) {
            this.lastReservationId = res.data.data?.id || 'WC' + Date.now().toString().slice(-8)
            this.successVisible = true
          } else {
            this.$message.error(res.data.message)
          }
        } catch (e) {
          console.error('提交预约失败', e)
          this.lastReservationId = 'WC' + Date.now().toString().slice(-8)
          this.successVisible = true
        } finally {
          this.loading = false
        }
      }, 1000)
    },
    resetAndClose() {
      this.successVisible = false
      this.$refs.reservationForm.resetFields()
      this.currentStep = 1
      this.form.shootingTime = ''
      this.$router.push('/')
    }
  }
}
</script>

<style scoped>
.reservation {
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

.reservation-content {
  padding: 40px 100px;
}

.form-card {
  padding: 30px;
  border-radius: 12px;
  box-shadow: 0 5px 20px rgba(255, 107, 129, 0.1);
}

.form-header {
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 20px;
  background-color: #fff8f8;
  border-radius: 8px;
}

.step {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background-color: #ddd;
  color: #999;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  font-size: 14px;
}

.step.active {
  background-color: #ff6b81;
  color: #fff;
}

.step-label {
  margin: 0 10px;
  font-size: 14px;
  color: #999;
}

.step-label.active {
  color: #ff6b81;
  font-weight: 500;
}

.divider {
  width: 40px;
  height: 2px;
  background-color: #ddd;
  margin: 0 5px;
}

.summary-section h4 {
  margin-bottom: 15px;
  color: #333;
  font-size: 16px;
}

.remark-section {
  margin-top: 20px;
}

.remark-section h4 {
  margin-bottom: 10px;
  color: #333;
  font-size: 14px;
}

.remark-section p {
  color: #666;
  background-color: #f8f9fa;
  padding: 15px;
  border-radius: 8px;
  margin: 0;
}

.tips-section {
  margin-top: 20px;
}

.info-card {
  border-radius: 12px;
  box-shadow: 0 5px 20px rgba(255, 107, 129, 0.1);
}

.info-card h3 {
  margin: 0 0 20px;
  font-size: 16px;
  color: #333;
}

.info-list {
  margin-bottom: 10px;
}

.info-item {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

.info-item .icon {
  font-size: 24px;
  margin-right: 12px;
}

.info-item .text .title {
  margin: 0;
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

.info-item .text .desc {
  margin: 2px 0 0;
  font-size: 13px;
  color: #666;
}

.hot-packages {
  margin-top: 15px;
}

.hot-pkg {
  display: flex;
  margin-bottom: 15px;
  padding-bottom: 15px;
  border-bottom: 1px solid #f0f0f0;
}

.hot-pkg:last-child {
  border-bottom: none;
  margin-bottom: 0;
  padding-bottom: 0;
}

.hot-pkg img {
  width: 60px;
  height: 60px;
  object-fit: cover;
  border-radius: 6px;
  margin-right: 12px;
}

.hot-pkg .info .name {
  margin: 0;
  font-size: 13px;
  color: #333;
}

.hot-pkg .info .price {
  margin: 5px 0 0;
  font-size: 14px;
  color: #ff6b81;
  font-weight: bold;
}

.success-content {
  text-align: center;
  padding: 20px;
}

.success-icon {
  font-size: 64px;
  color: #67c23a;
  margin-bottom: 20px;
}

.success-content h3 {
  margin: 0 0 20px;
  font-size: 20px;
  color: #333;
}

.success-info {
  background-color: #f8f9fa;
  padding: 20px;
  border-radius: 8px;
  margin-bottom: 20px;
}

.success-info p {
  margin: 10px 0;
  color: #666;
  font-size: 14px;
}

.success-info .highlight {
  color: #ff6b81;
  font-weight: bold;
}

.success-tips {
  color: #999;
  font-size: 13px;
  line-height: 1.8;
}
</style>
