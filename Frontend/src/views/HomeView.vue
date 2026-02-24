<template>
  <div class="home">
    <el-container>
      <el-header style="background-color: #1890ff; color: white; text-align: center; line-height: 60px;">
        <h1>农产品仓储管理系统</h1>
      </el-header>
      <el-container>
        <el-aside width="200px" style="background-color: #f0f2f5;">
          <el-menu :default-active="activeIndex" class="el-menu-vertical-demo" router>
            <el-menu-item index="/">
              <i class="el-icon-s-home"></i>
              <span>首页</span>
            </el-menu-item>
            <el-menu-item index="/user">
              <i class="el-icon-user"></i>
              <span>用户管理</span>
            </el-menu-item>
            <el-menu-item index="/product">
              <i class="el-icon-s-goods"></i>
              <span>产品管理</span>
            </el-menu-item>
            <el-menu-item index="/warehouse">
              <i class="el-icon-office-building"></i>
              <span>仓库管理</span>
            </el-menu-item>
            <el-menu-item index="/supplier">
              <i class="el-icon-s-marketing"></i>
              <span>供应商管理</span>
            </el-menu-item>
            <el-menu-item index="/inbound">
              <i class="el-icon-upload2"></i>
              <span>入库管理</span>
            </el-menu-item>
            <el-menu-item index="/outbound">
              <i class="el-icon-download"></i>
              <span>出库管理</span>
            </el-menu-item>
            <el-menu-item index="/inventory">
              <i class="el-icon-s-finance"></i>
              <span>库存管理</span>
            </el-menu-item>
            <el-menu-item index="/loss">
              <i class="el-icon-warning"></i>
              <span>损耗管理</span>
            </el-menu-item>
            <el-menu-item index="/report">
              <i class="el-icon-data-analysis"></i>
              <span>报表管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        <el-main>
          <el-card>
            <template #header>
              <div class="card-header">
                <span>系统概览</span>
              </div>
            </template>
            <div class="dashboard">
              <el-row :gutter="20">
                <el-col :span="6">
                  <el-card class="stat-card">
                    <div class="stat-content">
                      <div class="stat-number">128</div>
                      <div class="stat-label">总产品数</div>
                    </div>
                  </el-card>
                </el-col>
                <el-col :span="6">
                  <el-card class="stat-card">
                    <div class="stat-content">
                      <div class="stat-number">32</div>
                      <div class="stat-label">总仓库数</div>
                    </div>
                  </el-card>
                </el-col>
                <el-col :span="6">
                  <el-card class="stat-card">
                    <div class="stat-content">
                      <div class="stat-number">86</div>
                      <div class="stat-label">总供应商</div>
                    </div>
                  </el-card>
                </el-col>
                <el-col :span="6">
                  <el-card class="stat-card">
                    <div class="stat-content">
                      <div class="stat-number">15</div>
                      <div class="stat-label">今日入库</div>
                    </div>
                  </el-card>
                </el-col>
              </el-row>
              <el-row :gutter="20" style="margin-top: 20px;">
                <el-col :span="12">
                  <el-card>
                    <template #header>
                      <span>库存趋势</span>
                    </template>
                    <div id="stockChart" style="height: 300px;"></div>
                  </el-card>
                </el-col>
                <el-col :span="12">
                  <el-card>
                    <template #header>
                      <span>出入库统计</span>
                    </template>
                    <div id="inoutChart" style="height: 300px;"></div>
                  </el-card>
                </el-col>
              </el-row>
            </div>
          </el-card>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'HomeView',
  data() {
    return {
      activeIndex: '/'
    }
  },
  mounted() {
    this.initCharts()
  },
  methods: {
    initCharts() {
      // 这里可以添加ECharts初始化代码
    }
  }
}
</script>

<style scoped>
.home {
  height: 100vh;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.dashboard {
  margin-top: 20px;
}

.stat-card {
  text-align: center;
}

.stat-content {
  padding: 20px;
}

.stat-number {
  font-size: 24px;
  font-weight: bold;
  color: #1890ff;
}

.stat-label {
  margin-top: 10px;
  color: #606266;
}
</style>
