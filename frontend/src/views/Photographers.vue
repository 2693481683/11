<template>
  <div class="photographers">
    <div class="page-header">
      <h1>专业摄影师</h1>
      <p>认识我们优秀的摄影团队</p>
    </div>
    
    <div class="photographers-content">
      <el-row :gutter="30">
        <el-col :span="8" v-for="photographer in photographers" :key="photographer.id">
          <el-card shadow="hover" class="photographer-card">
            <img :src="photographer.imageUrl" :alt="photographer.name" class="card-image" />
            <div style="padding: 20px;">
              <h3>{{ photographer.name }}</h3>
              <p class="style">擅长风格：{{ photographer.style }}</p>
              <p class="introduction">{{ photographer.introduction }}</p>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Photographers',
  data() {
    return {
      photographers: []
    }
  },
  mounted() {
    this.loadPhotographers()
  },
  methods: {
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
            introduction: '从事婚纱摄影10年，擅长捕捉新人最自然的瞬间，作品风格清新自然，充满生活气息。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20male%20wedding%20photographer%20with%20camera%20smiling%20studio%20portrait&image_size=square_hd'
          },
          {
            id: 2,
            name: '李雪',
            style: '浪漫唯美风',
            introduction: '8年摄影经验，专注于浪漫唯美的婚纱摄影，擅长光影构图，作品充满艺术感。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20female%20wedding%20photographer%20with%20camera%20creative%20studio%20portrait&image_size=square_hd'
          },
          {
            id: 3,
            name: '王强',
            style: '复古经典风',
            introduction: '12年资深摄影师，对复古风格有独特见解，擅长营造怀旧氛围，作品经典耐看。',
            imageUrl: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20male%20photographer%20vintage%20style%20portrait%20with%20old%20camera&image_size=square_hd'
          }
        ]
      }
    }
  }
}
</script>

<style scoped>
.photographers {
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

.photographers-content {
  padding: 60px 100px;
}

.photographer-card {
  margin-bottom: 30px;
  transition: transform 0.3s, box-shadow 0.3s;
}

.photographer-card:hover {
  transform: translateY(-10px);
  box-shadow: 0 10px 30px rgba(255, 107, 129, 0.2);
}

.card-image {
  width: 100%;
  height: 280px;
  object-fit: cover;
}

.photographer-card h3 {
  font-size: 22px;
  color: #333;
  margin-bottom: 12px;
}

.style {
  font-size: 16px;
  color: #ff6b81;
  margin-bottom: 15px;
  font-weight: 500;
}

.introduction {
  font-size: 14px;
  color: #666;
  line-height: 1.8;
}
</style>
