package com.baidu.navisdk.framework;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import com.baidu.navisdk.framework.interfaces.account.InterfaceC4674a;
import com.baidu.navisdk.framework.interfaces.walk.InterfaceC4743a;
import com.baidu.navisdk.network.InterfaceC5394b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.platform.comapi.basestruct.Point;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.math.Primes;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4666b {

    /* JADX INFO: renamed from: a */
    private static a f22293a;

    /* JADX INFO: renamed from: b */
    private static InterfaceC4743a f22294b;

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        Bundle mo19037a(int i10, int i11, Object obj, Object... objArr);

        /* JADX INFO: renamed from: b */
        Object mo19038b(int i10, int i11, Object obj, Object... objArr);

        /* JADX INFO: renamed from: c */
        boolean mo19039c(int i10, int i11, Object obj, Object... objArr);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.b$b */
    public interface b {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.b$c */
    public interface c {
    }

    /* JADX INFO: renamed from: A */
    public static Bundle m20963A() {
        a aVar = f22293a;
        if (aVar == null) {
            return null;
        }
        Bundle bundleMo19037a = aVar.mo19037a(4000, 0, null, new Object[0]);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "getMotorPlate bundle: " + bundleMo19037a);
        }
        return bundleMo19037a;
    }

    /* JADX INFO: renamed from: B */
    public static long m20964B() {
        Object objMo19038b;
        a aVar = f22293a;
        if (aVar == null || (objMo19038b = aVar.mo19038b(1021, 0, null, new Object[0])) == null) {
            return 0L;
        }
        return ((Long) objMo19038b).longValue();
    }

    /* JADX INFO: renamed from: C */
    public static long m20965C() {
        Object objMo19038b;
        a aVar = f22293a;
        if (aVar == null || (objMo19038b = aVar.mo19038b(1020, 0, null, new Object[0])) == null) {
            return 0L;
        }
        return ((Long) objMo19038b).longValue();
    }

    /* JADX INFO: renamed from: D */
    public static Bundle m20966D() {
        a aVar = f22293a;
        if (aVar == null) {
            return null;
        }
        Bundle bundleMo19037a = aVar.mo19037a(1032, 1, null, new Object[0]);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "getNewEnergyPlate bundle: " + bundleMo19037a);
        }
        return bundleMo19037a;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m20967E() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(129, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public static int m20968F() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(30, -1, null, new Object[0])) == null || !bundleMo19037a.containsKey("key.outchina.cityid")) {
            return -1;
        }
        return bundleMo19037a.getInt("key.outchina.cityid", -1);
    }

    /* JADX INFO: renamed from: G */
    public static Bundle m20969G() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19037a(113, 0, null, new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public static float m20970H() {
        Object objMo19038b;
        a aVar = f22293a;
        return (aVar == null || (objMo19038b = aVar.mo19038b(Primes.SMALL_FACTOR_LIMIT, 0, null, new Object[0])) == null) ? LlmConfig.TEMPERATURE_MIN : ((Float) objMo19038b).floatValue();
    }

    /* JADX INFO: renamed from: I */
    public static int m20971I() {
        a aVar = f22293a;
        if (aVar != null) {
            Object objMo19038b = aVar.mo19038b(112, 0, null, new Object[0]);
            if (objMo19038b instanceof Integer) {
                return ((Integer) objMo19038b).intValue();
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: J */
    public static Bundle m20972J() {
        a aVar = f22293a;
        if (aVar == null) {
            return null;
        }
        Bundle bundleMo19037a = aVar.mo19037a(4200, 0, null, new Object[0]);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "getTruckPlate bundle: " + bundleMo19037a);
        }
        return bundleMo19037a;
    }

    /* JADX INFO: renamed from: K */
    public static String m20973K() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(47, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("uid")) {
            return null;
        }
        return bundleMo19037a.getString("uid");
    }

    /* JADX INFO: renamed from: L */
    public static String m20974L() {
        Bundle bundleM20969G = m20969G();
        return bundleM20969G != null ? bundleM20969G.getString(C11807bt.f67054al, "") : "";
    }

    /* JADX INFO: renamed from: M */
    public static boolean m20975M() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(2021, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    public static void m20976N() {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(25, 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m20977O() {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(27, 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: P */
    public static boolean m20978P() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(2, 0, null, new Object[0]);
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m20979Q() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(99, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: R */
    public static boolean m20980R() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(17, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m20981S() {
        a aVar = f22293a;
        boolean zMo19039c = aVar != null ? aVar.mo19039c(143, 0, null, new Object[0]) : false;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "[isSupportDuplex] ret:" + zMo19039c);
        }
        return zMo19039c;
    }

    /* JADX INFO: renamed from: T */
    public static boolean m20982T() {
        return m21076k() != 0;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m20983U() {
        return f22293a.mo19039c(1006, 0, null, new Object[0]);
    }

    /* JADX INFO: renamed from: V */
    public static boolean m20984V() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(10, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: W */
    public static boolean m20985W() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(119, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    public static boolean m20986X() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(78, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m20987Y() {
        a aVar = f22293a;
        if (aVar != null) {
            Object objMo19038b = aVar.mo19038b(1018, 0, null, new Object[0]);
            if (objMo19038b instanceof Boolean) {
                return ((Boolean) objMo19038b).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Z */
    public static boolean m20988Z() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(59, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m20999a(int i10, Object obj) {
        Bundle bundleMo19037a;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "jumpPage -> pageType: " + i10 + ", arg: " + obj);
        }
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(67, i10, obj, new Object[0])) == null || !bundleMo19037a.containsKey("ret")) {
            return;
        }
        int i11 = bundleMo19037a.getInt("ret");
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "jumpPage -> pageType: " + i10 + ", ret: " + i11);
            if (i11 != i10) {
                LogUtil.m37974e("BNMapProxy", "请确认基线pageJumpFromNavi是否及时return");
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static boolean m21019a0() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(77, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static JSONArray m21022b(int i10, int i11, String str) {
        Bundle bundleMo19037a;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "getPassportInfos() --> vehicle = " + i10 + " plate = " + str);
        }
        a aVar = f22293a;
        String string = (aVar == null || (bundleMo19037a = aVar.mo19037a(109, i10, Integer.valueOf(i11), str)) == null || !bundleMo19037a.containsKey("carPassportInfos")) ? "" : bundleMo19037a.getString("carPassportInfos");
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "getPassportInfos --> passportInfos = " + string);
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return new JSONArray(string);
        } catch (JSONException e10) {
            if (!LogUtil.LOGGABLE) {
                return null;
            }
            LogUtil.m37974e("BNMapProxy", "getPassportInfos --> JSONException e = " + e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m21032b0() {
        a aVar = f22293a;
        if (aVar == null) {
            return false;
        }
        boolean zMo19039c = aVar.mo19039c(72, 0, null, new Object[0]);
        LogUtil.m37974e("BNMapProxy", "isOppoChannel() " + zMo19039c);
        return zMo19039c;
    }

    /* JADX INFO: renamed from: c */
    public static String m21035c(String str, String str2) {
        if (f22293a == null) {
            return "";
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putString("cachePath", str2);
        return (String) f22293a.mo19038b(84, 0, bundle, new Object[0]);
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m21040c0() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(54, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static void m21043d() {
        if (f22293a != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNMapProxy", "destroyPanoView:");
            }
            f22293a.mo19037a(7004, 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m21046d0() {
        return f22293a.mo19039c(1003, 0, null, new Object[0]);
    }

    /* JADX INFO: renamed from: e */
    private static String m21048e() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(53, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("baseline_vertime")) {
            return null;
        }
        return bundleMo19037a.getString("baseline_vertime");
    }

    /* JADX INFO: renamed from: e0 */
    public static void m21052e0() {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(19, 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m21056f(int i10) {
        a aVar;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "isOutOfLocalCity cityCode:" + i10);
        }
        if (i10 > 0 && (aVar = f22293a) != null) {
            return aVar.mo19039c(94, 0, Integer.valueOf(i10), new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m21058f0() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(141, 0, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static String m21059g() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(1, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("bduss")) {
            return null;
        }
        return bundleMo19037a.getString("bduss");
    }

    /* JADX INFO: renamed from: g0 */
    public static void m21064g0() {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(3001, 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m21067h(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "notifyNaviInfo2LocaltionSdk,info:" + str);
        }
        if (f22293a == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("info", str);
        return f22293a.mo19039c(6000, 0, bundle, new Object[0]);
    }

    /* JADX INFO: renamed from: h0 */
    public static void m21068h0() {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(3, 0, null, new Object[0]);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public static String m21069i() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        return (aVar == null || (bundleMo19037a = aVar.mo19037a(44, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("carNum")) ? "" : bundleMo19037a.getString("carNum");
    }

    /* JADX INFO: renamed from: i0 */
    public static void m21072i0() {
        m21014a(true);
    }

    /* JADX INFO: renamed from: j */
    public static Bundle m21073j() {
        a aVar = f22293a;
        if (aVar == null) {
            return null;
        }
        Bundle bundleMo19037a = aVar.mo19037a(1032, 0, null, new Object[0]);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "getCarPlate bundle: " + bundleMo19037a);
        }
        return bundleMo19037a;
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m21075j0() {
        a aVar = f22293a;
        if (aVar == null) {
            return false;
        }
        boolean zMo19039c = aVar.mo19039c(74, 0, null, new Object[0]);
        LogUtil.m37974e("BNMapProxy", "stopVdrLocation() " + zMo19039c);
        return zMo19039c;
    }

    /* JADX INFO: renamed from: k */
    private static int m21076k() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(52, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("carType")) {
            return 0;
        }
        return bundleMo19037a.getInt("carType");
    }

    /* JADX INFO: renamed from: k0 */
    public static void m21078k0() {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(80, 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: l */
    public static Bundle m21079l() {
        a aVar = f22293a;
        if (aVar != null) {
            return (Bundle) aVar.mo19038b(2028, 0, null, new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public static void m21080l0() {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(5, 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: m */
    public static Bundle m21081m() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19037a(49, 0, null, new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public static boolean m21082m0() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(45, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("UserIsLogin")) {
            return false;
        }
        return bundleMo19037a.getBoolean("UserIsLogin");
    }

    /* JADX INFO: renamed from: n */
    public static Bundle m21083n() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19037a(102, 0, null, new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static Object m21084o() {
        a aVar = f22293a;
        if (aVar == null) {
            return null;
        }
        return aVar.mo19038b(149, 0, null, new Object[0]);
    }

    /* JADX INFO: renamed from: p */
    public static int m21085p() {
        Object objMo19038b;
        a aVar = f22293a;
        if (aVar == null || (objMo19038b = aVar.mo19038b(1009, 0, null, new Object[0])) == null) {
            return -1;
        }
        return ((Integer) objMo19038b).intValue();
    }

    /* JADX INFO: renamed from: q */
    public static int m21086q() {
        Object objMo19038b;
        a aVar = f22293a;
        if (aVar == null || (objMo19038b = aVar.mo19038b(Command.CMD_GET_LOW_LATENCY_SETTINGS, 0, null, new Object[0])) == null) {
            return 0;
        }
        return ((Integer) objMo19038b).intValue();
    }

    /* JADX INFO: renamed from: r */
    public static Bundle m21087r() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19037a(48, 0, null, new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static Bundle m21088s() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19037a(101, 0, null, new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC5394b m21089t() {
        a aVar = f22293a;
        if (aVar != null) {
            Object objMo19038b = aVar.mo19038b(91, 0, null, new Object[0]);
            if (objMo19038b instanceof InterfaceC5394b) {
                return (InterfaceC5394b) objMo19038b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static int[] m21090u() {
        a aVar = f22293a;
        if (aVar != null) {
            Bundle bundleMo19037a = aVar.mo19037a(89, 0, null, new Object[0]);
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder("getHwViaductState bundle:");
                sb2.append(bundleMo19037a != null ? bundleMo19037a.toString() : "null");
                LogUtil.m37974e("BNMapProxy", sb2.toString());
            }
            if (bundleMo19037a != null) {
                return bundleMo19037a.getIntArray("hw_viaduct_state");
            }
        }
        return new int[0];
    }

    /* JADX INFO: renamed from: v */
    public static String m21091v() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(140, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("indoor_local_info")) {
            return null;
        }
        return bundleMo19037a.getString("indoor_local_info");
    }

    /* JADX INFO: renamed from: w */
    public static int m21092w() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(22, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("KEY_PREFER_VALUE")) {
            return 1;
        }
        return bundleMo19037a.getInt("KEY_PREFER_VALUE");
    }

    /* JADX INFO: renamed from: x */
    public static int m21093x() {
        if (f22293a == null) {
            return -1;
        }
        Object objMo19038b = f22293a.mo19038b(97, 0, new Bundle(), new Object[0]);
        if (objMo19038b instanceof Integer) {
            return ((Integer) objMo19038b).intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: y */
    public static float m21094y() {
        a aVar = f22293a;
        if (aVar == null) {
            return -1.0f;
        }
        float f10 = aVar.mo19037a(92, 0, null, new Object[0]).getFloat("map_sensor_angle", -1.0f);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "getMapSensorAngle angle:" + f10);
        }
        return f10;
    }

    /* JADX INFO: renamed from: z */
    public static int m21095z() {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        if (aVar == null || (bundleMo19037a = aVar.mo19037a(2027, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("max_linkid_list_size")) {
            return 0;
        }
        return bundleMo19037a.getInt("max_linkid_list_size");
    }

    /* JADX INFO: renamed from: g */
    public static void m21061g(Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(26, 0, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m21051e(String str) {
        return f22293a.mo19039c(1005, 0, str, new Object[0]);
    }

    /* JADX INFO: renamed from: k */
    public static void m21077k(int i10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(4, i10, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m21041d(int i10) {
        a aVar = f22293a;
        if (aVar == null) {
            return i10;
        }
        Object objMo19038b = aVar.mo19038b(1009, 0, null, new Object[0]);
        if (objMo19038b == null) {
            return -1;
        }
        return ((Integer) objMo19038b).intValue();
    }

    /* JADX INFO: renamed from: g */
    public static void m21060g(int i10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19038b(Command.CMD_GET_EXTERNAL_FLASH_MSG, i10, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m21049e(boolean z10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(62, z10 ? 1 : 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m21071i(String str) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(106, 0, str, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m21063g(String str) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(68, 0, str, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m21050e(Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(100, 0, bundle, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static String m21042d(String str) {
        Bundle bundleMo19037a;
        a aVar = f22293a;
        return (aVar == null || (bundleMo19037a = aVar.mo19037a(66, 0, null, new Object[0])) == null || !bundleMo19037a.containsKey("login_name")) ? str : bundleMo19037a.getString("login_name");
    }

    /* JADX INFO: renamed from: g */
    public static void m21062g(boolean z10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(107, 0, Boolean.valueOf(z10), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m21070i(int i10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(3002, i10, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21037c(Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(96, 0, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m21047e(int i10) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19038b(142, i10, null, new Object[0]);
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: c */
    public static int m21033c(int i10) {
        a aVar = f22293a;
        if (aVar != null) {
            return ((Integer) aVar.mo19038b(69, i10, null, new Object[0])).intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static void m21044d(Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(127, 0, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m21074j(int i10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19038b(1024, 0, Integer.valueOf(i10), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21038c(String str) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(71, 0, str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21045d(boolean z10) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(128, 0, Boolean.valueOf(z10), new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static void m21036c(int i10, Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(42, i10, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21039c(boolean z10) {
        if (f22293a != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("enable", z10);
            f22293a.mo19039c(99, 1, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m21057f(String str) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(18, 0, str, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static void m21055f(boolean z10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(55, 0, Boolean.valueOf(z10), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Object m21034c() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19038b(139, 0, null, new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static void m21065h(int i10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(23, 0, Integer.valueOf(i10), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m21053f() {
        String strM21048e = m21048e();
        if (TextUtils.isEmpty(strM21048e)) {
            return "";
        }
        return "." + strM21048e;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m21066h() {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(99, 2, null, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static void m21054f(Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(123, 0, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21007a(a aVar) {
        f22293a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m21009a(InterfaceC4743a interfaceC4743a) {
        f22294b = interfaceC4743a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m21015a(double d10, double d11, int i10) {
        if (f22293a == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble("x", d10);
        bundle.putDouble("y", d11);
        bundle.putInt("cityId", i10);
        return f22293a.mo19039c(ARPMessageType.MSG_TYPE_VIDEO_PLAY_INFO_UPDATE, -1, bundle, new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    private static String m20992a(int i10, int i11) {
        if (i10 == 1) {
            return i11 == 1 ? "newenergy" : "car";
        }
        if (i10 == 2) {
            return "motor";
        }
        return i10 == 3 ? "truck" : "";
    }

    /* JADX INFO: renamed from: a */
    public static void m21002a(int i10, byte[] bArr) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(2029, i10, bArr, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20995a(float f10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19038b(212, 0, Float.valueOf(f10), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21001a(int i10, boolean z10, Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(43, i10, Boolean.valueOf(z10), bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21011a(String str, int i10, int i11) {
        if (f22293a != null) {
            Bundle bundle = new Bundle();
            bundle.putString("addr", str);
            bundle.putInt("MCx", i10);
            bundle.putInt("MCy", i11);
            f22293a.mo19039c(51, 0, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20994a() {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(56, 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21006a(Window window, boolean z10) {
        a aVar = f22293a;
        if (aVar == null || window == null) {
            return;
        }
        aVar.mo19039c(57, !z10 ? 1 : 0, window, new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public static void m21014a(boolean z10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(58, z10 ? 1 : 0, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21029b(String str, int i10, int i11) {
        if (f22293a != null) {
            Bundle bundle = new Bundle();
            bundle.putString("addr", str);
            bundle.putInt("MCx", i10);
            bundle.putInt("MCy", i11);
            f22293a.mo19039c(50, 0, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m21018a(ArrayList<String> arrayList) {
        a aVar = f22293a;
        if (aVar == null) {
            return false;
        }
        boolean zMo19039c = aVar.mo19039c(73, 0, arrayList, new Object[0]);
        LogUtil.m37974e("BNMapProxy", "startVdrLocation() " + zMo19039c);
        return zMo19039c;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m21016a(Context context, Object obj) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(2000, 0, context, obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static void m21030b(boolean z10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(60, z10 ? 0 : -1, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21003a(long j10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19038b(1023, 0, Long.valueOf(j10), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21010a(Object obj) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(93, 0, obj, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21026b(int i10, Object obj) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19038b(1014, i10, obj, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m20990a(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "callOpenApi --> url:" + str);
        }
        if (TextUtils.isEmpty(str) || f22293a == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        return f22293a.mo19038b(1026, 0, bundle, new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21031b(Object obj) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(85, 0, obj, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static void m21025b(int i10, Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(41, i10, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21028b(Bundle bundle, Object obj) {
        a aVar = f22293a;
        if (aVar != null) {
            Bundle bundle2 = (Bundle) aVar.mo19038b(1038, 0, bundle, obj);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMapProxy", "getCarPlateList bundle: " + bundle2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21013a(JSONObject jSONObject) {
        if (f22293a != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMapProxy", "dispatchNaviExtraInfoToLocSDKEvent: " + jSONObject);
            }
            f22293a.mo19039c(98, 0, jSONObject, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m21020b(String str) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19037a(3003, 0, str, new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m20993a(int i10, String str) {
        return m21022b(i10, 0, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m20998a(int i10, Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(145, i10, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21027b(Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(125, 0, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21008a(InterfaceC4674a interfaceC4674a) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNMapProxy", "toLogin---");
            LogUtil.printCallStack();
        }
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(118, 0, interfaceC4674a, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21024b(int i10) {
        InterfaceC4743a interfaceC4743a = f22294b;
        if (interfaceC4743a != null) {
            interfaceC4743a.m21380a(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21023b() {
        InterfaceC4743a interfaceC4743a = f22294b;
        if (interfaceC4743a != null) {
            interfaceC4743a.m21379a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21012a(HashMap<String, Object> map, c cVar) {
        if (f22293a != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNMapProxy", "tryToRequestPanoViewAsync:");
            }
            f22293a.mo19037a(7003, 0, map, cVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m21021b(String str, String str2) {
        a aVar = f22293a;
        if (aVar != null) {
            Object objMo19038b = aVar.mo19038b(146, 0, str, str2);
            if (objMo19038b instanceof String) {
                return (String) objMo19038b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m21005a(Bundle bundle, Object obj) {
        a aVar = f22293a;
        if (aVar != null) {
            Bundle bundle2 = (Bundle) aVar.mo19038b(1037, 0, bundle, obj);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNMapProxy", "getCarPlateList bundle: " + bundle2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21004a(Bundle bundle) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 0, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m20989a(C7505c c7505c, String str, String str2, InterfaceC4743a.a aVar) {
        if (f22294b == null) {
            return -1;
        }
        Point point = new Point();
        point.setDoubleX(c7505c.m39793a());
        point.setDoubleY(c7505c.m39798b());
        return f22294b.m21378a(point, str, str2, aVar);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m21017a(b bVar) {
        a aVar = f22293a;
        if (aVar != null) {
            return aVar.mo19039c(2023, 0, bVar, new Object[0]);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m21000a(int i10, String str, Map<String, Object> map) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19039c(2024, i10, str, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20996a(int i10) {
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(136, i10, null, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20997a(int i10, int i11, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("trigger_position", m20992a(i10, i11));
        bundle.putString("trigger_scene", str);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNMapProxy", "location dialog bundle trigger_position = " + bundle.getString("trigger_position") + " trigger_scene " + bundle.getString("trigger_scene"));
        }
        a aVar = f22293a;
        if (aVar != null) {
            aVar.mo19037a(2025, 0, bundle, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m20991a(String str, String str2) {
        if (f22293a == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return f22293a.mo19038b(148, 0, str, str2);
    }
}
