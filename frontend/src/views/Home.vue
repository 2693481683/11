<template>
  <div class="home">
    <div class="banner">
      <div class="banner-content">
        <h1>记录您最美的时刻</h1>
        <p>专业婚纱摄影，为您打造永恒的回忆</p>
        <el-button type="danger" size="large" @click="goToReservation">立即预约</el-button>
      </div>
    </div>
    
    <div class="section">
      <h2 class="section-title">热门套餐</h2>
      <el-row :gutter="20">
        <el-col :span="8" v-for="pkg in packages" :key="pkg.id">
          <el-card shadow="hover" class="package-card">
            <img :src="pkg.imageUrl" :alt="pkg.name" class="card-image" />
            <div style="padding: 14px;">
              <h3>{{ pkg.name }}</h3>
              <p class="price">¥{{ pkg.price }}</p>
              <p class="description">{{ pkg.description }}</p>
              <el-button type="text" style="color: #ff6b81;" @click="goToPackages">查看详情 →</el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
    
    <div class="section" style="background-color: #fff8f8;">
      <h2 class="section-title">专业摄影师</h2>
      <el-row :gutter="20">
        <el-col :span="8" v-for="photographer in photographers" :key="photographer.id">
          <el-card shadow="hover" class="photographer-card">
            <img :src="photographer.imageUrl" :alt="photographer.name" class="card-image" />
            <div style="padding: 14px;">
              <h3>{{ photographer.name }}</h3>
              <p class="style">擅长风格：{{ photographer.style }}</p>
              <p class="intro">{{ photographer.introduction }}</p>
              <el-button type="text" style="color: #ff6b81;" @click="goToPhotographers">查看更多 →</el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
    
    <div class="section">
      <h2 class="section-title">为什么选择我们</h2>
      <el-row :gutter="40">
        <el-col :span="6">
          <div class="feature">
            <div class="feature-icon">📸</div>
            <h3>专业团队</h3>
            <p>10年以上摄影经验的专业摄影师团队</p>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="feature">
            <div class="feature-icon">💄</div>
            <h3>精致妆容</h3>
            <p>顶级化妆师，为您打造完美造型</p>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="feature">
            <div class="feature-icon">👗</div>
            <h3>高端服装</h3>
            <p>进口品牌婚纱礼服，款式多样</p>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="feature">
            <div class="feature-icon">📍</div>
            <h3>多场地选择</h3>
            <p>室内实景棚、海边、公园等多种场地</p>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Home',
  data() {
    return {
      packages: [],
      photographers: []
    }
  },
  mounted() {
    this.loadPackages()
    this.loadPhotographers()
  },
  methods: {
    goToReservation() {
      this.$router.push('/reservation')
    },
    goToPackages() {
      this.$router.push('/packages')
    },
    goToPhotographers() {
      this.$router.push('/photographers')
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
            description: '包含：2套室内服装+2套室外服装，专业化妆造型...',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=wedding%20photography%20classic%20package%20couple%20in%20elegant%20dress%20and%20suit%20professional%20studio&image_size=square_hd'
          }
        ]
      }
    },
    async loadPhotographers() {
      try {
        const res = await this.$http.get('/photographer/list')
        if (res.data.code === 200) {
          this.photographers = res.data.data
        }
      } catch (e) {
        console.error('加载摄影师失败', e)
        this.photographers = [
          {
            id: 1,
            name: '张明',
            style: '清新自然风',
            introduction: '从事婚纱摄影10年，擅长捕捉新人最自然的瞬间...',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20male%20wedding%20photographer%20with%20camera%20smiling%20studio%20portrait&image_size=square_hd'
          }
        ]
      }
    }
  }
}
</script>

<style scoped>
.banner {
  width: 100%;
  height: 500px;
  background: linear-gradient(135deg, #ff9a9e 0%, #fecfef 50%, #fecfef 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
}

.banner-content h1 {
  font-size: 48px;
  color: #fff;
  margin-bottom: 20px;
  text-shadow: 2px 2px 4px rgba(0,0,0,0.2);
}

.banner-content p {
  font-size: 20px;
  color: #fff;
  margin-bottom: 30px;
  text-shadow: 1px 1px 2px rgba(0,0,0,0.2);
}

.section {
  padding: 60px 100px;
}

.section-title {
  text-align: center;
  font-size: 32px;
  color: #333;
  margin-bottom: 40px;
  position: relative;
}

.section-title::after {
  content: '';
  display: block;
  width: 80px;
  height: 3px;
  background: linear-gradient(90deg, #ff6b81, #fecfef);
  margin: 15px auto 0;
}

.package-card, .photographer-card {
  margin-bottom: 20px;
  transition: transform 0.3s;
}

.package-card:hover, .photographer-card:hover {
  transform: translateY(-10px);
}

.card-image {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.package-card h3, .photographer-card h3 {
  font-size: 18px;
  color: #333;
  margin-bottom: 10px;
}

.price {
  font-size: 24px;
  color: #ff6b81;
  font-weight: bold;
  margin-bottom: 10px;
}

.style {
  font-size: 14px;
  color: #ff6b81;
  margin-bottom: 10px;
}

.description, .intro {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.feature {
  text-align: center;
  padding: 20px;
}

.feature-icon {
  font-size: 48px;
  margin-bottom: 15px;
}

.feature h3 {
  font-size: 18px;
  color: #333;
  margin-bottom: 10px;
}

.feature p {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}
</style>
