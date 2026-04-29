<template>
  <div class="packages">
    <div class="page-header">
      <h1>婚纱套餐</h1>
      <p>选择最适合您的婚纱摄影套餐</p>
    </div>
    
    <div class="packages-content">
      <div class="filter-section">
        <span class="filter-label">套餐分类：</span>
        <el-radio-group v-model="selectedCategory" @change="filterByCategory">
          <el-radio-button label="">全部</el-radio-button>
          <el-radio-button 
            v-for="category in categories" 
            :key="category" 
            :label="category"
          >
            {{ category }}
          </el-radio-button>
        </el-radio-group>
      </div>
      
      <el-row :gutter="30">
        <el-col :span="8" v-for="pkg in filteredPackages" :key="pkg.id">
          <el-card shadow="hover" class="package-card">
            <div class="category-badge" v-if="pkg.category">{{ pkg.category }}</div>
            <img :src="pkg.imageUrl" :alt="pkg.name" class="card-image" />
            <div class="card-content">
              <h3 class="package-name">{{ pkg.name }}</h3>
              <div class="price-section">
                <span class="price-symbol">¥</span>
                <span class="price-value">{{ pkg.price }}</span>
              </div>
              <div class="package-info">
                <div class="info-item">
                  <span class="info-label">套餐包含：</span>
                </div>
                <p class="description">{{ pkg.description }}</p>
              </div>
              <div class="action-buttons">
                <el-button type="primary" @click="goToReservation(pkg.id)">立即预约</el-button>
                <el-button @click="showDetail(pkg)">查看详情</el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
      
      <el-empty v-if="filteredPackages.length === 0" description="暂无该分类的套餐">
        <el-button type="primary" @click="selectedCategory = ''; filterByCategory()">查看全部</el-button>
      </el-empty>
    </div>
    
    <el-dialog
      title="套餐详情"
      :visible.sync="detailVisible"
      width="600px"
      top="5vh"
    >
      <div v-if="selectedPackage" class="detail-content">
        <img :src="selectedPackage.imageUrl" :alt="selectedPackage.name" class="detail-image" />
        <div class="detail-header">
          <el-tag v-if="selectedPackage.category" type="danger" size="small">{{ selectedPackage.category }}</el-tag>
          <h2>{{ selectedPackage.name }}</h2>
        </div>
        <div class="detail-price">
          <span class="price-symbol">¥</span>
          <span class="price-value">{{ selectedPackage.price }}</span>
        </div>
        <div class="detail-info">
          <h4>套餐详情</h4>
          <p>{{ selectedPackage.description }}</p>
        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="detailVisible = false">关闭</el-button>
        <el-button type="primary" @click="goToReservation(selectedPackage.id)">立即预约</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Packages',
  data() {
    return {
      packages: [],
      categories: [],
      selectedCategory: '',
      filteredPackages: [],
      detailVisible: false,
      selectedPackage: null
    }
  },
  mounted() {
    this.loadCategories()
    this.loadPackages()
  },
  methods: {
    async loadCategories() {
      try {
        const res = await this.$http.get('/package/categories')
        if (res.data.code === 200) {
          this.categories = res.data.data
        }
      } catch (e) {
        console.error('加载分类失败', e)
        this.categories = ['经济实惠', '外景拍摄', '高端定制']
      }
    },
    async loadPackages() {
      try {
        const res = await this.$http.get('/package/list')
        if (res.data.code === 200) {
          this.packages = res.data.data
          this.filteredPackages = [...this.packages]
        }
      } catch (e) {
        console.error('加载套餐失败', e)
        this.packages = [
          {
            id: 1,
            name: '经典婚纱套餐',
            category: '经济实惠',
            price: 6888,
            description: '包含：2套室内服装+2套室外服装，专业化妆造型，30张精修照片，18寸精美相册一本，36寸放大相框一个。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=wedding%20photography%20classic%20package%20couple%20in%20elegant%20dress%20and%20suit%20professional%20studio&image_size=square_hd'
          },
          {
            id: 2,
            name: '浪漫海景套餐',
            category: '外景拍摄',
            price: 9888,
            description: '包含：3套室内服装+3套室外服装，海边外景拍摄，专业化妆造型，50张精修照片，20寸精美相册一本，40寸放大相框一个。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=romantic%20beach%20wedding%20photography%20couple%20by%20the%20sea%20sunset%20ocean%20view&image_size=square_hd'
          },
          {
            id: 3,
            name: '奢华定制套餐',
            category: '高端定制',
            price: 15888,
            description: '包含：4套室内服装+4套室外服装，全程跟拍，顶级化妆师，80张精修照片，24寸豪华相册一本，50寸放大相框一个，婚礼视频剪辑。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=luxury%20custom%20wedding%20photography%20elegant%20couple%20high%20end%20studio%20chandelier&image_size=square_hd'
          },
          {
            id: 4,
            name: '室内简约套餐',
            category: '经济实惠',
            price: 5888,
            description: '包含：3套室内服装，专业化妆造型，25张精修照片，16寸精美相册一本，30寸放大相框一个。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=indoor%20simple%20wedding%20photography%20studio%20portrait%20elegant%20couple&image_size=square_hd'
          },
          {
            id: 5,
            name: '公园清新套餐',
            category: '外景拍摄',
            price: 8888,
            description: '包含：2套室内服装+3套室外服装，城市公园外景拍摄，专业化妆造型，40张精修照片，18寸精美相册一本，36寸放大相框一个。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=park%20fresh%20wedding%20photography%20couple%20in%20garden%20nature%20greenery&image_size=square_hd'
          },
          {
            id: 6,
            name: '婚礼跟拍套餐',
            category: '高端定制',
            price: 12888,
            description: '包含：婚礼当天全程跟拍，从化妆到晚宴，专业双机位摄影，100张精修照片，24寸豪华相册一本，婚礼花絮视频剪辑。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=wedding%20day%20photography%20ceremony%20bride%20groom%20happy%20moment&image_size=square_hd'
          }
        ]
        this.filteredPackages = [...this.packages]
      }
    },
    filterByCategory() {
      if (this.selectedCategory === '') {
        this.filteredPackages = [...this.packages]
      } else {
        this.filteredPackages = this.packages.filter(pkg => pkg.category === this.selectedCategory)
      }
    },
    goToReservation(packageId) {
      this.detailVisible = false
      this.$router.push({
        path: '/reservation',
        query: { packageId: packageId }
      })
    },
    showDetail(pkg) {
      this.selectedPackage = pkg
      this.detailVisible = true
    }
  }
}
</script>

