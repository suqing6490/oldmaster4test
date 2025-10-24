<template>
  <div class="center">
    <div class="down-new-layout">
      <div class="percent-ranking-wrapper">
        <div class="percent">
          <div class="item bg-color-black">
            <span>今日外出率</span>
            <chart
              :tips="rate[0].tips"
              :colorObj="rate[0].colorData"
            />
          </div>
          <div class="item bg-color-black">
            <span>今日运动达标率</span>
            <chart
              :tips="rate[1].tips"
              :colorObj="rate[1].colorData"
            />
          </div>
          <div class="water">
            <dv-water-level-pond class="dv-wa-le-po" :config="water" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { defineComponent, reactive, onMounted, onUnmounted, ref } from 'vue'
import Chart from '../center/chart/draw'

export default defineComponent({
  components: {
    Chart
  },
  setup() {
    const water = ref({
      data: [24, 0],
      shape: 'roundRect',
      formatter: '{value}% ',
      waveNum: 3
    })

    const rate = reactive([
      {
        id: 'centerRate1',
        tips: 0, // 将从数据库获取
        colorData: {
          textStyle: '#3fc0fb',
          series: {
            color: ['#00bcd44a', 'transparent'],
            dataColor: {
              normal: '#03a9f4',
              shadowColor: '#97e2f5'
            }
          }
        }
      },
      {
        id: 'centerRate2',
        tips: 0, // 将从数据库获取
        colorData: {
          textStyle: '#67e0e3',
          series: {
            color: ['#faf3a378', 'transparent'],
            dataColor: {
              normal: '#ff9800',
              shadowColor: '#fcebad'
            }
          }
        }
      }
    ])

    let intervalInstance = null

    // 获取所有数据
    const fetchAllData = async () => {
      try {
        // 获取今日外出率
        const outRateRes = await fetch('http://localhost:8080/api/bigscreen/outRate')
        const outRateResult = await outRateRes.json()
        if (outRateResult.code === 200) {
          rate[0].tips = Math.round(outRateResult.data * 100) // 转换为百分比
        }

        // 获取今日运动达标率
        const sportRateRes = await fetch('http://localhost:8080/api/bigscreen/sportRate')
        const sportRateResult = await sportRateRes.json()
        if (sportRateResult.code === 200) {
          rate[1].tips = Math.round(sportRateResult.data * 100) // 转换为百分比
        }

        // 获取今日入住率
        const inRateRes = await fetch('http://localhost:8080/api/bigscreen/inRate')
        const inRateResult = await inRateRes.json()
        if (inRateResult.code === 200) {
          const inRateValue = Math.round(inRateResult.data * 100)
          water.value = {
            data: [24, inRateValue],
            shape: 'roundRect',
            formatter: '{value}% ',
            waveNum: 3
          }
        }
      } catch (error) {
        rate[0].tips = 0
        rate[1].tips = 0
        water.value = {
          data: [24, 0],
          shape: 'roundRect',
          formatter: '{value}% ',
          waveNum: 3
        }
      }
    }

    onMounted(async () => {
      await fetchAllData()
      intervalInstance = setInterval(() => {
        fetchAllData()
      }, 10000)
    })

    onUnmounted(() => {
      if (intervalInstance) {
        clearInterval(intervalInstance)
      }
    })

    return {
      water,
      rate
    }
  }
})
</script>

<style lang="scss" scoped>
.center {
  display: flex;
  flex-direction: column;
  
  // 设置DataV组件的宽度
  :deep(.dv-border-svg-container) {
    width: 500px !important;
  }
  
  .down-new-layout {
    width: 100%;
    display: flex;
    flex-direction: row;
    justify-content: flex-end;
    align-items: stretch;
    .percent-ranking-wrapper {
      display: flex;
      flex-direction: row;
      justify-content: flex-end;
      align-items: stretch;
      width: 500px;
      max-width: 100%;
    }
    .percent {
      width: 100%;
      min-width: 320px;
      display: flex;
      flex-wrap: wrap;
      .item {
        width: 50%;
        height: 120px;
        span {
          margin-top: 8px;
          font-size: 14px;
          display: flex;
          justify-content: center;
        }
        margin-top: 10px;
      }
      .water {
        width: 100%;
        margin-top: 140px;
        .dv-wa-le-po {
          height: 130px;
        }
      }
    }
  }
}
</style>
