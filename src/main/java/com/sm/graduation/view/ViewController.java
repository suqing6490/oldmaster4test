package com.sm.graduation.view;


import com.sm.graduation.accident.pojo.AccidentRecord;
import com.sm.graduation.accident.service.AccidentRecordService;
import com.sm.graduation.admin.pojo.AdminInfo;
import com.sm.graduation.admin.service.AdminInfoService;
import com.sm.graduation.checkin.pojo.CheckIn;
import com.sm.graduation.checkin.service.CheckInService;
import com.sm.graduation.dormitory.pojo.DormitoryAllocation;
import com.sm.graduation.dormitory.service.DormitoryAllocationService;
import com.sm.graduation.food.pojo.MonthlyCatering;
import com.sm.graduation.food.service.MonthlyCateringService;
import com.sm.graduation.health.pojo.HealthRecords;
import com.sm.graduation.health.service.HealthRecordsService;
import com.sm.graduation.high.pojo.HighRisk;
import com.sm.graduation.high.service.HighRiskService;
import com.sm.graduation.medication.pojo.Medication;
import com.sm.graduation.medication.service.MedicationService;
import com.sm.graduation.nurse.pojo.Nursing;
import com.sm.graduation.nurse.service.NursingService;
import com.sm.graduation.older.pojo.OlderInfo;
import com.sm.graduation.older.service.OlderInfoService;
import com.sm.graduation.out.pojo.GoOut;
import com.sm.graduation.out.service.GoOutService;
import com.sm.graduation.usr.pojo.UsrInfo;
import com.sm.graduation.usr.service.UsrInfoService;
import com.sm.graduation.visitor.pojo.Visitor;
import com.sm.graduation.visitor.service.VisitorService;
import com.sm.graduation.intervention.pojo.HealthIntervention;
import com.sm.graduation.intervention.service.HealthInterventionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.alibaba.fastjson.JSONObject;
import java.sql.*;
import java.util.*;

/** 试图跳转 */

@Controller
@RequestMapping("/view")
public class ViewController {

    @Autowired
    private AdminInfoService adminInfoService;

    @Autowired
    private UsrInfoService usrInfoService;

    @Autowired
    private HealthRecordsService healthRecordsService;

    @Autowired
    private HighRiskService highRiskService;

    @Autowired
    private MedicationService medicationService;

    @Autowired
    private MonthlyCateringService monthlyCateringService;

    @Autowired
    private GoOutService goOutService;

    @Autowired
    private OlderInfoService olderInfoService;

    @Autowired
    private DormitoryAllocationService dormitoryAllocationService;

    @Autowired
    private AccidentRecordService accidentRecordService;

    @Autowired
    private VisitorService visitorService;

    @Autowired
    private CheckInService checkInService;

    @Autowired
    private NursingService nursingService;

    @Autowired
    private HealthInterventionService healthInterventionService;

    /** 首页跳转 **/
    @GetMapping("/welcome")
    public String welcome() {
        return "page/welcome";
    }

    @GetMapping("/welcome1")
    public String welcome1() {
        return "page/welcome1";
    }

    /** admin --- list */
    @GetMapping("/adminList")
    public String adminList() {
        return "page/adminList";
    }

    /** user --- list */
    @GetMapping("/usrList")
    public String userList(){
        return "page/usrList";
    }

    /** 健康档案 */
    @GetMapping("/healthRisk")
    public String healthRisk(){
        return "page/healthRisk";
    }


    /** 病历存档 */
    @GetMapping("/highRisk")
    public String heightRisk(){
        return "page/highRisk";
    }

    /** 药品管理 */
    @GetMapping("/medication")
    public String medication(){
        return "page/medication";
    }

    /** 每月餐饮 */
    @GetMapping("/catering")
    public String catering(){
        return "page/catering";
    }

    /** 外出报备 */
    @GetMapping("/goOut")
    public String goOut(){
        return "page/goOut";
    }

    @GetMapping("/goOutUsr")
    public String goOutUsr(){
        return "page/goOut-usr";
    }

    /** 申请外出 */
    @GetMapping("/applyGoOut")
    public String applyGoOut(){
        return "page/applyGoOut";
    }

