<template>
  <div class="warehouse-view">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>仓库管理</span>
          <el-button type="primary" size="small" @click="openAddModal">添加仓库</el-button>
        </div>
      </template>

      <el-table :data="warehouses" stripe style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="name" label="仓库名称"></el-table-column>
        <el-table-column prop="location" label="位置"></el-table-column>
        <el-table-column prop="capacity" label="容量"></el-table-column>
        <el-table-column prop="temperature" label="温度(℃)"></el-table-column>
        <el-table-column prop="humidity" label="湿度(%)"></el-table-column>
        <el-table-column prop="status" label="状态">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="editWarehouse(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteWarehouse(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEdit ? '编辑仓库' : '添加仓库'" :visible.sync="showModal" width="500px" @close="resetForm">
      <el-form :model="warehouseForm" label-width="100px">
        <el-form-item label="仓库名称" required>
          <el-input v-model="warehouseForm.name"></el-input>
        </el-form-item>
        <el-form-item label="位置" required>
          <el-input v-model="warehouseForm.location"></el-input>
        </el-form-item>
        <el-form-item label="容量" required>
          <el-input-number v-model="warehouseForm.capacity" :min="0" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="温度(℃)">
          <el-input-number v-model="warehouseForm.temperature" :step="0.1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="湿度(%)">
          <el-input-number v-model="warehouseForm.humidity" :step="0.1" :min="0" :max="100" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="状态" required>
          <el-select v-model="warehouseForm.status" style="width: 100%">
            <el-option label="正常" value="正常"></el-option>
            <el-option label="维护中" value="维护中"></el-option>
            <el-option label="已满" value="已满"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showModal = false">取 消</el-button>
        <el-button type="primary" @click="submitForm">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'WarehouseView',
  data() {
    return {
      warehouses: [],
      loading: false,
      showModal: false,
      isEdit: false,
      warehouseForm: this.getInitialForm()
    }
  },
  mounted() {
    this.loadWarehouses();
  },
  methods: {
    getInitialForm() {
      return { id: null, name: '', location: '', capacity: 0, temperature: 0, humidity: 0, status: '正常' };
    },
    async loadWarehouses() {
      this.loading = true;
      try {
        const response = await this.$axios.get('/warehouse/list');
        if (response.data.code === 0) {
          this.warehouses = response.data.data;
        } else {
          this.$message.error('加载仓库列表失败');
        }
      } finally {
        this.loading = false;
      }
    },
    openAddModal() {
      this.resetForm();
      this.showModal = true;
    },
    submitForm() {
      const url = this.isEdit ? '/warehouse/update' : '/warehouse/add';
      const method = this.isEdit ? 'put' : 'post';
      this.$axios[method](url, this.warehouseForm).then(response => {
        if (response.data.code === 0) {
          this.$message.success(this.isEdit ? '更新成功' : '添加成功');
          this.showModal = false;
          this.loadWarehouses();
        } else {
          this.$message.error(response.data.message || '操作失败');
        }
      });
    },
    editWarehouse(row) {
      this.isEdit = true;
      this.warehouseForm = { ...row };
      this.showModal = true;
    },
    deleteWarehouse(id) {
      this.$confirm('确定要删除这个仓库吗？', '提示', { type: 'warning' }).then(() => {
        this.$axios.delete(`/warehouse/delete/${id}`).then(response => {
          if (response.data.code === 0) {
            this.$message.success('删除成功');
            this.loadWarehouses();
          }
        });
      }).catch(() => {});
    },
    resetForm() {
      this.warehouseForm = this.getInitialForm();
      this.isEdit = false;
    },
    getStatusType(status) {
      const map = { '正常': 'success', '维护中': 'warning', '已满': 'danger' };
      return map[status] || 'info';
    }
  }
}
</script>

<style scoped>
.warehouse-view { padding: 20px; }
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>