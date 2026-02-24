<template>
  <div class="inbound-view">
    <h2>入库管理</h2>
    
    <!-- 操作栏 -->
    <div class="action-bar">
      <button class="btn" @click="showAddModal = true">添加入库记录</button>
    </div>

    <!-- 入库记录列表 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>供应商ID</th>
            <th>仓库ID</th>
            <th>产品ID</th>
            <th>数量</th>
            <th>批次号</th>
            <th>单价</th>
            <th>总金额</th>
            <th>入库时间</th>
            <th>操作人</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="record in inboundRecords" :key="record.id">
            <td>{{ record.id }}</td>
            <td>{{ record.supplierId }}</td>
            <td>{{ record.warehouseId }}</td>
            <td>{{ record.productId }}</td>
            <td>{{ record.quantity }}</td>
            <td>{{ record.batchNumber }}</td>
            <td>{{ record.unitPrice }}</td>
            <td>{{ record.totalAmount }}</td>
            <td>{{ formatDate(record.inboundTime) }}</td>
            <td>{{ record.operator }}</td>
            <td>{{ record.status }}</td>
            <td>
              <button class="btn btn-sm" @click="editInboundRecord(record)">编辑</button>
              <button class="btn btn-sm btn-danger" @click="deleteInboundRecord(record.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加入库记录弹窗 -->
    <div class="modal" v-if="showAddModal">
      <div class="modal-content">
        <h3>添加入库记录</h3>
        <form @submit.prevent="handleAddInboundRecord">
          <div class="form-group">
            <label>供应商ID</label>
            <input type="number" v-model="inboundForm.supplierId" required>
          </div>
          <div class="form-group">
            <label>仓库ID</label>
            <input type="number" v-model="inboundForm.warehouseId" required>
          </div>
          <div class="form-group">
            <label>产品ID</label>
            <input type="number" v-model="inboundForm.productId" required>
          </div>
          <div class="form-group">
            <label>数量</label>
            <input type="number" v-model="inboundForm.quantity" required>
          </div>
          <div class="form-group">
            <label>批次号</label>
            <input type="text" v-model="inboundForm.batchNumber">
          </div>
          <div class="form-group">
            <label>单价</label>
            <input type="number" step="0.01" v-model="inboundForm.unitPrice" required>
          </div>
          <div class="form-group">
            <label>总金额</label>
            <input type="number" step="0.01" v-model="inboundForm.totalAmount" required>
          </div>
          <div class="form-group">
            <label>入库时间</label>
            <input type="datetime-local" v-model="inboundForm.inboundTime">
          </div>
          <div class="form-group">
            <label>操作人</label>
            <input type="text" v-model="inboundForm.operator" required>
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="inboundForm.status" required>
              <option value="待审核">待审核</option>
              <option value="已完成">已完成</option>
              <option value="已拒绝">已拒绝</option>
            </select>
          </div>
          <div class="form-actions">
            <button type="button" class="btn btn-secondary" @click="showAddModal = false">取消</button>
            <button type="submit" class="btn">保存</button>
          </div>
        </form>
      </div>
    </div>

    <!-- 编辑入库记录弹窗 -->
    <div class="modal" v-if="showEditModal">
      <div class="modal-content">
        <h3>编辑入库记录</h3>
        <form @submit.prevent="handleUpdateInboundRecord">
          <div class="form-group">
            <label>供应商ID</label>
            <input type="number" v-model="inboundForm.supplierId" required>
          </div>
          <div class="form-group">
            <label>仓库ID</label>
            <input type="number" v-model="inboundForm.warehouseId" required>
          </div>
          <div class="form-group">
            <label>产品ID</label>
            <input type="number" v-model="inboundForm.productId" required>
          </div>
          <div class="form-group">
            <label>数量</label>
            <input type="number" v-model="inboundForm.quantity" required>
          </div>
          <div class="form-group">
            <label>批次号</label>
            <input type="text" v-model="inboundForm.batchNumber">
          </div>
          <div class="form-group">
            <label>单价</label>
            <input type="number" step="0.01" v-model="inboundForm.unitPrice" required>
          </div>
          <div class="form-group">
            <label>总金额</label>
            <input type="number" step="0.01" v-model="inboundForm.totalAmount" required>
          </div>
          <div class="form-group">
            <label>入库时间</label>
            <input type="datetime-local" v-model="inboundForm.inboundTime">
          </div>
          <div class="form-group">
            <label>操作人</label>
            <input type="text" v-model="inboundForm.operator" required>
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="inboundForm.status" required>
              <option value="待审核">待审核</option>
              <option value="已完成">已完成</option>
              <option value="已拒绝">已拒绝</option>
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
  name: 'InboundView',
  data() {
    return {
      inboundRecords: [],
      showAddModal: false,
      showEditModal: false,
      inboundForm: {
        id: null,
        supplierId: 0,
        warehouseId: 0,
        productId: 0,
        quantity: 0,
        batchNumber: '',
        unitPrice: 0,
        totalAmount: 0,
        inboundTime: '',
        operator: '',
        status: '待审核'
      }
    }
  },
  mounted() {
    this.loadInboundRecords();
  },
  methods: {
    async loadInboundRecords() {
      try {
        const response = await this.$axios.get('http://localhost:8080/inbound/list');
        if (response.data.code === 0) {
          this.inboundRecords = response.data.data;
        } else {
          this.$message.error('加载入库记录失败');
        }
      } catch (error) {
        console.error('加载入库记录失败:', error);
        this.$message.error('加载入库记录失败');
      }
    },

    handleAddInboundRecord() {
      // 转换日期格式
      if (this.inboundForm.inboundTime) {
        this.inboundForm.inboundTime = new Date(this.inboundForm.inboundTime).toISOString();
      }

      this.$axios.post('http://localhost:8080/inbound/add', this.inboundForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('添加入库记录成功');
            this.showAddModal = false;
            this.resetForm();
            this.loadInboundRecords();
          } else {
            this.$message.error('添加入库记录失败');
          }
        })
        .catch(error => {
          console.error('添加入库记录失败:', error);
          this.$message.error('添加入库记录失败');
        });
    },

    editInboundRecord(record) {
      // 转换日期格式为本地时间格式
      const form = { ...record };
      if (form.inboundTime) {
        form.inboundTime = new Date(form.inboundTime).toISOString().slice(0, 16);
      }
      this.inboundForm = form;
      this.showEditModal = true;
    },

    handleUpdateInboundRecord() {
      // 转换日期格式
      if (this.inboundForm.inboundTime) {
        this.inboundForm.inboundTime = new Date(this.inboundForm.inboundTime).toISOString();
      }

      this.$axios.put('http://localhost:8080/inbound/update', this.inboundForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('更新入库记录成功');
            this.showEditModal = false;
            this.resetForm();
            this.loadInboundRecords();
          } else {
            this.$message.error('更新入库记录失败');
          }
        })
        .catch(error => {
          console.error('更新入库记录失败:', error);
          this.$message.error('更新入库记录失败');
        });
    },

    deleteInboundRecord(id) {
      if (confirm('确定要删除这个入库记录吗？')) {
        this.$axios.delete(`http://localhost:8080/inbound/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除入库记录成功');
              this.loadInboundRecords();
            } else {
              this.$message.error('删除入库记录失败');
            }
          })
          .catch(error => {
            console.error('删除入库记录失败:', error);
            this.$message.error('删除入库记录失败');
          });
      }
    },

    resetForm() {
      this.inboundForm = {
        id: null,
        supplierId: 0,
        warehouseId: 0,
        productId: 0,
        quantity: 0,
        batchNumber: '',
        unitPrice: 0,
        totalAmount: 0,
        inboundTime: '',
        operator: '',
        status: '待审核'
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
.inbound-view {
  padding: 20px;
}

.inbound-view h2 {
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
    min-width: 1000px;
  }

  .modal-content {
    width: 95%;
  }
}
</style>
