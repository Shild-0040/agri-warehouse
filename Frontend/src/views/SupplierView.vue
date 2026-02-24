<template>
  <div class="supplier-view">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>供应商管理</span>
          <el-button type="primary" size="small" @click="openAddModal">添加供应商</el-button>
        </div>
      </template>

      <el-table :data="suppliers" stripe style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="name" label="供应商名称"></el-table-column>
        <el-table-column prop="contactPerson" label="联系人"></el-table-column>
        <el-table-column prop="phone" label="电话"></el-table-column>
        <el-table-column prop="address" label="地址"></el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="editSupplier(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteSupplier(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEdit ? '编辑供应商' : '添加供应商'" :visible.sync="showModal" width="500px" @close="resetForm">
      <el-form :model="supplierForm" label-width="100px">
        <el-form-item label="供应商名称" required>
          <el-input v-model="supplierForm.name"></el-input>
        </el-form-item>
        <el-form-item label="联系人" required>
          <el-input v-model="supplierForm.contactPerson"></el-input>
        </el-form-item>
        <el-form-item label="电话" required>
          <el-input v-model="supplierForm.phone"></el-input>
        </el-form-item>
        <el-form-item label="地址" required>
          <el-input v-model="supplierForm.address"></el-input>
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
  name: 'SupplierView',
  data() {
    return {
      suppliers: [],
      loading: false,
      showModal: false,
      isEdit: false,
      supplierForm: this.getInitialForm()
    }
  },
  mounted() {
    this.loadSuppliers();
  },
  methods: {
    getInitialForm() {
      return { id: null, name: '', contactPerson: '', phone: '', address: '' };
    },
    async loadSuppliers() {
      this.loading = true;
      try {
        const response = await this.$axios.get('/supplier/list');
        if (response.data.code === 0) {
          this.suppliers = response.data.data;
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
      const url = this.isEdit ? '/supplier/update' : '/supplier/add';
      const method = this.isEdit ? 'put' : 'post';
      this.$axios[method](url, this.supplierForm).then(response => {
        if (response.data.code === 0) {
          this.$message.success(this.isEdit ? '更新成功' : '添加成功');
          this.showModal = false;
          this.loadSuppliers();
        }
      });
    },
    editSupplier(row) {
      this.isEdit = true;
      this.supplierForm = { ...row };
      this.showModal = true;
    },
    deleteSupplier(id) {
      this.$confirm('确定删除吗？', '提示', { type: 'warning' }).then(() => {
        this.$axios.delete(`/supplier/delete/${id}`).then(response => {
          if (response.data.code === 0) {
            this.$message.success('删除成功');
            this.loadSuppliers();
          }
        });
      }).catch(() => {});
    },
    resetForm() {
      this.supplierForm = this.getInitialForm();
      this.isEdit = false;
    }
  }
}
</script>

<style scoped>
.supplier-view { padding: 20px; }
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>