    /** 入住登记 */
    @GetMapping("/register")
    public String register(){
        return "page/register";
    }

    /** 寝室分配 */
    @GetMapping("/dormitory")
    public String dormitory(){
        return "page/dormitory";
    }

    /** 事故记录 */
    @GetMapping("/accident")
    public String accident(){
        return "page/accident";
    }

    /** 访客 */
    @GetMapping("/visitor")
    public String visitor(){
        return "page/visitor";
    }

    /** 入住登记 */
    @GetMapping("/checkIn")
    public String checkIn(){
        return "page/checkIn";
    }

    /** 护理 */
    @GetMapping("/nursing")
    public String nursing(){
        return "page/nursing";
    }


    /** 健康干预方案 */
    @GetMapping("/intervention")
    public String intervention(){
        return "page/intervention";
    }

    /** 用户健康干预方案 */
    @GetMapping("/interventionUsr")
    public String interventionUsr(){
        return "page/interventionUsr";
    }



    //===============跳转模块： 添加功能===================


    /** 添 加 管 理 员 */
    @GetMapping("/addAdmin")
    public String addAdmin(){
        return "page/add/addAdmin";
    }

    /** 添 加 用 户 */
    @GetMapping("/addUsr")
    public String addUsr(){
        return "page/add/addUsr";
    }

    /** 添 加 健 康 档 案 */
    @GetMapping("/addHealth")
    public String addHealth(){
        return "page/add/addHealth";
    }

    /** 添 加 高 危 档 案 */
    @GetMapping("/addHigh")
    public String addHigh(){
        return "page/add/addHigh";
    }

    /** 添 加 药 品 */
    @GetMapping("/addMedication")
    public String addMedication(){
        return "page/add/addMedication";
    }

    /** 添 加 餐 饮 信 息 */
    @GetMapping("/addMon")
    public String addCatering(){
        return "page/add/addCatering";
    }

    /** 添 加 外 出 报 备 */
    @GetMapping("/addOut")
    public String addGoOut(){
        return "page/add/addOut";
    }

    @GetMapping("/addOlder")
    public String addOlder(){
        return "page/add/addOlder";
    }

    /** 添 加 寝 室 */
    @GetMapping("/addDorm")
    public String addDormitory(){
        return "page/add/addDormitory";
    }

    /** 添 加 事 故 记 录 */
    @GetMapping("/addAcc")
    public String addAccident(){
        return "page/add/addAccident";
    }

    /** 添 加 访 客 */
    @GetMapping("/addVis")
    public String addVisitor(){
        return "page/add/addVisitor";
    }

    @GetMapping("/addCheck")
    public String addCheck(){
        return "page/add/addCheckIn";
    }

    @GetMapping("/addNurs")
    public String addVis(){
        return "page/add/addNursing";
    }

    /** 添 加 健 康 干 预 方 案 */
    @GetMapping("/addIntervention")
    public String addIntervention(){
        return "page/add/addIntervention";
    }




    //================编辑功能==================

    /** 修 改 管 理 员 */
    @GetMapping("/modifyAdmin")
    public String modifyAdmin(@RequestParam(value = "adminId") long adminId,
                              Model model){
        AdminInfo adminInfo = adminInfoService.getById(adminId);
        model.addAttribute("adminInfo",adminInfo);
        return "page/modify/modifyAdmin";
    }

    @GetMapping("/modifyUsr")
    public String modifyUsr(@RequestParam(value = "usrId") long usrId,
                              Model model){
        UsrInfo usrInfo = usrInfoService.getById(usrId);
        model.addAttribute("usrInfo",usrInfo);
        return "page/modify/modifyUsr";
    }

    @GetMapping("/modifyHealth")
    public String modifyHealth(@RequestParam(value = "id") long id,
                            Model model){
        HealthRecords healthRecord = healthRecordsService.getById(id);
        model.addAttribute("healthRecord",healthRecord);
        return "page/modify/modifyHealth";
    }


    @GetMapping("/modifyHigh")
    public String modifyHigh(@RequestParam(value = "id") long id,
                               Model model){
        HighRisk highRisk = highRiskService.getById(id);
        model.addAttribute("highRisk",highRisk);
        return "page/modify/modifyHigh";
    }

