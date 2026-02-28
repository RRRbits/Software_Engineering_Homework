<template>
  <el-card class="box-card">
    <div slot="header" class="clearfix">
      <span style="font-weight: bold;font-size: 20px">系统公告</span>
      <!--<el-button style="float: right; padding: 3px 0" type="text">修改</el-button>-->
    </div>
    <div class="block">
      <el-timeline>
        <el-timeline-item timestamp="2025/6/28" placement="top">
          <el-card>
            <h4>任何个人使用本平台应当遵守宪法法律，遵守公共秩序，尊重社会公德</h4>
          </el-card>
        </el-timeline-item>
        <el-timeline-item timestamp="2025/6/28" placement="top">
          <el-card>
            <h4>如发现未登录本平台的校园流浪动物请联系我们，感谢支持！</h4>
          </el-card>
        </el-timeline-item>
      </el-timeline>
    </div>
  </el-card>
</template>

<script>
  export default {
    name: 'UpdateCard'
  }
</script>

<style scoped>
  .box-card {
    margin-top: 5px;
    width: 988px;
    height: 1050px;
    text-align: left;
  }
</style>
