<template>
  <el-table
    :data="tableData"
    style="width: 100%"
    height="250">
    <el-table-column
      fixed
      prop="date"
      label="日期"
      width="150">
    </el-table-column>
    <el-table-column
      prop="name"
      label="姓名"
      width="120">
    </el-table-column>
    <el-table-column
      prop="province"
      label="分区"
      width="120">
    </el-table-column>
    <el-table-column
      prop="city"
      label="品种"
      width="320">
    </el-table-column>
    <el-table-column
      prop="address"
      label="出现地址"
      width="600">
    </el-table-column>
    <el-table-column
      prop="zip"
      label="编号"
      width="120">
    </el-table-column>
  </el-table>
</template>

<script>
export default {
  name: 'Animal',
  data () {
    return {
      tableData: [{
        date: '2024-05-03',
        name: '小黑',
        province: 'C区',
        city: '猫',
        address: 'C区砚湖附近',
        zip: 100
      }, {
        date: '2025-05-04',
        name: '小花',
        province: 'A区',
        city: '猫',
        address: 'GA17宿舍楼附近',
        zip: 101
      }, {
        date: '2025-05-04',
        name: '小黄',
        province: 'A区',
        city: '猫',
        address: '学苑餐厅附近',
        zip: 102
      }]
    }
  }
}
</script>

<style scoped>

</style>
