<template>
  <div class="product-view">
    <el-card>
      <template #header>
        <div class="card-header">
          <h2>农产品管理</h2>
        </div>
      </template>
      
      <!-- 操作栏 -->
      <div class="action-bar">
        <el-button type="primary" @click="showAddModal = true">添加农产品</el-button>
      </div>

      <!-- 农产品列表 -->
      <el-table :data="products" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="productName" label="名称"></el-table-column>
        <el-table-column prop="category" label="类别"></el-table-column>
        <el-table-column prop="unit" label="单位"></el-table-column>
        <el-table-column prop="price" label="价格"></el-table-column>
        <el-table-column prop="shelfLife" label="保质期(天)"></el-table-column>
        <el-table-column prop="storageCondition" label="存储条件"></el-table-column>
        <el-table-column label="操作" width="150">
          <template v-slot:scope="scope">
            <el-button type="primary" size="small" @click="editProduct(scope.row)">编辑</el-button>
            <el-button type="danger" size="small" @click="deleteProduct(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 添加农产品弹窗 -->
      <el-dialog title="添加农产品" v-model="showAddModal">
        <el-form :model="productForm" ref="productForm">
          <el-form-item label="名称" prop="productName" :rules="[{ required: true, message: '请输入名称', trigger: 'blur' }]">
            <el-input v-model="productForm.productName"></el-input>
          </el-form-item>
          <el-form-item label="类别" prop="category" :rules="[{ required: true, message: '请输入类别', trigger: 'blur' }]">
            <el-input v-model="productForm.category"></el-input>
          </el-form-item>
          <el-form-item label="单位" prop="unit" :rules="[{ required: true, message: '请输入单位', trigger: 'blur' }]">
            <el-input v-model="productForm.unit"></el-input>
          </el-form-item>
          <el-form-item label="价格" prop="price" :rules="[{ required: true, message: '请输入价格', trigger: 'blur' }]">
            <el-input-number v-model="productForm.price" :precision="2" :step="0.01"></el-input-number>
          </el-form-item>
          <el-form-item label="保质期(天)" prop="shelfLife">
            <el-input-number v-model="productForm.shelfLife"></el-input-number>
          </el-form-item>
          <el-form-item label="存储条件" prop="storageCondition">
            <el-input v-model="productForm.storageCondition"></el-input>
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="showAddModal = false">取消</el-button>
          <el-button type="primary" @click="handleAddProduct">保存</el-button>
        </template>
      </el-dialog>

      <!-- 编辑农产品弹窗 -->
      <el-dialog title="编辑农产品" v-model="showEditModal">
        <el-form :model="productForm" ref="productForm">
          <el-form-item label="名称" prop="productName" :rules="[{ required: true, message: '请输入名称', trigger: 'blur' }]">
            <el-input v-model="productForm.productName" disabled></el-input>
          </el-form-item>
          <el-form-item label="类别" prop="category" :rules="[{ required: true, message: '请输入类别', trigger: 'blur' }]">
            <el-input v-model="productForm.category"></el-input>
          </el-form-item>
          <el-form-item label="单位" prop="unit" :rules="[{ required: true, message: '请输入单位', trigger: 'blur' }]">
            <el-input v-model="productForm.unit"></el-input>
          </el-form-item>
          <el-form-item label="价格" prop="price" :rules="[{ required: true, message: '请输入价格', trigger: 'blur' }]">
            <el-input-number v-model="productForm.price" :precision="2" :step="0.01"></el-input-number>
          </el-form-item>
          <el-form-item label="保质期(天)" prop="shelfLife">
            <el-input-number v-model="productForm.shelfLife"></el-input-number>
          </el-form-item>
          <el-form-item label="存储条件" prop="storageCondition">
            <el-input v-model="productForm.storageCondition"></el-input>
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="showEditModal = false">取消</el-button>
          <el-button type="primary" @click="handleUpdateProduct">保存</el-button>
        </template>
      </el-dialog>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'ProductView',
  data() {
    return {
      products: [],
      showAddModal: false,
      showEditModal: false,
      productForm: {
        id: null,
        productName: '',
        category: '',
        unit: '',
        price: 0,
        shelfLife: 0,
        storageCondition: ''
      }
    }
  },
  mounted() {
    this.loadProducts();
  },
  methods: {
    async loadProducts() {
      try {
        const response = await this.$axios.get('/product/list');
        if (response.data.code === 0) {
          this.products = response.data.data;
        } else {
          this.$message.error('加载农产品列表失败');
        }
      } catch (error) {
        console.error('加载农产品列表失败:', error);
        this.$message.error('加载农产品列表失败');
      }
    },

    handleAddProduct() {
      this.$refs.productForm.validate((valid) => {
        if (valid) {
          this.$axios.post('/product/add', this.productForm)
            .then(response => {
              if (response.data.code === 0) {
                this.$message.success('添加农产品成功');
                this.showAddModal = false;
                this.resetForm();
                this.loadProducts();
              } else {
                this.$message.error('添加农产品失败');
              }
            })
            .catch(error => {
              console.error('添加农产品失败:', error);
              this.$message.error('添加农产品失败');
            });
        }
      });
    },

    editProduct(product) {
      this.productForm = { ...product };
      this.showEditModal = true;
    },

    handleUpdateProduct() {
      this.$refs.productForm.validate((valid) => {
        if (valid) {
          this.$axios.put('/product/update', this.productForm)
            .then(response => {
              if (response.data.code === 0) {
                this.$message.success('更新农产品成功');
                this.showEditModal = false;
                this.resetForm();
                this.loadProducts();
              } else {
                this.$message.error('更新农产品失败');
              }
            })
            .catch(error => {
              console.error('更新农产品失败:', error);
              this.$message.error('更新农产品失败');
            });
        }
      });
    },

    deleteProduct(id) {
      this.$confirm('确定要删除这个农产品吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete(`/product/delete/${id}`)
          .then(response => {
            if (response.data.code === 0) {
              this.$message.success('删除农产品成功');
              this.loadProducts();
            } else {
              this.$message.error('删除农产品失败');
            }
          })
          .catch(error => {
            console.error('删除农产品失败:', error);
            this.$message.error('删除农产品失败');
          });
      }).catch(() => {
        this.$message.info('已取消删除');
      });
    },

    resetForm() {
      this.productForm = {
        id: null,
        productName: '',
        category: '',
        unit: '',
        price: 0,
        shelfLife: 0,
        storageCondition: ''
      };
      this.$refs.productForm.resetFields();
    }
  }
}
</script>

<style scoped>
.product-view {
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
</style>
