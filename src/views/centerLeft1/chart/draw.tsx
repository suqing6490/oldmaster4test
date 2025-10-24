import { defineComponent, ref, watch, shallowReactive } from 'vue'
import * as echarts from 'echarts'
import Echart from '@/components/echartCanvas/index'
// @ts-ignore
import chinaGeoJson from '@/common/echart/map/china.json'

// 声明类型
const PropsType = {
  cdata: {
    type: Array,
    require: true
  }
} as const

// 定义主体
export default defineComponent({
  components: { Echart },
  props: PropsType,
  setup(props) {
    // 定义 ref
    const chartRef = ref()
    let options = shallowReactive({} as any)

    // 直接本地注册中国地图
    if (!echarts.getMap('china')) {
      echarts.registerMap('china', chinaGeoJson)
    }

    watch(
      () => props.cdata,
      () => {
        const values = (props.cdata as {name: string, value: number}[]).map(d => d.value)
        options = {
          tooltip: {
            trigger: 'item',
            formatter: params => `${params.name} ${params.value ?? 0}`,
          },
          visualMap: {
            min: Math.min(...values),
            max: Math.max(...values),
            left: 'left',
            top: 'bottom',
            text: ['高', '低'],
            inRange: {
              color: ['#e0ffff', '#006edd']
            },
            show: true
          },
          series: [
            {
              name: '省份热力',
              type: 'map',
              map: 'china',
              roam: true,
              label: {
                show: false,
                color: '#fff'
              },
              data: props.cdata,
              emphasis: {
                label: {
                  show: true,
                  color: '#fff'
                },
                itemStyle: {
                  areaColor: '#4f7fff'
                }
              }
            }
          ]
        }
        if (chartRef.value && echarts.getMap('china')) {
          chartRef.value.initChart(options)
        }
      },
      {
        immediate: true,
        deep: true
      }
    )

    return () => {
      const height = "220px"
      const width = "260px"

      return <div>
        <Echart ref={chartRef} options={options} height={height} width={width} />
      </div>
    }
  }
})