    @GetMapping("/modifyMedication")
    public String modifyMedication(@RequestParam(value = "id") long id,
                             Model model){
        Medication medication = medicationService.getById(id);
        model.addAttribute("medication",medication);
        return "page/modify/modifyMedication";
    }


    @GetMapping("/modifyMon")
    public String modifyMon(@RequestParam(value = "id") long id,
                             Model model){
        MonthlyCatering monthlyCatering = monthlyCateringService.getById(id);
        model.addAttribute("monthlyCatering",monthlyCatering);
        return "page/modify/modifyCatering";
    }


    @GetMapping("/modifyOut")
    public String modifyOut(@RequestParam(value = "id") long id,
                            Model model){
        GoOut goOut = goOutService.getById(id);
        model.addAttribute("goOut",goOut);
        return "page/modify/modifyOut";
    }

    @GetMapping("/modifyOlder")
    public String modifyOlder(@RequestParam(value = "olderId") long olderId,
                              Model model){
        OlderInfo olderInfo = olderInfoService.getById(olderId);
        model.addAttribute("olderInfo",olderInfo);
        return "page/modify/modifyOlder";
    }



    @GetMapping("/modifyDorm")
    public String modifyDorm(@RequestParam(value = "id") long id,
                              Model model){
        DormitoryAllocation dormitoryAllocation = dormitoryAllocationService.getById(id);
        model.addAttribute("dormitoryAllocation",dormitoryAllocation);
        return "page/modify/modifyDormitory";
    }


    @GetMapping("/modifyAcc")
    public String modifyAcc(@RequestParam(value = "id") long id,
                             Model model){
        AccidentRecord accidentRecord = accidentRecordService.getById(id);
        model.addAttribute("accidentRecord",accidentRecord);
        return "page/modify/modifyAccident";
    }


    @GetMapping("/modifyVis")
    public String modifyVis(@RequestParam(value = "id") long id,
                             Model model){
        Visitor visitor = visitorService.getById(id);
        model.addAttribute("visitor",visitor);
        return "page/modify/modifyVisitor";
    }


    @GetMapping("/modifyCheck")
    public String modifyCheck(@RequestParam(value = "id") long id,
                             Model model){
        CheckIn checkIn = checkInService.getById(id);
        model.addAttribute("checkIn",checkIn);
        return "page/modify/modifyCheckIn";
    }


    @GetMapping("/modifyNurs")
    public String modifyNurs(@RequestParam(value = "id") long id,
                             Model model){
        Nursing nursing = nursingService.getById(id);
        model.addAttribute("nursing",nursing);
        return "page/modify/modifyNursing";
    }


    @GetMapping("/modifyIntervention")
    public String modifyIntervention(@RequestParam(value = "id") long id,
                                     Model model){
        HealthIntervention healthIntervention = healthInterventionService.getById(id);
        model.addAttribute("healthIntervention",healthIntervention);
        return "page/modify/modifyIntervention";
    }



    @GetMapping("/rootInfo")
    public String info() {
        return "page/rootInfo";
    }

    @GetMapping("/admin")
    public String admin() {
        return "page/admin";
    }

    @GetMapping("/usr")
    public String usr() {
        return "page/usr";
    }

    @GetMapping("/older")
    public String older() {
        return "page/older";
    }


    @GetMapping("/rootAltPwd")
    public String rootAltPwd() {
        return "page/modify/rootAltPwd";
    }

    @GetMapping("/adminAltPwd")
    public String adminAltPwd() {
        return "page/modify/adminAltPwd";
    }

    @GetMapping("/usrAltPwd")
    public String usrAltPwd() {
        return "page/modify/usrAltPwd";
    }




    /**
     * 智慧医养大屏数据接口（数据库版）
     */
    @GetMapping("/api/screen")
    @ResponseBody
    public String getBigScreenData2() throws Exception {
        // 连接数据库
        Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/smartdata?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai",
            "root", "123456");
        Statement stmt = conn.createStatement();
        JSONObject result = new JSONObject();

