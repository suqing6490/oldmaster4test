import { defineComponent, reactive, onMounted } from 'vue'
import Draw from './draw'
import axios from 'axios'

export default defineComponent({
  components: {
    Draw
  },
  setup() {
    const cdata = reactive({
      category: [
        "北京",
        "上海",
        "广东",
        "四川",
        "山东",
        "江苏"
      ],
      barData: [], // age_60below
      lineData: [], // age_70_80
      rateData: []
    })

    // methods
    const setData = () => {
      cdata.rateData = [];
      for (let i = 0; i < cdata.barData.length; i++) {
        const rate = cdata.barData[i] / (cdata.lineData[i] || 1);
        cdata.rateData.push(rate.toFixed(2));
      }
    }

    // 生命周期
    onMounted(async () => {
      try {
        const res = await axios.get('/api/bigscreen/provinceAgeStat');
        console.log('provinceAgeStat接口返回:', res);
        const provinceAges = (res.data && res.data.data) ? res.data.data : (Array.isArray(res.data) ? res.data : []);
        console.log('解析后的provinceAges:', provinceAges);
        // 蓝色柱状：age_60_below
        cdata.barData = cdata.category.map(p => {
          const found = provinceAges.find(d => d.province === p);
          return found ? found.age_60_below : 0;
        });
        // 紫色柱状：age_70_80
        cdata.lineData = cdata.category.map(p => {
          const found = provinceAges.find(d => d.province === p);
          return found ? found.age_70_80 : 0;
        });
        // 折线：比值
        cdata.rateData = cdata.category.map((p, i) => {
          const found = provinceAges.find(d => d.province === p);
          if (found && found.age_70_80) {
            return (found.age_60_below / found.age_70_80).toFixed(2);
          }
          return '0.00';
        });
      } catch (e) {
        // MOCK数据，接口失败时自动填充
        const mockData = [
          { province: "北京", age_60_below: 120, age_70_80: 80 },
          { province: "上海", age_60_below: 110, age_70_80: 90 },
          { province: "广东", age_60_below: 150, age_70_80: 100 },
          { province: "四川", age_60_below: 130, age_70_80: 70 },
          { province: "山东", age_60_below: 140, age_70_80: 95 },
          { province: "江苏", age_60_below: 125, age_70_80: 85 },
        ];
        cdata.barData = cdata.category.map(p => {
          const found = mockData.find(d => d.province === p);
          return found ? found.age_60_below : 0;
        });
        cdata.lineData = cdata.category.map(p => {
          const found = mockData.find(d => d.province === p);
          return found ? found.age_70_80 : 0;
        });
        cdata.rateData = cdata.category.map((p, i) => {
          const found = mockData.find(d => d.province === p);
          if (found && found.age_70_80) {
            return (found.age_60_below / found.age_70_80).toFixed(2);
          }
          return '0.00';
        });
      }
    })

    return () => {
      return <div>
        <Draw cdata={cdata} />
      </div>
    }
  }
})