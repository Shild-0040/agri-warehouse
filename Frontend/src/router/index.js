import Vue from 'vue'
import VueRouter from 'vue-router'
import HomeView from '../views/HomeView.vue'
import LoginView from '../views/LoginView.vue'
import UserView from '../views/UserView.vue'
import ProductView from '../views/ProductView.vue'
import WarehouseView from '../views/WarehouseView.vue'
import SupplierView from '../views/SupplierView.vue'
import InboundView from '../views/InboundView.vue'
import OutboundView from '../views/OutboundView.vue'
import InventoryView from '../views/InventoryView.vue'
import LossView from '../views/LossView.vue'
import ReportView from '../views/ReportView.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'login',
    component: LoginView
  },
  {
    path: '/',
    name: 'home',
    component: HomeView,
    meta: { requiresAuth: true }
  },
  {
    path: '/user',
    name: 'user',
    component: UserView,
    meta: { requiresAuth: true }
  },
  {
    path: '/product',
    name: 'product',
    component: ProductView,
    meta: { requiresAuth: true }
  },
  {
    path: '/warehouse',
    name: 'warehouse',
    component: WarehouseView,
    meta: { requiresAuth: true }
  },
  {
    path: '/supplier',
    name: 'supplier',
    component: SupplierView,
    meta: { requiresAuth: true }
  },
  {
    path: '/inbound',
    name: 'inbound',
    component: InboundView,
    meta: { requiresAuth: true }
  },
  {
    path: '/outbound',
    name: 'outbound',
    component: OutboundView,
    meta: { requiresAuth: true }
  },
  {
    path: '/inventory',
    name: 'inventory',
    component: InventoryView,
    meta: { requiresAuth: true }
  },
  {
    path: '/loss',
    name: 'loss',
    component: LossView,
    meta: { requiresAuth: true }
  },
  {
    path: '/report',
    name: 'report',
    component: ReportView,
    meta: { requiresAuth: true }
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  // 检查是否需要认证
  if (to.matched.some(record => record.meta.requiresAuth)) {
    // 检查是否已登录
    if (!localStorage.getItem('token')) {
      // 未登录，跳转到登录页
      next({
        path: '/login',
        query: { redirect: to.fullPath }
      })
    } else {
      // 已登录，继续访问
      next()
    }
  } else {
    // 不需要认证的页面，直接访问
    next()
  }
})

export default router
