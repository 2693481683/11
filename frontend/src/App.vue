<template>
  <div id="app">
    <el-header style="background-color: #fff8f8; padding: 0 20px;">
      <el-container style="height: 100%;">
        <el-row :gutter="20" type="flex" align="middle" style="height: 100%;">
          <el-col :span="4">
            <h2 style="margin: 0; color: #ff6b81; font-weight: bold;">
              <span style="font-size: 28px;">💐</span> 婚纱摄影
            </h2>
          </el-col>
          <el-col :span="20">
            <el-menu 
              mode="horizontal" 
              :default-active="activeMenu" 
              router
              background-color="#fff8f8"
              text-color="#666"
              active-text-color="#ff6b81"
              style="border: none;"
            >
              <el-menu-item index="/">首页</el-menu-item>
              <el-menu-item index="/packages">婚纱套餐</el-menu-item>
              <el-menu-item index="/photographers">摄影师</el-menu-item>
              <el-menu-item index="/reservation">在线预约</el-menu-item>
              <el-menu-item index="/orders">订单管理</el-menu-item>
            </el-menu>
          </el-col>
        </el-row>
      </el-container>
    </el-header>
    
    <el-main style="padding: 0; min-height: calc(100vh - 120px);">
      <router-view />
    </el-main>
    
    <el-footer style="background-color: #333; color: #fff; text-align: center; padding: 20px;">
      <p>© 2024 在线婚纱摄影网站 - 记录您最美的时刻</p>
      <p style="font-size: 12px; color: #999;">联系方式：400-123-4567 | 工作时间：9:00 - 21:00</p>
    </el-footer>
  </div>
</template>

<script>
export default {
  name: 'App',
  computed: {
    activeMenu() {
      return this.$route.path
    }
  }
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

html, body, #app {
  height: 100%;
}

.el-header {
  height: 60px !important;
  line-height: 60px;
  box-shadow: 0 2px 8px rgba(255, 107, 129, 0.1);
}

.el-menu--horizontal > .el-menu-item {
  border-bottom: none !important;
  height: 60px;
  line-height: 60px;
}

.el-menu--horizontal > .el-menu-item.is-active {
  border-bottom: 2px solid #ff6b81 !important;
}
</style>
