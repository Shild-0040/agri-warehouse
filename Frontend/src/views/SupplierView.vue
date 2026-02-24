<template>
  <div class="supplier-view">
    <h2>供应商管理</h2>
    
    <!-- 操作栏 -->
    <div class="action-bar">
      <button class="btn" @click="showAddModal = true">添加供应商</button>
    </div>

    <!-- 供应商列表 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>供应商名称</th>
            <th>联系人</th>
            <th>电话</th>
            <th>地址</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="supplier in suppliers" :key="supplier.id">
            <td>{{ supplier.id }}</td>
            <td>{{ supplier.name }}</td>
            <td>{{ supplier.contactPerson }}</td>
            <td>{{ supplier.phone }}</td>
            <td>{{ supplier.address }}</td>
            <td>
              <button class="btn btn-sm" @click="editSupplier(supplier)">编辑</button>
              <button class="btn btn-sm btn-danger" @click="deleteSupplier(supplier.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加供应商弹窗 -->
    <div class="modal" v-if="showAddModal">
      <div class="modal-content">
        <h3>添加供应商</h3>
        <form @submit.prevent="handleAddSupplier">
          <div class="form-group">
            <label>供应商名称</label>
            <input type="text" v-model="supplierForm.name" required>
          </div>
          <div class="form-group">
            <label>联系人</label>
            <input type="text" v-model="supplierForm.contactPerson" required>
          </div>
          <div class="form-group">
            <label>电话</label>
            <input type="text" v-model="supplierForm.phone" required>
          </div>
          <div class="form-group">
            <label>地址</label>
            <input type="text" v-model="supplierForm.address" required>
          </div>
          <div class="form-actions">
            <button type="button" class="btn btn-secondary" @click="showAddModal = false">取消</button>
            <button type="submit" class="btn">保存</button>
          </div>
        </form>
      </div>
    </div>

    <!-- 编辑供应商弹窗 -->
    <div class="modal" v-if="showEditModal">
      <div class="modal-content">
        <h3>编辑供应商</h3>
        <form @submit.prevent="handleUpdateSupplier">
          <div class="form-group">
            <label>供应商名称</label>
            <input type="text" v-model="supplierForm.name" required>
          </div>
          <div class="form-group">
            <label>联系人</label>
            <input type="text" v-model="supplierForm.contactPerson" required>
          </div>
          <div class="form-group">
            <label>电话</label>
            <input type="text" v-model="supplierForm.phone" required>
          </div>
          <div class="form-group">
            <label>地址</label>
            <input type="text" v-model="supplierForm.address" required>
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
  name: 'SupplierView',
  data() {
    return {
      suppliers: [],
      showAddModal: false,
      showEditModal: false,
      supplierForm: {
        id: null,
        name: '',
        contactPerson: '',
        phone: '',
        address: ''
      }
    }
  },
  mounted() {
    this.loadSuppliers();
  },
  methods: {
    async loadSuppliers() {
      try {
        const response = await this.$axios.get('http://localhost:8080/supplier/list');
        if (response.data.code === 0) {
          this.suppliers = response.data.data;
        } else {
          this.$message.error('加载供应商列表失败');
        }
      } catch (error) {
        console.error('加载供应商列表失败:', error);
        this.$message.error('加载供应商列表失败');
      }
    },

    handleAddSupplier() {
      this.$axios.post('http://localhost:8080/supplier/add', this.supplierForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('添加供应商成功');
            this.showAddModal = false;
            this.resetForm();
            this.loadSuppliers();
          } else {
            this.$message.error('添加供应商失败');
          }
        })
        .catch(error => {
          console.error('添加供应商失败:', error);
          this.$message.error('添加供应商失败');
        });
    },

    editSupplier(supplier) {
      this.supplierForm = { ...supplier };
      this.showEditModal = true;
    },

    handleUpdateSupplier() {
      this.$axios.put('http://localhost:8080/supplier/update', this.supplierForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('更新供应商成功');
            this.showEditModal = false;
            this.resetForm();
            this.loadSuppliers();
          } else {
            this.$message.error('更新供应商失败');
          }
        })
        .catch(error => {
          console.error('更新供应商失败:', error);
          this.$message.error('更新供应商失败');
        });
    },

    deleteSupplier(id) {
      if (confirm('确定要删除这个供应商吗？')) {
        this.$axios.delete(`http://localhost:8080/supplier/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除供应商成功');
              this.loadSuppliers();
            } else {
              this.$message.error('删除供应商失败');
            }
          })
          .catch(error => {
            console.error('删除供应商失败:', error);
            this.$message.error('删除供应商失败');
          });
      }
    },

    resetForm() {
      this.supplierForm = {
        id: null,
        name: '',
        contactPerson: '',
        phone: '',
        address: ''
      };
    }
  }
}
</script>

<style scoped>
.supplier-view {
  padding: 20px;
}

.supplier-view h2 {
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
