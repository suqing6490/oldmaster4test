package com.sm.graduation.root.controller;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sm.graduation.accident.pojo.AccidentRecord;
import com.sm.graduation.accident.service.AccidentRecordService;
import com.sm.graduation.admin.pojo.AdminInfo;
import com.sm.graduation.admin.service.AdminInfoService;
import com.sm.graduation.checkin.pojo.CheckIn;
import com.sm.graduation.checkin.service.CheckInService;
import com.sm.graduation.common.loginpojo.LoginPojo;
import com.sm.graduation.common.result.AjaxResult;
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
import org.springframework.web.bind.annotation.*;

import com.sm.graduation.root.pojo.RootInfo;
import com.sm.graduation.root.service.RootInfoService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.sm.graduation.common.result.AjaxResult.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

@SuppressWarnings("all")
@RestController
@RequestMapping("/root")
public class RootInfoController {

    @Autowired
    private RootInfoService rootInfoService;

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
    private com.sm.graduation.appointment.dao.AppointmentMapper appointmentMapper;

    private String olderName;



    private boolean login;
    /** 登录验证 */
    @RequestMapping("/loginIn")
    public AjaxResult loginIn(HttpServletRequest request, HttpSession session, String username,
                              LoginPojo loginPojo, RootInfo rootInfo,AdminInfo adminInfo, UsrInfo usrInfo){
        // 新增：调试信息，打印sessionId和验证码
        String inputCaptcha = loginPojo.getCaptcha();
        Object sessionCaptchaObj = request.getSession().getAttribute("captCode");
        String sessionCaptcha = sessionCaptchaObj == null ? null : sessionCaptchaObj.toString();
        String sessionId = request.getSession().getId();
        System.out.println("[DEBUG] sessionId=" + sessionId + ", 用户输入验证码=" + inputCaptcha + ", session中的验证码=" + sessionCaptcha);
        if (inputCaptcha != null && sessionCaptcha != null && inputCaptcha.equalsIgnoreCase(sessionCaptcha)) {
            // 超管登录
            if (0 == loginPojo.getPower()){
                rootInfo.setName(loginPojo.getUsername());
                rootInfo.setPwd(loginPojo.getPassword());
                RootInfo root = rootInfoService.sltName(rootInfo);
                if (root == null){
                    return AjaxResult.error("登录名不存在");
                }
                login = rootInfoService.loginIn(rootInfo);
                if (login) {
                    session.setAttribute("username",root.getNickName());
                    session.setAttribute("power",root.getPower());
                    session.setAttribute("root",root);
                    return AjaxResult.success(0,"登录成功");
                } else return AjaxResult.error("登录名或密码错误");
            }
            // 管理员登录
            if (1 == loginPojo.getPower()){
                AdminInfo admin = null;
                if (isPhone(loginPojo.getUsername())) {
                    admin = adminInfoService.sltByTelAndPwd(loginPojo.getUsername(), loginPojo.getPassword());
                } else {
                    adminInfo.setAdminLogin(loginPojo.getUsername());
                    adminInfo.setAdminPwd(loginPojo.getPassword());
                    admin = adminInfoService.sltName(adminInfo);
                }
                if (admin == null){
                    return AjaxResult.error("账号或手机号不存在");
                }
                boolean login = (isPhone(loginPojo.getUsername())) ? (admin != null) : adminInfoService.loginIn(adminInfo);
                if (login) {
                    session.setAttribute("username",admin.getAdminName());
                    session.setAttribute("power",admin.getPower());
                    session.setAttribute("admin",admin);
                    return AjaxResult.success(1,"登录成功");
                } else return AjaxResult.error("账号/手机号或密码错误");
            }
            // 用户登录
            if (2 == loginPojo.getPower()){
                UsrInfo usr = null;
                if (isPhone(loginPojo.getUsername())) {
                    usr = usrInfoService.sltByTelAndPwd(loginPojo.getUsername(), loginPojo.getPassword());
                    System.out.println("[DEBUG] 手机号登录查到的usr对象: " + usr);
                } else {
                    usrInfo.setUsrLogin(loginPojo.getUsername());
                    usrInfo.setUsrPwd(loginPojo.getPassword());
                    usr = usrInfoService.sltName(usrInfo);
                }
                if (usr == null){
                    return AjaxResult.error("账号或手机号不存在");
                }
                boolean login = (isPhone(loginPojo.getUsername())) ? (usr != null) : usrInfoService.loginIn(usrInfo);
                if (login) {
                    if (usr == null || usr.getUsrId() == null) {
                        return AjaxResult.error("用户信息异常，请联系管理员");
                    }
                    String olderName = usr.getOlderName();
                    HealthRecords older = healthRecordsService.older_dorm(olderName);
                    if (older != null) {
                        this.olderName = older.getName();
                        session.setAttribute("older", older);
                    } else {
                        this.olderName = olderName;
                        session.setAttribute("older", null);
                    }
                    session.setAttribute("username",usr.getUsrName());
                    session.setAttribute("power",usr.getUsrPwd());
                    session.setAttribute("usr",usr);
                    session.setAttribute("userId", usr.getUsrId());
                    return AjaxResult.success(2,"登录成功");
                } else return AjaxResult.error("账号/手机号或密码错误");
            }
        }
        // 新增：详细错误信息，便于调试
        return AjaxResult.error("验证码错误，输入：" + inputCaptcha + ", session中：" + sessionCaptcha + ", sessionId：" + sessionId);
    }

    // 判断是否手机号
    private boolean isPhone(String str) {
        return str != null && str.matches("^1[3-9]\\d{9}$");
    }

