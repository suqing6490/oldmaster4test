import { defineComponent, watch, shallowReactive } from 'vue'

// 声明类型
const PropsType = {
  tips: {
    type: Number,
    default: 50,
    require: true
  },
  colorObj: {
    type: Object,
    default: () => ({
      textStyle: "#3fc0fb",
      series: {
        color: ["#00bcd44a", "transparent"],
        dataColor: {
          normal: "#00b1ff",
          shadowColor: "#97e2f5"
        }
      }
    })
  }
} as const

// 定义主体
export default defineComponent({
  props: PropsType,
  setup(props) {
    // 配置项
    let options = shallowReactive({title:null,series:null})

    watch(
      () => props.tips,
      (val: any) => {
        options = {
          title: {
            text: val * 1 + "%",
            //今日任务达标率百分比的位置
            x: "center",
            y: "center",
            textStyle: {
              color: props.colorObj.textStyle,
              fontSize: 16
            }
          },
          series: [
            {
              type: "pie",
              radius: ["50%", "80%"],
              center: ["50%", "50%"],
              hoverAnimation: false,
              color: props.colorObj.series.color,
              label: {
                normal: {
                  show: false
                }
              },
              data: [
                {
                  value: val,
                  itemStyle: {
                    normal: {
                      color: props.colorObj.series.dataColor.normal,
                      shadowBlur: 10,
                      shadowColor: props.colorObj.series.dataColor.shadowColor
                    }
                  }
                },
                {
                  value: 100 - val
                }
              ]
            }
          ]
        }
      },
      {
        immediate: true,
        deep: true
      }
    )

    return () => {
      const height = "200px"
      const width = "240px"

      return <div>
        <echart options={options} height={height} width={width} />
      </div>
    }
  }
})

