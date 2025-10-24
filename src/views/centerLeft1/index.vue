<template>
  <div class="centreLeft1">
    <div class="bg-color-black">
      <div class="d-flex pt-2 pl-2">
        <span>
          <i class="iconfont icon-tongji4" />
        </span>
        <div class="d-flex">
          <span class="fs-xl text mx-2">任务通过率</span>
          <dv-decoration-3 class="dv-dec-3" />
        </div>
      </div>
      <div class="d-flex jc-center">
        <chart />
      </div>
      <!-- 4个主要的数据 -->
      <div class="bottom-data">
        <div
          class="item-box mt-2"
          v-for="(item, index) in numberData"
          :key="index"
        >
          <div class="d-flex jc-end">
            <i class="iconfont" :class="[iconFont[index]]" />
            <dv-digital-flop class="dv-digital-flop" :config="item.config" />
          </div>
          <p>
            <span> {{ item.text }} </span>
            <span class="colorYellow">(件)</span>
          </p>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent, onMounted, onUnmounted, reactive } from 'vue'
import Chart from './chart/index'

export default defineComponent({
  components: {
    Chart
  },
  setup() {
    // 下层数据
    const dataArr = [
      {
        number: 0, // 初始值设为0，将从API获取
        text: '今日构建总量'
      },
      {
        number: 0,
        text: '总共完成数量'
      },
      {
        number: 0,
        text: '正在编译数量'
      },
      {
        number: 0,
        text: '未通过数量'
      }
    ]
    // 对应图标
    const iconFont = [
      'icon-diagnose',
      'icon-monitoring',
      'icon-cloudupload',
      'icon-clouddownload'
    ]
    const numberData = reactive([])
    let intervalInstance = null

    onMounted(async () => {
      setData()
      await fetchAllOrderData()
      changeTiming()
    })

    const setData = () => {
      dataArr.forEach(e => {
        numberData.push({
          config: {
            number: [e.number],
            toFixed: 1,
            content: '{nt}',
            style: {
              fontSize: 24
            }
          },
          text: e.text
        })
      })
    }

    // 新增：统一获取所有数据
    const fetchAllOrderData = async () => {
      try {
        const res = await fetch('http://localhost:8080/api/bigscreen/all');
        const result = await res.json();
        if (result.code === 200 && result.data) {
          if (numberData.length > 0) numberData[0].config.number[0] = result.data.orderDaily || 0;
          if (numberData.length > 1) numberData[1].config.number[0] = result.data.orderTotal || 0;
          if (numberData.length > 2) numberData[2].config.number[0] = result.data.orderDoing || 0;
          if (numberData.length > 3) numberData[3].config.number[0] = result.data.orderDone || 0;
          // 触发响应式
          numberData.forEach((item, idx) => { numberData[idx].config = { ...item.config }; });
        }
      } catch (error) {
        // 失败时全部置0
        numberData.forEach((item, idx) => {
          numberData[idx].config.number[0] = 0;
          numberData[idx].config = { ...item.config };
        });
      }
    }

    // 修改定时刷新为刷新所有数据
    const changeTiming = () => {
      intervalInstance = setInterval(() => {
        fetchAllOrderData()
      }, 10000)
    }

    onUnmounted(() => {
      if (intervalInstance) {
        clearInterval(intervalInstance)
      }
    })

    return { numberData, iconFont }
  }
})
</script>

<style lang="scss" scoped>
$box-width: 300px;
$box-height: 410px;

.centreLeft1 {
  padding: 16px;
  height: $box-height;
  width: $box-width;
  border-radius: 10px;
  .bg-color-black {
    height: $box-height - 30px;
    border-radius: 10px;
  }
  .text {
    color: #c3cbde;
  }
  .dv-dec-3 {
    position: relative;
    width: 100px;
    height: 20px;
    top: -3px;
  }

  .bottom-data {
    .item-box {
      & > div {
        padding-right: 5px;
      }
      font-size: 14px;
      float: right;
      position: relative;
      width: 50%;
      color: #d3d6dd;
      .dv-digital-flop {
        width: 120px;
        height: 30px;
      }
      i {
        font-size: 20px;
        line-height: 30px;
        margin-left: 20px;
      }
      .colorYellow {
        color: yellowgreen;
      }
      p {
        text-align: center;
      }
    }
  }
}
</style>