    /** admin  ---  List */
    @RequestMapping("/adminList")
    public AjaxResult adminList(@RequestParam(defaultValue = "1" , value = "page") Integer pageNum,
                                @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                                @RequestParam(defaultValue = ""  , value = "adminName") String user
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (user == null || user.equals("")) {
            map.put("user","");
            List<AdminInfo> admins = adminInfoService.listAll(map);
            PageInfo<AdminInfo> page = new PageInfo<>(admins);
            return successData(page.getTotal(), admins);
        }
        map.put("user",user);
        List<AdminInfo> admins = adminInfoService.listAll(map);
        PageInfo<AdminInfo> page = new PageInfo<>(admins);
        return successData(page.getTotal(), admins);
    }


    /** usr --- List */
    @RequestMapping("/userList")
    public AjaxResult userList(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                               @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                               @RequestParam(defaultValue = "" , value = "usrName") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<UsrInfo> usrInfos = usrInfoService.listAll(map);
            PageInfo<UsrInfo> page = new PageInfo<>(usrInfos);
            return successData(page.getTotal(), usrInfos);
        }
        map.put("usr",usr);
        List<UsrInfo> usrInfos = usrInfoService.listAll(map);
        PageInfo<UsrInfo> page = new PageInfo<>(usrInfos);
        return successData(page.getTotal(), usrInfos);
    }


    /** 健康档案 */
    @RequestMapping("/healthRisk")
    public AjaxResult healthRisk(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                                 @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                                 @RequestParam(defaultValue = "" , value = "olderName") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<HealthRecords> healthRecords = healthRecordsService.listAll(map);
            PageInfo<HealthRecords> page = new PageInfo<>(healthRecords);
            return successData(page.getTotal(), healthRecords);
        }
        map.put("usr",usr);
        List<HealthRecords> healthRecords = healthRecordsService.listAll(map);
        PageInfo<HealthRecords> page = new PageInfo<>(healthRecords);
        return successData(page.getTotal(), healthRecords);
    }


    /** 病历存档 */
    @RequestMapping("/highRisk")
    public AjaxResult highRisk(@RequestParam(defaultValue = "1",  value = "page") Integer pageNum,
                               @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                               @RequestParam(defaultValue = ""  , value = "olderName") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<HighRisk> highRisks = highRiskService.listAll(map);
            PageInfo<HighRisk> page = new PageInfo<>(highRisks);
            return successData(page.getTotal(), highRisks);
        }
        map.put("usr",usr);
        List<HighRisk> highRisks = highRiskService.listAll(map);
        PageInfo<HighRisk> page = new PageInfo<>(highRisks);
        return successData(page.getTotal(), highRisks);
    }


    /** 药品管理 */
    @RequestMapping("/medication")
    public AjaxResult medication(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                                 @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                                 @RequestParam(defaultValue = "" , value = "medication") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<Medication> medications = medicationService.listAll(map);
            PageInfo<Medication> page = new PageInfo<>(medications);
            return successData(page.getTotal(), medications);
        }
        map.put("usr",usr);
        List<Medication> medications = medicationService.listAll(map);
        PageInfo<Medication> page = new PageInfo<>(medications);
        return successData(page.getTotal(), medications);
    }


    /** 每月餐饮 */
    @RequestMapping("/catering")
    public AjaxResult catering(@RequestParam(defaultValue = "1",  value = "page") Integer pageNum,
                               @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                               @RequestParam(defaultValue = ""  , value = "monTime") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<MonthlyCatering> monthlyCaterings = monthlyCateringService.listAll(map);
            PageInfo<MonthlyCatering> page = new PageInfo<>(monthlyCaterings);
            return successData(page.getTotal(), monthlyCaterings);
        }
        map.put("usr",usr);
        List<MonthlyCatering> monthlyCaterings = monthlyCateringService.listAll(map);
        PageInfo<MonthlyCatering> page = new PageInfo<>(monthlyCaterings);
        return successData(page.getTotal(), monthlyCaterings);
    }


    /** 外出报备 */
    @RequestMapping("/goOut")
    public AjaxResult goOut(@RequestParam(defaultValue = "1",  value = "page") Integer pageNum,
                            @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                            @RequestParam(defaultValue = ""  , value = "olderName") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<GoOut> goOuts = goOutService.listAll(map);
            PageInfo<GoOut> page = new PageInfo<>(goOuts);
            return successData(page.getTotal(), goOuts);
        }
        map.put("usr",usr);
        List<GoOut> goOuts = goOutService.listAll(map);
        PageInfo<GoOut> page = new PageInfo<>(goOuts);
        return successData(page.getTotal(), goOuts);
    }

    @RequestMapping("/goOutUsr")
    public AjaxResult goOutUsr(@RequestParam(defaultValue = "1",  value = "page") Integer pageNum,
                               @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                               @RequestParam(defaultValue = ""  , value = "olderName") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("olderName",olderName);
            List<GoOut> goOuts = goOutService.go_listAll(map);
            PageInfo<GoOut> page = new PageInfo<>(goOuts);
            return successData(page.getTotal(), goOuts);
        }
        map.put("usr",usr);
        List<GoOut> goOuts = goOutService.listAll(map);
        PageInfo<GoOut> page = new PageInfo<>(goOuts);
        return successData(page.getTotal(), goOuts);
    }


    /** 入住登记 */
    @RequestMapping("/register")
    public AjaxResult register(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                               @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                               @RequestParam(defaultValue = ""  , value = "olderName") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<OlderInfo> olderInfos = olderInfoService.listAll(map);
            PageInfo<OlderInfo> page = new PageInfo<>(olderInfos);
            return successData(page.getTotal(), olderInfos);
        }
        map.put("usr",usr);
        List<OlderInfo> olderInfos = olderInfoService.listAll(map);
        PageInfo<OlderInfo> page = new PageInfo<>(olderInfos);
        return successData(page.getTotal(), olderInfos);
    }


    /** 寝室分配 */
    @RequestMapping("/dormitory")
    public AjaxResult dormitory(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                                @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                                @RequestParam(defaultValue = ""  , value = "dormitory") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<DormitoryAllocation> dormitoryAllocations = dormitoryAllocationService.listAll(map);
            PageInfo<DormitoryAllocation> page = new PageInfo<>(dormitoryAllocations);
            return successData(page.getTotal(), dormitoryAllocations);
        }
        map.put("usr",usr);
        List<DormitoryAllocation> dormitoryAllocations = dormitoryAllocationService.listAll(map);
        PageInfo<DormitoryAllocation> page = new PageInfo<>(dormitoryAllocations);
        return successData(page.getTotal(), dormitoryAllocations);
    }

    /** 事故记录 */
    @RequestMapping("/accident")
    public AjaxResult accident(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                               @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                               @RequestParam(defaultValue = ""  , value = "accTime") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<AccidentRecord> accidentRecords = accidentRecordService.listAll(map);
            PageInfo<AccidentRecord> page = new PageInfo<>(accidentRecords);
            return successData(page.getTotal(), accidentRecords);
        }
        map.put("usr",usr);
        List<AccidentRecord> accidentRecords = accidentRecordService.listAll(map);
        PageInfo<AccidentRecord> page = new PageInfo<>(accidentRecords);
        return successData(page.getTotal(), accidentRecords);
    }

    /** 访客记录 */
    @RequestMapping("/visitor")
    public AjaxResult visitor(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                              @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                              @RequestParam(defaultValue = ""  , value = "name") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<Visitor> visitors = visitorService.listAll(map);
            PageInfo<Visitor> page = new PageInfo<>(visitors);
            return successData(page.getTotal(), visitors);
        }
        map.put("usr",usr);
        List<Visitor> visitors = visitorService.listAll(map);
        PageInfo<Visitor> page = new PageInfo<>(visitors);
        return successData(page.getTotal(), visitors);
    }
    /** 入住费用 */
    @RequestMapping("/checkIn")
    public AjaxResult checkIn(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                              @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                              @RequestParam(defaultValue = ""  , value = "year") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<CheckIn> checkIns = checkInService.listAll(map);
            PageInfo<CheckIn> page = new PageInfo<>(checkIns);
            return successData(page.getTotal(), checkIns);
        }
        map.put("usr",usr);
        List<CheckIn> checkIns = checkInService.listAll(map);
        PageInfo<CheckIn> page = new PageInfo<>(checkIns);
        return successData(page.getTotal(), checkIns);
    }
    /** 护理费用 */
    @RequestMapping("/nursing")
    public AjaxResult nursing(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                              @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                              @RequestParam(defaultValue = ""  , value = "nurseRank") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<Nursing> nursings = nursingService.listAll(map);
            PageInfo<Nursing> page = new PageInfo<>(nursings);
            return successData(page.getTotal(), nursings);
        }
        map.put("usr",usr);
        List<Nursing> nursings = nursingService.listAll(map);
        PageInfo<Nursing> page = new PageInfo<>(nursings);
        return successData(page.getTotal(), nursings);
    }

    /** 健康干预方案 */
    @RequestMapping("/intervention")
    public AjaxResult intervention(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                                   @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                                   @RequestParam(defaultValue = ""  , value = "name") String name
    ){
        PageHelper.startPage(pageNum,pageSize);
        List<HealthIntervention> interventions = healthInterventionService.getAll();
        PageInfo<HealthIntervention> page = new PageInfo<>(interventions);
        return successData(page.getTotal(), interventions);
    }


    //==============添加功能=================

    /** 添加管理员 */
    @RequestMapping("/addAdmin")
    public AjaxResult addAmin(AdminInfo adminInfo){
        int insert = adminInfoService.insert(adminInfo);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }

    /** 添加用户 */
    @RequestMapping("/addUsr")
    public AjaxResult addUsr(UsrInfo usrInfo){
        UsrInfo results = usrInfoService.sltName(usrInfo);
        if (results != null){
            return error("添加失败,登录名已被注册");
        }
        int insert = usrInfoService.insert(usrInfo);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }


    @RequestMapping("/addHealth")
    public AjaxResult addHealth(HealthRecords healthRecords){
        System.out.println(healthRecords);
        int insert = healthRecordsService.insert(healthRecords);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }

    @RequestMapping("/addHigh")

    public AjaxResult addHigh(HighRisk highRisk, @RequestParam(required = false) Long appointmentId){
        if (highRisk.getId() == null && appointmentId != null) {
            highRisk.setId(appointmentId);
        }
        System.out.println(highRisk);
        int insert = highRiskService.insert(highRisk);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }

    @RequestMapping("/addMedication")
    public AjaxResult addMedication(Medication medication){
        System.out.println(medication);
        int insert = medicationService.insert(medication);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }


    @RequestMapping("/addMon")
    public AjaxResult addMon(MonthlyCatering monthlyCatering){
        System.out.println(monthlyCatering);
        int insert = monthlyCateringService.insert(monthlyCatering);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }


    @RequestMapping("/addOut")
    public AjaxResult addOut(GoOut goOut){
        System.out.println(goOut);
        int insert = goOutService.insert(goOut);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }


    @RequestMapping("/addOlder")
    public AjaxResult addOlder(OlderInfo olderInfo){
        System.out.println(olderInfo);
        int insert = olderInfoService.insert(olderInfo);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }


    @RequestMapping("/addDorm")
    public AjaxResult addDorm(DormitoryAllocation dormitoryAllocation){
        System.out.println(dormitoryAllocation);
        int insert = dormitoryAllocationService.insert(dormitoryAllocation);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }

    @RequestMapping("/addAcc")
    public AjaxResult addAcc(AccidentRecord accidentRecord){
        System.out.println(accidentRecord);
        int insert = accidentRecordService.insert(accidentRecord);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }

    @RequestMapping("/addVis")
    public AjaxResult addVis(Visitor visitor){
        System.out.println(visitor);
        int insert = visitorService.insert(visitor);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }

    @RequestMapping("/addCheck")
    public AjaxResult addCheck(CheckIn checkIn){
        System.out.println(checkIn);
        int insert = checkInService.insert(checkIn);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }

    @RequestMapping("/addNurs")
    public AjaxResult addNurs(Nursing nursing){
        System.out.println(nursing);
        int insert = nursingService.insert(nursing);
        if (1 == insert){
            return success("添加成功");
        }
        return error("添加失败");
    }

    @RequestMapping("/addIntervention")
    public AjaxResult addIntervention(HealthIntervention healthIntervention){
        System.out.println(healthIntervention);
        boolean result = healthInterventionService.add(healthIntervention);
        if (result){
            return success("添加成功");
        }
        return error("添加失败");
    }

    @RequestMapping("/generateIntervention")
    public AjaxResult generateIntervention(@RequestParam(value = "name") String name){
        HealthIntervention intervention = healthInterventionService.generateInterventionPlan(name);
        if (intervention != null){
            boolean result = healthInterventionService.add(intervention);
            if (result){
                return success("自动生成干预方案成功");
            }
        }
        return error("生成干预方案失败，请检查该老人是否有健康档案");
    }



    //==============修改功能=================

    /** 修改管理员 */
    @RequestMapping("/modifyAdmin")
    public AjaxResult modifyAmin(AdminInfo adminInfo){
        int update = adminInfoService.update(adminInfo);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyUsr")
    public AjaxResult modifyUsr(UsrInfo usrInfo){
        int update = usrInfoService.update(usrInfo);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyHealth")
    public AjaxResult modifyHealth(HealthRecords healthRecords){
        System.out.println(healthRecords);
        int update = healthRecordsService.update(healthRecords);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }


    @RequestMapping("/modifyHigh")
    public AjaxResult modifyHigh(HighRisk highRisk){
        System.out.println(highRisk);
        int update = highRiskService.update(highRisk);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }


    @RequestMapping("/modifyMedication")
    public AjaxResult modifyMedication(Medication medication){
        System.out.println(medication);
        int update = medicationService.update(medication);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyMon")
    public AjaxResult modifyMon(MonthlyCatering monthlyCatering){
        System.out.println(monthlyCatering);
        int update = monthlyCateringService.update(monthlyCatering);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyOut")
    public AjaxResult modifyOut(GoOut goOut){
        System.out.println(goOut);
        int update = goOutService.update(goOut);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyOlder")
    public AjaxResult modifyOlder(OlderInfo olderInfo){
        int update = olderInfoService.update(olderInfo);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyDorm")
    public AjaxResult modifyDorm(DormitoryAllocation dormitoryAllocation){
        int update = dormitoryAllocationService.update(dormitoryAllocation);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyAcc")
    public AjaxResult modifyAcc(AccidentRecord accidentRecord){
        int update = accidentRecordService.update(accidentRecord);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyVis")
    public AjaxResult modifyVis(Visitor visitor){
        int update = visitorService.update(visitor);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyCheck")
    public AjaxResult modifyCheck(CheckIn checkIn){
        int update = checkInService.update(checkIn);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }

    @RequestMapping("/modifyNurs")
    public AjaxResult modifyNurs(Nursing nursing){
        int update = nursingService.update(nursing);
        if (1 == update){
            return success("修改成功");
        }
        return error("修改失败");
    }


    @RequestMapping("/modifyIntervention")
    public AjaxResult modifyIntervention(HealthIntervention healthIntervention){
        System.out.println(healthIntervention);
        boolean result = healthInterventionService.update(healthIntervention);
        if (result){
            return success("修改成功");
        }
        return error("修改失败");
    }



    //==============删除功能=================


    /** 删除管理员 */
    @RequestMapping("/delAdmin")
    public AjaxResult delAdmin(Integer adminId){
        adminInfoService.delAdmin(adminId);
        return success("删除成功");
    }
    /** 批量删除管理员 */
    @RequestMapping("/batchDelAdmin")
    public AjaxResult batchDel(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    adminInfoService.delAdmin(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }

    /** 删除用户 */
    @RequestMapping("/delUsr")
    public AjaxResult delUsr(Integer usrId){
        usrInfoService.delete(usrId);
        return success("删除成功");
    }
    /** 批量删除用户 */
    @RequestMapping("/batchDelUsr")
    public AjaxResult batchDelUsr(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    usrInfoService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }


    @RequestMapping("/delHealth")
    public AjaxResult delHealth(Integer id){
        healthRecordsService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelHealth")
    public AjaxResult batchDelHealth(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    healthRecordsService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }

    @RequestMapping("/delHigh")
    public AjaxResult delHigh(Integer id){
        highRiskService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelHigh")
    public AjaxResult batchDelHigh(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    highRiskService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }

    @RequestMapping("/delMedication")
    public AjaxResult delMedication(Integer id){
        medicationService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelMedication")
    public AjaxResult batchDelMedication(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    medicationService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }


    @RequestMapping("/delMon")
    public AjaxResult delMon(Integer id){
        monthlyCateringService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelMon")
    public AjaxResult batchDelMon(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    monthlyCateringService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }

    @RequestMapping("/delOut")
    public AjaxResult delOut(Integer id){
        goOutService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelOut")
    public AjaxResult batchDelOut(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    goOutService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }


    @RequestMapping("/delOlder")
    public AjaxResult delOlder(@RequestParam(value = "olderId") Integer id){
        olderInfoService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelOlder")
    public AjaxResult batchDelOlder(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    olderInfoService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }

    @RequestMapping("/delDorm")
    public AjaxResult delDorm(@RequestParam(value = "id") Integer id){
        dormitoryAllocationService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelDorm")
    public AjaxResult batchDelDorm(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    dormitoryAllocationService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }


    @RequestMapping("/delAcc")
    public AjaxResult delAcc(@RequestParam(value = "id") Integer id){
        accidentRecordService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelAcc")
    public AjaxResult batchDelAcc(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    accidentRecordService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }


    @RequestMapping("/delVis")
    public AjaxResult delVis(@RequestParam(value = "id") Integer id){
        visitorService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelVis")
    public AjaxResult batchDelVis(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    visitorService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }

    @RequestMapping("/delCheck")
    public AjaxResult delCheck(@RequestParam(value = "id") Integer id){
        checkInService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelCheck")
    public AjaxResult batchDelCheck(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    checkInService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }

    @RequestMapping("/delNurs")
    public AjaxResult delNurs(@RequestParam(value = "id") Integer id){
        nursingService.delete(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelNurs")
    public AjaxResult batchDelNurs(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    nursingService.delete(Integer.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }

    @RequestMapping("/delIntervention")
    public AjaxResult delIntervention(@RequestParam(value = "id") Long id){
        healthInterventionService.deleteById(id);
        return success("删除成功");
    }

    @RequestMapping("/batchDelIntervention")
    public AjaxResult batchDelIntervention(String listStr){
        if (null != listStr && !"".equals(listStr)){
            String[] ids = listStr.split(",");
            for (String id:ids) {
                if (null != id && !"".equals(id)) {
                    System.out.println(id);
                    healthInterventionService.deleteById(Long.valueOf(id));
                }
            }
        }
        return success("删除成功");
    }

    /** 用户查看个人健康干预方案 */
    @RequestMapping("/interventionUsr")
    public AjaxResult interventionUsr(HttpServletRequest request){
        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");

        if (username == null) {
            return error("用户未登录");
        }

        // 从session中直接获取用户对象（登录时已存储）
        UsrInfo usrInfo = (UsrInfo) session.getAttribute("usr");
        if (usrInfo == null) {
            return error("用户信息不存在");
        }

        // 获取用户对应的老人姓名
        String olderName = usrInfo.getOlderName();
        if (olderName == null || olderName.trim().isEmpty()) {
            return error("未关联老人信息");
        }

        // 根据老人姓名查询健康干预方案
        HealthIntervention intervention = healthInterventionService.getByName(olderName);
        if (intervention != null) {
            return successData(1, intervention);
        }
        return successData(0, null);
    }



    /** root 修改密码 */
    @RequestMapping("/altPwd")
    public AjaxResult altPwd(String pwd,String rpwd) {
        if(!pwd.equals(rpwd)) return error( "两次密码不一致");

        if (pwd != null && !pwd.equals("")) {
            int i = rootInfoService.altPwd(pwd);
            if (i != 0) {
                return success(0, "修改成功");
            }
        }
        return error("密码不允许为空");
    }

    @RequestMapping("/adminAltPwd")
    public AjaxResult adminAltPwd(String pwd,String rpwd,Map map,HttpServletRequest request) {
        if(!pwd.equals(rpwd)) return error( "两次密码不一致");

        if (pwd != null && !pwd.equals("")) {
            AdminInfo admin= (AdminInfo) request.getSession().getAttribute("admin");
            Long id = admin.getAdminId();
            map.put("pwd",pwd);
            map.put("id",id);
            int i = adminInfoService.altPwd(map);
            if (i != 0) {
                return success(0, "修改成功");
            }
        }
        return error("密码不允许为空");
    }

    @RequestMapping("/usrAltPwd")
    public AjaxResult usrAltPwd(String pwd,String rpwd,Map map,HttpServletRequest request) {
        if(!pwd.equals(rpwd)) return error( "两次密码不一致");

        if (pwd != null && !pwd.equals("")) {
            UsrInfo usr = (UsrInfo) request.getSession().getAttribute("usr");
            Long id = usr.getUsrId();
            map.put("pwd",pwd);
            map.put("id",id);
            int i = usrInfoService.altPwd(map);
            if (i != 0) {
                return success(0, "修改成功");
            }
        }
        return error("密码不允许为空");
    }


    @GetMapping("/api/doctor/list")
    public AjaxResult doctorList() {
        List<AdminInfo> doctors = adminInfoService.listDoctors();
        return AjaxResult.successData(doctors.size(), doctors);
    }

    @PostMapping("/api/ai/diagnosis")
    public AjaxResult aiDiagnosis(@RequestBody Map<String, Object> req) {
        List<String> diseases = (List<String>) req.get("diseases");
        List<String> symptoms = (List<String>) req.get("symptoms");
        String mobility = (String) req.get("mobility");
        String desc = (String) req.get("desc");

        Map<String, Object> result = new HashMap<>();
        // 1. 挂号建议
        if (symptoms != null && symptoms.contains("咳嗽")) {
            result.put("registerAdvice", "建议挂号呼吸内科，优先选择呼吸道疾病医生。");
        } else if (diseases != null && diseases.contains("高血压")) {
            result.put("registerAdvice", "建议挂号心血管内科，优先选择高血压/冠心病医生。");
        } else if (symptoms != null && symptoms.contains("胸闷")) {
            result.put("registerAdvice", "建议挂号心血管内科，优先选择心血管医生。");
        } else if (diseases != null && diseases.contains("糖尿病")) {
            result.put("registerAdvice", "建议挂号内分泌科，优先选择糖尿病医生。");
        } else {
            result.put("registerAdvice", "建议线下就医。");
        }
        // 2. 病症初步诊断
        if (symptoms != null && symptoms.contains("发热")) {
            result.put("diagnosis", "初步判断为感染性疾病，伴有发热症状。");
        } else if (symptoms != null && symptoms.contains("胸闷")) {
            result.put("diagnosis", "初步判断为心肺功能异常，建议进一步检查。");
        } else if (diseases != null && diseases.contains("糖尿病")) {
            result.put("diagnosis", "有糖尿病史，需警惕并发症。");
        } else if (symptoms != null && symptoms.contains("头痛")) {
            result.put("diagnosis", "初步判断为神经性头痛，建议多休息。");
        } else {
            result.put("diagnosis", "建议结合临床进一步检查。");
        }
        // 3. 生活/用药建议
        List<String> lifeAdvice = new ArrayList<>();
        if (diseases != null && diseases.contains("高血压")) {
            lifeAdvice.add("注意低盐饮食，按时服用降压药。");
        }
        if (diseases != null && diseases.contains("糖尿病")) {
            lifeAdvice.add("控制饮食，定期监测血糖，按时服药。");
        }
        if ("完全依赖".equals(mobility)) {
            lifeAdvice.add("建议家属协助日常生活，定期康复训练。");
        }
        if (lifeAdvice.isEmpty()) {
            lifeAdvice.add("建议多饮水，注意休息，症状加重及时就医。");
        }
        result.put("lifeAdvice", lifeAdvice);

        return AjaxResult.successData(1, result);
    }

    /**
     * 添加病历档案（前端POST JSON到/root/api/medicalRecord/add，插入high_risk表）
     */
    @PostMapping("/api/medicalRecord/add")
    public AjaxResult addMedicalRecord(@RequestBody com.sm.graduation.high.pojo.HighRisk highRisk, @RequestParam(required = false) Long appointmentId) {
        if (highRisk.getId() == null && appointmentId != null) {
            highRisk.setId(appointmentId);
        }
        int insert = highRiskService.insert(highRisk);
        if (1 == insert){
            return AjaxResult.success("添加成功");
        }
        return AjaxResult.error("添加失败");
    }

    /** 病历档案 */
    @RequestMapping("/medicalRecord")
    public AjaxResult medicalRecord(@RequestParam(defaultValue = "1", value = "page") Integer pageNum,
                                    @RequestParam(defaultValue = "10", value = "limit") Integer pageSize,
                                    @RequestParam(defaultValue = "" , value = "olderName") String usr
    ){
        HashMap<String, Object> map = new HashMap<>();
        PageHelper.startPage(pageNum,pageSize);
        if (usr == null || usr.equals("")) {
            map.put("usr","");
            List<HighRisk> highRisks = highRiskService.listAll(map);
            PageInfo<HighRisk> page = new PageInfo<>(highRisks);
            return successData(page.getTotal(), highRisks);
        }
        map.put("usr",usr);
        List<HighRisk> highRisks = highRiskService.listAll(map);
        PageInfo<HighRisk> page = new PageInfo<>(highRisks);
        return successData(page.getTotal(), highRisks);
    }

    /**
     * 健康预警接口（只更新warning字段）
     */
    @PostMapping("/api/appointment/warning")
    public AjaxResult updateAppointmentWarning(@RequestParam Long id, @RequestParam String warning) {
        int res = appointmentMapper.updateWarning(id, warning);
        if (res == 1) {
            return AjaxResult.success("健康预警已更新");
        }
        return AjaxResult.error("更新失败");
    }

    @GetMapping("/api/medicalRecord/detail")
    public AjaxResult getMedicalRecordDetail(@RequestParam Long id) {
        HighRisk highRisk = highRiskService.getById(id);
        if (highRisk != null) {
            return AjaxResult.successData(1, highRisk);
        }
        return AjaxResult.error("未找到病历档案");
    }

    /**
     * 智能生成本月每日三餐推荐
     */
    @RequestMapping("/generateCateringPlan")
    public AjaxResult generateCateringPlan(HttpSession session) {
        // 1. 获取当前用户的老人姓名
        UsrInfo usr = (UsrInfo) session.getAttribute("usr");
        if (usr == null || usr.getOlderName() == null) {
            return AjaxResult.error("未找到用户信息，请重新登录");
        }
        String olderName = usr.getOlderName();

        // 2. 获取健康干预方案（饮食建议）
        HealthIntervention intervention = healthInterventionService.getByName(olderName);
        if (intervention == null) {
            // 若无干预方案，自动生成
            intervention = healthInterventionService.generateInterventionPlan(olderName);
        }
        String dietSuggestion = intervention != null ? intervention.getDietSuggestion() : "";

        // 3. 获取体检报告
        HealthRecords healthRecords = healthRecordsService.older_dorm(olderName);

        // 4. 获取所有菜品（先查全部，再按月份过滤）
        List<MonthlyCatering> allDishes = monthlyCateringService.listAll(new HashMap<>());
        System.out.println("菜品总数：" + allDishes.size());
        // 打印所有菜品的mon_time字段，便于调试
        for (MonthlyCatering dish : allDishes) {
            System.out.println("菜品mon_time: [" + dish.getMonTime() + "]");
        }
        String ymStr = java.time.YearMonth.now().toString(); // 2024-07
        // 增加调试输出，确保格式一致
        System.out.println("当前年月(ymStr): [" + ymStr + "]");
        for (MonthlyCatering dish : allDishes) {
            System.out.println("菜品mon_time: [" + dish.getMonTime() + "]");
        }
        // 修正过滤逻辑，去除前后空格，全部用"-"分隔
        List<MonthlyCatering> monthDishes = allDishes.stream()
                .filter(d -> d.getMonTime() != null && d.getMonTime().trim().replace("/", "-").equals(ymStr))
                .collect(java.util.stream.Collectors.toList());
        System.out.println("本月菜品数(修正后): " + monthDishes.size());
        if (monthDishes.isEmpty()) {
            System.out.println("[调试] 无本月菜品，当前年月: " + ymStr + ", 所有菜品mon_time: " + allDishes.stream().map(MonthlyCatering::getMonTime).collect(java.util.stream.Collectors.toList()));
            return AjaxResult.error("本月菜品库为空，请先录入菜品");
        }

        // 5. 智能推荐算法（健康建议+去重+轮换）
        List<String> keywords = new ArrayList<>();
        if (dietSuggestion != null) {
            if (dietSuggestion.contains("低盐")) keywords.add("蒸");
            if (dietSuggestion.contains("高蛋白")) keywords.add("蛋");
            if (dietSuggestion.contains("多蔬菜")) keywords.add("菜");
            if (dietSuggestion.contains("低脂")) keywords.add("粥");
            if (dietSuggestion.contains("控制糖")) keywords.add("豆腐");
        }
        if (healthRecords != null && healthRecords.getBloodSugar() != null && healthRecords.getBloodSugar() > 7.0) {
            keywords.add("豆腐");
        }
        // 构建三餐池，优先健康关键字
        List<String> breakfastPool = new ArrayList<>();
        List<String> lunchPool = new ArrayList<>();
        List<String> dinnerPool = new ArrayList<>();
        for (MonthlyCatering dish : monthDishes) {
            String name = dish.getMonName();
            if (name.contains("粥") || name.contains("蛋") || name.contains("奶") || name.contains("面包")) breakfastPool.add(name);
            if (name.contains("肉") || name.contains("鱼") || name.contains("豆腐") || name.contains("排骨") || name.contains("虾")) lunchPool.add(name);
            if (name.contains("菜") || name.contains("瓜") || name.contains("汤") || name.contains("沙拉")) dinnerPool.add(name);
        }
        // 关键字优先排序
        breakfastPool.sort((a, b) -> {
            for (String kw : keywords) {
                if (a.contains(kw) && !b.contains(kw)) return -1;
                if (!a.contains(kw) && b.contains(kw)) return 1;
            }
            return 0;
        });
        lunchPool.sort((a, b) -> {
            for (String kw : keywords) {
                if (a.contains(kw) && !b.contains(kw)) return -1;
                if (!a.contains(kw) && b.contains(kw)) return 1;
            }
            return 0;
        });
        dinnerPool.sort((a, b) -> {
            for (String kw : keywords) {
                if (a.contains(kw) && !b.contains(kw)) return -1;
                if (!a.contains(kw) && b.contains(kw)) return 1;
            }
            return 0;
        });
        // 池子不够大时补全
        if (breakfastPool.isEmpty()) breakfastPool.addAll(monthDishes.stream().map(MonthlyCatering::getMonName).collect(java.util.stream.Collectors.toList()));
        if (lunchPool.isEmpty()) lunchPool.addAll(monthDishes.stream().map(MonthlyCatering::getMonName).collect(java.util.stream.Collectors.toList()));
        if (dinnerPool.isEmpty()) dinnerPool.addAll(monthDishes.stream().map(MonthlyCatering::getMonName).collect(java.util.stream.Collectors.toList()));
        // 生成每日三餐，保证一天三餐不重复，且一周内少重复
        java.util.Random rand = new java.util.Random();
        int days = java.time.YearMonth.now().lengthOfMonth();
        List<Map<String, Object>> plan = new ArrayList<>();
        // 记录一周内已用菜品，减少重复
        List<String> usedBreakfast = new ArrayList<>();
        List<String> usedLunch = new ArrayList<>();
        List<String> usedDinner = new ArrayList<>();
        for (int i = 1; i <= days; i++) {
            Map<String, Object> dayPlan = new HashMap<>();
            java.time.LocalDate date = java.time.YearMonth.now().atDay(i);
            dayPlan.put("date", date.toString());
            // 早餐：2个
            List<String> breakfastList = pickMultiNonRepeat(breakfastPool, usedBreakfast, 7, rand, 2);
            usedBreakfast.addAll(breakfastList);
            while (usedBreakfast.size() > 14) usedBreakfast.remove(0); // 保证窗口
            // 午餐：3个
            List<String> lunchList = pickMultiNonRepeat(lunchPool, usedLunch, 7, rand, 3);
            usedLunch.addAll(lunchList);
            while (usedLunch.size() > 21) usedLunch.remove(0);
            // 晚餐：3个
            List<String> dinnerList = pickMultiNonRepeat(dinnerPool, usedDinner, 7, rand, 3);
            usedDinner.addAll(dinnerList);
            while (usedDinner.size() > 21) usedDinner.remove(0);
            dayPlan.put("breakfast", String.join(", ", breakfastList));
            dayPlan.put("lunch", String.join(", ", lunchList));
            dayPlan.put("dinner", String.join(", ", dinnerList));
            plan.add(dayPlan);
        }
        return AjaxResult.successData(plan.size(), plan);
    }

    // 新增：从池子中选多个未在usedList中的菜品，若池子不够则允许重复
    private List<String> pickMultiNonRepeat(List<String> pool, List<String> used, int window, java.util.Random rand, int count) {
        List<String> result = new ArrayList<>();
        Set<String> avoidSet = new HashSet<>(used);
        List<String> candidates = new ArrayList<>();
        for (String s : pool) {
            if (!avoidSet.contains(s)) candidates.add(s);
        }
        if (candidates.size() < count) {
            // 池子不够大，允许重复
            candidates = new ArrayList<>(pool);
        }
        List<String> copy = new ArrayList<>(candidates);
        for (int i = 0; i < count; i++) {
            if (copy.isEmpty()) copy = new ArrayList<>(pool);
            String pick = copy.get(rand.nextInt(copy.size()));
            result.add(pick);
            copy.remove(pick);
        }
        return result;
    }

    /** 人脸识别登录接口 */
    @PostMapping("/api/face-login")
    public AjaxResult faceLogin(@RequestBody Map<String, String> body, HttpSession session) {
        String imageBase64 = body.get("image");
        String userId = callBaiduFaceApiAndGetUserId(imageBase64); // 你需要实现这个方法
        if (userId != null && !userId.isEmpty()) {
            // 先查超级管理员
            RootInfo root = rootInfoService.sltName(new RootInfo(null, userId, null, null, (short)0));
            if (root != null) {
                session.setAttribute("username", root.getNickName());
                session.setAttribute("power", root.getPower());
                session.setAttribute("root", root);
                return AjaxResult.success(0, "人脸识别登录成功").put("redirect", "/indexR");
            }
            // 再查管理员
            AdminInfo admin = adminInfoService.sltName(new AdminInfo(null, userId, null, null, 0, null, (short)1, null, null));
            if (admin != null) {
                session.setAttribute("username", admin.getAdminName());
                session.setAttribute("power", admin.getPower());
                session.setAttribute("admin", admin);
                return AjaxResult.success(1, "人脸识别登录成功").put("redirect", "/indexA");
            }
            // 最后查普通用户
            UsrInfo usr = usrInfoService.sltName(new UsrInfo(null, userId, null, null, null, null, null, null, null));
            if (usr != null) {
                session.setAttribute("username", usr.getUsrName());
                session.setAttribute("power", usr.getUsrPwd());
                session.setAttribute("usr", usr);
                // 新增：设置session.older，保证页面有数据
                String olderName = usr.getOlderName();
                HealthRecords older = healthRecordsService.older_dorm(olderName);
                if (older != null) {
                    session.setAttribute("older", older);
                } else {
                    session.setAttribute("older", null);
                }
                return AjaxResult.success(2, "人脸识别登录成功").put("redirect", "/indexU");
            }
            return AjaxResult.error("未找到绑定账号");
        } else {
            return AjaxResult.error("人脸识别失败，请重试");
        }
    }

    // 百度AI人脸识别API调用，返回user_id（账号）
    private String callBaiduFaceApiAndGetUserId(String imageBase64) {
        try {
            // 1. 获取access_token
            String accessToken = getBaiduAccessToken();
            if (accessToken == null) return null;
            // 2. 调用人脸搜索接口
            String url = "https://aip.baidubce.com/rest/2.0/face/v3/search?access_token=" + accessToken;
            String param = "image=" + URLEncoder.encode(imageBase64.replace("data:image/jpeg;base64,", ""), "UTF-8")
                    + "&image_type=BASE64"
                    + "&group_id_list=login" // 替换为你注册人脸时用的分组名
                    + "&quality_control=LOW"
                    + "&liveness_control=NONE";
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            OutputStream os = conn.getOutputStream();
            os.write(param.getBytes());
            os.flush();
            os.close();
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                sb.append(line);
            }
            in.close();
            JSONObject json = JSON.parseObject(sb.toString());
            if (json.getInteger("error_code") == 0) {
                JSONObject result = json.getJSONObject("result");
                if (result != null && result.getJSONArray("user_list") != null && result.getJSONArray("user_list").size() > 0) {
                    JSONObject user = result.getJSONArray("user_list").getJSONObject(0);
                    double score = user.getDoubleValue("score");
                    if (score >= 80) { // 80分以上认为识别成功
                        return user.getString("user_id");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 获取access_token
    private String getBaiduAccessToken() {
        try {
            String apiKey = "dijAAlv6ayDrmVgtIu1nVB2P";
            String secretKey = "Qj0oEP8g8qQoQcZlxc2wK3ctEHmW3UOS";
            String url = "https://aip.baidubce.com/oauth/2.0/token"
                    + "?grant_type=client_credentials"
                    + "&client_id=" + apiKey
                    + "&client_secret=" + secretKey;
            HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                sb.append(line);
            }
            in.close();
            JSONObject json = JSON.parseObject(sb.toString());
            return json.getString("access_token");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}
