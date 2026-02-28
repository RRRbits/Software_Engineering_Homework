<template>
  <div style="margin-top: 40px">
    <side-menu id="side-menu"></side-menu>
      <div class="home">
        <el-collapse v-model="activeNames" @change="handleChange">
          <el-collapse-item title="联系平台" name="1">
            <div>简xx</div>
            <div>188xxxxxxxx</div>
          </el-collapse-item>
          <el-collapse-item title="联系兽医" name="2">
            <div>李xx</div>
            <div>198xxxxxxxx</div>
          </el-collapse-item>
          <el-collapse-item title="爱护动物" name="3">
            <div>流浪猫狗也是校园小主人，用爱代替伤害</div>
            <div>每一声‘喵呜’‘汪汪’都值得被温柔回应</div>
          </el-collapse-item>
          <el-collapse-item title="正确救助" name="4">
            <div>不投喂≠不爱护，科学救助才是真温柔</div>
            <div>不打扰、不伤害，用善意搭建信任桥梁</div>
          </el-collapse-item>
        </el-collapse>
        <update-card id="update-card"></update-card>
        <slogan id="slogan"></slogan>
        <about id="about"></about>
      </div>
  </div>
</template>

<script>
/* eslint-disable */
  import Slogan from './Slogan'
  import About from '@/components/common/About'
  import UpdateCard from './UpdateCard'
  export default {
    name: 'AppIndex',
    components: {Slogan, About, UpdateCard},
    data() {
      return {
        activeNames: ['1']
      }
    },
    methods: {
      handleChange(val) {
        console.log(val);
      }
    }
  }
</script>

<style scoped>
  .home {
    width: 990px;
    margin-left: auto;
    margin-right: auto;
    margin-top: -20px;
  }
  #side-menu {
    position: fixed;
    margin-left: 50%;
    left: -680px;
    top: 100px;
  }
</style>
