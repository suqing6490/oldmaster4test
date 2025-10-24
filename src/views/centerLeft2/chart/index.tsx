import { defineComponent, onMounted, onUnmounted, reactive } from 'vue'
import Draw from './draw'
console.log('Draw 组件', Draw)

export default defineComponent({
  components: {
    Draw
  },
  setup() {
    let intervalInstance = null
    const cdata = reactive({
      xData: ['助餐', '运动', '商品', '医疗', '服务', '其他'],
      seriesData: [
        { value: 0, name: '助餐' },
        { value: 0, name: '运动' },
        { value: 0, name: '商品' },
        { value: 0, name: '医疗' },
        { value: 0, name: '服务' },
        { value: 0, name: '其他' },
      ],
    })

    // 获取所有服务数据
    const fetchAllServiceData = async () => {
      try {
        const res = await fetch('http://localhost:8080/api/bigscreen/all');
        const result = await res.json();
        if (result.code === 200 && result.data) {
          // 服务数量
          cdata.seriesData.forEach((item, idx) => {
            item.value = result.data.serviceCounts[idx] || 0;
          });
        }
      } catch (error) {
        console.error('获取服务数据失败:', error)
      }
    }

    onMounted(async () => {
      // 立即获取数据
      await fetchAllServiceData()
      // 定时刷新数据
      intervalInstance = setInterval(() => {
        fetchAllServiceData()
      }, 10000) // 每10秒刷新一次
    })

    onUnmounted(() => {
      if (intervalInstance) {
        clearInterval(intervalInstance)
      }
    })

    return () => (
      <div>
        <Draw cdata={cdata.seriesData} />
      </div>
    )
  }
})