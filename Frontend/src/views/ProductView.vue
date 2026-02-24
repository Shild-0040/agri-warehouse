<template>
  <div class="product-view">
    <h2>农产品管理</h2>
    
    <!-- 操作栏 -->
    <div class="action-bar">
      <button class="btn" @click="showAddModal = true">添加农产品</button>
    </div>

    <!-- 农产品列表 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>名称</th>
            <th>类别</th>
            <th>单位</th>
            <th>价格</th>
            <th>保质期(天)</th>
            <th>存储条件</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="product in products" :key="product.id">
            <td>{{ product.id }}</td>
            <td>{{ product.name }}</td>
            <td>{{ product.category }}</td>
            <td>{{ product.unit }}</td>
            <td>{{ product.price }}</td>
            <td>{{ product.shelfLife }}</td>
            <td>{{ product.storageCondition }}</td>
            <td>
              <button class="btn btn-sm" @click="editProduct(product)">编辑</button>
              <button class="btn btn-sm btn-danger" @click="deleteProduct(product.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加农产品弹窗 -->
    <div class="modal" v-if="showAddModal">
      <div class="modal-content">
        <h3>添加农产品</h3>
        <form @submit.prevent="handleAddProduct">
          <div class="form-group">
            <label>名称</label>
            <input type="text" v-model="productForm.name" required>
          </div>
          <div class="form-group">
            <label>类别</label>
            <input type="text" v-model="productForm.category" required>
          </div>
          <div class="form-group">
            <label>单位</label>
            <input type="text" v-model="productForm.unit" required>
          </div>
          <div class="form-group">
            <label>价格</label>
            <input type="number" step="0.01" v-model="productForm.price" required>
          </div>
          <div class="form-group">
            <label>保质期(天)</label>
            <input type="number" v-model="productForm.shelfLife">
          </div>
          <div class="form-group">
            <label>存储条件</label>
            <input type="text" v-model="productForm.storageCondition">
          </div>
          <div class="form-actions">
            <button type="button" class="btn btn-secondary" @click="showAddModal = false">取消</button>
            <button type="submit" class="btn">保存</button>
          </div>
        </form>
      </div>
    </div>

    <!-- 编辑农产品弹窗 -->
    <div class="modal" v-if="showEditModal">
      <div class="modal-content">
        <h3>编辑农产品</h3>
        <form @submit.prevent="handleUpdateProduct">
          <div class="form-group">
            <label>名称</label>
            <input type="text" v-model="productForm.name" required>
          </div>
          <div class="form-group">
            <label>类别</label>
            <input type="text" v-model="productForm.category" required>
          </div>
          <div class="form-group">
            <label>单位</label>
            <input type="text" v-model="productForm.unit" required>
          </div>
          <div class="form-group">
            <label>价格</label>
            <input type="number" step="0.01" v-model="productForm.price" required>
          </div>
          <div class="form-group">
            <label>保质期(天)</label>
            <input type="number" v-model="productForm.shelfLife">
          </div>
          <div class="form-group">
            <label>存储条件</label>
            <input type="text" v-model="productForm.storageCondition">
          </div>
          <div class="form-actions">
            <button type="button" class="btn btn-secondary" @click="showEditModal = false">取消</button>
            <button type="submit" class="btn">保存</button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ProductView',
  data() {
    return {
      products: [],
      showAddModal: false,
      showEditModal: false,
      productForm: {
        id: null,
        name: '',
        category: '',
        unit: '',
        price: 0,
        shelfLife: 0,
        storageCondition: ''
      }
    }
  },
  mounted() {
    this.loadProducts();
  },
  methods: {
    async loadProducts() {
      try {
        const response = await this.$axios.get('http://localhost:8080/product/list');
        if (response.data.code === 0) {
          this.products = response.data.data;
        } else {
          this.$message.error('加载农产品列表失败');
        }
      } catch (error) {
        console.error('加载农产品列表失败:', error);
        this.$message.error('加载农产品列表失败');
      }
    },

    handleAddProduct() {
      this.$axios.post('http://localhost:8080/product/add', this.productForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('添加农产品成功');
            this.showAddModal = false;
            this.resetForm();
            this.loadProducts();
          } else {
            this.$message.error('添加农产品失败');
          }
        })
        .catch(error => {
          console.error('添加农产品失败:', error);
          this.$message.error('添加农产品失败');
        });
    },

    editProduct(product) {
      this.productForm = { ...product };
      this.showEditModal = true;
    },

    handleUpdateProduct() {
      this.$axios.put('http://localhost:8080/product/update', this.productForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('更新农产品成功');
            this.showEditModal = false;
            this.resetForm();
            this.loadProducts();
          } else {
            this.$message.error('更新农产品失败');
          }
        })
        .catch(error => {
          console.error('更新农产品失败:', error);
          this.$message.error('更新农产品失败');
        });
    },

    deleteProduct(id) {
      if (confirm('确定要删除这个农产品吗？')) {
        this.$axios.delete(`http://localhost:8080/product/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除农产品成功');
              this.loadProducts();
            } else {
              this.$message.error('删除农产品失败');
            }
          })
          .catch(error => {
            console.error('删除农产品失败:', error);
            this.$message.error('删除农产品失败');
          });
      }
    },

    resetForm() {
      this.productForm = {
        id: null,
        name: '',
        category: '',
        unit: '',
        price: 0,
        shelfLife: 0,
        storageCondition: ''
      };
    }
  }
}
</script>

<style scoped>
.product-view {
  padding: 20px;
}

.product-view h2 {
  margin-bottom: 20px;
  color: #2c3e50;
}

.action-bar {
  margin-bottom: 20px;
}

.table-container {
  background-color: white;
  border-radius: 8px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.data-table {
  width: 100%;
  border-collapse: collapse;
}

.data-table th,
.data-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
}

.data-table th {
  background-color: #f8f9fa;
  font-weight: bold;
  color: #2c3e50;
}

.data-table tr:hover {
  background-color: #f8f9fa;
}

.btn-sm {
  padding: 4px 12px;
  font-size: 12px;
  margin-right: 5px;
}

.btn-danger {
  background-color: #dc3545;
  color: white;
}

.btn-danger:hover {
  background-color: #c82333;
}

/* 弹窗样式 */
.modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.modal-content {
  background-color: white;
  padding: 30px;
  border-radius: 8px;
  width: 400px;
  max-width: 90%;
}

.modal-content h3 {
  margin-bottom: 20px;
  text-align: center;
  color: #2c3e50;
}

/* 表单样式 */
.form-group {
  margin-bottom: 15px;
}

.form-group label {
  display: block;
  margin-bottom: 5px;
  font-weight: bold;
  color: #2c3e50;
}

.form-group input {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #dee2e6;
  border-radius: 4px;
  font-size: 14px;
}

.form-actions {
  margin-top: 20px;
  text-align: right;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .table-container {
    overflow-x: auto;
  }

  .data-table {
    min-width: 600px;
  }
}
</style>
