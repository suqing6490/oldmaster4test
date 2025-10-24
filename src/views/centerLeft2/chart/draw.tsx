import { defineComponent, watch, shallowReactive, ref } from 'vue';
import Echart from '@/components/echartCanvas/index';

// 玫瑰图数据
const pieData = [
  { value: 0, name: '助餐' },
  { value: 0, name: '运动' },
  { value: 0, name: '商品' },
  { value: 0, name: '医疗' },
  { value: 0, name: '服务' },
  { value: 0, name: '其他' },
];

const PropsType = {
  cdata: {
    type: Array,
    require: true
  }
} as const

export default defineComponent({
  components: { Echart },
  props: PropsType,
  setup(props) {
    let options = shallowReactive({} as any);

    watch(
      () => props.cdata,
      (val: any) => {
        options = {
          color: [
            '#37a2da',
            '#32c5e9',
            '#9fe6b8',
            '#ffdb5c',
            '#ff9f7f',
            '#fb7293',
            '#e7bcf3',
            '#8378ea'
          ],
          tooltip: {
            trigger: 'item',
            formatter: '{a} <br/>{b} : {c} ({d}%)'
          },
          toolbox: {
            show: true
          },
          calculable: true,
          legend: {
            orient: 'horizontal',
            icon: 'circle',
            bottom: 0,
            x: 'center',
            data: val.map(item => item.name),
            textStyle: {
              color: '#fff'
            }
          },
          series: [
            {
              name: '通过率统计',
              type: 'pie',
              radius: [20, 100],
              roseType: 'area',
              center: ['50%', '50%'],
              itemStyle: {
                borderRadius: 5
              },
              label: {
                show: true,
                color: "#fff",
              },
              emphasis: {
                label: {
                  show: false
                }
              },
              data: val
            }
          ]
        }
      },
      {
        immediate: true,
        deep: true
      }
    )

    return () => (
      <div style="width: 500px; height: 400px; background: rgba(0,0,0,0.2);">
        <Echart
          height="100%"
          width="100%"
          options={options}
        />
      </div>
    );
  }
});

