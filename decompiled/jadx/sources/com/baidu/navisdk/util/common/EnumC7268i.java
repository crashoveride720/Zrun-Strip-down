package com.baidu.navisdk.util.common;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.navisdk.debug.C4653b;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.i */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7268i {
    COMMON,
    PRO_NAV,
    LIGHT,
    MOSS,
    CRUISE,
    ROUTE_RESULT,
    VOICE_PAGE,
    LOCATION_SHARE,
    FUTURE_TRIP,
    HUD,
    TTS,
    GPS,
    VDR,
    ASR,
    UGC,
    TRAJECTORY,
    ROUTE_GUIDE,
    ROUTE_PLAN,
    MAP,
    POWER_SAVE_MODE,
    SEARCH,
    LIMIT_FRAME,
    DIY_SPEAK,
    STATISTICS,
    AB_TEST,
    CAR_PLATE,
    NAV_RESULT,
    EYE_SPY,
    INIT,
    F_BASE,
    WORKER_CENTER,
    B4NAV,
    TANGRAM,
    CAR_HOME,
    OPEN_SDK,
    OPEN_API,
    COMMON_UI,
    BRULE,
    INDOOR_PARK,
    ROAD_TRIP,
    PAGE,
    APM,
    HEAT_MONITOR,
    FILE_DOWNLOAD,
    WEB_CORE,
    IMLog,
    BUSINESS_QUEST,
    TRUCK_PROFESSIONAL,
    DYNA_DATA,
    JARVIS,
    DEST_RECOMMEND,
    ACE,
    TRACE,
    TALOS,
    TRAFFIC_LIGHT_CRUISE,
    ONWAY_SEARCH;


    /* JADX INFO: renamed from: a */
    private boolean f34779a = false;

    /* JADX INFO: renamed from: f0 */
    private static final SimpleDateFormat f34752f0 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");

    /* JADX INFO: renamed from: g0 */
    public static boolean f34754g0 = false;

    /* JADX INFO: renamed from: h0 */
    public static boolean f34756h0 = false;

    /* JADX INFO: renamed from: i0 */
    private static boolean f34758i0 = false;

    /* JADX INFO: renamed from: j0 */
    private static boolean f34760j0 = false;

    /* JADX INFO: renamed from: k0 */
    private static boolean f34762k0 = false;

    EnumC7268i() {
    }

    /* JADX INFO: renamed from: b */
    public static void m38102b(int i10) {
        boolean z10 = f34754g0;
        f34758i0 = z10 || (i10 & 1) > 0;
        f34760j0 = z10 || (i10 & 16) > 0;
        f34762k0 = z10 || (i10 & 256) > 0;
    }

    /* JADX INFO: renamed from: a */
    public <K, V> void m38107a(String str, String str2, String str3, Map<K, V> map) {
        StringBuilder sb2 = new StringBuilder("\n----------------------------------------------------------------------------");
        sb2.append(str2);
        sb2.append("----------------------------------------------------------------------------\n");
        if (map == null) {
            sb2.append(str3);
            sb2.append(" is null!!!\n----------------------------------------------------------------------------");
            sb2.append(str2);
            sb2.append("----------------------------------------------------------------------------\n");
            m38122e(str, sb2.toString());
            return;
        }
        if (map.isEmpty()) {
            sb2.append(str3);
            sb2.append(" is empty!!!\n----------------------------------------------------------------------------");
            sb2.append(str2);
            sb2.append("----------------------------------------------------------------------------\n");
            m38122e(str, sb2.toString());
            return;
        }
        sb2.append(str3);
        sb2.append(" size is ");
        sb2.append(map.size());
        sb2.append("\n");
        sb2.append(str3);
        sb2.append(" is ⬇⬇⬇⬇⬇⬇⬇⬇⬇\n");
        for (Map.Entry<K, V> entry : map.entrySet()) {
            sb2.append("        --> ");
            sb2.append(str3);
            sb2.append("key = ");
            sb2.append(entry.getKey());
            sb2.append(", value = ");
            sb2.append(entry.getValue());
            sb2.append("\n");
        }
        sb2.append("\n----------------------------------------------------------------------------end----------------------------------------------------------------------------\n");
        m38122e(str, sb2.toString());
    }

    /* JADX INFO: renamed from: c */
    public void m38116c(String str, String str2) {
        if (f34758i0 && this.f34779a) {
            m38100a(str, str2, 2);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m38120d() {
        return f34762k0 && this.f34779a;
    }

    /* JADX INFO: renamed from: e */
    public void m38122e(String str, String str2) {
        if (f34762k0 && this.f34779a) {
            m38100a(str, str2, 4);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m38126f(String str, String str2) {
        if (f34756h0) {
            String strM38098a = m38098a(name(), str, str2, 4);
            Log.e("BaiduNavi", strM38098a);
            SDKDebugFileUtil.get(SDKDebugFileUtil.NORMAL_ALL_LOG).asyncAdd(strM38098a);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m38128g(String str, String str2) {
        if (f34760j0 && this.f34779a) {
            m38100a(str, str2, 3);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m38118d(String str) {
        m38119d(null, str);
    }

    /* JADX INFO: renamed from: d */
    public void m38119d(String str, String str2) {
        m38100a(str, str2, 6);
    }

    /* JADX INFO: renamed from: c */
    public void m38115c(String str) {
        m38116c(null, str);
    }

    /* JADX INFO: renamed from: e */
    public void m38121e(String str) {
        m38122e(null, str);
    }

    /* JADX INFO: renamed from: g */
    public void m38127g(String str) {
        m38128g(null, str);
    }

    /* JADX INFO: renamed from: c */
    public boolean m38117c() {
        return f34758i0 && this.f34779a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m38123e() {
        return f34760j0 && this.f34779a;
    }

    /* JADX INFO: renamed from: f */
    public void m38125f(String str) {
        Throwable th2;
        if (TextUtils.isEmpty(str)) {
            th2 = new Throwable();
        } else {
            th2 = new Throwable(str);
        }
        m38101a(th2);
    }

    /* JADX INFO: renamed from: f */
    public void m38124f() {
        m38125f("");
    }

    /* JADX INFO: renamed from: b */
    public boolean m38114b() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m38112b(String str) {
        m38113b(null, str);
    }

    /* JADX INFO: renamed from: b */
    public static void m38103b(boolean z10) {
        f34754g0 = z10;
        m38102b(0);
        m38099a(0L);
    }

    /* JADX INFO: renamed from: b */
    public void m38113b(String str, String str2) {
    }

    /* JADX INFO: renamed from: a */
    public boolean m38111a() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m38110a(boolean z10) {
        this.f34779a = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m38104a(String str) {
        m38105a((String) null, str);
    }

    /* JADX INFO: renamed from: a */
    public void m38105a(String str, String str2) {
        m38100a(str, str2, 1);
    }

    /* JADX INFO: renamed from: a */
    private void m38100a(String str, String str2, int i10) {
        if (f34754g0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str != null ? str.concat(" ") : " ");
            sb2.append(str2);
            String string = sb2.toString();
            switch (i10) {
                case 1:
                case 4:
                    Log.i(name(), string);
                    break;
                case 2:
                case 6:
                    Log.e(name(), string);
                    break;
                case 3:
                    Log.w(name(), string);
                    break;
                case 5:
                    Log.d(name(), string);
                    break;
            }
            SDKDebugFileUtil.get(SDKDebugFileUtil.NORMAL_ALL_LOG).asyncAddV2(m38098a(name(), str, str2, i10));
        }
        if (!f34754g0 || i10 == 1 || i10 == 6) {
            C4653b.m20865k().m20871a(this, i10, m38097a(name(), str, i10, str2));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38108a(String str, Throwable th2) {
        m38116c("printException", "start exception");
        m38116c(str, th2.toString());
        m38101a(th2);
    }

    /* JADX INFO: renamed from: a */
    public void m38109a(String str, Throwable th2, boolean z10) {
        m38116c("printException", "start exception");
        m38116c(str, th2.toString());
        m38101a(th2);
    }

    /* JADX INFO: renamed from: a */
    private String m38098a(String str, String str2, String str3, int i10) {
        return f34752f0.format(new Date()) + " " + Process.myPid() + " " + Process.myTid() + "[" + m38096a(i10) + "][" + str + "][" + str2 + "]" + str3;
    }

    /* JADX INFO: renamed from: a */
    private String m38097a(String str, String str2, int i10, String str3) {
        if (str2 != null) {
            str = str2;
        }
        return Process.myTid() + " " + m38096a(i10) + " " + str + " " + str3;
    }

    /* JADX INFO: renamed from: a */
    private void m38101a(Throwable th2) {
        StackTraceElement[] stackTrace = th2.getStackTrace();
        StringBuilder sb2 = new StringBuilder();
        if (stackTrace != null) {
            sb2.append("printCallStack --> ");
            sb2.append(th2.getMessage());
            sb2.append("\n----------start----------\n");
            for (int i10 = 0; i10 < stackTrace.length; i10++) {
                sb2.append("        at ");
                sb2.append(stackTrace[i10].getClassName());
                sb2.append(".");
                sb2.append(stackTrace[i10].getMethodName());
                sb2.append("(");
                sb2.append(stackTrace[i10].getFileName());
                sb2.append(SystemInfoUtil.COLON);
                sb2.append(stackTrace[i10].getLineNumber());
                sb2.append(")\n");
            }
            sb2.append("--------end---------");
        }
        m38116c("printCallStack", sb2.toString());
    }

    /* JADX INFO: renamed from: a */
    public static void m38099a(long j10) {
        EnumC7268i[] enumC7268iArrValues = values();
        int length = enumC7268iArrValues.length;
        for (int i10 = 0; i10 < length; i10++) {
            enumC7268iArrValues[i10].m38110a(((1 << i10) & j10) > 0 || f34754g0);
        }
    }

    /* JADX INFO: renamed from: a */
    public <T> void m38106a(String str, String str2, String str3, Collection<T> collection) {
        StringBuilder sb2 = new StringBuilder("\n----------------------------------------------------------------------------");
        sb2.append(str2);
        sb2.append("----------------------------------------------------------------------------\n");
        if (collection == null) {
            sb2.append(str3);
            sb2.append(" is null!!!\n----------------------------------------------------------------------------");
            sb2.append(str2);
            sb2.append("----------------------------------------------------------------------------\n");
            m38122e(str, sb2.toString());
            return;
        }
        if (collection.isEmpty()) {
            sb2.append(str3);
            sb2.append(" is empty!!!\n----------------------------------------------------------------------------");
            sb2.append(str2);
            sb2.append("----------------------------------------------------------------------------\n");
            m38122e(str, sb2.toString());
            return;
        }
        sb2.append(str3);
        sb2.append(" size is ");
        sb2.append(collection.size());
        sb2.append("\n");
        sb2.append(str3);
        sb2.append(" is ⬇⬇⬇⬇⬇⬇⬇⬇⬇\n");
        int i10 = 0;
        for (T t10 : collection) {
            sb2.append("        --> ");
            sb2.append(str3);
            sb2.append(": 第");
            sb2.append(i10);
            sb2.append("个: ");
            sb2.append(t10);
            sb2.append("\n");
            i10++;
        }
        sb2.append("\n----------------------------------------------------------------------------end----------------------------------------------------------------------------\n");
        m38122e(str, sb2.toString());
    }

    /* JADX INFO: renamed from: a */
    private String m38096a(int i10) {
        switch (i10) {
            case 1:
                return "C";
            case 2:
                return "E";
            case 3:
                return "W";
            case 4:
                return "I";
            case 5:
                return "D";
            case 6:
                return "F";
            default:
                return "";
        }
    }
}
