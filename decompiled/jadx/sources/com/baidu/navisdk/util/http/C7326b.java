package com.baidu.navisdk.util.http;

import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4712p;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.http.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7326b {

    /* JADX INFO: renamed from: c */
    private static boolean f35015c = true;

    /* JADX INFO: renamed from: d */
    private static volatile C7326b f35016d;

    /* JADX INFO: renamed from: a */
    private Map<String, String> f35017a = null;

    /* JADX INFO: renamed from: b */
    private Map<String, String> f35018b = null;

    private C7326b() {
    }

    /* JADX INFO: renamed from: d */
    public static C7326b m38528d() {
        if (f35016d == null) {
            synchronized (C7326b.class) {
                try {
                    if (f35016d == null) {
                        f35016d = new C7326b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35016d;
    }

    /* JADX INFO: renamed from: e */
    private boolean m38529e() {
        InterfaceC4712p interfaceC4712pM21163m = C4678c.m21147p().m21163m();
        if (interfaceC4712pM21163m == null) {
            return false;
        }
        return interfaceC4712pM21163m.mo21192f();
    }

    /* JADX INFO: renamed from: a */
    public void m38532a(String str, String str2) {
        if (this.f35018b == null) {
            LogUtil.m37974e("wangyang", "HttpURLManager SoftReference is null");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("userMap newest key-address = " + str + "-" + str2);
        }
        this.f35018b.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public void m38535b() {
        String str;
        String str2;
        String str3;
        String str4;
        Map<String, String> map = this.f35017a;
        if (map == null) {
            this.f35017a = new HashMap();
        } else {
            map.clear();
        }
        String strM38530a = m38530a();
        this.f35017a.put("NaviStat", strM38530a + "appnavi.baidu.com/statistics/send");
        this.f35017a.put("RoadConditionCityUpdate", strM38530a + "its.map.baidu.com/its.php");
        this.f35017a.put("IPOGetGuideMsg", strM38530a + "appnavi.baidu.com/mop/getmsglist");
        this.f35017a.put("DebugModeGetURL", strM38530a + "navimon.baidu.com/hunter/emode/get");
        this.f35017a.put("BusinessGetAct", strM38530a + "appnavi.baidu.com/mop/getacts");
        this.f35017a.put("BusinessUpload", strM38530a + "appnavi.baidu.com/mop/naviend/upload");
        this.f35017a.put("FinishPageShare", strM38530a + "appnavi.baidu.com/mop/naviend/share");
        this.f35017a.put("CruiseQA", strM38530a + "appnavi.baidu.com/mop/naviend/upload");
        this.f35017a.put("MarkFavourite", strM38530a + "appnavi.baidu.com/mop/naviend/markfavourite");
        this.f35017a.put("CommentRoute", strM38530a + "navi.map.baidu.com/npb");
        this.f35017a.put("UGCRouteLockOrRouteBad", strM38530a + "i.map.baidu.com/api/page/road/roadobstructedorbad");
        this.f35017a.put("UGCTraficLagerror", strM38530a + "i.map.baidu.com/api/page/road/trafficsignswrong");
        this.f35017a.put("UGCRouteAdded", strM38530a + "i.map.baidu.com/api/page/road/addroad");
        Map<String, String> map2 = this.f35017a;
        if (m38529e()) {
            str = "http://cp01-ocean-2436.epc.baidu.com:8100/static/webpage/voice_market_list_v2/";
        } else {
            str = strM38530a + "webpagenavi.baidu.com/static/webpage/voice_market_list_v2/";
        }
        map2.put("VoiceSquare", str);
        Map<String, String> map3 = this.f35017a;
        if (m38529e()) {
            str2 = "http://cp01-ocean-2436.epc.baidu.com:8100/static/webpage/voice_market_details_v2/";
        } else {
            str2 = strM38530a + "webpagenavi.baidu.com/static/webpage/voice_market_details_v2/";
        }
        map3.put("VoiceDetail", str2);
        this.f35017a.put("VoiceTopic", "https://webpage.navi.baidu.com/static/webpage/voice_market_topic/clasic/");
        Map<String, String> map4 = this.f35017a;
        if (m38529e()) {
            str3 = "http://cp01-ocean-2436.epc.baidu.com:8100/static/webpage/voice_market_navingvoice/navingvoice/";
        } else {
            str3 = strM38530a + "webpagenavi.baidu.com/static/webpage/voice_market_navingvoice/navingvoice/";
        }
        map4.put("VoiceSquareNaving", str3);
        this.f35017a.put("NativeCrashUploadProtocal", strM38530a + "client.map.baidu.com/imap/ulog/open");
        this.f35017a.put("NativeCrashUploadLog", strM38530a + "client.map.baidu.com/imap/ulog/upc");
        this.f35017a.put("NativeCrashUploadLogNavi", strM38530a + "navimon.baidu.com/hunter/log/post");
        this.f35017a.put("DataCheckNaviUrl", strM38530a + "appnavi.baidu.com/statistics/sendCheck");
        this.f35017a.put("StreetScapeReportError", strM38530a + "client.map.baidu.com/streetscape/report.html");
        this.f35017a.put("NavUserBehaviour", strM38530a + "client.map.baidu.com/navigation?resid=01");
        this.f35017a.put("naviArriveDestPoint", "http://gzns-map-vector-tmp07.gzns:8432/postnavi");
        this.f35017a.put("InitCloudConfig", strM38530a + "appnavi.baidu.com/mop/naviinit");
        this.f35017a.put("NavUserConfig", strM38530a + "appnavi.baidu.com/mop/control");
        this.f35017a.put("ugcRcEventCounts", strM38530a + "newclient.map.baidu.com/client/ugccenter/static/userReport?from=app");
        Map<String, String> map5 = this.f35017a;
        if (m38529e()) {
            str4 = "http://cp01-ocean-2436.epc.baidu.com:8100/static/webpage/report/index.html";
        } else {
            str4 = strM38530a + "map.baidu.com/zt/client/contribution/index.html";
        }
        map5.put("ugcRcEventListShow", str4);
        this.f35017a.put("ugcGetEventCount", strM38530a + "appnavi.baidu.com/mop/ugc/geteventcount");
        this.f35017a.put("GetWeather", strM38530a + "appnavi.baidu.com/mop/long/getweather");
        this.f35017a.put("tuanyuan", strM38530a + "appnavi.baidu.com/mop/tuanyuan/client");
        this.f35017a.put("UgcGetEventDetail", strM38530a + "appnavi.baidu.com/mop/ugc/geteventdetail");
        this.f35017a.put("UgcEventFeedback", strM38530a + "appnavi.baidu.com/mop/ugc/eventfeedback");
        this.f35017a.put("getUgcNewCommentList", strM38530a + "appnavi.baidu.com/mop/ugc/commentlist");
        this.f35017a.put("UGCEventUpload", strM38530a + "appnavi.baidu.com/mop/navireport/addintelligence");
        this.f35017a.put("rubPointAdsorb", strM38530a + "appnavi.baidu.com/mop/navireport/coordadsorb");
        this.f35017a.put("SkyEyeUser", strM38530a + "appnavi.baidu.com/naviServerAdmin/skyeye/user");
        this.f35017a.put("SkyEyePostLog", strM38530a + "navimon.baidu.com/hunter/log/collectnew");
        this.f35017a.put("NavDestPark", strM38530a + "oil.baidu.com/poi/parkassistant/getrplistv2");
        this.f35017a.put("UgcSugs", strM38530a + "appnavi.baidu.com/mop/navireport/sug");
        this.f35017a.put("getVideoInfo", strM38530a + "appnavi.baidu.com/mop/ugc/getvideoinfo");
        this.f35017a.put("eta", strM38530a + "client.map.baidu.com/phpui2/");
        this.f35017a.put("TrafficRecord", strM38530a + "carowner.baidu.com/carservice/api/vehicle/report");
        this.f35017a.put("getNewCommentNum", strM38530a + "appnavi.baidu.com/mop/ugc/getnewcommentnum");
        this.f35017a.put("ugcInteractionClick", strM38530a + "appnavi.baidu.com/mop/ugc/updateuserhandlenotice");
        this.f35017a.put("getCarPlateCount", strM38530a + "carowner.baidu.com/carownerui/api?c=vehicle");
        this.f35017a.put("isNewEnergyCarOwner", strM38530a + "newclient.map.baidu.com/client/phpui2/?");
        this.f35017a.put("sync_to_travel_assistant", strM38530a + "client.map.baidu.com/aide/");
        this.f35017a.put("getEventOnlineState", strM38530a + "appnavi.baidu.com/mop/navireport/geteventonlinestate");
        this.f35017a.put("GetCloudConf", strM38530a + "appnavi.baidu.com/mop/cloud/getcloudconf");
        this.f35017a.put("CarOwnerDriveScore", strM38530a + "carowner.baidu.com/carservice/api/userinfo/getDimensionScore");
        this.f35017a.put("upload_on_voice_package_download_complete", strM38530a + "zt.baidu.com/activity/datasync/navivoice");
        this.f35017a.put("BlockUploadOpen", strM38530a + "webpagenavi.baidu.com/webpage/blockdetail");
        this.f35017a.put("CommuteHelp", strM38530a + "map.baidu.com/zt/client/drivePrivacy/");
        this.f35017a.put("carLogo3DList", strM38530a + "carowner.baidu.com/carownerui/api/privilege/listicons");
        this.f35017a.put("carLogoCurrent", strM38530a + "carowner.baidu.com/carownerui/api/privilege/geticon");
        this.f35017a.put("carLogoSet", strM38530a + "carowner.baidu.com/carownerui/api/privilege/seticon");
        this.f35017a.put("url_car_icon", strM38530a + "carowner.baidu.com/legal/legal.html#/naviBrand?fr=navi_setting_page&forceenv=base");
        this.f35017a.put("parkingLotMore", strM38530a + "oil.baidu.com/static/smart-parking/index.html?from=navover");
        this.f35017a.put("parkingLotRecord", strM38530a + "oil.baidu.com/static/smart-parking/index.html?from=navover#/sel/");
        this.f35017a.put("naviSafeActivity", strM38530a + "carowner.baidu.com/carownerui/api/cral/iscompensate");
        this.f35017a.put("IndoorParkService", strM38530a + "oil.baidu.com");
        this.f35017a.put("ApproachNodeParkService", strM38530a + "parking.baidu.com");
        this.f35017a.put("HighwayServicePartition", strM38530a + "parking.baidu.com/parking/api/navi/getservicepartition");
        this.f35017a.put("NavigationEpilogueParkingInfo", strM38530a + "parking.baidu.com/parking/api/navigation/epilogue");
        this.f35017a.put("BNNavigationInformationBoard", strM38530a + "parking.baidu.com/parking/api/parkingdata/getbuildparkinginfo");
        this.f35017a.put("AddParkRecord", strM38530a + "parking.baidu.com/parking/api/record/adduserparkingrecord");
        this.f35017a.put("IndoorParkReRecommand", strM38530a + "parking.baidu.com");
        this.f35017a.put("commuteResultH5Page", strM38530a + "map.baidu.com/zt/webapp/mossPhase/index.html?fr=8888");
        this.f35017a.put("mapOperationCallback", strM38530a + "zt.baidu.com/activity/datasync/callback");
        this.f35017a.put("HaoQiYe2020Operation", strM38530a + "newclient.map.baidu.com/client/maptoken/completetask");
        this.f35017a.put("UserGroupConfig", strM38530a + "appnavi.baidu.com/datacenter/group/groupconf");
        this.f35017a.put("carHomeCarOwner", strM38530a + "carowner.baidu.com/carservice/api/route/getModule");
        this.f35017a.put("truckOperationActivity", strM38530a + "zt.baidu.com/activity/datasync/callback");
        this.f35017a.put("truckChallengeMode", strM38530a + "route.map.baidu.com/?qt=placeapi");
        this.f35017a.put("scenic_booking_tip", strM38530a + "51trip.baidu.com/ticket/tipv2");
        this.f35017a.put("newEngStation", strM38530a + "oil.baidu.com/chargemap/recommend/getStationListForNavi");
        this.f35017a.put("newEngStarStation", strM38530a + "charging.map.baidu.com/charge_service/recommend/nearest_stations");
        this.f35017a.put("roadTrip", strM38530a + "newclient.map.baidu.com/client/phpui2/?");
        this.f35017a.put("roadTripWeb", strM38530a + "scenes.map.baidu.com/pages/travel-detail");
        this.f35017a.put("business_quest", strM38530a + "webpagenavi.baidu.com/static/webpage/askSys/index.html");
        this.f35017a.put("chatList", strM38530a + "appnavi.baidu.com/mop/ugc/getchatlist");
        this.f35017a.put("HighwayParkLeft", strM38530a + "parking.baidu.com/parking/api/park/getParkingListByUids");
        this.f35017a.put("RookieEventOp", strM38530a + "zt.baidu.com/activity/datasync/mapapp");
        this.f35017a.put("trucklimitinf", strM38530a + "newclient.map.baidu.com/client/phpui2/?");
        this.f35017a.put("carplatformnavi", strM38530a + "newclient.map.baidu.com/client/phpui2/?");
        this.f35017a.put("xdRecommendPanel", "https://newclient.map.baidu.com/speechsug/reco");
        this.f35017a.put("SocialGetChatRoomDetail", strM38530a + "route.map.baidu.com/social_center/chatroom/create");
        this.f35017a.put("questAoi", strM38530a + "ps.map.baidu.com");
        this.f35017a.put("normalHdExplainUrl", strM38530a + "opn.baidu.com/map/2022/citylane?fr=navigbutton");
        this.f35017a.put("hdExplainUrl", strM38530a + "opn.baidu.com/map/2021/1222cdjdh?tpltype=1");
        this.f35017a.put("BNTrackChargeKey", strM38530a + "newclient.map.baidu.com/client/phpui2/?");
        this.f35017a.put("BNUgcFeeH5", strM38530a + "map.baidu.com/zt/webapp/truckUGC/end.html#/");
        this.f35017a.put("BNTraceAuth", strM38530a + "api.map.baidu.com/map-group/v1/user");
        this.f35017a.put("BNTraceUpload", strM38530a + "api.map.baidu.com/map-group/v1/driver/track");
        this.f35017a.put("BNNaviNewEnergyTrackUploadKey", strM38530a + "charging.map.baidu.com/charge_service/new_energy_navi/trajectory_sync");
        this.f35017a.put("settingVoiceSquare", strM38530a + "client.map.baidu.com/opn/pvn/voice/assistantcardrcmd");
        this.f35017a.put("rrOperation", strM38530a + "navimso.map.baidu.com/mso/scene_engine/navi_resource");
        this.f35017a.put("dataIntervention", strM38530a + "aispace.baidu.com/aispace/api/jiaotong/getstrategylabel");
        this.f35018b = new HashMap(this.f35017a);
    }

    /* JADX INFO: renamed from: c */
    public boolean m38536c() {
        return f35015c;
    }

    /* JADX INFO: renamed from: a */
    public String m38531a(String str) {
        Map<String, String> map = this.f35017a;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m38530a() {
        return f35015c ? BNWebViewClient.URL_HTTPS_PREFIX : BNWebViewClient.URL_HTTP_PREFIX;
    }

    /* JADX INFO: renamed from: a */
    public void m38533a(boolean z10) {
        f35015c = z10;
    }

    /* JADX INFO: renamed from: b */
    public String m38534b(String str) {
        Map<String, String> map = this.f35018b;
        if (map == null) {
            return null;
        }
        String str2 = map.get(str);
        LogUtil.m37974e("wangyang", "getUsedUrl : key=" + str + ";value=" + str2);
        return str2;
    }
}
