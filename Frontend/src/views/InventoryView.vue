<template>
  <div class="inventory-view">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>库存管理</span>
          <el-button type="primary" size="small" @click="showAddModal = true">添加库存</el-button>
        </div>
      </template>

      <el-table :data="inventories" stripe style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="productId" label="产品ID"></el-table-column>
        <el-table-column prop="warehouseId" label="仓库ID"></el-table-column>
        <el-table-column prop="quantity" label="数量"></el-table-column>
        <el-table-column prop="batchNumber" label="批次号"></el-table-column>
        <el-table-column prop="entryTime" label="入库时间" :formatter="formatDate" width="160"></el-table-column>
        <el-table-column prop="expiryDate" label="过期时间" :formatter="formatDate" width="160"></el-table-column>
        <el-table-column prop="status" label="状态">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="editInventory(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteInventory(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEdit ? '编辑库存' : '添加库存'" :visible.sync="showAddModal" width="500px" @close="resetForm">
      <el-form :model="inventoryForm" label-width="100px">
        <el-form-item label="产品ID" required>
          <el-input-number v-model="inventoryForm.productId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="仓库ID" required>
          <el-input-number v-model="inventoryForm.warehouseId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="数量" required>
          <el-input-number v-model="inventoryForm.quantity" :min="0" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="批次号">
          <el-input v-model="inventoryForm.batchNumber"></el-input>
        </el-form-item>
        <el-form-item label="入库时间">
          <el-date-picker v-model="inventoryForm.entryTime" type="datetime" placeholder="选择入库时间" value-format="yyyy-MM-dd HH:mm:ss" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="过期时间">
          <el-date-picker v-model="inventoryForm.expiryDate" type="datetime" placeholder="选择过期时间" value-format="yyyy-MM-dd HH:mm:ss" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="状态" required>
          <el-select v-model="inventoryForm.status" style="width: 100%">
            <el-option label="正常" value="正常"></el-option>
            <el-option label="临期" value="临期"></el-option>
            <el-option label="过期" value="过期"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showAddModal = false">取 消</el-button>
        <el-button type="primary" @click="submitForm">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'InventoryView',
  data() {
    return {
      inventories: [],
      loading: false,
      showAddModal: false,
      isEdit: false,
      inventoryForm: this.getInitialForm()
    }
  },
  mounted() {
    this.loadInventories();
  },
  methods: {
    getInitialForm() {
      return { id: null, productId: 1, warehouseId: 1, quantity: 1, batchNumber: '', entryTime: '', expiryDate: '', status: '正常' };
    },
    async loadInventories() {
      this.loading = true;
      try {
        // 使用相对路径，完美适配 main.js 的 baseURL
        const response = await this.$axios.get('/inventory/list');
        if (response.data.code === 0) {
          this.inventories = response.data.data;
        } else {
          this.$message.error(response.data.message || '加载库存列表失败');
        }
      } catch (error) {
        this.$message.error('请求失败，请检查网络或后端服务');
      } finally {
        this.loading = false;
      }
    },
    submitForm() {
      const url = this.isEdit ? '/inventory/update' : '/inventory/add';
      const method = this.isEdit ? 'put' : 'post';
      
      this.$axios[method](url, this.inventoryForm).then(response => {
        if (response.data.code === 0) {
          this.$message.success(this.isEdit ? '更新成功' : '添加成功');
          this.showAddModal = false;
          this.loadInventories();
        } else {
          this.$message.error(response.data.message || '操作失败');
        }
      });
    },
    editInventory(row) {
      this.isEdit = true;
      let form = { ...row };
      if (form.entryTime && form.entryTime.includes('T')) {
          form.entryTime = form.entryTime.replace('T', ' ').substring(0, 19);
      }
      if (form.expiryDate && form.expiryDate.includes('T')) {
          form.expiryDate = form.expiryDate.replace('T', ' ').substring(0, 19);
      }
      this.inventoryForm = form;
      this.showAddModal = true;
    },
    deleteInventory(id) {
      this.$confirm('确定要删除这个库存吗？', '提示', { type: 'warning' }).then(() => {
        this.$axios.delete(`/inventory/delete/${id}`).then(response => {
          if (response.data.code === 0) {
            this.$message.success('删除成功');
            this.loadInventories();
          }
        });
      }).catch(() => {});
    },
    resetForm() {
      this.inventoryForm = this.getInitialForm();
      this.isEdit = false;
    },
    formatDate(row, column, cellValue) {
      if (!cellValue) return '';
      return new Date(cellValue).toLocaleString('zh-CN', { hour12: false });
    },
    getStatusType(status) {
      const map = { '正常': 'success', '临期': 'warning', '过期': 'danger' };
      return map[status] || 'info';
    }
  }
}
</script>

<style scoped>
.inventory-view { padding: 20px; }
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>