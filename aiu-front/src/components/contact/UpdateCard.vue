<template>
  <el-card class="box-card">
    <div slot="header" class="clearfix">
      <span style="font-weight: bold;font-size: 20px">功能实现</span>
      <!--<el-button style="float: right; padding: 3px 0" type="text">修改</el-button>-->
    </div>
    <div class="block">
      <el-timeline>
        <el-timeline-item timestamp="2025/6/18" placement="top">
          <el-card>
            <h4>实现注册登录页面</h4>
            <p>提交于 2025/6/18</p>
          </el-card>
        </el-timeline-item>
        <el-timeline-item timestamp="2025/6/18" placement="top">
          <el-card>
            <h4>实现ai识别</h4>
            <p>提交于 2025/6/18</p>
          </el-card>
        </el-timeline-item>
        <el-timeline-item timestamp="2025/6/17" placement="top">
          <el-card>
            <h4>实现个人中心页面</h4>
            <p>提交于 2025/6/17</p>
          </el-card>
        </el-timeline-item>
        <el-timeline-item timestamp="2025/6/16" placement="top">
          <el-card>
            <h4>实现动物与文章页面</h4>
            <p>提交于 2025/6/16</p>
          </el-card>
        </el-timeline-item>
        <el-timeline-item timestamp="2025/6/15" placement="top">
          <el-card>
            <h4>实现首页</h4>
            <p>提交于 2025/6/15</p>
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
