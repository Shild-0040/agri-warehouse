<template>
  <div class="user-view">
    <el-card>
      <template #header>
        <div class="card-header">
          <h2>用户管理</h2>
        </div>
      </template>
      
      <!-- 操作栏 -->
      <div class="action-bar">
        <el-button type="primary" @click="showAddModal = true">添加用户</el-button>
      </div>

      <!-- 用户列表 -->
      <el-table :data="users" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="username" label="用户名"></el-table-column>
        <el-table-column prop="nickname" label="姓名"></el-table-column>
        <el-table-column prop="roleId" label="角色ID" width="100"></el-table-column>
        <el-table-column prop="phone" label="电话"></el-table-column>
        <el-table-column prop="email" label="邮箱"></el-table-column>
        <el-table-column label="操作" width="150">
          <template v-slot:scope="scope">
            <el-button type="primary" size="small" @click="editUser(scope.row)">编辑</el-button>
            <el-button type="danger" size="small" @click="deleteUser(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 添加用户弹窗 -->
      <el-dialog title="添加用户" v-model="showAddModal">
        <el-form :model="userForm" ref="userForm">
          <el-form-item label="用户名" prop="username" :rules="[{ required: true, message: '请输入用户名', trigger: 'blur' }]">
            <el-input v-model="userForm.username"></el-input>
          </el-form-item>
          <el-form-item label="密码" prop="password" :rules="[{ required: true, message: '请输入密码', trigger: 'blur' }]">
            <el-input type="password" v-model="userForm.password"></el-input>
          </el-form-item>
          <el-form-item label="姓名" prop="nickname" :rules="[{ required: true, message: '请输入姓名', trigger: 'blur' }]">
            <el-input v-model="userForm.nickname"></el-input>
          </el-form-item>
          <el-form-item label="角色ID" prop="roleId" :rules="[{ required: true, message: '请输入角色ID', trigger: 'blur' }]">
            <el-input type="number" v-model="userForm.roleId"></el-input>
          </el-form-item>
          <el-form-item label="电话" prop="phone">
            <el-input v-model="userForm.phone"></el-input>
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="userForm.email"></el-input>
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="showAddModal = false">取消</el-button>
          <el-button type="primary" @click="handleAddUser">保存</el-button>
        </template>
      </el-dialog>

      <!-- 编辑用户弹窗 -->
      <el-dialog title="编辑用户" v-model="showEditModal">
        <el-form :model="userForm" ref="userForm">
          <el-form-item label="用户名" prop="username" :rules="[{ required: true, message: '请输入用户名', trigger: 'blur' }]">
            <el-input v-model="userForm.username" disabled></el-input>
          </el-form-item>
          <el-form-item label="密码" prop="password" :rules="[{ required: true, message: '请输入密码', trigger: 'blur' }]">
            <el-input type="password" v-model="userForm.password"></el-input>
          </el-form-item>
          <el-form-item label="姓名" prop="nickname" :rules="[{ required: true, message: '请输入姓名', trigger: 'blur' }]">
            <el-input v-model="userForm.nickname"></el-input>
          </el-form-item>
          <el-form-item label="角色ID" prop="roleId" :rules="[{ required: true, message: '请输入角色ID', trigger: 'blur' }]">
            <el-input type="number" v-model="userForm.roleId"></el-input>
          </el-form-item>
          <el-form-item label="电话" prop="phone">
            <el-input v-model="userForm.phone"></el-input>
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input v-model="userForm.email"></el-input>
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="showEditModal = false">取消</el-button>
          <el-button type="primary" @click="handleUpdateUser">保存</el-button>
        </template>
      </el-dialog>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'UserView',
  data() {
    return {
      users: [],
      showAddModal: false,
      showEditModal: false,
      userForm: {
        id: null,
        username: '',
        password: '',
        nickname: '',
        roleId: 1,
        phone: '',
        email: ''
      }
    }
  },
  mounted() {
    this.loadUsers();
  },
  methods: {
    async loadUsers() {
      try {
        const response = await this.$axios.get('/user/list');
        if (response.data.code === 0) {
          this.users = response.data.data;
        } else {
          this.$message.error('加载用户列表失败');
        }
      } catch (error) {
        console.error('加载用户列表失败:', error);
        this.$message.error('加载用户列表失败');
      }
    },

    handleAddUser() {
      this.$refs.userForm.validate((valid) => {
        if (valid) {
          this.$axios.post('/user/add', this.userForm)
            .then(response => {
              if (response.data.code === 0) {
                this.$message.success('添加用户成功');
                this.showAddModal = false;
                this.resetForm();
                this.loadUsers();
              } else {
                this.$message.error('添加用户失败');
              }
            })
            .catch(error => {
              console.error('添加用户失败:', error);
              this.$message.error('添加用户失败');
            });
        }
      });
    },

    editUser(user) {
      this.userForm = { ...user };
      this.showEditModal = true;
    },

    handleUpdateUser() {
      this.$refs.userForm.validate((valid) => {
        if (valid) {
          this.$axios.put('/user/update', this.userForm)
            .then(response => {
              if (response.data.code === 0) {
                this.$message.success('更新用户成功');
                this.showEditModal = false;
                this.resetForm();
                this.loadUsers();
              } else {
                this.$message.error('更新用户失败');
              }
            })
            .catch(error => {
              console.error('更新用户失败:', error);
              this.$message.error('更新用户失败');
            });
        }
      });
    },

    deleteUser(id) {
      this.$confirm('确定要删除这个用户吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete(`/user/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除用户成功');
              this.loadUsers();
            } else {
              this.$message.error('删除用户失败');
            }
          })
          .catch(error => {
            console.error('删除用户失败:', error);
            this.$message.error('删除用户失败');
          });
      }).catch(() => {
        this.$message.info('已取消删除');
      });
    },

    resetForm() {
      this.userForm = {
        id: null,
        username: '',
        password: '',
        nickname: '',
        roleId: 1,
        phone: '',
        email: ''
      };
      this.$refs.userForm.resetFields();
    }
  }
}
</script>

<style scoped>
.user-view {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.action-bar {
  margin-bottom: 20px;
}

.dialog-footer {
  text-align: right;
}
</style>
