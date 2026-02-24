<template>
  <div class="report-view">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>报表管理</span>
          <el-button type="primary" size="small" @click="openAddModal">添加报表</el-button>
        </div>
      </template>

      <el-table :data="reports" stripe style="width: 100%" v-loading="loading">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="reportType" label="报表类型"></el-table-column>
        <el-table-column prop="reportName" label="报表名称"></el-table-column>
        <el-table-column prop="startDate" label="开始日期" :formatter="formatDateOnly"></el-table-column>
        <el-table-column prop="endDate" label="结束日期" :formatter="formatDateOnly"></el-table-column>
        <el-table-column prop="generateTime" label="生成时间" :formatter="formatDate" width="160"></el-table-column>
        <el-table-column prop="operator" label="操作人"></el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" @click="editReport(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteReport(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog :title="isEdit ? '编辑报表' : '添加报表'" :visible.sync="showModal" width="500px" @close="resetForm">
      <el-form :model="reportForm" label-width="100px">
        <el-form-item label="报表类型" required>
          <el-input v-model="reportForm.reportType"></el-input>
        </el-form-item>
        <el-form-item label="报表名称" required>
          <el-input v-model="reportForm.reportName"></el-input>
        </el-form-item>
        <el-form-item label="开始日期" required>
          <el-date-picker v-model="reportForm.startDate" type="date" placeholder="选择日期" value-format="yyyy-MM-dd" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="结束日期" required>
          <el-date-picker v-model="reportForm.endDate" type="date" placeholder="选择日期" value-format="yyyy-MM-dd" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="生成时间">
          <el-date-picker v-model="reportForm.generateTime" type="datetime" placeholder="选择时间" value-format="yyyy-MM-dd HH:mm:ss" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="操作人" required>
          <el-input v-model="reportForm.operator"></el-input>
        </el-form-item>
        <el-form-item label="文件路径">
          <el-input v-model="reportForm.filePath"></el-input>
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
  name: 'ReportView',
  data() {
    return {
      reports: [],
      loading: false,
      showModal: false,
      isEdit: false,
      reportForm: this.getInitialForm()
    }
  },
  mounted() {
    this.loadReports();
  },
  methods: {
    getInitialForm() {
      return { id: null, reportType: '', reportName: '', startDate: '', endDate: '', generateTime: '', operator: '', filePath: '' };
    },
    async loadReports() {
      this.loading = true;
      try {
        const response = await this.$axios.get('/report/list');
        if (response.data.code === 0) {
          this.reports = response.data.data;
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
      const url = this.isEdit ? '/report/update' : '/report/add';
      const method = this.isEdit ? 'put' : 'post';
      this.$axios[method](url, this.reportForm).then(response => {
        if (response.data.code === 0) {
          this.$message.success(this.isEdit ? '更新成功' : '添加成功');
          this.showModal = false;
          this.loadReports();
        }
      });
    },
    editReport(row) {
      this.isEdit = true;
      let form = { ...row };
      if (form.generateTime && form.generateTime.includes('T')) {
          form.generateTime = form.generateTime.replace('T', ' ').substring(0, 19);
      }
      if (form.startDate && form.startDate.includes('T')) {
          form.startDate = form.startDate.substring(0, 10);
      }
      if (form.endDate && form.endDate.includes('T')) {
          form.endDate = form.endDate.substring(0, 10);
      }
      this.reportForm = form;
      this.showModal = true;
    },
    deleteReport(id) {
      this.$confirm('确定删除吗？', '提示', { type: 'warning' }).then(() => {
        this.$axios.delete(`/report/delete/${id}`).then(response => {
          if (response.data.code === 0) {
            this.$message.success('删除成功');
            this.loadReports();
          }
        });
      }).catch(() => {});
    },
    resetForm() {
      this.reportForm = this.getInitialForm();
      this.isEdit = false;
    },
    formatDate(row, column, cellValue) {
      if (!cellValue) return '';
      return new Date(cellValue).toLocaleString('zh-CN', { hour12: false });
    },
    formatDateOnly(row, column, cellValue) {
      if (!cellValue) return '';
      return cellValue.substring(0, 10);
    }
  }
}
</script>

<style scoped>
.report-view { padding: 20px; }
.card-header { display: flex; justify-content: space-between; align-items: center; }
</style>