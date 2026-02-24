<template>
  <div class="loss-view">
    <h2>损耗管理</h2>
    
    <!-- 操作栏 -->
    <div class="action-bar">
      <button class="btn" @click="showAddModal = true">添加损耗记录</button>
    </div>

    <!-- 损耗记录列表 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>库存ID</th>
            <th>产品ID</th>
            <th>仓库ID</th>
            <th>数量</th>
            <th>损耗原因</th>
            <th>损耗时间</th>
            <th>操作人</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="record in lossRecords" :key="record.id">
            <td>{{ record.id }}</td>
            <td>{{ record.inventoryId }}</td>
            <td>{{ record.productId }}</td>
            <td>{{ record.warehouseId }}</td>
            <td>{{ record.quantity }}</td>
            <td>{{ record.lossReason }}</td>
            <td>{{ formatDate(record.lossTime) }}</td>
            <td>{{ record.operator }}</td>
            <td>
              <button class="btn btn-sm" @click="editLossRecord(record)">编辑</button>
              <button class="btn btn-sm btn-danger" @click="deleteLossRecord(record.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加损耗记录弹窗 -->
    <div class="modal" v-if="showAddModal">
      <div class="modal-content">
        <h3>添加损耗记录</h3>
        <form @submit.prevent="handleAddLossRecord">
          <div class="form-group">
            <label>库存ID</label>
            <input type="number" v-model="lossForm.inventoryId" required>
          </div>
          <div class="form-group">
            <label>产品ID</label>
            <input type="number" v-model="lossForm.productId" required>
          </div>
          <div class="form-group">
            <label>仓库ID</label>
            <input type="number" v-model="lossForm.warehouseId" required>
          </div>
          <div class="form-group">
            <label>数量</label>
            <input type="number" v-model="lossForm.quantity" required>
          </div>
          <div class="form-group">
            <label>损耗原因</label>
            <input type="text" v-model="lossForm.lossReason" required>
          </div>
          <div class="form-group">
            <label>损耗时间</label>
            <input type="datetime-local" v-model="lossForm.lossTime">
          </div>
          <div class="form-group">
            <label>操作人</label>
            <input type="text" v-model="lossForm.operator" required>
          </div>
          <div class="form-actions">
            <button type="button" class="btn btn-secondary" @click="showAddModal = false">取消</button>
            <button type="submit" class="btn">保存</button>
          </div>
        </form>
      </div>
    </div>

    <!-- 编辑损耗记录弹窗 -->
    <div class="modal" v-if="showEditModal">
      <div class="modal-content">
        <h3>编辑损耗记录</h3>
        <form @submit.prevent="handleUpdateLossRecord">
          <div class="form-group">
            <label>库存ID</label>
            <input type="number" v-model="lossForm.inventoryId" required>
          </div>
          <div class="form-group">
            <label>产品ID</label>
            <input type="number" v-model="lossForm.productId" required>
          </div>
          <div class="form-group">
            <label>仓库ID</label>
            <input type="number" v-model="lossForm.warehouseId" required>
          </div>
          <div class="form-group">
            <label>数量</label>
            <input type="number" v-model="lossForm.quantity" required>
          </div>
          <div class="form-group">
            <label>损耗原因</label>
            <input type="text" v-model="lossForm.lossReason" required>
          </div>
          <div class="form-group">
            <label>损耗时间</label>
            <input type="datetime-local" v-model="lossForm.lossTime">
          </div>
          <div class="form-group">
            <label>操作人</label>
            <input type="text" v-model="lossForm.operator" required>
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
  name: 'LossView',
  data() {
    return {
      lossRecords: [],
      showAddModal: false,
      showEditModal: false,
      lossForm: {
        id: null,
        inventoryId: 0,
        productId: 0,
        warehouseId: 0,
        quantity: 0,
        lossReason: '',
        lossTime: '',
        operator: ''
      }
    }
  },
  mounted() {
    this.loadLossRecords();
  },
  methods: {
    async loadLossRecords() {
      try {
        const response = await this.$axios.get('http://localhost:8080/loss/list');
        if (response.data.code === 0) {
          this.lossRecords = response.data.data;
        } else {
          this.$message.error('加载损耗记录失败');
        }
      } catch (error) {
        console.error('加载损耗记录失败:', error);
        this.$message.error('加载损耗记录失败');
      }
    },

    handleAddLossRecord() {
      // 转换日期格式
      if (this.lossForm.lossTime) {
        this.lossForm.lossTime = new Date(this.lossForm.lossTime).toISOString();
      }

      this.$axios.post('http://localhost:8080/loss/add', this.lossForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('添加损耗记录成功');
            this.showAddModal = false;
            this.resetForm();
            this.loadLossRecords();
          } else {
            this.$message.error('添加损耗记录失败');
          }
        })
        .catch(error => {
          console.error('添加损耗记录失败:', error);
          this.$message.error('添加损耗记录失败');
        });
    },

    editLossRecord(record) {
      // 转换日期格式为本地时间格式
      const form = { ...record };
      if (form.lossTime) {
        form.lossTime = new Date(form.lossTime).toISOString().slice(0, 16);
      }
      this.lossForm = form;
      this.showEditModal = true;
    },

    handleUpdateLossRecord() {
      // 转换日期格式
      if (this.lossForm.lossTime) {
        this.lossForm.lossTime = new Date(this.lossForm.lossTime).toISOString();
      }

      this.$axios.put('http://localhost:8080/loss/update', this.lossForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('更新损耗记录成功');
            this.showEditModal = false;
            this.resetForm();
            this.loadLossRecords();
          } else {
            this.$message.error('更新损耗记录失败');
          }
        })
        .catch(error => {
          console.error('更新损耗记录失败:', error);
          this.$message.error('更新损耗记录失败');
        });
    },

    deleteLossRecord(id) {
      if (confirm('确定要删除这个损耗记录吗？')) {
        this.$axios.delete(`http://localhost:8080/loss/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除损耗记录成功');
              this.loadLossRecords();
            } else {
              this.$message.error('删除损耗记录失败');
            }
          })
          .catch(error => {
            console.error('删除损耗记录失败:', error);
            this.$message.error('删除损耗记录失败');
          });
      }
    },

    resetForm() {
      this.lossForm = {
        id: null,
        inventoryId: 0,
        productId: 0,
        warehouseId: 0,
        quantity: 0,
        lossReason: '',
        lossTime: '',
        operator: ''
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
.loss-view {
  padding: 20px;
}

.loss-view h2 {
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
  width: 500px;
  max-width: 90%;
  max-height: 80vh;
  overflow-y: auto;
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
    min-width: 800px;
  }

  .modal-content {
    width: 95%;
  }
}
</style>
