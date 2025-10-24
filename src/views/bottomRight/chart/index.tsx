import { defineComponent, reactive, onMounted, ref } from 'vue';
import Draw from './draw'

export default defineComponent({
  components: {
    Draw
  },
  setup() {
    const cdata = reactive({
      year: null,
      weekCategory: [],
      radarData: [],
      radarDataAvg: [],
      maxData: 12000,
      weekMaxData: [],
      weekLineData: []
    })

    // 获取我的指标数据
    const fetchMyIndicators = async () => {
      try {
        console.log('开始获取我的指标数据...')
        const res = await fetch('http://localhost:8080/api/bigscreen/myIndicators')
        const result = await res.json()
        console.log('我的指标数据API返回:', result)
        
        if (result.code === 200 && result.data) {
          const data = result.data
          console.log('获取到的我的指标数据:', data)
          
          // 更新雷达图数据
          const myAttitudeScore = data.myAttitudeScore || 0
          const myReviewScore = data.myReviewScore || 0
          const myMedicalScore = data.myMedicalScore || 0
          const myNurseScore = data.myNurseScore || 0
          
          // 更新平均指标数据
          const attitudeScore = data.attitudeScore || 0
          const reviewScore = data.reviewScore || 0
          const medicalScore = data.medicalScore || 0
          const nurseScore = data.nurseScore || 0
          
          // 更新7天工单数据
          const weekOrderData = data.weekOrderData || {}
          const day1 = weekOrderData.day1 || 0
          const day2 = weekOrderData.day2 || 0
          const day3 = weekOrderData.day3 || 0
          const day4 = weekOrderData.day4 || 0
          const day5 = weekOrderData.day5 || 0
          const day6 = weekOrderData.day6 || 0
          const day7 = weekOrderData.day7 || 0
          
          // 更新我的指标数据（雷达图的第一个数据系列）
          if (cdata.radarData.length > 0) {
            cdata.radarData[6] = [myAttitudeScore, myNurseScore, myMedicalScore, myReviewScore]
            console.log('更新我的指标雷达数据:', cdata.radarData[6])
          }
          
          // 更新平均指标数据（雷达图的第二个数据系列）
          if (cdata.radarDataAvg.length > 0) {
            cdata.radarDataAvg[6] = [attitudeScore, nurseScore, medicalScore, reviewScore]
            console.log('更新平均指标雷达数据:', cdata.radarDataAvg[6])
          }
          
          // 更新7天工单数据（折线图数据）
          if (cdata.weekLineData.length >= 7) {
            cdata.weekLineData[0] = day1
            cdata.weekLineData[1] = day2
            cdata.weekLineData[2] = day3
            cdata.weekLineData[3] = day4
            cdata.weekLineData[4] = day5
            cdata.weekLineData[5] = day6
            cdata.weekLineData[6] = day7
            console.log('更新7天工单数据:', cdata.weekLineData)
          }
        } else {
          console.log('API返回数据格式不正确:', result)
        }
      } catch (error) {
        console.error('获取我的指标数据失败:', error)
      }
    }

    // methods
    const setData = () => {
      // 清空轮询数据
      cdata.weekCategory = [];
      cdata.weekMaxData = [];
      cdata.weekLineData = [];
      cdata.radarData = [];
      cdata.radarDataAvg = [];

      const dateBase = new Date();
      cdata.year = dateBase.getFullYear();
      // 周数据
      for (let i = 0; i < 7; i++) {
        // 日期
        const date = new Date();
        cdata.weekCategory.unshift([date.getMonth() + 1, date.getDate() - i].join("/"));

        // 折线图数据
        cdata.weekMaxData.push(cdata.maxData);
        const distance = Math.round(Math.random() * 11000 + 500);
        cdata.weekLineData.push(distance);

        // 雷达图数据 - 初始化为默认值，稍后从API更新
        const averageSpeed = +(Math.random() * 5 + 3).toFixed(3);
        const maxSpeed = averageSpeed + +(Math.random() * 3).toFixed(2);
        const hour = +(distance / 1000 / averageSpeed).toFixed(1);
        const radarDayData = [distance, averageSpeed, maxSpeed, hour];
        cdata.radarData.unshift(radarDayData);

        // 平均指标 - 初始化为默认值，稍后从API更新
        const distanceAvg = Math.round(Math.random() * 8000 + 4000);
        const averageSpeedAvg = +(Math.random() * 4 + 4).toFixed(3);
        const maxSpeedAvg = averageSpeedAvg + +(Math.random() * 2).toFixed(2);
        const hourAvg = +(distance / 1000 / averageSpeed).toFixed(1);
        const radarDayDataAvg = [
          distanceAvg,
          averageSpeedAvg,
          maxSpeedAvg,
          hourAvg
        ];
        cdata.radarDataAvg.unshift(radarDayDataAvg);
      }

      // 获取我的指标数据
      fetchMyIndicators()
    }

    // 生命周期
    onMounted(() => {
      // 只执行一次数据初始化，不再定时刷新
      setData()
    })

    return () => {
      return <div>
        <Draw cdata={cdata} />
      </div>
    }
  }
})