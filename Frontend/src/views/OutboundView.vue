<template>
  <div class="outbound-view">
    <h2>出库管理</h2>
    
    <!-- 操作栏 -->
    <div class="action-bar">
      <button class="btn" @click="showAddModal = true">添加出库记录</button>
    </div>

    <!-- 出库记录列表 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>仓库ID</th>
            <th>产品ID</th>
            <th>数量</th>
            <th>单价</th>
            <th>总金额</th>
            <th>出库时间</th>
            <th>操作人</th>
            <th>接收人</th>
            <th>接收人电话</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="record in outboundRecords" :key="record.id">
            <td>{{ record.id }}</td>
            <td>{{ record.warehouseId }}</td>
            <td>{{ record.productId }}</td>
            <td>{{ record.quantity }}</td>
            <td>{{ record.unitPrice }}</td>
            <td>{{ record.totalAmount }}</td>
            <td>{{ formatDate(record.outboundTime) }}</td>
            <td>{{ record.operator }}</td>
            <td>{{ record.recipient }}</td>
            <td>{{ record.recipientPhone }}</td>
            <td>{{ record.status }}</td>
            <td>
              <button class="btn btn-sm" @click="editOutboundRecord(record)">编辑</button>
              <button class="btn btn-sm btn-danger" @click="deleteOutboundRecord(record.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加出库记录弹窗 -->
    <div class="modal" v-if="showAddModal">
      <div class="modal-content">
        <h3>添加出库记录</h3>
        <form @submit.prevent="handleAddOutboundRecord">
          <div class="form-group">
            <label>仓库ID</label>
            <input type="number" v-model="outboundForm.warehouseId" required>
          </div>
          <div class="form-group">
            <label>产品ID</label>
            <input type="number" v-model="outboundForm.productId" required>
          </div>
          <div class="form-group">
            <label>数量</label>
            <input type="number" v-model="outboundForm.quantity" required>
          </div>
          <div class="form-group">
            <label>单价</label>
            <input type="number" step="0.01" v-model="outboundForm.unitPrice" required>
          </div>
          <div class="form-group">
            <label>总金额</label>
            <input type="number" step="0.01" v-model="outboundForm.totalAmount" required>
          </div>
          <div class="form-group">
            <label>出库时间</label>
            <input type="datetime-local" v-model="outboundForm.outboundTime">
          </div>
          <div class="form-group">
            <label>操作人</label>
            <input type="text" v-model="outboundForm.operator" required>
          </div>
          <div class="form-group">
            <label>接收人</label>
            <input type="text" v-model="outboundForm.recipient" required>
          </div>
          <div class="form-group">
            <label>接收人电话</label>
            <input type="text" v-model="outboundForm.recipientPhone" required>
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="outboundForm.status" required>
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

    <!-- 编辑出库记录弹窗 -->
    <div class="modal" v-if="showEditModal">
      <div class="modal-content">
        <h3>编辑出库记录</h3>
        <form @submit.prevent="handleUpdateOutboundRecord">
          <div class="form-group">
            <label>仓库ID</label>
            <input type="number" v-model="outboundForm.warehouseId" required>
          </div>
          <div class="form-group">
            <label>产品ID</label>
            <input type="number" v-model="outboundForm.productId" required>
          </div>
          <div class="form-group">
            <label>数量</label>
            <input type="number" v-model="outboundForm.quantity" required>
          </div>
          <div class="form-group">
            <label>单价</label>
            <input type="number" step="0.01" v-model="outboundForm.unitPrice" required>
          </div>
          <div class="form-group">
            <label>总金额</label>
            <input type="number" step="0.01" v-model="outboundForm.totalAmount" required>
          </div>
          <div class="form-group">
            <label>出库时间</label>
            <input type="datetime-local" v-model="outboundForm.outboundTime">
          </div>
          <div class="form-group">
            <label>操作人</label>
            <input type="text" v-model="outboundForm.operator" required>
          </div>
          <div class="form-group">
            <label>接收人</label>
            <input type="text" v-model="outboundForm.recipient" required>
          </div>
          <div class="form-group">
            <label>接收人电话</label>
            <input type="text" v-model="outboundForm.recipientPhone" required>
          </div>
          <div class="form-group">
            <label>状态</label>
            <select v-model="outboundForm.status" required>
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
  name: 'OutboundView',
  data() {
    return {
      outboundRecords: [],
      showAddModal: false,
      showEditModal: false,
      outboundForm: {
        id: null,
        warehouseId: 0,
        productId: 0,
        quantity: 0,
        unitPrice: 0,
        totalAmount: 0,
        outboundTime: '',
        operator: '',
        recipient: '',
        recipientPhone: '',
        status: '待审核'
      }
    }
  },
  mounted() {
    this.loadOutboundRecords();
  },
  methods: {
    async loadOutboundRecords() {
      try {
        const response = await this.$axios.get('http://localhost:8080/outbound/list');
        if (response.data.code === 0) {
          this.outboundRecords = response.data.data;
        } else {
          this.$message.error('加载出库记录失败');
        }
      } catch (error) {
        console.error('加载出库记录失败:', error);
        this.$message.error('加载出库记录失败');
      }
    },

    handleAddOutboundRecord() {
      // 转换日期格式
      if (this.outboundForm.outboundTime) {
        this.outboundForm.outboundTime = new Date(this.outboundForm.outboundTime).toISOString();
      }

      this.$axios.post('http://localhost:8080/outbound/add', this.outboundForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('添加出库记录成功');
            this.showAddModal = false;
            this.resetForm();
            this.loadOutboundRecords();
          } else {
            this.$message.error('添加出库记录失败');
          }
        })
        .catch(error => {
          console.error('添加出库记录失败:', error);
          this.$message.error('添加出库记录失败');
        });
    },

    editOutboundRecord(record) {
      // 转换日期格式为本地时间格式
      const form = { ...record };
      if (form.outboundTime) {
        form.outboundTime = new Date(form.outboundTime).toISOString().slice(0, 16);
      }
      this.outboundForm = form;
      this.showEditModal = true;
    },

    handleUpdateOutboundRecord() {
      // 转换日期格式
      if (this.outboundForm.outboundTime) {
        this.outboundForm.outboundTime = new Date(this.outboundForm.outboundTime).toISOString();
      }

      this.$axios.put('http://localhost:8080/outbound/update', this.outboundForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('更新出库记录成功');
            this.showEditModal = false;
            this.resetForm();
            this.loadOutboundRecords();
          } else {
            this.$message.error('更新出库记录失败');
          }
        })
        .catch(error => {
          console.error('更新出库记录失败:', error);
          this.$message.error('更新出库记录失败');
        });
    },

    deleteOutboundRecord(id) {
      if (confirm('确定要删除这个出库记录吗？')) {
        this.$axios.delete(`http://localhost:8080/outbound/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除出库记录成功');
              this.loadOutboundRecords();
            } else {
              this.$message.error('删除出库记录失败');
            }
          })
          .catch(error => {
            console.error('删除出库记录失败:', error);
            this.$message.error('删除出库记录失败');
          });
      }
    },

    resetForm() {
      this.outboundForm = {
        id: null,
        warehouseId: 0,
        productId: 0,
        quantity: 0,
        unitPrice: 0,
        totalAmount: 0,
        outboundTime: '',
        operator: '',
        recipient: '',
        recipientPhone: '',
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
.outbound-view {
  padding: 20px;
}

.outbound-view h2 {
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
