<template>
  <div class="hello">
    <div id="app">
      <wordcloud
        :data="defaultWords"
        nameKey="name"
        valueKey="value"
        :color="myColors"
        :showTooltip="false"
        :wordClick="wordClickHandler">
      </wordcloud>
    </div>
  </div>
</template>
<script>
/* eslint-disable */

import wordcloud from 'vue-wordcloud'
export default {
  name: 'Cloud',
  components: {
    wordcloud
  },
  methods: {
    wordClickHandler(name, value, vm) {
      console.log('wordClickHandler', name, value, vm);
    }
  },
  data() {
    return {
      myColors: ['#1f77b4', '#629fc9', '#94bedb', '#c9e0ef'],
      defaultWords: [
        {
          "name": "动物",
          "value": 16
        },
        {
          "name": "猫",
          "value": 20
        },
        {
          "name": "狗",
          "value": 20
        },
        {
          "name": "宠物医疗",
          "value": 20
        },
        {
          "name": "感谢",
          "value": 28
        },
        {
          "name": "措施",
          "value": 20
        },
        {
          "name": "关注",
          "value": 23
        },
        {
          "name": "爱心",
          "value": 30
        },
        {
          "name": "救助",
          "value": 23
        },
        {
          "name": "流浪动物",
          "value": 26
        }
      ]
    }
  }
}
</script>
