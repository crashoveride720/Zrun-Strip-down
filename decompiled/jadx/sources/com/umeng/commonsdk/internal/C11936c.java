package com.umeng.commonsdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C11780au;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11793bf;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11809bv;
import com.umeng.analytics.pro.C11810bw;
import com.umeng.analytics.pro.C11811bx;
import com.umeng.analytics.pro.C11877n;
import com.umeng.analytics.pro.C11880q;
import com.umeng.ccg.C11904c;
import com.umeng.ccg.C11905d;
import com.umeng.ccg.CcgAgent;
import com.umeng.ccg.ConfigListener;
import com.umeng.common.C11907b;
import com.umeng.commonsdk.UMConfigureImpl;
import com.umeng.commonsdk.UMInnerManager;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.SelfChecker;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.C11933a;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.C11940b;
import com.umeng.commonsdk.internal.utils.InfoPreferenceAgent;
import com.umeng.commonsdk.internal.utils.UMInternalUtilsAgent;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.stateless.C11954b;
import com.umeng.commonsdk.stateless.C11956d;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.C11958b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.C11967c;
import com.umeng.commonsdk.statistics.idtracking.C11973i;
import com.umeng.commonsdk.utils.C11995c;
import com.umeng.commonsdk.utils.C11996d;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.commonsdk.utils.onMessageSendListener;
import com.umeng.commonsdk.vchannel.C11998b;
import com.umeng.commonsdk.vchannel.Sender;
import com.umeng.umzid.ZIDManager;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.commonsdk.internal.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11936c implements UMLogDataProtocol {

    /* JADX INFO: renamed from: b */
    public static final String f68129b = "preInitInvokedFlag";

    /* JADX INFO: renamed from: c */
    public static final String f68130c = "policyGrantInvokedFlag";

    /* JADX INFO: renamed from: d */
    public static final String f68131d = "policyGrantResult";

    /* JADX INFO: renamed from: f */
    private static int f68132f = 1;

    /* JADX INFO: renamed from: e */
    private Context f68140e;

    /* JADX INFO: renamed from: a */
    public static final String f68128a = C11791bd.m64668b().m64671b(C11791bd.f66944q);

    /* JADX INFO: renamed from: g */
    private static Class<?> f68133g = null;

    /* JADX INFO: renamed from: h */
    private static Method f68134h = null;

    /* JADX INFO: renamed from: i */
    private static Method f68135i = null;

    /* JADX INFO: renamed from: j */
    private static Method f68136j = null;

    /* JADX INFO: renamed from: k */
    private static volatile String f68137k = "";

    /* JADX INFO: renamed from: l */
    private static volatile String f68138l = "";

    /* JADX INFO: renamed from: m */
    private static boolean f68139m = false;

    static {
        m65422c();
    }

    public C11936c(Context context) {
        if (context != null) {
            this.f68140e = context.getApplicationContext();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65417a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C11958b.m65546a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(C11958b.m65546a("app_version"), UMGlobalContext.getInstance(context).getAppVersion());
            jSONObject.put(C11958b.m65546a(C11807bt.f67116x), AnalyticsConstants.SDK_TYPE);
            JSONObject jSONObjectBuildZeroEnvelopeWithExtHeader = UMEnvelopeBuild.buildZeroEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.ZCFG_PATH);
            if (jSONObjectBuildZeroEnvelopeWithExtHeader == null || !jSONObjectBuildZeroEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文 成功!!!");
            } else {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文失败.");
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65421b(Context context) {
        try {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, C11807bt.f67099g, "");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C11958b.m65546a("appkey"), UMGlobalContext.getInstance(context).getAppkey());
            jSONObject.put(C11958b.m65546a(C11807bt.f67099g), strImprintProperty);
            JSONObject jSONObjectBuildSilentEnvelopeWithExtHeader = UMEnvelopeBuild.buildSilentEnvelopeWithExtHeader(context, jSONObject, null, UMServerURL.SILENT_HEART_BEAT);
            if (jSONObjectBuildSilentEnvelopeWithExtHeader == null || !jSONObjectBuildSilentEnvelopeWithExtHeader.has("exception")) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 构建心跳报文 成功!!!");
            } else {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 构建心跳报文失败.");
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m65422c() {
        try {
            f68133g = ZIDManager.class;
            Method declaredMethod = ZIDManager.class.getDeclaredMethod("getInstance", null);
            if (declaredMethod != null) {
                f68134h = declaredMethod;
            }
            Method declaredMethod2 = f68133g.getDeclaredMethod("getZID", Context.class);
            if (declaredMethod2 != null) {
                f68135i = declaredMethod2;
            }
            Method declaredMethod3 = f68133g.getDeclaredMethod("getSDKVersion", null);
            if (declaredMethod3 != null) {
                f68136j = declaredMethod3;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private void m65425d(Context context) {
        long jLongValue;
        long jLongValue2;
        if (context == null) {
            return;
        }
        String str = AnalyticsConfig.RTD_SP_FILE;
        String strM65328a = C11907b.m65328a(context, str, "debugkey");
        if (TextUtils.isEmpty(strM65328a)) {
            return;
        }
        String strM65328a2 = C11907b.m65328a(context, str, AnalyticsConfig.RTD_START_TIME);
        String strM65328a3 = C11907b.m65328a(context, str, AnalyticsConfig.RTD_PERIOD);
        if (TextUtils.isEmpty(strM65328a2)) {
            jLongValue = 0;
        } else {
            try {
                jLongValue = Long.valueOf(strM65328a2).longValue();
            } catch (Throwable unused) {
                jLongValue = 0;
            }
        }
        if (TextUtils.isEmpty(strM65328a3)) {
            jLongValue2 = 0;
        } else {
            try {
                jLongValue2 = Long.valueOf(strM65328a3).longValue();
            } catch (Throwable unused2) {
                jLongValue2 = 0;
            }
        }
        if (jLongValue == 0 || jLongValue2 == 0) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存startTime或者duration值无效，清除缓存数据");
            C11907b.m65329a(context, AnalyticsConfig.RTD_SP_FILE);
            return;
        }
        if (System.currentTimeMillis() - jLongValue > jLongValue2 * 60000) {
            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存dk值已经超时，清除缓存数据。");
            C11907b.m65329a(context, AnalyticsConfig.RTD_SP_FILE);
            if (AnalyticsConfig.isRealTimeDebugMode()) {
                AnalyticsConfig.turnOffRealTimeDebug();
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("debugkey", strM65328a);
        if (AnalyticsConfig.isRealTimeDebugMode()) {
            return;
        }
        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> [RTD]本地缓存dk值在有效期内，切换到埋点验证模式。");
        AnalyticsConfig.turnOnRealTimeDebug(map);
    }

    /* JADX INFO: renamed from: e */
    private void m65427e(Context context) {
        Object objInvoke;
        Method declaredMethod;
        Context applicationContext = context.getApplicationContext();
        String appkey = UMUtils.getAppkey(context);
        try {
            Class<?> clsM65416a = m65416a("com.umeng.umzid.ZIDManager");
            Method declaredMethod2 = clsM65416a.getDeclaredMethod("getInstance", null);
            if (declaredMethod2 == null || (objInvoke = declaredMethod2.invoke(clsM65416a, null)) == null || (declaredMethod = clsM65416a.getDeclaredMethod("init", Context.class, String.class, m65416a("com.umeng.umzid.IZIDCompletionCallback"))) == null) {
                return;
            }
            declaredMethod.invoke(objInvoke, applicationContext, appkey, null);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    private void m65428f() {
        if (FieldManager.allow(C11996d.f68474G)) {
            f68139m = true;
            UMConfigureImpl.registerInterruptFlag();
            UMConfigureImpl.init(this.f68140e);
            f68132f++;
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 要读取 oaid，需等待读取结果.");
            UMConfigureImpl.registerMessageSendListener(new onMessageSendListener() { // from class: com.umeng.commonsdk.internal.c.5
                @Override // com.umeng.commonsdk.utils.onMessageSendListener
                public void onMessageSend() {
                    if (C11936c.this.f68140e != null) {
                        UMWorkDispatch.sendEvent(C11936c.this.f68140e, C11934a.f68122x, C11935b.m65413a(C11936c.this.f68140e).m65414a(), null);
                    }
                    UMConfigureImpl.removeMessageSendListener(this);
                }
            });
            m65419a(this.f68140e, true);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m65430g() {
        if (f68132f <= 0) {
            m65431h();
            m65427e(this.f68140e);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m65431h() {
        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 真实构建条件满足，开始构建业务信封。");
        if (UMUtils.isMainProgress(this.f68140e)) {
            m65429f(this.f68140e);
            UMInnerManager.sendInnerPackage(this.f68140e);
            if (!FieldManager.allow(C11996d.f68514at) && SdkVersion.SDK_TYPE == 0 && UMUtils.isMainProgress(this.f68140e)) {
                Context context = this.f68140e;
                UMWorkDispatch.sendEvent(context, C11934a.f68093G, C11935b.m65413a(context).m65414a(), null, 5000L);
            }
            Context context2 = this.f68140e;
            UMWorkDispatch.sendEvent(context2, C11880q.a.f67716z, CoreProtocol.getInstance(context2), null);
            Context context3 = this.f68140e;
            UMWorkDispatch.sendEvent(context3, C11934a.f68118t, C11935b.m65413a(context3).m65414a(), null);
        }
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void removeCacheData(Object obj) {
    }

    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public JSONObject setupReportData(long j10) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b3  */
    @Override // com.umeng.commonsdk.framework.UMLogDataProtocol
    public void workEvent(Object obj, int i10) throws JSONException, IllegalAccessException, InvocationTargetException {
        SharedPreferences.Editor editorEdit;
        ULog.m65606i("walle", "[internal] workEvent");
        if (C11995c.m65924a()) {
            if (32802 == i10) {
                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 静默模式：进入心跳处理逻辑!");
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jM65926b = C11995c.m65926b(this.f68140e);
                boolean zM65929e = C11995c.m65929e(this.f68140e);
                if (C11995c.m65925a(jM65926b, jCurrentTimeMillis, C11995c.m65922a(this.f68140e))) {
                    if (UMFrUtils.hasEnvelopeFile(this.f68140e, UMLogDataProtocol.UMBusinessType.U_Silent)) {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 静默心跳信封文件已存在，尝试发送之!");
                    } else {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 构建静默心跳信封.");
                        m65421b(this.f68140e);
                    }
                    UMEnvelopeBuild.registerNetReceiver(this.f68140e);
                }
                if (zM65929e) {
                    return;
                }
                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> send REBUILD_DB msg in silent mode.");
                Context context = this.f68140e;
                UMWorkDispatch.sendEvent(context, C11880q.a.f67706p, CoreProtocol.getInstance(context), null, 2000L);
            }
            return;
        }
        boolean z10 = true;
        boolean z11 = false;
        try {
            switch (i10) {
                case C11934a.f68104f /* 32769 */:
                    ULog.m65606i("walle", "[internal] workEvent send envelope");
                    UMInternalManagerAgent.class.getMethod("sendInternalEnvelopeByStateful2", Context.class).invoke(UMInternalManagerAgent.class, this.f68140e);
                    break;
                case C11934a.f68106h /* 32771 */:
                    if (obj != null && (obj instanceof C11940b)) {
                        JSONObject jSONObject = new JSONObject();
                        C11940b c11940b = (C11940b) obj;
                        try {
                            jSONObject.put("le", c11940b.f68151a);
                            jSONObject.put("vol", c11940b.f68152b);
                            jSONObject.put("temp", c11940b.f68153c);
                            jSONObject.put("st", c11940b.f68154d);
                            jSONObject.put("ct", c11940b.f68155e);
                            jSONObject.put("ts", c11940b.f68156f);
                            break;
                        } catch (Throwable unused) {
                        }
                        String string = jSONObject.toString();
                        UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "battery info: " + string);
                        UMInternalUtilsAgent.class.getMethod("saveBattery", Context.class, String.class).invoke(UMInternalUtilsAgent.class, this.f68140e, string);
                        break;
                    }
                    break;
                case C11934a.f68110l /* 32775 */:
                    InfoPreferenceAgent.class.getMethod("saveUA", Context.class, String.class).invoke(InfoPreferenceAgent.class, this.f68140e, (String) obj);
                    break;
                case C11934a.f68112n /* 32777 */:
                    ULog.m65606i("walle", "[internal] workEvent send envelope");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(C11807bt.f67036aT, "1.2.0");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(C11807bt.f67017aA, new JSONObject());
                    JSONObject jSONObjectBuildEnvelopeWithExtHeader = UMEnvelopeBuild.buildEnvelopeWithExtHeader(this.f68140e, jSONObject2, jSONObject3);
                    if (jSONObjectBuildEnvelopeWithExtHeader != null && !jSONObjectBuildEnvelopeWithExtHeader.has("exception")) {
                        ULog.m65606i("walle", "[internal] workEvent send envelope back, result is ok");
                        break;
                    }
                    break;
                case C11934a.f68113o /* 32779 */:
                    Sender.handleEvent(this.f68140e, (C11998b) obj);
                    break;
                case C11934a.f68114p /* 32781 */:
                    if (!UMFrUtils.hasEnvelopeFile(this.f68140e, UMLogDataProtocol.UMBusinessType.U_ZeroEnv)) {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 构建零号报文");
                        m65417a(this.f68140e);
                    } else {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 零号报文信封文件已存在，尝试发送之!");
                    }
                    break;
                case C11934a.f68117s /* 32784 */:
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 零号报文流程，接收到云控配置加载成功通知(成功收到零号报文应答)。");
                    m65428f();
                    f68132f--;
                    m65430g();
                    UMUtils.saveSDKComponent();
                    break;
                case C11934a.f68118t /* 32785 */:
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]接收到消费二级缓存数据通知.");
                    if (!C11809bv.m64793a(this.f68140e).m64804c()) {
                        m65424d();
                        if (!UMWorkDispatch.eventHasExist(C11934a.f68118t)) {
                            Context context2 = this.f68140e;
                            UMWorkDispatch.sendEvent(context2, C11934a.f68118t, C11935b.m65413a(context2).m65414a(), null);
                        }
                    } else {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]已消费完毕,二级缓存数据库为空.");
                    }
                    break;
                case C11934a.f68119u /* 32786 */:
                    UMCrashManager.buildEnvelope(this.f68140e, obj);
                    break;
                case C11934a.f68120v /* 32787 */:
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查动作。");
                    String strM65524a = C11956d.m65524a(this.f68140e, false);
                    String strM65524a2 = C11956d.m65524a(this.f68140e, true);
                    if (!TextUtils.isEmpty(strM65524a)) {
                        File file = new File(strM65524a);
                        if (file.exists() && file.isDirectory()) {
                            z11 = true;
                        }
                    }
                    if (TextUtils.isEmpty(strM65524a2)) {
                        z10 = z11;
                    } else {
                        File file2 = new File(strM65524a2);
                        if (!file2.exists() || !file2.isDirectory()) {
                            z10 = z11;
                        }
                    }
                    if (!z10) {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，没有需要处理的目录，不需要处理。");
                    } else if (!C11954b.m65500a()) {
                        new C11954b(this.f68140e);
                        C11954b.m65501b();
                    } else {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 触发2号仓遗留信封检查，Sender已创建，不需要处理。");
                    }
                    break;
                case C11934a.f68121w /* 32788 */:
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新，触发 伪冷启动。");
                    C11958b.m65550a();
                    m65426e();
                    if (FieldManager.allow(C11996d.f68472E) && !UMWorkDispatch.eventHasExist()) {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 前台计数器功能 打开，触发 5秒周期检查机制");
                        Context context3 = this.f68140e;
                        UMWorkDispatch.sendEventEx(context3, C11880q.a.f67688E, CoreProtocol.getInstance(context3), null, 5000L);
                    }
                    if (FieldManager.allow(C11996d.f68473F)) {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 云控下发参数更新 FirstResume功能 打开，触发 trigger");
                        C11877n.m65110a(this.f68140e).m65130b(this.f68140e);
                    }
                    break;
                case C11934a.f68122x /* 32790 */:
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 成功接收到(OAID)读取结束通知。");
                    f68132f--;
                    m65430g();
                    break;
                case C11934a.f68123y /* 32791 */:
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 正常冷启动流程，接收到云控配置加载成功通知。");
                    UMInnerManager.sendInnerPackage(this.f68140e);
                    if (!FieldManager.allow(C11996d.f68514at) && SdkVersion.SDK_TYPE == 0 && UMUtils.isMainProgress(this.f68140e)) {
                        Context context4 = this.f68140e;
                        UMWorkDispatch.sendEvent(context4, C11934a.f68093G, C11935b.m65413a(context4).m65414a(), null, 5000L);
                    }
                    m65427e(this.f68140e);
                    UMUtils.saveSDKComponent();
                    break;
                case C11934a.f68124z /* 32792 */:
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 保存隐私授权结果.");
                    if (obj instanceof Integer) {
                        int iIntValue = ((Integer) obj).intValue();
                        SharedPreferences sharedPreferences = this.f68140e.getApplicationContext().getSharedPreferences(f68128a, 0);
                        if (sharedPreferences != null) {
                            sharedPreferences.edit().putInt("policyGrantResult", iIntValue).commit();
                        }
                    }
                    break;
                case C11934a.f68087A /* 32793 */:
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 保存preInit执行结果及授权API是否调用结果.");
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject4 = (JSONObject) obj;
                        if (jSONObject4.has(C11934a.f68096J)) {
                            int i11 = jSONObject4.getInt(C11934a.f68096J);
                            int i12 = jSONObject4.getInt(C11934a.f68097K);
                            int i13 = jSONObject4.getInt("policyGrantResult");
                            SharedPreferences sharedPreferences2 = this.f68140e.getApplicationContext().getSharedPreferences(f68128a, 0);
                            if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null) {
                                editorEdit.putInt(f68129b, i11);
                                editorEdit.putInt(f68130c, i12);
                                editorEdit.putInt("policyGrantResult", i13);
                                editorEdit.commit();
                            }
                            File file3 = new File(this.f68140e.getFilesDir().getAbsolutePath() + File.separator + C11811bx.f67187m);
                            if (!file3.exists()) {
                                file3.createNewFile();
                            }
                        }
                    }
                    break;
                case C11934a.f68088B /* 32800 */:
                    File file4 = new File(this.f68140e.getFilesDir().getAbsolutePath() + File.separator + C11811bx.f67187m);
                    if (file4.exists()) {
                        file4.delete();
                    }
                    break;
                case C11934a.f68089C /* 32801 */:
                    SelfChecker.doCheck(this.f68140e);
                    break;
                case C11934a.f68091E /* 32803 */:
                    ConnectivityManager connectivityManager = (ConnectivityManager) this.f68140e.getSystemService("connectivity");
                    if (connectivityManager == null) {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> ConnectivityManager is null!");
                        C11933a.m65395a(false);
                        C11954b.m65499a(false);
                    } else {
                        try {
                            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            if (activeNetworkInfo == null) {
                                UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> NetworkInfo is null!");
                                C11933a.m65395a(false);
                                C11954b.m65499a(false);
                            } else if (activeNetworkInfo.isAvailable()) {
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> network state changed: Available");
                                C11933a.m65395a(true);
                                C11954b.m65499a(true);
                            } else {
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "--->>> network state changed: unAvailable");
                                C11933a.m65395a(false);
                                C11954b.m65499a(false);
                            }
                        } catch (Throwable unused2) {
                            C11933a.m65395a(false);
                            C11954b.m65499a(false);
                            return;
                        }
                    }
                    break;
                case C11934a.f68092F /* 32804 */:
                    m65425d(this.f68140e);
                    break;
                case C11934a.f68093G /* 32805 */:
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "recv CLOUD_CONFIG_TRIGGER msg.");
                    CcgAgent.registerConfigListener(new ConfigListener() { // from class: com.umeng.commonsdk.internal.c.6
                        @Override // com.umeng.ccg.ConfigListener
                        public void onConfigReady(JSONObject jSONObject5) {
                            if (jSONObject5 == null) {
                                UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "onConfigReady: empty config!");
                                return;
                            }
                            UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "onConfigReady:" + jSONObject5.toString());
                            C11904c.m65281a(C11936c.this.f68140e, 201, C11905d.m65287a(), jSONObject5);
                        }
                    });
                    SharedPreferences sharedPreferencesM64612a = C11780au.m64612a(this.f68140e);
                    if (sharedPreferencesM64612a != null) {
                        long j10 = sharedPreferencesM64612a.getLong(C11780au.f66862a, 0L);
                        if (j10 < Long.MAX_VALUE) {
                            j10++;
                        }
                        sharedPreferencesM64612a.edit().putLong(C11780au.f66862a, j10).commit();
                    }
                    CcgAgent.init(this.f68140e);
                    break;
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m65429f(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + File.separator + C11811bx.f67186l);
        if (file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m65423c(final Context context) {
        if (FieldManager.allow(C11996d.f68474G)) {
            m65418a(context, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.3
                @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                public void onGetOaid(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        SharedPreferences sharedPreferences = context.getSharedPreferences(C11973i.f68315a, 0);
                        if (sharedPreferences == null || sharedPreferences.getString(C11973i.f68316b, "").equalsIgnoreCase(str)) {
                            return;
                        }
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 更新本地缓存OAID");
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(C11973i.f68316b, str);
                        editorEdit.commit();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    private void m65426e() {
        if (!f68139m) {
            if (FieldManager.allow(C11996d.f68474G)) {
                f68139m = true;
                m65418a(this.f68140e, new OnGetOaidListener() { // from class: com.umeng.commonsdk.internal.c.4
                    @Override // com.umeng.commonsdk.listener.OnGetOaidListener
                    public void onGetOaid(String str) {
                        UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> OAID云控参数更新(不采集->采集)：采集完成");
                        if (TextUtils.isEmpty(str)) {
                            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> oaid返回null或者空串，不需要 伪冷启动。");
                            return;
                        }
                        try {
                            SharedPreferences sharedPreferences = C11936c.this.f68140e.getSharedPreferences(C11973i.f68315a, 0);
                            if (sharedPreferences != null) {
                                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                editorEdit.putString(C11973i.f68316b, str);
                                editorEdit.commit();
                            }
                        } catch (Throwable unused) {
                        }
                        UMWorkDispatch.sendEvent(C11936c.this.f68140e, C11934a.f68121w, C11935b.m65413a(C11936c.this.f68140e).m65414a(), null);
                    }
                });
                return;
            }
            return;
        }
        if (FieldManager.allow(C11996d.f68474G)) {
            return;
        }
        f68139m = false;
    }

    /* JADX INFO: renamed from: b */
    public static String m65420b() {
        Method method;
        if (!TextUtils.isEmpty(f68138l)) {
            return f68138l;
        }
        Class<?> cls = f68133g;
        if (cls == null || (method = f68134h) == null || f68136j == null) {
            return "";
        }
        try {
            Object objInvoke = method.invoke(cls, null);
            if (objInvoke == null) {
                return "";
            }
            String str = (String) f68136j.invoke(objInvoke, null);
            try {
                f68138l = str;
                return str;
            } catch (Throwable unused) {
                return str;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public String m65432a() {
        Method method;
        if (!TextUtils.isEmpty(f68137k)) {
            return f68137k;
        }
        Class<?> cls = f68133g;
        if (cls == null || (method = f68134h) == null || f68135i == null) {
            return "";
        }
        try {
            Object objInvoke = method.invoke(cls, null);
            if (objInvoke == null) {
                return "";
            }
            String str = (String) f68135i.invoke(objInvoke, this.f68140e);
            try {
                f68137k = str;
                return str;
            } catch (Throwable unused) {
                return str;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65419a(final Context context, final boolean z10) {
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(C11973i.f68315a, 0);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strM64674a = C11793bf.m64674a(context);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(strM64674a) && sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(C11973i.f68317c, (jCurrentTimeMillis2 - jCurrentTimeMillis) + "");
                        editorEdit.commit();
                    }
                    if (sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                        editorEdit2.putString(C11973i.f68316b, strM64674a);
                        editorEdit2.commit();
                    }
                    if (DeviceConfig.isHonorDevice() && sharedPreferences != null) {
                        SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                        editorEdit3.putString(C11967c.f68292b, strM64674a);
                        editorEdit3.commit();
                    }
                    if (z10) {
                        UMConfigureImpl.removeInterruptFlag();
                    }
                } catch (Throwable unused) {
                }
            }
        }).start();
    }

    /* JADX INFO: renamed from: a */
    private static void m65418a(Context context, final OnGetOaidListener onGetOaidListener) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        new Thread(new Runnable() { // from class: com.umeng.commonsdk.internal.c.2
            @Override // java.lang.Runnable
            public void run() {
                String strM64674a = C11793bf.m64674a(applicationContext);
                OnGetOaidListener onGetOaidListener2 = onGetOaidListener;
                if (onGetOaidListener2 != null) {
                    onGetOaidListener2.onGetOaid(strM64674a);
                }
            }
        }).start();
    }

    /* JADX INFO: renamed from: a */
    private static Class<?> m65416a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m65424d() {
        C11809bv c11809bvM64793a = C11809bv.m64793a(this.f68140e);
        C11810bw c11810bwM64798a = c11809bvM64793a.m64798a(C11811bx.f67177c);
        if (c11810bwM64798a != null) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建成真正信封。");
            try {
                String str = c11810bwM64798a.f67169a;
                String str2 = c11810bwM64798a.f67170b;
                JSONObject jSONObjectM65555a = new C11958b().m65555a(this.f68140e.getApplicationContext(), new JSONObject(c11810bwM64798a.f67171c), new JSONObject(c11810bwM64798a.f67172d), c11810bwM64798a.f67173e, str2, c11810bwM64798a.f67174f);
                if (jSONObjectM65555a != null && jSONObjectM65555a.has("exception")) {
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 失败。删除二级缓存记录");
                } else {
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> [有状态]二级缓存记录构建真正信封 成功! 删除二级缓存记录。");
                }
                c11809bvM64793a.m64800a(C11811bx.f67177c, str);
                c11809bvM64793a.m64802b();
            } catch (Throwable unused) {
            }
        }
    }
}
