<template>
  <div class="packages">
    <div class="page-header">
      <h1>婚纱套餐</h1>
      <p>选择最适合您的婚纱摄影套餐</p>
    </div>
    
    <div class="packages-content">
      <el-row :gutter="30">
        <el-col :span="8" v-for="pkg in packages" :key="pkg.id">
          <el-card shadow="hover" class="package-card">
            <img :src="pkg.imageUrl" :alt="pkg.name" class="card-image" />
            <div style="padding: 20px;">
              <h3>{{ pkg.name }}</h3>
              <p class="price">¥{{ pkg.price }}</p>
              <p class="description">{{ pkg.description }}</p>
              <el-button type="danger" @click="goToReservation(pkg.id)">立即预约</el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Packages',
  data() {
    return {
      packages: []
    }
  },
  mounted() {
    this.loadPackages()
  },
  methods: {
    goToReservation(packageId) {
      this.$router.push({
        path: '/reservation',
        query: { packageId: packageId }
      })
    },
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
            price: 6888,
            description: '包含：2套室内服装+2套室外服装，专业化妆造型，30张精修照片，18寸精美相册一本，36寸放大相框一个。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=wedding%20photography%20classic%20package%20couple%20in%20elegant%20dress%20and%20suit%20professional%20studio&image_size=square_hd'
          },
          {
            id: 2,
            name: '浪漫海景套餐',
            price: 9888,
            description: '包含：3套室内服装+3套室外服装，海边外景拍摄，专业化妆造型，50张精修照片，20寸精美相册一本，40寸放大相框一个。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=romantic%20beach%20wedding%20photography%20couple%20by%20the%20sea%20sunset%20ocean%20view&image_size=square_hd'
          },
          {
            id: 3,
            name: '奢华定制套餐',
            price: 15888,
            description: '包含：4套室内服装+4套室外服装，全程跟拍，顶级化妆师，80张精修照片，24寸豪华相册一本，50寸放大相框一个，婚礼视频剪辑。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=luxury%20custom%20wedding%20photography%20elegant%20couple%20high%20end%20studio%20chandelier&image_size=square_hd'
          }
        ]
      }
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
  padding: 60px 100px;
}

.package-card {
  margin-bottom: 30px;
  transition: transform 0.3s, box-shadow 0.3s;
}

.package-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 10px 30px rgba(255, 107, 129, 0.2);
}

.card-image {
  width: 100%;
  height: 250px;
  object-fit: cover;
}

.package-card h3 {
  font-size: 20px;
  color: #333;
  margin-bottom: 12px;
}

.price {
  font-size: 28px;
  color: #ff6b81;
  font-weight: bold;
  margin-bottom: 15px;
}

.description {
  font-size: 14px;
  color: #666;
  line-height: 1.8;
  margin-bottom: 20px;
}
</style>
