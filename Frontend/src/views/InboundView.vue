<template>
  <div class="inbound-view">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>入库管理</span>
          <el-button type="primary" size="small" @click="openAddModal">添加入库记录</el-button>
        </div>
      </template>

      <el-table :data="inboundRecords" stripe style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="60"></el-table-column>
        <el-table-column prop="supplierId" label="供应商ID" width="80"></el-table-column>
        <el-table-column prop="warehouseId" label="仓库ID" width="80"></el-table-column>
        <el-table-column prop="productId" label="产品ID" width="80"></el-table-column>
        <el-table-column prop="quantity" label="数量"></el-table-column>
        <el-table-column prop="batchNumber" label="批次号"></el-table-column>
        <el-table-column prop="unitPrice" label="单价"></el-table-column>
        <el-table-column prop="totalAmount" label="总金额"></el-table-column>
        <el-table-column prop="inboundTime" label="入库时间" :formatter="formatDate" width="160"></el-table-column>
        <el-table-column prop="operator" label="操作人"></el-table-column>
        <el-table-column prop="status" label="状态">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="editInboundRecord(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteInboundRecord(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEdit ? '编辑入库记录' : '添加入库记录'" :visible.sync="showModal" width="550px" @close="resetForm">
      <el-form :model="inboundForm" label-width="100px">
        <el-form-item label="供应商ID" required>
          <el-input-number v-model="inboundForm.supplierId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="仓库ID" required>
          <el-input-number v-model="inboundForm.warehouseId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="产品ID" required>
          <el-input-number v-model="inboundForm.productId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="数量" required>
          <el-input-number v-model="inboundForm.quantity" :min="1" @change="calculateTotal" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="批次号">
          <el-input v-model="inboundForm.batchNumber"></el-input>
        </el-form-item>
        <el-form-item label="单价" required>
          <el-input-number v-model="inboundForm.unitPrice" :precision="2" :step="0.01" :min="0" @change="calculateTotal" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="总金额" required>
          <el-input-number v-model="inboundForm.totalAmount" :precision="2" :step="0.01" :min="0" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="入库时间">
          <el-date-picker v-model="inboundForm.inboundTime" type="datetime" placeholder="选择入库时间" value-format="yyyy-MM-dd HH:mm:ss" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="操作人" required>
          <el-input v-model="inboundForm.operator"></el-input>
        </el-form-item>
        <el-form-item label="状态" required>
          <el-select v-model="inboundForm.status" style="width: 100%">
            <el-option label="待审核" value="待审核"></el-option>
            <el-option label="已完成" value="已完成"></el-option>
            <el-option label="已拒绝" value="已拒绝"></el-option>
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
  name: 'InboundView',
  data() {
    return {
      inboundRecords: [],
      loading: false,
      showModal: false,
      isEdit: false,
      inboundForm: this.getInitialForm()
    }
  },
  mounted() {
    this.loadInboundRecords();
  },
  methods: {
    getInitialForm() {
      return { id: null, supplierId: 1, warehouseId: 1, productId: 1, quantity: 1, batchNumber: '', unitPrice: 0, totalAmount: 0, inboundTime: '', operator: '', status: '待审核' };
    },
    async loadInboundRecords() {
      this.loading = true;
      try {
        const response = await this.$axios.get('/inbound/list');
        if (response.data.code === 0) {
          this.inboundRecords = response.data.data;
        } else {
          this.$message.error(response.data.message || '加载入库记录失败');
        }
      } catch (error) {
        this.$message.error('请求失败，请检查网络');
      } finally {
        this.loading = false;
      }
    },
    calculateTotal() {
      if (this.inboundForm.quantity && this.inboundForm.unitPrice) {
        this.inboundForm.totalAmount = this.inboundForm.quantity * this.inboundForm.unitPrice;
      }
    },
    openAddModal() {
      this.resetForm();
      this.showModal = true;
    },
    submitForm() {
      const url = this.isEdit ? '/inbound/update' : '/inbound/add';
      const method = this.isEdit ? 'put' : 'post';
      
      this.$axios[method](url, this.inboundForm).then(response => {
        if (response.data.code === 0) {
          this.$message.success(this.isEdit ? '更新成功' : '添加成功');
          this.showModal = false;
          this.loadInboundRecords();
        } else {
          this.$message.error(response.data.message || '操作失败');
        }
      });
    },
    editInboundRecord(row) {
      this.isEdit = true;
      // 修复时间格式问题，将 ISO 格式转回标准字符串
      let form = { ...row };
      if (form.inboundTime && form.inboundTime.includes('T')) {
          form.inboundTime = form.inboundTime.replace('T', ' ').substring(0, 19);
      }
      this.inboundForm = form;
      this.showModal = true;
    },
    deleteInboundRecord(id) {
      this.$confirm('确定要删除这个入库记录吗？', '提示', { type: 'warning' }).then(() => {
        this.$axios.delete(`/inbound/delete/${id}`).then(response => {
          if (response.data.code === 0) {
            this.$message.success('删除成功');
            this.loadInboundRecords();
          }
        });
      }).catch(() => {});
    },
    resetForm() {
      this.inboundForm = this.getInitialForm();
      this.isEdit = false;
    },
    formatDate(row, column, cellValue) {
      if (!cellValue) return '';
      return new Date(cellValue).toLocaleString('zh-CN', { hour12: false });
    },
    getStatusType(status) {
      const map = { '已完成': 'success', '待审核': 'warning', '已拒绝': 'danger' };
      return map[status] || 'info';
    }
  }
}
</script>

<style scoped>
.inbound-view { padding: 20px; }
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>