<style scoped>
.packages {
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

.packages-content {
  padding: 40px 100px;
}

.filter-section {
  margin-bottom: 40px;
  padding: 20px;
  background-color: #fff8f8;
  border-radius: 8px;
}

.filter-label {
  margin-right: 15px;
  font-weight: 500;
  color: #333;
}

.package-card {
  margin-bottom: 30px;
  transition: transform 0.3s, box-shadow 0.3s;
  border-radius: 12px;
  overflow: hidden;
}

.package-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 15px 40px rgba(255, 107, 129, 0.25);
}

.card-image {
  width: 100%;
  height: 220px;
  object-fit: cover;
}

.category-badge {
  position: absolute;
  top: 10px;
  left: 10px;
  background-color: #ff6b81;
  color: #fff;
  padding: 4px 12px;
  border-radius: 4px;
  font-size: 12px;
  z-index: 10;
}

.card-content {
  padding: 20px;
}

.package-name {
  font-size: 18px;
  color: #333;
  margin-bottom: 12px;
  font-weight: bold;
}

.price-section {
  margin-bottom: 15px;
}

.price-symbol {
  font-size: 16px;
  color: #ff6b81;
  font-weight: bold;
}

.price-value {
  font-size: 32px;
  color: #ff6b81;
  font-weight: bold;
}

.package-info {
  background-color: #f8f9fa;
  padding: 15px;
  border-radius: 8px;
  margin-bottom: 15px;
}

.info-label {
  font-size: 13px;
  color: #999;
}

.description {
  font-size: 13px;
  color: #666;
  line-height: 1.8;
  margin: 0;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.action-buttons {
  display: flex;
  gap: 10px;
}

.action-buttons .el-button {
  flex: 1;
}

.detail-content {
  text-align: center;
}

.detail-image {
  width: 100%;
  height: 300px;
  object-fit: cover;
  border-radius: 8px;
  margin-bottom: 20px;
}

.detail-header {
  margin-bottom: 15px;
}

.detail-header h2 {
  margin: 10px 0 0;
  font-size: 24px;
  color: #333;
}

.detail-price {
  margin-bottom: 20px;
}

.detail-price .price-symbol {
  font-size: 18px;
}

.detail-price .price-value {
  font-size: 42px;
}

.detail-info {
  text-align: left;
  padding: 20px;
  background-color: #f8f9fa;
  border-radius: 8px;
}

.detail-info h4 {
  margin-top: 0;
  margin-bottom: 10px;
  color: #333;
}

.detail-info p {
  color: #666;
  line-height: 1.8;
  margin: 0;
}
</style>
