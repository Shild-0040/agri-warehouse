<template>
  <div class="loss-view">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>损耗管理</span>
          <el-button type="primary" size="small" @click="openAddModal">添加损耗记录</el-button>
        </div>
      </template>

      <el-table :data="lossRecords" stripe style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="inventoryId" label="库存ID"></el-table-column>
        <el-table-column prop="productId" label="产品ID"></el-table-column>
        <el-table-column prop="warehouseId" label="仓库ID"></el-table-column>
        <el-table-column prop="quantity" label="数量"></el-table-column>
        <el-table-column prop="lossReason" label="损耗原因"></el-table-column>
        <el-table-column prop="lossTime" label="损耗时间" :formatter="formatDate" width="160"></el-table-column>
        <el-table-column prop="operator" label="操作人"></el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="editLossRecord(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteLossRecord(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEdit ? '编辑损耗记录' : '添加损耗记录'" :visible.sync="showModal" width="500px" @close="resetForm">
      <el-form :model="lossForm" label-width="100px">
        <el-form-item label="库存ID" required>
          <el-input-number v-model="lossForm.inventoryId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="产品ID" required>
          <el-input-number v-model="lossForm.productId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="仓库ID" required>
          <el-input-number v-model="lossForm.warehouseId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="数量" required>
          <el-input-number v-model="lossForm.quantity" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="损耗原因" required>
          <el-input v-model="lossForm.lossReason"></el-input>
        </el-form-item>
        <el-form-item label="损耗时间">
          <el-date-picker v-model="lossForm.lossTime" type="datetime" placeholder="选择时间" value-format="yyyy-MM-dd HH:mm:ss" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="操作人" required>
          <el-input v-model="lossForm.operator"></el-input>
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
  name: 'LossView',
  data() {
    return {
      lossRecords: [],
      loading: false,
      showModal: false,
      isEdit: false,
      lossForm: this.getInitialForm()
    }
  },
  mounted() {
    this.loadLossRecords();
  },
  methods: {
    getInitialForm() {
      return { id: null, inventoryId: 1, productId: 1, warehouseId: 1, quantity: 1, lossReason: '', lossTime: '', operator: '' };
    },
    async loadLossRecords() {
      this.loading = true;
      try {
        const response = await this.$axios.get('/loss/list');
        if (response.data.code === 0) {
          this.lossRecords = response.data.data;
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
      const url = this.isEdit ? '/loss/update' : '/loss/add';
      const method = this.isEdit ? 'put' : 'post';
      this.$axios[method](url, this.lossForm).then(response => {
        if (response.data.code === 0) {
          this.$message.success(this.isEdit ? '更新成功' : '添加成功');
          this.showModal = false;
          this.loadLossRecords();
        }
      });
    },
    editLossRecord(row) {
      this.isEdit = true;
      let form = { ...row };
      if (form.lossTime && form.lossTime.includes('T')) {
          form.lossTime = form.lossTime.replace('T', ' ').substring(0, 19);
      }
      this.lossForm = form;
      this.showModal = true;
    },
    deleteLossRecord(id) {
      this.$confirm('确定删除吗？', '提示', { type: 'warning' }).then(() => {
        this.$axios.delete(`/loss/delete/${id}`).then(response => {
          if (response.data.code === 0) {
            this.$message.success('删除成功');
            this.loadLossRecords();
          }
        });
      }).catch(() => {});
    },
    resetForm() {
      this.lossForm = this.getInitialForm();
      this.isEdit = false;
    },
    formatDate(row, column, cellValue) {
      if (!cellValue) return '';
      return new Date(cellValue).toLocaleString('zh-CN', { hour12: false });
    }
  }
}
</script>

<style scoped>
.loss-view { padding: 20px; }
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>