        // 1. 最新大屏主数据
        ResultSet rs = stmt.executeQuery("SELECT * FROM bigscreen_data ORDER BY update_time DESC LIMIT 1");
        if (rs.next()) {
            result.put("serviceCounts", Arrays.asList(
                rs.getInt("service1_count"), rs.getInt("service2_count"), rs.getInt("service3_count"),
                rs.getInt("service4_count"), rs.getInt("service5_count"), rs.getInt("service6_count")));
            result.put("serviceRatios", Arrays.asList(
                rs.getFloat("service1_ratio"), rs.getFloat("service2_ratio"), rs.getFloat("service3_ratio"),
                rs.getFloat("service4_ratio"), rs.getFloat("service5_ratio"), rs.getFloat("service6_ratio")));
            result.put("orderTotal", rs.getInt("order_total"));
            result.put("orderDaily", rs.getInt("order_daily"));
            result.put("orderDoing", rs.getInt("order_doing"));
            result.put("orderDone", rs.getInt("order_done"));
            result.put("outRate", rs.getFloat("out_rate"));
            result.put("sportRate", rs.getFloat("sport_rate"));
            result.put("inRate", rs.getFloat("in_rate"));
            result.put("attitudeScore", rs.getFloat("attitude_score"));
            result.put("reviewScore", rs.getFloat("review_score"));
            result.put("medicalScore", rs.getFloat("medical_score"));
            result.put("nurseScore", rs.getFloat("nurse_score"));
            result.put("myAttitudeScore", rs.getFloat("my_attitude_score"));
            result.put("myReviewScore", rs.getFloat("my_review_score"));
            result.put("myMedicalScore", rs.getFloat("my_medical_score"));
            result.put("myNurseScore", rs.getFloat("my_nurse_score"));
        }
        rs.close();

        // 2. 20条护工动态
        rs = stmt.executeQuery("SELECT * FROM nurse_dynamic ORDER BY dynamic_time DESC LIMIT 20");
        List<JSONObject> nurseList = new ArrayList<>();
        while (rs.next()) {
            JSONObject item = new JSONObject();
            item.put("time", rs.getString("dynamic_time"));
            item.put("name", rs.getString("nurse_name"));
            item.put("content", rs.getString("content"));
            nurseList.add(item);
        }
        result.put("nurseDynamic", nurseList);
        rs.close();

        // 3. 省份年龄分布
        rs = stmt.executeQuery("SELECT * FROM province_age_stat");
        List<JSONObject> provinceList = new ArrayList<>();
        while (rs.next()) {
            JSONObject item = new JSONObject();
            item.put("province", rs.getString("province"));
            item.put("age_60below", rs.getInt("age_60below"));
            item.put("age_60_70", rs.getInt("age_60_70"));
            item.put("age_70_80", rs.getInt("age_70_80"));
            item.put("age_80up", rs.getInt("age_80up"));
            item.put("ratio_60below", rs.getFloat("ratio_60below"));
            item.put("ratio_60_70", rs.getFloat("ratio_60_70"));
            item.put("ratio_70_80", rs.getFloat("ratio_70_80"));
            item.put("ratio_80up", rs.getFloat("ratio_80up"));
            provinceList.add(item);
        }
        result.put("provinceAges", provinceList);
        rs.close();

        // 4. 今日入住数量
        rs = stmt.executeQuery("SELECT count FROM in_count_daily WHERE day = CURDATE() LIMIT 1");
        if (rs.next()) {
            result.put("todayInCount", rs.getInt("count"));
        } else {
            result.put("todayInCount", 0);
        }
        rs.close();

        stmt.close();
        conn.close();
        return result.toJSONString();
    }

    @GetMapping("/appointmentRegister")
    public String appointmentRegister() {
        return "page/appointmentRegister";
    }

    @GetMapping("/appointmentRecord")
    public String appointmentRecord() {
        return "page/appointmentRecord";
    }

    /** 挂号处理 */
    @GetMapping("/appointmentHandle")
    public String appointmentHandle() {
        return "page/appointmentHandle";
    }

    /** 护工追踪 */
    @GetMapping("/page/nurseTrack")
    public String nurseTrackPage() {
        return "page/nurseTrack";
    }

}
