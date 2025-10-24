import pymysql
from apscheduler.schedulers.blocking import BlockingScheduler
import datetime
import random
import requests
from bs4 import BeautifulSoup
import re

def generate_and_save():
    print("[1] 连接数据库...")
    conn = pymysql.connect(host='localhost', user='root', password='123456', database='smartdata', charset='utf8')
    cursor = conn.cursor()

    print("[2] 生成服务商数据...")
    service_counts = [random.randint(80, 200) for _ in range(6)]
    total = sum(service_counts)
    service_ratios = [round(c/total, 4) for c in service_counts]

    print("[3] 插入工单数据...")
    order_total = 5000
    order_daily = 120
    order_doing = 30
    order_done = 90

    print("[4] 生成今日外出率、运动达标率、入住率...")
    out_rate = round(random.uniform(0.1, 0.3), 2)
    sport_rate = round(random.uniform(0.5, 0.9), 2)
    in_rate = round(random.uniform(0.7, 0.95), 2)

    print("[5] 生成服务分数...")
    attitude_score = round(random.uniform(4.0, 5.0), 2)
    review_score = round(random.uniform(4.0, 5.0), 2)
    medical_score = round(random.uniform(4.0, 5.0), 2)
    nurse_score = round(random.uniform(4.0, 5.0), 2)
    my_attitude_score = round(random.uniform(4.0, 5.0), 2)
    my_review_score = round(random.uniform(4.0, 5.0), 2)
    my_medical_score = round(random.uniform(4.0, 5.0), 2)
    my_nurse_score = round(random.uniform(4.0, 5.0), 2)

    print("[6] 插入bigscreen_data...")
    cursor.execute("DELETE FROM bigscreen_data")
    cursor.execute("""
        INSERT INTO bigscreen_data
        (update_time, service1_count, service2_count, service3_count, service4_count, service5_count, service6_count,
         service1_ratio, service2_ratio, service3_ratio, service4_ratio, service5_ratio, service6_ratio,
         order_total, order_daily, order_doing, order_done,
         out_rate, sport_rate, in_rate,
         attitude_score, review_score, medical_score, nurse_score,
         my_attitude_score, my_review_score, my_medical_score, my_nurse_score)
        VALUES (NOW(), %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s, %s)
    """, (*service_counts, *service_ratios, order_total, order_daily, order_doing, order_done,
          out_rate, sport_rate, in_rate,
          attitude_score, review_score, medical_score, nurse_score,
          my_attitude_score, my_review_score, my_medical_score, my_nurse_score))

    print("[7] 生成20条护工动态...")
    cursor.execute('DELETE FROM nurse_dynamic')
    for i in range(20):
        nurse_name = f"护工{i+1}"
        content = f"{nurse_name} 正在为老人{random.randint(1,100)}做健康检查"
        dynamic_time = (datetime.datetime.now() - datetime.timedelta(minutes=i*5)).strftime('%Y-%m-%d %H:%M:%S')
        cursor.execute("INSERT INTO nurse_dynamic (dynamic_time, nurse_name, content) VALUES (%s, %s, %s)", (dynamic_time, nurse_name, content))

    print("[8] 省份年龄分布（爬取/生成）...")
    cursor.execute('DELETE FROM province_age_stat')
    url = "https://www.stats.gov.cn/sj/zxfb/202302/t20230228_1918980.html"
    resp = requests.get(url)
    resp.encoding = 'utf-8'
    soup = BeautifulSoup(resp.text, 'html.parser')
    text = soup.get_text()
    provinces = ['北京', '上海', '广东', '四川', '山东', '江苏']
    for p in provinces:
        total = random.randint(1000, 5000)
        a60 = random.randint(100, 500)
        a60_70 = random.randint(200, 800)
        a70_80 = random.randint(200, 800)
        a80 = total - a60 - a60_70 - a70_80
        r60 = a60/total
        r60_70 = a60_70/total
        r70_80 = a70_80/total
        r80 = a80/total
        cursor.execute("INSERT INTO province_age_stat (province, age_60below, age_60_70, age_70_80, age_80up, ratio_60below, ratio_60_70, ratio_70_80, ratio_80up) VALUES (%s,%s,%s,%s,%s,%s,%s,%s,%s)", (p, a60, a60_70, a70_80, a80, r60, r60_70, r70_80, r80))

    print("[9] 插入本院每天入住数量...")
    today = datetime.date.today()
    cursor.execute("INSERT INTO in_count_daily (day, count) VALUES (%s, %s)", (today, random.randint(10, 30)))

    conn.commit()
    cursor.close()
    conn.close()
    print("[10] 大屏数据已写入数据库")

# 定时任务
scheduler = BlockingScheduler()
scheduler.add_job(generate_and_save, 'cron', hour=0, minute=0)
print("[定时任务已启动] 每天0点自动写入数据...")
scheduler.start() 