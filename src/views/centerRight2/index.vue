<template>
  <div class="centerRight2">
    <div class="bg-color-black">
      <div class="d-flex pt-2 pl-2">
        <span>
          <i class="iconfont icon-vector" />
        </span>
        <div class="d-flex">
          <span class="fs-xl text mx-2">任务完成排行榜</span>
        </div>
      </div>
      <div class="d-flex mt-1 jc-center body-box">
        <dv-scroll-board class="dv-scr-board" :config="config" />
      </div>
    </div>
  </div>
</template>

<script>
import { defineComponent, ref, onMounted, onUnmounted } from 'vue'
export default defineComponent({
  setup() {
    const config = ref({
      header: ['护工姓名', '工位', '状态'],
      data: [
        ['组件1', 'dev-1', '组件1'],
        ['组件2', 'dev-2', '组件2'],
        ['组件3', 'dev-3', '组件3'],
        ['组件4', 'rea-1', '组件4'],
        ['组件5', 'rea-2', '组件5'],
        ['组件6', 'fix-2', '组件6'],
        ['组件7', 'fix-4', '组件7'],
        ['组件8', 'fix-7', '组件8'],
        ['组件9', 'dev-2', '组件9'],
        ['组件10', 'dev-9','组件10']
      ],
      rowNum: 7, //表格行数
      headerHeight: 35,
      headerBGC: '#0f1325', //表头
      oddRowBGC: '#0f1325', //奇数行
      evenRowBGC: '#171c33', //偶数行
      index: true,
      columnWidth: [50],
      align: ['center']
    })

    let intervalInstance = null
    let lastDataHash = '' // 用于检测数据是否真的发生了变化
    let updateTimeout = null // 用于防抖

    // 防抖更新函数
    const debouncedUpdate = (newData) => {
      if (updateTimeout) {
        clearTimeout(updateTimeout)
      }
      
      updateTimeout = setTimeout(() => {
        console.log('执行防抖更新')
        config.value = {
          ...config.value,
          data: newData
        }
      }, 100) // 100ms 防抖延迟
    }

    // 获取护士追踪数据
    const fetchNurseTrackData = async () => {
      try {
        console.log('开始获取护士追踪数据...')
        const res = await fetch('http://localhost:8080/api/bigscreen/nurseTrackData')
        const result = await res.json()
        console.log('护士追踪数据API返回:', result)
        
        if (result.code === 200 && result.data) {
          const nurseData = result.data
          console.log('获取到的护士数据:', nurseData)
          
          // 更新表格数据，修改所有三列
          const newData = config.value.data.map((row, index) => {
            if (index < nurseData.length) {
              const nurseName = nurseData[index].name || row[0]
              const nurseLocation = nurseData[index].location || row[1]
              const nurseStatus = nurseData[index].status || row[2]
              
              // 根据状态设置颜色
              let statusDisplay = nurseStatus
              if (nurseStatus === '工作中') {
                statusDisplay = "<span class='colorGrass'>工作中</span>"
              } else if (nurseStatus === '休息中') {
                statusDisplay = "<span class='colorRed'>休息中</span>"
              }
              
              const newRow = [nurseName, nurseLocation, statusDisplay] // 替换所有三列
              console.log(`更新第${index + 1}行:`, newRow)
              return newRow
            }
            return row
          })
          
          // 检查数据是否真的发生了变化
          const currentDataHash = JSON.stringify(newData)
          if (currentDataHash === lastDataHash) {
            console.log('数据没有变化，跳过更新')
            return
          }
          
          console.log('数据发生变化，进行更新')
          lastDataHash = currentDataHash
          
          console.log('更新前的config.data:', config.value.data)
          // 使用防抖更新
          debouncedUpdate(newData)
          console.log('更新后的config.data:', config.value.data)
        } else {
          console.log('API返回数据格式不正确:', result)
        }
      } catch (error) {
        console.error('获取护士追踪数据失败:', error)
      }
    }

    onMounted(async () => {
      // 立即获取数据
      await fetchNurseTrackData()
      // 定时刷新数据，改为30秒刷新一次，减少滚动冲突
      intervalInstance = setInterval(() => {
        fetchNurseTrackData()
      }, 30000) // 每30秒刷新一次
    })

    onUnmounted(() => {
      // 清理定时器
      if (intervalInstance) {
        clearInterval(intervalInstance)
        intervalInstance = null
      }
      // 清理防抖定时器
      if (updateTimeout) {
        clearTimeout(updateTimeout)
        updateTimeout = null
      }
    })

    return { config }
  }
})
</script>

<style lang="scss" scoped>
$box-height: 410px;
$box-width: 500px;
.centerRight2 {
  padding: 16px;
  padding-top: 20px;
  height: $box-height;
  width: $box-width;
  border-radius: 5px;
  .bg-color-black {
    height: $box-height - 30px;
    border-radius: 10px;
  }
  .text {
    color: #c3cbde;
  }
  .body-box {
    border-radius: 10px;
    overflow: hidden;
    .dv-scr-board {
      width: 470px;
      height: 340px;
    }
  }
  
  // 添加颜色类定义
  .colorGrass {
    color: #00ff00;
  }
  .colorRed {
    color: #ff0000;
  }
  .colorYellow {
    color: #bba32d;
  }
}
</style>
