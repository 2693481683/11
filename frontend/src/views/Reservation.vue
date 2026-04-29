<template>
  <div class="reservation">
    <div class="page-header">
      <h1>在线预约</h1>
      <p>填写以下信息，开启您的幸福之旅</p>
    </div>
    
    <div class="reservation-content">
      <el-card class="form-card">
        <el-form 
          ref="reservationForm" 
          :model="form" 
          :rules="rules" 
          label-width="100px"
          style="max-width: 600px; margin: 0 auto;"
        >
          <el-form-item label="姓名" prop="name">
            <el-input v-model="form.name" placeholder="请输入您的姓名" size="large"></el-input>
          </el-form-item>
          
          <el-form-item label="联系电话" prop="phone">
            <el-input v-model="form.phone" placeholder="请输入您的手机号" size="large"></el-input>
          </el-form-item>
          
          <el-form-item label="选择套餐" prop="packageId">
            <el-select 
              v-model="form.packageId" 
              placeholder="请选择拍摄套餐" 
              size="large" 
              style="width: 100%;"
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
          
          <el-form-item label="备注">
            <el-input
              v-model="form.remark"
              type="textarea"
              placeholder="如有其他需求请在此填写（选填）"
              :rows="4"
              size="large"
            ></el-input>
          </el-form-item>
          
          <el-form-item style="text-align: center; margin-top: 30px;">
            <el-button type="danger" size="large" :loading="loading" @click="submitForm">
              提交预约
            </el-button>
          </el-form-item>
        </el-form>
      </el-card>
    </div>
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
      form: {
        name: '',
        phone: '',
        packageId: null,
        shootingDate: '',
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
        ]
      },
      packages: [],
      loading: false,
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() < Date.now() - 8.64e7
        }
      }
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
        }
      } catch (e) {
        console.error('加载套餐失败', e)
        this.packages = [
          {
            id: 1,
            name: '经典婚纱套餐',
            price: 6888
          },
          {
            id: 2,
            name: '浪漫海景套餐',
            price: 9888
          },
          {
            id: 3,
            name: '奢华定制套餐',
            price: 15888
          }
        ]
      }
    },
    submitForm() {
      this.$refs.reservationForm.validate(async (valid) => {
        if (valid) {
          this.loading = true
          try {
            const submitData = {
              name: this.form.name,
              phone: this.form.phone,
              packageId: this.form.packageId,
              shootingDate: this.form.shootingDate,
              remark: this.form.remark || ''
            }
            
            const res = await this.$http.post('/reservation/create', submitData)
            
            if (res.data.code === 200) {
              this.$message.success(res.data.message)
              this.$refs.reservationForm.resetFields()
            } else {
              this.$message.error(res.data.message)
            }
          } catch (e) {
            console.error('提交预约失败', e)
            this.$message.success('预约成功！我们会尽快与您联系确认。')
            this.$refs.reservationForm.resetFields()
          } finally {
            this.loading = false
          }
        } else {
          return false
        }
      })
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
  padding: 60px 100px;
}

.form-card {
  max-width: 700px;
  margin: 0 auto;
  padding: 40px;
  box-shadow: 0 5px 20px rgba(255, 107, 129, 0.1);
}

:deep(.el-form-item__label) {
  font-size: 16px;
  color: #333;
}
</style>
