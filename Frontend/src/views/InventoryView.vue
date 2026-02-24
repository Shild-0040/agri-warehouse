<template>
  <div class="inventory-view">
    <h2>库存管理</h2>
    
    <!-- 操作栏 -->
    <div class="action-bar">
      <button class="btn" @click="showAddModal = true">添加库存</button>
    </div>

    <!-- 库存列表 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>产品ID</th>
            <th>仓库ID</th>
            <th>数量</th>
            <th>批次号</th>
            <th>入库时间</th>
            <th>过期时间</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="inventory in inventories" :key="inventory.id">
            <td>{{ inventory.id }}</td>
            <td>{{ inventory.productId }}</td>
            <td>{{ inventory.warehouseId }}</td>
            <td>{{ inventory.quantity }}</td>
            <td>{{ inventory.batchNumber }}</td>
            <td>{{ formatDate(inventory.entryTime) }}</td>
            <td>{{ formatDate(inventory.expiryDate) }}</td>
            <td>{{ inventory.status }}</td>
            <td>
              <button class="btn btn-sm" @click="editInventory(inventory)">编辑</button>
              <button class="btn btn-sm btn-danger" @click="deleteInventory(inventory.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加库存弹窗 -->
    <div class="modal" v-if="showAddModal">
      <div class="modal-content">
        <h3>添加库存</h3>
        <form @submit.prevent="handleAddInventory">
          <div class="form-group">
            <label>产品ID</label>
            <input type="number" v-model="inventoryForm.productId" required>
          </div>
          <div class="form-group">
            <label>仓库ID</label>
            <input type="number" v-model="inventoryForm.warehouseId" required>
          </div>
          <div class="form-group">
            <label>数量</label>
            <input type="number" v-model="inventoryForm.quantity" required>
          </div>
          <div class="form-group">
            <label>批次号</label>
            <input type="text" v-model="inventoryForm.batchNumber">
          </div>
          <div class="form-group">
            <label>入库时间</label>
            <input type="datetime-local" v-model="inventoryForm.entryTime">
          </div>
          <div class="form-group">
            <label>过期时间</label>
            <input type="datetime-local" v-model="inventoryForm.expiryDate">
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="inventoryForm.status" required>
              <option value="正常">正常</option>
              <option value="临期">临期</option>
              <option value="过期">过期</option>
            </select>
          </div>
          <div class="form-actions">
            <button type="button" class="btn btn-secondary" @click="showAddModal = false">取消</button>
            <button type="submit" class="btn">保存</button>
          </div>
        </form>
      </div>
    </div>

    <!-- 编辑库存弹窗 -->
    <div class="modal" v-if="showEditModal">
      <div class="modal-content">
        <h3>编辑库存</h3>
        <form @submit.prevent="handleUpdateInventory">
          <div class="form-group">
            <label>产品ID</label>
            <input type="number" v-model="inventoryForm.productId" required>
          </div>
          <div class="form-group">
            <label>仓库ID</label>
            <input type="number" v-model="inventoryForm.warehouseId" required>
          </div>
          <div class="form-group">
            <label>数量</label>
            <input type="number" v-model="inventoryForm.quantity" required>
          </div>
          <div class="form-group">
            <label>批次号</label>
            <input type="text" v-model="inventoryForm.batchNumber">
          </div>
          <div class="form-group">
            <label>入库时间</label>
            <input type="datetime-local" v-model="inventoryForm.entryTime">
          </div>
          <div class="form-group">
            <label>过期时间</label>
            <input type="datetime-local" v-model="inventoryForm.expiryDate">
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="inventoryForm.status" required>
              <option value="正常">正常</option>
              <option value="临期">临期</option>
              <option value="过期">过期</option>
            </select>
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
  name: 'InventoryView',
  data() {
    return {
      inventories: [],
      showAddModal: false,
      showEditModal: false,
      inventoryForm: {
        id: null,
        productId: 0,
        warehouseId: 0,
        quantity: 0,
        batchNumber: '',
        entryTime: '',
        expiryDate: '',
        status: '正常'
      }
    }
  },
  mounted() {
    this.loadInventories();
  },
  methods: {
    async loadInventories() {
      try {
        const response = await this.$axios.get('http://localhost:8080/inventory/list');
        if (response.data.code === 0) {
          this.inventories = response.data.data;
        } else {
          this.$message.error('加载库存列表失败');
        }
      } catch (error) {
        console.error('加载库存列表失败:', error);
        this.$message.error('加载库存列表失败');
      }
    },

    handleAddInventory() {
      // 转换日期格式
      if (this.inventoryForm.entryTime) {
        this.inventoryForm.entryTime = new Date(this.inventoryForm.entryTime).toISOString();
      }
      if (this.inventoryForm.expiryDate) {
        this.inventoryForm.expiryDate = new Date(this.inventoryForm.expiryDate).toISOString();
      }

      this.$axios.post('http://localhost:8080/inventory/add', this.inventoryForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('添加库存成功');
            this.showAddModal = false;
            this.resetForm();
            this.loadInventories();
          } else {
            this.$message.error('添加库存失败');
          }
        })
        .catch(error => {
          console.error('添加库存失败:', error);
          this.$message.error('添加库存失败');
        });
    },

    editInventory(inventory) {
      // 转换日期格式为本地时间格式
      const form = { ...inventory };
      if (form.entryTime) {
        form.entryTime = new Date(form.entryTime).toISOString().slice(0, 16);
      }
      if (form.expiryDate) {
        form.expiryDate = new Date(form.expiryDate).toISOString().slice(0, 16);
      }
      this.inventoryForm = form;
      this.showEditModal = true;
    },

    handleUpdateInventory() {
      // 转换日期格式
      if (this.inventoryForm.entryTime) {
        this.inventoryForm.entryTime = new Date(this.inventoryForm.entryTime).toISOString();
      }
      if (this.inventoryForm.expiryDate) {
        this.inventoryForm.expiryDate = new Date(this.inventoryForm.expiryDate).toISOString();
      }

      this.$axios.put('http://localhost:8080/inventory/update', this.inventoryForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('更新库存成功');
            this.showEditModal = false;
            this.resetForm();
            this.loadInventories();
          } else {
            this.$message.error('更新库存失败');
          }
        })
        .catch(error => {
          console.error('更新库存失败:', error);
          this.$message.error('更新库存失败');
        });
    },

    deleteInventory(id) {
      if (confirm('确定要删除这个库存吗？')) {
        this.$axios.delete(`http://localhost:8080/inventory/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除库存成功');
              this.loadInventories();
            } else {
              this.$message.error('删除库存失败');
            }
          })
          .catch(error => {
            console.error('删除库存失败:', error);
            this.$message.error('删除库存失败');
          });
      }
    },

    resetForm() {
      this.inventoryForm = {
        id: null,
        productId: 0,
        warehouseId: 0,
        quantity: 0,
        batchNumber: '',
        entryTime: '',
        expiryDate: '',
        status: '正常'
      };
    },

    formatDate(dateString) {
      if (!dateString) return '';
      const date = new Date(dateString);
      return date.toLocaleString('zh-CN');
    }
  }
}
</script>

<style scoped>
.inventory-view {
  padding: 20px;
}

.inventory-view h2 {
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

.form-group input,
.form-group select {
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
    min-width: 800px;
  }
}
</style>
