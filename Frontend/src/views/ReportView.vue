<template>
  <div class="report-view">
    <h2>报表管理</h2>
    
    <!-- 操作栏 -->
    <div class="action-bar">
      <button class="btn" @click="showAddModal = true">添加报表</button>
    </div>

    <!-- 报表列表 -->
    <div class="table-container">
      <table class="data-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>报表类型</th>
            <th>报表名称</th>
            <th>开始日期</th>
            <th>结束日期</th>
            <th>生成时间</th>
            <th>操作人</th>
            <th>文件路径</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="report in reports" :key="report.id">
            <td>{{ report.id }}</td>
            <td>{{ report.reportType }}</td>
            <td>{{ report.reportName }}</td>
            <td>{{ formatDate(report.startDate) }}</td>
            <td>{{ formatDate(report.endDate) }}</td>
            <td>{{ formatDate(report.generateTime) }}</td>
            <td>{{ report.operator }}</td>
            <td>{{ report.filePath }}</td>
            <td>
              <button class="btn btn-sm" @click="editReport(report)">编辑</button>
              <button class="btn btn-sm btn-danger" @click="deleteReport(report.id)">删除</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- 添加报表弹窗 -->
    <div class="modal" v-if="showAddModal">
      <div class="modal-content">
        <h3>添加报表</h3>
        <form @submit.prevent="handleAddReport">
          <div class="form-group">
            <label>报表类型</label>
            <input type="text" v-model="reportForm.reportType" required>
          </div>
          <div class="form-group">
            <label>报表名称</label>
            <input type="text" v-model="reportForm.reportName" required>
          </div>
          <div class="form-group">
            <label>开始日期</label>
            <input type="date" v-model="reportForm.startDate" required>
          </div>
          <div class="form-group">
            <label>结束日期</label>
            <input type="date" v-model="reportForm.endDate" required>
          </div>
          <div class="form-group">
            <label>生成时间</label>
            <input type="datetime-local" v-model="reportForm.generateTime">
          </div>
          <div class="form-group">
            <label>操作人</label>
            <input type="text" v-model="reportForm.operator" required>
          </div>
          <div class="form-group">
            <label>文件路径</label>
            <input type="text" v-model="reportForm.filePath">
          </div>
          <div class="form-actions">
            <button type="button" class="btn btn-secondary" @click="showAddModal = false">取消</button>
            <button type="submit" class="btn">保存</button>
          </div>
        </form>
      </div>
    </div>

    <!-- 编辑报表弹窗 -->
    <div class="modal" v-if="showEditModal">
      <div class="modal-content">
        <h3>编辑报表</h3>
        <form @submit.prevent="handleUpdateReport">
          <div class="form-group">
            <label>报表类型</label>
            <input type="text" v-model="reportForm.reportType" required>
          </div>
          <div class="form-group">
            <label>报表名称</label>
            <input type="text" v-model="reportForm.reportName" required>
          </div>
          <div class="form-group">
            <label>开始日期</label>
            <input type="date" v-model="reportForm.startDate" required>
          </div>
          <div class="form-group">
            <label>结束日期</label>
            <input type="date" v-model="reportForm.endDate" required>
          </div>
          <div class="form-group">
            <label>生成时间</label>
            <input type="datetime-local" v-model="reportForm.generateTime">
          </div>
          <div class="form-group">
            <label>操作人</label>
            <input type="text" v-model="reportForm.operator" required>
          </div>
          <div class="form-group">
            <label>文件路径</label>
            <input type="text" v-model="reportForm.filePath">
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
  name: 'ReportView',
  data() {
    return {
      reports: [],
      showAddModal: false,
      showEditModal: false,
      reportForm: {
        id: null,
        reportType: '',
        reportName: '',
        startDate: '',
        endDate: '',
        generateTime: '',
        operator: '',
        filePath: ''
      }
    }
  },
  mounted() {
    this.loadReports();
  },
  methods: {
    async loadReports() {
      try {
        const response = await this.$axios.get('http://localhost:8080/report/list');
        if (response.data.code === 0) {
          this.reports = response.data.data;
        } else {
          this.$message.error('加载报表列表失败');
        }
      } catch (error) {
        console.error('加载报表列表失败:', error);
        this.$message.error('加载报表列表失败');
      }
    },

    handleAddReport() {
      // 转换日期格式
      if (this.reportForm.generateTime) {
        this.reportForm.generateTime = new Date(this.reportForm.generateTime).toISOString();
      }

      this.$axios.post('http://localhost:8080/report/add', this.reportForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('添加报表成功');
            this.showAddModal = false;
            this.resetForm();
            this.loadReports();
          } else {
            this.$message.error('添加报表失败');
          }
        })
        .catch(error => {
          console.error('添加报表失败:', error);
          this.$message.error('添加报表失败');
        });
    },

    editReport(report) {
      // 转换日期格式为本地时间格式
      const form = { ...report };
      if (form.generateTime) {
        form.generateTime = new Date(form.generateTime).toISOString().slice(0, 16);
      }
      this.reportForm = form;
      this.showEditModal = true;
    },

    handleUpdateReport() {
      // 转换日期格式
      if (this.reportForm.generateTime) {
        this.reportForm.generateTime = new Date(this.reportForm.generateTime).toISOString();
      }

      this.$axios.put('http://localhost:8080/report/update', this.reportForm)
        .then(response => {
          if (response.data.code === 0) {
            this.$message.success('更新报表成功');
            this.showEditModal = false;
            this.resetForm();
            this.loadReports();
          } else {
            this.$message.error('更新报表失败');
          }
        })
        .catch(error => {
          console.error('更新报表失败:', error);
          this.$message.error('更新报表失败');
        });
    },

    deleteReport(id) {
      if (confirm('确定要删除这个报表吗？')) {
        this.$axios.delete(`http://localhost:8080/report/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除报表成功');
              this.loadReports();
            } else {
              this.$message.error('删除报表失败');
            }
          })
          .catch(error => {
            console.error('删除报表失败:', error);
            this.$message.error('删除报表失败');
          });
      }
    },

    resetForm() {
      this.reportForm = {
        id: null,
        reportType: '',
        reportName: '',
        startDate: '',
        endDate: '',
        generateTime: '',
        operator: '',
        filePath: ''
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
.report-view {
  padding: 20px;
}

.report-view h2 {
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
    min-width: 800px;
  }

  .modal-content {
    width: 95%;
  }
}
</style>
