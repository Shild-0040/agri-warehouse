<template>
  <div class="outbound-view">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>出库管理</span>
          <el-button type="primary" size="small" @click="openAddModal">添加出库记录</el-button>
        </div>
      </template>

      <el-table :data="outboundRecords" stripe style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="60"></el-table-column>
        <el-table-column prop="warehouseId" label="仓库ID" width="80"></el-table-column>
        <el-table-column prop="productId" label="产品ID" width="80"></el-table-column>
        <el-table-column prop="quantity" label="数量"></el-table-column>
        <el-table-column prop="unitPrice" label="单价"></el-table-column>
        <el-table-column prop="totalAmount" label="总金额"></el-table-column>
        <el-table-column prop="outboundTime" label="出库时间" :formatter="formatDate" width="160"></el-table-column>
        <el-table-column prop="operator" label="操作人"></el-table-column>
        <el-table-column prop="recipient" label="接收人"></el-table-column>
        <el-table-column prop="status" label="状态">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="editOutboundRecord(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteOutboundRecord(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEdit ? '编辑出库记录' : '添加出库记录'" :visible.sync="showModal" width="550px" @close="resetForm">
      <el-form :model="outboundForm" label-width="100px">
        <el-form-item label="仓库ID" required>
          <el-input-number v-model="outboundForm.warehouseId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="产品ID" required>
          <el-input-number v-model="outboundForm.productId" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="数量" required>
          <el-input-number v-model="outboundForm.quantity" :min="1" @change="calculateTotal" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="单价" required>
          <el-input-number v-model="outboundForm.unitPrice" :precision="2" :step="0.01" :min="0" @change="calculateTotal" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="总金额" required>
          <el-input-number v-model="outboundForm.totalAmount" :precision="2" :step="0.01" :min="0" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="出库时间">
          <el-date-picker v-model="outboundForm.outboundTime" type="datetime" placeholder="选择出库时间" value-format="yyyy-MM-dd HH:mm:ss" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="操作人" required>
          <el-input v-model="outboundForm.operator"></el-input>
        </el-form-item>
        <el-form-item label="接收人" required>
          <el-input v-model="outboundForm.recipient"></el-input>
        </el-form-item>
        <el-form-item label="接收电话" required>
          <el-input v-model="outboundForm.recipientPhone"></el-input>
        </el-form-item>
        <el-form-item label="状态" required>
          <el-select v-model="outboundForm.status" style="width: 100%">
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
  name: 'OutboundView',
  data() {
    return {
      outboundRecords: [],
      loading: false,
      showModal: false,
      isEdit: false,
      outboundForm: this.getInitialForm()
    }
  },
  mounted() {
    this.loadOutboundRecords();
  },
  methods: {
    getInitialForm() {
      return { id: null, warehouseId: 1, productId: 1, quantity: 1, unitPrice: 0, totalAmount: 0, outboundTime: '', operator: '', recipient: '', recipientPhone: '', status: '待审核' };
    },
    async loadOutboundRecords() {
      this.loading = true;
      try {
        const response = await this.$axios.get('/outbound/list');
        if (response.data.code === 0) {
          this.outboundRecords = response.data.data;
        } else {
          this.$message.error(response.data.message || '加载出库记录失败');
        }
      } catch (error) {
        this.$message.error('请求失败，请检查网络');
      } finally {
        this.loading = false;
      }
    },
    calculateTotal() {
      if (this.outboundForm.quantity && this.outboundForm.unitPrice) {
        this.outboundForm.totalAmount = this.outboundForm.quantity * this.outboundForm.unitPrice;
      }
    },
    openAddModal() {
      this.resetForm();
      this.showModal = true;
    },
    submitForm() {
      const url = this.isEdit ? '/outbound/update' : '/outbound/add';
      const method = this.isEdit ? 'put' : 'post';
      
      this.$axios[method](url, this.outboundForm).then(response => {
        if (response.data.code === 0) {
          this.$message.success(this.isEdit ? '更新成功' : '添加成功');
          this.showModal = false;
          this.loadOutboundRecords();
        } else {
          this.$message.error(response.data.message || '操作失败');
        }
      });
    },
    editOutboundRecord(row) {
      this.isEdit = true;
      let form = { ...row };
      if (form.outboundTime && form.outboundTime.includes('T')) {
          form.outboundTime = form.outboundTime.replace('T', ' ').substring(0, 19);
      }
      this.outboundForm = form;
      this.showModal = true;
    },
    deleteOutboundRecord(id) {
      this.$confirm('确定要删除这个出库记录吗？', '提示', { type: 'warning' }).then(() => {
        this.$axios.delete(`/outbound/delete/${id}`).then(response => {
          if (response.data.code === 0) {
            this.$message.success('删除成功');
            this.loadOutboundRecords();
          }
        });
      }).catch(() => {});
    },
    resetForm() {
      this.outboundForm = this.getInitialForm();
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
.outbound-view { padding: 20px; }
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>