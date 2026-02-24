<template>
  <div class="warehouse-view">
    <h2>仓库管理</h2>
    
    <!-- 操作栏 -->
    <div class="action-bar">
      <button class="btn" @click="showAddModal = true">添加仓库</button>
    </div>

    <!-- 仓库列表 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>仓库名称</th>
            <th>位置</th>
            <th>容量</th>
            <th>温度</th>
            <th>湿度</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="warehouse in warehouses" :key="warehouse.id">
            <td>{{ warehouse.id }}</td>
            <td>{{ warehouse.name }}</td>
            <td>{{ warehouse.location }}</td>
            <td>{{ warehouse.capacity }}</td>
            <td>{{ warehouse.temperature }}</td>
            <td>{{ warehouse.humidity }}</td>
            <td>{{ warehouse.status }}</td>
            <td>
              <button class="btn btn-sm" @click="editWarehouse(warehouse)">编辑</button>
              <button class="btn btn-sm btn-danger" @click="deleteWarehouse(warehouse.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加仓库弹窗 -->
    <div class="modal" v-if="showAddModal">
      <div class="modal-content">
        <h3>添加仓库</h3>
        <form @submit.prevent="handleAddWarehouse">
          <div class="form-group">
            <label>仓库名称</label>
            <input type="text" v-model="warehouseForm.name" required>
          </div>
          <div class="form-group">
            <label>位置</label>
            <input type="text" v-model="warehouseForm.location" required>
          </div>
          <div class="form-group">
            <label>容量</label>
            <input type="number" v-model="warehouseForm.capacity" required>
          </div>
          <div class="form-group">
            <label>温度</label>
            <input type="number" step="0.1" v-model="warehouseForm.temperature">
          </div>
          <div class="form-group">
            <label>湿度</label>
            <input type="number" step="0.1" v-model="warehouseForm.humidity">
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="warehouseForm.status" required>
              <option value="正常">正常</option>
              <option value="维护中">维护中</option>
              <option value="已满">已满</option>
            </select>
          </div>
          <div class="form-actions">
            <button type="button" class="btn btn-secondary" @click="showAddModal = false">取消</button>
            <button type="submit" class="btn">保存</button>
          </div>
        </form>
      </div>
    </div>

    <!-- 编辑仓库弹窗 -->
    <div class="modal" v-if="showEditModal">
      <div class="modal-content">
        <h3>编辑仓库</h3>
        <form @submit.prevent="handleUpdateWarehouse">
          <div class="form-group">
            <label>仓库名称</label>
            <input type="text" v-model="warehouseForm.name" required>
          </div>
          <div class="form-group">
            <label>位置</label>
            <input type="text" v-model="warehouseForm.location" required>
          </div>
          <div class="form-group">
            <label>容量</label>
            <input type="number" v-model="warehouseForm.capacity" required>
          </div>
          <div class="form-group">
            <label>温度</label>
            <input type="number" step="0.1" v-model="warehouseForm.temperature">
          </div>
          <div class="form-group">
            <label>湿度</label>
            <input type="number" step="0.1" v-model="warehouseForm.humidity">
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="warehouseForm.status" required>
              <option value="正常">正常</option>
              <option value="维护中">维护中</option>
              <option value="已满">已满</option>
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
  name: 'WarehouseView',
  data() {
    return {
      warehouses: [],
      showAddModal: false,
      showEditModal: false,
      warehouseForm: {
        id: null,
        name: '',
        location: '',
        capacity: 0,
        temperature: 0,
        humidity: 0,
        status: '正常'
      }
    }
  },
  mounted() {
    this.loadWarehouses();
  },
  methods: {
    async loadWarehouses() {
      try {
        const response = await this.$axios.get('http://localhost:8080/warehouse/list');
        if (response.data.code === 0) {
          this.warehouses = response.data.data;
        } else {
          this.$message.error('加载仓库列表失败');
        }
      } catch (error) {
        console.error('加载仓库列表失败:', error);
        this.$message.error('加载仓库列表失败');
      }
    },

    handleAddWarehouse() {
      this.$axios.post('http://localhost:8080/warehouse/add', this.warehouseForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('添加仓库成功');
            this.showAddModal = false;
            this.resetForm();
            this.loadWarehouses();
          } else {
            this.$message.error('添加仓库失败');
          }
        })
        .catch(error => {
          console.error('添加仓库失败:', error);
          this.$message.error('添加仓库失败');
        });
    },

    editWarehouse(warehouse) {
      this.warehouseForm = { ...warehouse };
      this.showEditModal = true;
    },

    handleUpdateWarehouse() {
      this.$axios.put('http://localhost:8080/warehouse/update', this.warehouseForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('更新仓库成功');
            this.showEditModal = false;
            this.resetForm();
            this.loadWarehouses();
          } else {
            this.$message.error('更新仓库失败');
          }
        })
        .catch(error => {
          console.error('更新仓库失败:', error);
          this.$message.error('更新仓库失败');
        });
    },

    deleteWarehouse(id) {
      if (confirm('确定要删除这个仓库吗？')) {
        this.$axios.delete(`http://localhost:8080/warehouse/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除仓库成功');
              this.loadWarehouses();
            } else {
              this.$message.error('删除仓库失败');
            }
          })
          .catch(error => {
            console.error('删除仓库失败:', error);
            this.$message.error('删除仓库失败');
          });
      }
    },

    resetForm() {
      this.warehouseForm = {
        id: null,
        name: '',
        location: '',
        capacity: 0,
        temperature: 0,
        humidity: 0,
        status: '正常'
      };
    }
  }
}
</script>

<style scoped>
.warehouse-view {
  padding: 20px;
}

.warehouse-view h2 {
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
    min-width: 600px;
  }
}
</style>
