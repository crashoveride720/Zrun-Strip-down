package com.baidu.navisdk.module.brule;

import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.bluetooth.C4518b;
import com.baidu.navisdk.comapi.commontool.BNPowerSaver;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4753a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;
import com.baidu.navisdk.p159ui.util.C7085g;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7361c;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.jieli.component.audio.AudioConfig;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4987a implements InterfaceC4485c, C4751a.a {

    /* JADX INFO: renamed from: d */
    private static C4987a f23851d;

    /* JADX INFO: renamed from: a */
    private long f23852a;

    /* JADX INFO: renamed from: b */
    private long f23853b;

    /* JADX INFO: renamed from: c */
    private long f23854c;

    private C4987a() {
    }

    /* JADX INFO: renamed from: b */
    private String m22818b(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("instructions_history")) {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length == 2) {
                return String.valueOf(BNSettingManager.getXDInstructionCount(strArrSplit[1]) >= 1);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private String m22819c(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("instructions_history")) {
            return m22818b(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static C4987a m22820l() {
        if (f23851d == null) {
            f23851d = new C4987a();
        }
        return f23851d;
    }

    /* JADX INFO: renamed from: m */
    private int m22821m() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(25, bundle);
        return bundle.getInt("unTime");
    }

    /* JADX INFO: renamed from: n */
    private String m22822n() {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o == null) {
            return "";
        }
        String currentVoice = voiceInterfaceImplProxyM21165o.getCurrentVoice();
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNBRuleBaseDataCenter", "getNowVoice(), taskId = " + currentVoice);
        }
        return voiceInterfaceImplProxyM21165o.getDownloadedVoiceOuterBeanName(currentVoice);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.baidu.navisdk.behavrules.data.InterfaceC4485c
    /* JADX INFO: renamed from: a */
    public String mo19807a(String str) {
        C5119a c5119a;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -2077038853:
                if (str.equals("time_hhm")) {
                    b10 = 0;
                }
                break;
            case -2044834702:
                if (str.equals("gps_speed")) {
                    b10 = 1;
                }
                break;
            case -1914620769:
                if (str.equals("rc_preview_type")) {
                    b10 = 2;
                }
                break;
            case -1892024612:
                if (str.equals("continue_drive_time_all")) {
                    b10 = 3;
                }
                break;
            case -1879307876:
                if (str.equals(SettingParams.Key.J_STYLE)) {
                    b10 = 4;
                }
                break;
            case -1854547569:
                if (str.equals("has_show_rookie_guide")) {
                    b10 = 5;
                }
                break;
            case -1814363219:
                if (str.equals("has_approach")) {
                    b10 = 6;
                }
                break;
            case -1583766554:
                if (str.equals("next_speak_time")) {
                    b10 = 7;
                }
                break;
            case -1577713210:
                if (str.equals("setting_power_save")) {
                    b10 = 8;
                }
                break;
            case -1313927246:
                if (str.equals("time_hh")) {
                    b10 = 9;
                }
                break;
            case -1203637144:
                if (str.equals("remain_distance")) {
                    b10 = 10;
                }
                break;
            case -1169496813:
                if (str.equals("j_call")) {
                    b10 = 11;
                }
                break;
            case -1096999257:
                if (str.equals("is_electric_car")) {
                    b10 = 12;
                }
                break;
            case -810883302:
                if (str.equals("volume")) {
                    b10 = 13;
                }
                break;
            case -483842930:
                if (str.equals("rp_endnode_name")) {
                    b10 = 14;
                }
                break;
            case -385482916:
                if (str.equals("car_brand")) {
                    b10 = 15;
                }
                break;
            case -268225867:
                if (str.equals("is_icar_device")) {
                    b10 = 16;
                }
                break;
            case -218660227:
                if (str.equals("record_permission")) {
                    b10 = 17;
                }
                break;
            case -104111366:
                if (str.equals("continue_drive_time")) {
                    b10 = 18;
                }
                break;
            case -44927877:
                if (str.equals("xd_cannot_wakeup_reason")) {
                    b10 = 19;
                }
                break;
            case 36305106:
                if (str.equals("time_hhmm")) {
                    b10 = 20;
                }
                break;
            case 57151491:
                if (str.equals("is_long_distance")) {
                    b10 = 21;
                }
                break;
            case 106858757:
                if (str.equals("power")) {
                    b10 = 22;
                }
                break;
            case 657776089:
                if (str.equals("is_bluetooth")) {
                    b10 = BTConstants.NOTIFY_TYPE_XMLY;
                }
                break;
            case 692934399:
                if (str.equals("ne_brand")) {
                    b10 = BTConstants.NOTIFY_TYPE_MEITUAN;
                }
                break;
            case 861807107:
                if (str.equals("rg_highway")) {
                    b10 = 25;
                }
                break;
            case 928092525:
                if (str.equals("driving_distance")) {
                    b10 = 26;
                }
                break;
            case 950202539:
                if (str.equals("comfrom")) {
                    b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                }
                break;
            case 1196276997:
                if (str.equals("is_day_time")) {
                    b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                }
                break;
            case 1243876284:
                if (str.equals("setting_day_night_mode")) {
                    b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                }
                break;
            case 1299191337:
                if (str.equals("highway_etc_fee")) {
                    b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                }
                break;
            case 1299731016:
                if (str.equals("cloud_default_voice_switched")) {
                    b10 = BTConstants.NOTIFY_TYPE_OTHER;
                }
                break;
            case 1425205564:
                if (str.equals("open_novice_setting")) {
                    b10 = CommandCode.COMMAND_SET_REAL_SYNCH;
                }
                break;
            case 1509489764:
                if (str.equals("eta_to_end")) {
                    b10 = CommandCode.COMMAND_RET_SYNCH_STATE;
                }
                break;
            case 1547843406:
                if (str.equals("current_voice_id")) {
                    b10 = CommandCode.COMMAND_RET_STEP_DATA;
                }
                break;
            case 1954001812:
                if (str.equals("rp_approach_name_last")) {
                    b10 = CommandCode.COMMAND_RET_SLEEP_DATA;
                }
                break;
            case 2085582055:
                if (str.equals("ischarg")) {
                    b10 = 36;
                }
                break;
            case 2141701381:
                if (str.equals("star_voice")) {
                    b10 = CommandCode.COMMAND_RET_PRESSURE_DATA;
                }
                break;
        }
        switch (b10) {
            case 0:
                return String.valueOf(Integer.valueOf(new SimpleDateFormat("HHmm").format(new Date()).substring(0, 3)));
            case 1:
                C4906l c4906lM38668a = C7361c.m38661l().m38668a(3000);
                return c4906lM38668a == null ? "-1" : String.valueOf((int) c4906lM38668a.f23360c);
            case 2:
                return String.valueOf(BNCommSettingManager.getInstance().getIsShowMapSwitch());
            case 3:
                return String.valueOf((System.currentTimeMillis() - this.f23852a) / 1000);
            case 4:
                return Integer.toString(BNSettingManager.getJStyle());
            case 5:
                return String.valueOf(C7269i0.m38129a(C4665a.m20958c().m20959a()).m38137a(SettingParams.Key.ROOKIE_MODE_SHOW, false));
            case 6:
                return String.valueOf(JNIGuidanceControl.getInstance().getViaCnt() >= 1);
            case 7:
                return String.valueOf(m22821m());
            case 8:
                return String.valueOf(BNSettingManager.getPowerSaveMode() != 2);
            case 9:
                return String.valueOf(Integer.valueOf(new SimpleDateFormat("HHmm").format(new Date()).substring(0, 2)));
            case 10:
                return String.valueOf(C7255b0.m37990d());
            case 11:
                String jCall = BNSettingManager.getJCall();
                return TextUtils.isEmpty(jCall) ? "" : jCall;
            case 12:
                return String.valueOf(m22831i());
            case 13:
                return String.valueOf(m22827e());
            case 14:
                String strM22828f = m22828f();
                if (TextUtils.equals(strM22828f, JarUtils.getResources().getString(C4662R.string.nsdk_string_route_plan_map_point))) {
                    return null;
                }
                return strM22828f;
            case 15:
                String str2 = C5276a.m25105b().m25113a().f25737k;
                return TextUtils.isEmpty(str2) ? "无" : str2;
            case 16:
                return String.valueOf(C7085g.f34560a.m37838c(C4665a.m20958c().m20959a()));
            case 17:
                return String.valueOf(C4342i.m19273b());
            case 18:
                return String.valueOf((System.currentTimeMillis() - this.f23853b) / 1000);
            case 19:
                return m22829g();
            case 20:
                return new SimpleDateFormat("HHmm").format(new Date());
            case 21:
                return String.valueOf(m22832j());
            case 22:
                return String.valueOf(BNPowerSaver.getInstance().m20123a());
            case 23:
                return String.valueOf(C4518b.m19928i().m19944f());
            case 24:
                String str3 = C5276a.m25105b().m25115b(1).f25737k;
                return TextUtils.isEmpty(str3) ? "无" : str3;
            case 25:
                return String.valueOf(C7255b0.m38004r());
            case 26:
                return String.valueOf(JNITrajectoryControl.sInstance.getTrajectoryLength(JNITrajectoryControl.sInstance.getCurrentUUID()));
            case 27:
                return String.valueOf(m22826d());
            case 28:
                return String.valueOf(C4547a.getInstance().m20135a());
            case 29:
                return String.valueOf(BNSettingManager.getNaviDayAndNightMode());
            case 30:
                Bundle bundle = new Bundle();
                BNRouteGuider.getInstance().getRouteInfoInUniform(36, bundle);
                return Math.round(bundle.getDouble("fee")) + "";
            case 31:
                VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
                if (voiceInterfaceImplProxyM21165o != null) {
                    return String.valueOf(voiceInterfaceImplProxyM21165o.isCloudDefaultTTSSwitched());
                }
                return null;
            case 32:
                return String.valueOf(BNSettingManager.isNoviceMode());
            case 33:
                return String.valueOf(m22824b());
            case 34:
                VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o2 = C4678c.m21147p().m21165o();
                return voiceInterfaceImplProxyM21165o2 != null ? voiceInterfaceImplProxyM21165o2.getCurrentVoice() : "";
            case 35:
                ArrayList<C5119a> arrayListM23671b = EnumC5120b.INSTANCE.m23671b();
                if (arrayListM23671b == null || arrayListM23671b.size() <= 0 || (c5119a = arrayListM23671b.get(arrayListM23671b.size() - 1)) == null) {
                    return null;
                }
                return c5119a.getName();
            case 36:
                return String.valueOf(BNPowerSaver.getInstance().m20126b());
            case 37:
                return m22822n();
            default:
                return m22819c(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public int m22826d() {
        return ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22502e();
    }

    /* JADX INFO: renamed from: e */
    public int m22827e() {
        AudioManager audioManager = (AudioManager) C4665a.m20958c().m20959a().getSystemService(AudioConfig.DIR_AUDIO);
        return (int) ((((double) audioManager.getStreamVolume(3)) / ((double) audioManager.getStreamMaxVolume(3))) * 100.0d);
    }

    /* JADX INFO: renamed from: f */
    public String m22828f() {
        return ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g().getName();
    }

    /* JADX INFO: renamed from: g */
    public String m22829g() {
        if (!C4338e.m19198E().m19262w()) {
            return "user_set";
        }
        if (!C7255b0.m37994h()) {
            return "low_power";
        }
        if (C7255b0.m38009w()) {
            return null;
        }
        return "other";
    }

    /* JADX INFO: renamed from: h */
    public void m22830h() {
        C4751a.m21395a().m21400a(this, C4753a.class, new Class[0]);
    }

    /* JADX INFO: renamed from: i */
    public boolean m22831i() {
        return C4666b.m20988Z();
    }

    /* JADX INFO: renamed from: j */
    public boolean m22832j() {
        return BNRoutePlaner.getInstance().m20331A();
    }

    /* JADX INFO: renamed from: k */
    public void m22833k() {
        C4751a.m21395a().m21399a((C4751a.a) this);
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        if (obj instanceof C4753a) {
            if (((C4753a) obj).m21409a() > 5.0d) {
                this.f23854c = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - this.f23854c >= 900000) {
                this.f23853b = System.currentTimeMillis();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public String m22825c() {
        return C4814h.m21682a();
    }

    /* JADX INFO: renamed from: b */
    public int m22824b() {
        return C7255b0.m37991e();
    }

    @Override // com.baidu.navisdk.behavrules.data.InterfaceC4485c
    /* JADX INFO: renamed from: a */
    public String mo19806a() {
        return "base";
    }

    /* JADX INFO: renamed from: a */
    public void m22823a(long j10) {
        this.f23852a = j10;
        this.f23853b = j10;
        this.f23854c = j10;
    }
}
