package com.efs.sdk.net;

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.efs.sdk.net.p246a.C8471a;
import com.efs.sdk.net.p246a.C8481b;
import com.efs.sdk.net.p246a.C8482c;
import com.efs.sdk.net.p246a.C8483d;
import com.efs.sdk.net.p248b.C8484a;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class OkHttpListener extends EventListener {

    /* JADX INFO: renamed from: a */
    private static AtomicInteger f41254a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    private String f41255b;

    /* JADX INFO: renamed from: c */
    private boolean f41256c;

    /* JADX INFO: renamed from: d */
    private List f41257d = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:106:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:118:0x0187 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:25:0x009a, B:27:0x00a9, B:30:0x00b0, B:32:0x00b6, B:34:0x00c2, B:36:0x00ce, B:39:0x00d8, B:43:0x00e7, B:47:0x0122, B:52:0x0133, B:56:0x013e, B:64:0x015f, B:66:0x0177, B:60:0x014b, B:62:0x0155, B:46:0x010b, B:50:0x012d, B:67:0x017c), top: B:114:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2 A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:25:0x009a, B:27:0x00a9, B:30:0x00b0, B:32:0x00b6, B:34:0x00c2, B:36:0x00ce, B:39:0x00d8, B:43:0x00e7, B:47:0x0122, B:52:0x0133, B:56:0x013e, B:64:0x015f, B:66:0x0177, B:60:0x014b, B:62:0x0155, B:46:0x010b, B:50:0x012d, B:67:0x017c), top: B:114:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ce A[Catch: all -> 0x0107, TRY_LEAVE, TryCatch #2 {all -> 0x0107, blocks: (B:25:0x009a, B:27:0x00a9, B:30:0x00b0, B:32:0x00b6, B:34:0x00c2, B:36:0x00ce, B:39:0x00d8, B:43:0x00e7, B:47:0x0122, B:52:0x0133, B:56:0x013e, B:64:0x015f, B:66:0x0177, B:60:0x014b, B:62:0x0155, B:46:0x010b, B:50:0x012d, B:67:0x017c), top: B:114:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8 A[Catch: all -> 0x0107, TRY_ENTER, TryCatch #2 {all -> 0x0107, blocks: (B:25:0x009a, B:27:0x00a9, B:30:0x00b0, B:32:0x00b6, B:34:0x00c2, B:36:0x00ce, B:39:0x00d8, B:43:0x00e7, B:47:0x0122, B:52:0x0133, B:56:0x013e, B:64:0x015f, B:66:0x0177, B:60:0x014b, B:62:0x0155, B:46:0x010b, B:50:0x012d, B:67:0x017c), top: B:114:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x010b A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:25:0x009a, B:27:0x00a9, B:30:0x00b0, B:32:0x00b6, B:34:0x00c2, B:36:0x00ce, B:39:0x00d8, B:43:0x00e7, B:47:0x0122, B:52:0x0133, B:56:0x013e, B:64:0x015f, B:66:0x0177, B:60:0x014b, B:62:0x0155, B:46:0x010b, B:50:0x012d, B:67:0x017c), top: B:114:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x012c  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:25:0x009a, B:27:0x00a9, B:30:0x00b0, B:32:0x00b6, B:34:0x00c2, B:36:0x00ce, B:39:0x00d8, B:43:0x00e7, B:47:0x0122, B:52:0x0133, B:56:0x013e, B:64:0x015f, B:66:0x0177, B:60:0x014b, B:62:0x0155, B:46:0x010b, B:50:0x012d, B:67:0x017c), top: B:114:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0133 A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:25:0x009a, B:27:0x00a9, B:30:0x00b0, B:32:0x00b6, B:34:0x00c2, B:36:0x00ce, B:39:0x00d8, B:43:0x00e7, B:47:0x0122, B:52:0x0133, B:56:0x013e, B:64:0x015f, B:66:0x0177, B:60:0x014b, B:62:0x0155, B:46:0x010b, B:50:0x012d, B:67:0x017c), top: B:114:0x009a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x013b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0175  */
    /* JADX WARN: Code duplicated, block: B:69:0x0182  */
    /* JADX WARN: Code duplicated, block: B:70:0x0184  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d4  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x010b, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m44757a(C8483d c8483d, C8482c c8482c, EfsJSONLog efsJSONLog) {
        boolean z10;
        boolean zM44787a;
        int extraDataRate;
        JSONArray jSONArray;
        HashMap map;
        int i10;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        boolean zStartsWith;
        String str;
        int iOptInt;
        Uri uri;
        int port;
        String str2;
        try {
            SharedPreferences sharedPreferences = ControllerCenter.getGlobalEnvStruct().mAppContext.getSharedPreferences("net_launch" + ProcessUtil.getCurrentProcessName(), 0);
            String str3 = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date(System.currentTimeMillis()));
            if (sharedPreferences != null) {
                int i11 = sharedPreferences.getInt(str3, 0);
                if (!SamplingWhiteListUtil.isHitWL() && NetManager.getNetConfigManager().getDayLimit() != -1 && i11 >= NetManager.getNetConfigManager().getDayLimit()) {
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        Map<String, Object> strategyMap = NetManager.getReporter().getStrategyMap();
        boolean zM44787a2 = C8484a.m44787a(NetManager.getNetConfigManager().getDataRate());
        String strM44754a = "";
        if (strategyMap == null || strategyMap.size() != 2) {
            z10 = false;
            zM44787a = false;
        } else {
            try {
                zM44787a = C8484a.m44787a(((Integer) strategyMap.get("rate")).intValue());
                if (zM44787a2 || zM44787a) {
                    try {
                        jSONArray = (JSONArray) strategyMap.get("stra");
                        map = new HashMap();
                        if (jSONArray != null && jSONArray.length() > 0) {
                            for (i10 = 0; i10 < jSONArray.length(); i10++) {
                                jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                                if (!TextUtils.isEmpty(c8483d.f41326B)) {
                                    strOptString = jSONObjectOptJSONObject.optString(C11807bt.f67030aN);
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        zStartsWith = strOptString.startsWith("^");
                                        str = c8483d.f41326B;
                                        if (!zStartsWith) {
                                            uri = Uri.parse(str);
                                            port = uri.getPort();
                                            if (port >= 0 || port > 65535) {
                                                str2 = uri.getHost() + uri.getPath();
                                            } else {
                                                str2 = uri.getHost() + SystemInfoUtil.COLON + port + uri.getPath();
                                            }
                                            if (C8484a.m44785a(str2).equalsIgnoreCase(strOptString)) {
                                                iOptInt = jSONObjectOptJSONObject.optInt(C11807bt.f67027aK, -1);
                                                if (iOptInt == -1 && iOptInt <= 3) {
                                                    int iOptInt2 = jSONObjectOptJSONObject.optInt("s", -1);
                                                    if (iOptInt2 != 0) {
                                                        if (iOptInt2 == 2 && NetManager.getNetConfigManager().getNetRequestBodyCollectState()) {
                                                            if (!TextUtils.isEmpty(c8482c.f41293h)) {
                                                            }
                                                        }
                                                    }
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append(jSONObjectOptJSONObject.optInt(C11807bt.f67025aI));
                                                    map.put(sb2.toString(), "");
                                                }
                                            }
                                        } else if (Pattern.matches(strOptString, str)) {
                                            iOptInt = jSONObjectOptJSONObject.optInt(C11807bt.f67027aK, -1);
                                            if (iOptInt == -1) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (map.size() != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            try {
                                NetManager.getNetConfigManager().setStrategyHitCurrentProcess(true);
                            } catch (Throwable th2) {
                                th = th2;
                                th.printStackTrace();
                            }
                        }
                        strM44754a = m44754a(map, zM44787a2, zM44787a);
                    } catch (Throwable th3) {
                        th = th3;
                        z10 = false;
                    }
                } else {
                    try {
                        if (!SamplingWhiteListUtil.isHitWL()) {
                            return;
                        }
                        jSONArray = (JSONArray) strategyMap.get("stra");
                        map = new HashMap();
                        if (jSONArray != null) {
                            while (i10 < jSONArray.length()) {
                                jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                                if (!TextUtils.isEmpty(c8483d.f41326B)) {
                                    strOptString = jSONObjectOptJSONObject.optString(C11807bt.f67030aN);
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        zStartsWith = strOptString.startsWith("^");
                                        str = c8483d.f41326B;
                                        if (!zStartsWith) {
                                            uri = Uri.parse(str);
                                            port = uri.getPort();
                                            if (port >= 0) {
                                                str2 = uri.getHost() + uri.getPath();
                                            } else {
                                                str2 = uri.getHost() + uri.getPath();
                                            }
                                            if (C8484a.m44785a(str2).equalsIgnoreCase(strOptString)) {
                                                iOptInt = jSONObjectOptJSONObject.optInt(C11807bt.f67027aK, -1);
                                                if (iOptInt == -1) {
                                                }
                                            }
                                        } else if (Pattern.matches(strOptString, str)) {
                                            iOptInt = jSONObjectOptJSONObject.optInt(C11807bt.f67027aK, -1);
                                            if (iOptInt == -1) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (map.size() != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            NetManager.getNetConfigManager().setStrategyHitCurrentProcess(true);
                        }
                        strM44754a = m44754a(map, zM44787a2, zM44787a);
                    } catch (Throwable th4) {
                        th = th4;
                        z10 = false;
                        th.printStackTrace();
                        if (TextUtils.isEmpty(strM44754a)) {
                            strM44754a = m44754a((Map<String, String>) new HashMap(), zM44787a2, false);
                        }
                        efsJSONLog.put("dx", strM44754a);
                        if (SamplingWhiteListUtil.isHitWL()) {
                            m44756a(efsJSONLog);
                            return;
                        }
                        if (z10) {
                            if (zM44787a2) {
                            }
                            m44756a(efsJSONLog);
                            return;
                        } else if (NetManager.getNetConfigManager().getExtraRateFlag() != 1) {
                            if (NetManager.getNetConfigManager().isStrategyHitCurrentProcess()) {
                                return;
                            } else {
                                return;
                            }
                        } else if (zM44787a2) {
                            m44756a(efsJSONLog);
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                z10 = false;
                zM44787a = false;
            }
        }
        if (TextUtils.isEmpty(strM44754a)) {
            strM44754a = m44754a((Map<String, String>) new HashMap(), zM44787a2, false);
        }
        efsJSONLog.put("dx", strM44754a);
        if (SamplingWhiteListUtil.isHitWL()) {
            m44756a(efsJSONLog);
            return;
        }
        if (z10) {
            if (!zM44787a2 || zM44787a) {
                m44756a(efsJSONLog);
                return;
            }
            return;
        }
        if (NetManager.getNetConfigManager().getExtraRateFlag() != 1) {
            if (zM44787a2) {
                m44756a(efsJSONLog);
            }
        } else {
            if (NetManager.getNetConfigManager().isStrategyHitCurrentProcess() || (extraDataRate = NetManager.getNetConfigManager().getExtraDataRate()) == 0) {
                return;
            }
            if (extraDataRate != 100000 && new Random().nextInt(ComplexPt.TEN_THOUSAND) > extraDataRate) {
                return;
            }
            m44756a(efsJSONLog);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m44759b() {
        try {
            final C8483d c8483dM44764c = C8471a.m44760a().m44764c(this.f41255b);
            final C8482c c8482cM44762a = C8471a.m44760a().m44762a(this.f41255b);
            if (c8483dM44764c == null || c8482cM44762a == null) {
                return;
            }
            Map<String, Long> map = c8483dM44764c.f41329E;
            Map<String, Long> map2 = c8483dM44764c.f41330F;
            Log.m44029i("NetTrace-Listener", c8482cM44762a.toString());
            if (TextUtils.isEmpty(c8483dM44764c.f41326B)) {
                Log.m44021d("NetTrace-Listener", "url is null.");
                return;
            }
            final EfsJSONLog efsJSONLog = new EfsJSONLog("netperf");
            if (map.containsKey(C8483d.f41302d)) {
                efsJSONLog.put("wd_dns", map.get(C8483d.f41302d));
            }
            if (map.containsKey(C8483d.f41303e)) {
                efsJSONLog.put("wd_dnstm", map.get(C8483d.f41303e));
            }
            if (map2.containsKey(C8483d.f41318t)) {
                efsJSONLog.put("wl_dns", map2.get(C8483d.f41318t));
            }
            if (map.containsKey(C8483d.f41304f)) {
                efsJSONLog.put("wd_tcp", map.get(C8483d.f41304f));
            }
            if (map.containsKey(C8483d.f41307i)) {
                efsJSONLog.put("wd_tcptm", map.get(C8483d.f41307i));
            }
            if (map2.containsKey(C8483d.f41320v)) {
                efsJSONLog.put("wl_tcp", map2.get(C8483d.f41320v));
            }
            if (map.containsKey(C8483d.f41305g)) {
                efsJSONLog.put("wd_ssl", map.get(C8483d.f41305g));
            }
            if (map.containsKey(C8483d.f41306h)) {
                efsJSONLog.put("wd_ssltm", map.get(C8483d.f41306h));
            }
            if (map2.containsKey(C8483d.f41319u)) {
                efsJSONLog.put("wl_ssl", map2.get(C8483d.f41319u));
            }
            if (map.containsKey(C8483d.f41309k)) {
                efsJSONLog.put("wd_ds", map.get(C8483d.f41309k));
            }
            if (map.containsKey(C8483d.f41312n)) {
                efsJSONLog.put("wd_dstm", map.get(C8483d.f41312n));
            }
            if (map2.containsKey(C8483d.f41321w) && map2.containsKey(C8483d.f41322x)) {
                efsJSONLog.put("wl_ds", Long.valueOf(map2.get(C8483d.f41321w).longValue() + map2.get(C8483d.f41322x).longValue()));
            }
            if (map.containsKey(C8483d.f41313o)) {
                efsJSONLog.put("wd_srt", map.get(C8483d.f41313o));
            }
            if (map.containsKey(C8483d.f41316r)) {
                efsJSONLog.put("wd_srttm", map.get(C8483d.f41316r));
            }
            if (map2.containsKey(C8483d.f41323y) && map2.containsKey(C8483d.f41324z)) {
                efsJSONLog.put("wl_srt", Long.valueOf(map2.get(C8483d.f41323y).longValue() + map2.get(C8483d.f41324z).longValue()));
            }
            String[] strArrSplit = c8483dM44764c.f41326B.split("\\?");
            String str = strArrSplit != null ? strArrSplit[0] : null;
            List list = this.f41257d;
            if (list == null || str == null || list.contains(str)) {
                efsJSONLog.put("wd_ttfb", 0);
                efsJSONLog.put("wd_ttfbtm", 0);
                efsJSONLog.put("wl_ttfb", 0);
            } else {
                this.f41257d.add(str);
                if (map.containsKey(C8483d.f41312n)) {
                    efsJSONLog.put("wd_ttfb", map.get(C8483d.f41312n));
                } else if (map.containsKey(C8483d.f41310l)) {
                    efsJSONLog.put("wd_ttfb", map.get(C8483d.f41310l));
                }
                if (map.containsKey(C8483d.f41313o)) {
                    efsJSONLog.put("wd_ttfbtm", map.get(C8483d.f41313o));
                }
                if (map.containsKey(C8483d.f41313o)) {
                    if (map.containsKey(C8483d.f41312n)) {
                        efsJSONLog.put("wl_ttfb", Long.valueOf(map.get(C8483d.f41313o).longValue() - map.get(C8483d.f41312n).longValue()));
                    } else if (map.containsKey(C8483d.f41310l)) {
                        efsJSONLog.put("wl_ttfb", Long.valueOf(map.get(C8483d.f41313o).longValue() - map.get(C8483d.f41310l).longValue()));
                    }
                }
            }
            if (map.containsKey(C8483d.f41299a)) {
                efsJSONLog.put("wd_rt", map.get(C8483d.f41299a));
            }
            if (map.containsKey(C8483d.f41300b)) {
                efsJSONLog.put("wd_rttm", map.get(C8483d.f41300b));
            }
            if (map2.containsKey(C8483d.f41317s)) {
                efsJSONLog.put("wl_rt", map2.get(C8483d.f41317s));
            }
            efsJSONLog.put("wk_res", c8482cM44762a.f41288c);
            efsJSONLog.put("wk_res_ori", c8483dM44764c.f41326B);
            efsJSONLog.put("wk_ip", c8483dM44764c.f41327C);
            efsJSONLog.put("wk_method", c8482cM44762a.f41290e);
            efsJSONLog.put("wk_rc", Integer.valueOf(c8482cM44762a.f41294i));
            efsJSONLog.put("wl_up", Long.valueOf(c8482cM44762a.f41292g));
            efsJSONLog.put("wl_down", Long.valueOf(c8482cM44762a.f41298m));
            efsJSONLog.put("wl_total", Long.valueOf(c8482cM44762a.f41292g + c8482cM44762a.f41298m));
            C8481b.m44783a(new Runnable() { // from class: com.efs.sdk.net.OkHttpListener.2
                @Override // java.lang.Runnable
                public final void run() {
                    Map<String, String> map3;
                    Map<String, String> map4;
                    try {
                        try {
                            String strM44785a = C8484a.m44785a((c8483dM44764c.f41329E.containsKey(C8483d.f41299a) ? String.valueOf(c8483dM44764c.f41329E.get(C8483d.f41299a)) : "") + ControllerCenter.getGlobalEnvStruct().getAppid() + ControllerCenter.getGlobalEnvStruct().getSecret());
                            if (NetManager.getNetConfigManager().getNetRequestBodyCollectState() && !TextUtils.isEmpty(c8482cM44762a.f41293h)) {
                                efsJSONLog.put("wk_bd", C8484a.m44786a(C8484a.m44788a(c8482cM44762a.f41293h.getBytes(), strM44785a.getBytes())));
                            }
                            if (NetManager.getNetConfigManager().getNetResponseBodyCollectState() && !TextUtils.isEmpty(c8482cM44762a.f41296k)) {
                                efsJSONLog.put("wk_res_bd", C8484a.m44786a(C8484a.m44788a(c8482cM44762a.f41296k.getBytes(), strM44785a.getBytes())));
                            }
                            if (NetManager.getNetConfigManager().getNetRequestHeaderCollectState() && (map4 = c8482cM44762a.f41291f) != null && !map4.isEmpty()) {
                                efsJSONLog.put("wk_req_hd", C8484a.m44786a(C8484a.m44788a(new JSONObject(c8482cM44762a.f41291f).toString().getBytes(), strM44785a.getBytes())));
                            }
                            if (NetManager.getNetConfigManager().getNetResponseHeaderCollectState() && (map3 = c8482cM44762a.f41297l) != null && !map3.isEmpty()) {
                                efsJSONLog.put("wk_res_hd", C8484a.m44786a(C8484a.m44788a(new JSONObject(c8482cM44762a.f41297l).toString().getBytes(), strM44785a.getBytes())));
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        OkHttpListener.m44757a(c8483dM44764c, c8482cM44762a, efsJSONLog);
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
            });
            C8471a.m44760a().m44765d(this.f41255b);
            C8471a.m44760a().m44763b(this.f41255b);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static EventListener.Factory get() {
        return new EventListener.Factory() { // from class: com.efs.sdk.net.OkHttpListener.1
            @Override // okhttp3.EventListener.Factory
            public final EventListener create(Call call) {
                return new OkHttpListener();
            }
        };
    }

    @Override // okhttp3.EventListener
    public void callEnd(Call call) {
        super.callEnd(call);
        try {
            Log.m44021d("NetTrace-Listener", "callEnd");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "callEnd net enable false.");
                return;
            }
            m44758a(C8483d.f41300b);
            m44755a();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void callFailed(Call call, IOException iOException) {
        super.callFailed(call, iOException);
        try {
            Log.m44021d("NetTrace-Listener", "callFailed");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "callFailed net enable false.");
                return;
            }
            m44758a(C8483d.f41301c);
            m44755a();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void callStart(Call call) {
        super.callStart(call);
        try {
            Log.m44021d("NetTrace-Listener", "callStart");
            if (NetManager.getNetConfigManager() != null && NetManager.getNetConfigManager().enableTracer()) {
                this.f41256c = true;
            }
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "callStart net enable false.");
                return;
            }
            this.f41255b = String.valueOf(f41254a.getAndIncrement());
            Log.m44029i("NetTrace-Listener", "requestId is" + this.f41255b);
            m44758a(C8483d.f41299a);
            String string = call.request().url().toString();
            try {
                C8483d c8483dM44764c = C8471a.m44760a().m44764c(this.f41255b);
                if (c8483dM44764c != null) {
                    c8483dM44764c.f41326B = string;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void connectEnd(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        try {
            Log.m44021d("NetTrace-Listener", "connectEnd");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "connectEnd net enable false.");
                return;
            }
            m44758a(C8483d.f41307i);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void connectFailed(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        try {
            Log.m44021d("NetTrace-Listener", "connectFailed");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "connectFailed net enable false.");
                return;
            }
            m44758a(C8483d.f41308j);
            m44755a();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void connectStart(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.connectStart(call, inetSocketAddress, proxy);
        try {
            Log.m44021d("NetTrace-Listener", "connectStart");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "connectStart net enable false.");
                return;
            }
            m44758a(C8483d.f41304f);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(Call call, Connection connection) {
        super.connectionAcquired(call, connection);
        try {
            Log.m44021d("NetTrace-Listener", "connectionAcquired");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "callStart net enable false.");
                return;
            }
            InetAddress inetAddress = connection.socket().getInetAddress();
            if (inetAddress != null) {
                String hostAddress = inetAddress.getHostAddress();
                try {
                    C8483d c8483dM44764c = C8471a.m44760a().m44764c(this.f41255b);
                    if (c8483dM44764c != null) {
                        c8483dM44764c.f41327C = hostAddress;
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(Call call, String str, List<InetAddress> list) {
        super.dnsEnd(call, str, list);
        try {
            Log.m44021d("NetTrace-Listener", "dnsEnd");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "dnsEnd net enable false.");
                return;
            }
            m44758a(C8483d.f41303e);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void dnsStart(Call call, String str) {
        super.dnsStart(call, str);
        try {
            Log.m44021d("NetTrace-Listener", "dnsStart");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "dnsStart net enable false.");
                return;
            }
            m44758a(C8483d.f41302d);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(Call call, long j10) {
        super.requestBodyEnd(call, j10);
        try {
            Log.m44021d("NetTrace-Listener", "requestBodyEnd");
            call.request().body();
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "requestBodyEnd net enable false.");
                return;
            }
            m44758a(C8483d.f41312n);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(Call call) {
        super.requestBodyStart(call);
        try {
            Log.m44021d("NetTrace-Listener", "requestBodyStart");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "requestBodyStart net enable false.");
                return;
            }
            m44758a(C8483d.f41311m);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(Call call, Request request) {
        super.requestHeadersEnd(call, request);
        try {
            Log.m44021d("NetTrace-Listener", "requestHeadersEnd");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "requestHeadersEnd net enable false.");
                return;
            }
            m44758a(C8483d.f41310l);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(Call call) {
        super.requestHeadersStart(call);
        try {
            Log.m44021d("NetTrace-Listener", "requestHeadersStart");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "requestHeadersStart net enable false.");
                return;
            }
            m44758a(C8483d.f41309k);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(Call call, long j10) {
        super.responseBodyEnd(call, j10);
        try {
            Log.m44021d("NetTrace-Listener", "responseBodyEnd");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "responseBodyEnd net enable false.");
                return;
            }
            m44758a(C8483d.f41316r);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(Call call) {
        super.responseBodyStart(call);
        try {
            Log.m44021d("NetTrace-Listener", "responseBodyStart");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "responseBodyStart net enable false.");
                return;
            }
            m44758a(C8483d.f41315q);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(Call call, Response response) {
        super.responseHeadersEnd(call, response);
        try {
            Log.m44021d("NetTrace-Listener", "responseHeadersEnd");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "responseHeadersEnd net enable false.");
                return;
            }
            m44758a(C8483d.f41314p);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(Call call) {
        super.responseHeadersStart(call);
        try {
            Log.m44021d("NetTrace-Listener", "responseHeadersStart");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "responseHeadersStart net enable false.");
                return;
            }
            m44758a(C8483d.f41313o);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(Call call, Handshake handshake) {
        super.secureConnectEnd(call, handshake);
        try {
            Log.m44021d("NetTrace-Listener", "secureConnectEnd");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "secureConnectEnd net enable false.");
                return;
            }
            m44758a(C8483d.f41306h);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(Call call) {
        super.secureConnectStart(call);
        try {
            Log.m44021d("NetTrace-Listener", "secureConnectStart");
            if (!this.f41256c && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m44021d("NetTrace-Listener", "secureConnectStart net enable false.");
                return;
            }
            m44758a(C8483d.f41305g);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m44755a() {
        try {
            C8483d c8483dM44764c = C8471a.m44760a().m44764c(this.f41255b);
            if (c8483dM44764c != null) {
                Map<String, Long> map = c8483dM44764c.f41329E;
                Map<String, Long> map2 = c8483dM44764c.f41330F;
                map2.put(C8483d.f41317s, Long.valueOf(C8484a.m44784a(map, C8483d.f41299a, C8483d.f41300b)));
                map2.put(C8483d.f41318t, Long.valueOf(C8484a.m44784a(map, C8483d.f41302d, C8483d.f41303e)));
                map2.put(C8483d.f41319u, Long.valueOf(C8484a.m44784a(map, C8483d.f41305g, C8483d.f41306h)));
                map2.put(C8483d.f41320v, Long.valueOf(C8484a.m44784a(map, C8483d.f41304f, C8483d.f41307i)));
                map2.put(C8483d.f41321w, Long.valueOf(C8484a.m44784a(map, C8483d.f41309k, C8483d.f41310l)));
                map2.put(C8483d.f41322x, Long.valueOf(C8484a.m44784a(map, C8483d.f41311m, C8483d.f41312n)));
                map2.put(C8483d.f41323y, Long.valueOf(C8484a.m44784a(map, C8483d.f41313o, C8483d.f41314p)));
                map2.put(C8483d.f41324z, Long.valueOf(C8484a.m44784a(map, C8483d.f41315q, C8483d.f41316r)));
                m44759b();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m44756a(EfsJSONLog efsJSONLog) {
        try {
            EfsReporter reporter = NetManager.getReporter();
            if (reporter != null) {
                reporter.send(efsJSONLog);
                if (SamplingWhiteListUtil.isHitWL()) {
                    return;
                }
                SharedPreferences sharedPreferences = ControllerCenter.getGlobalEnvStruct().mAppContext.getSharedPreferences("net_launch" + ProcessUtil.getCurrentProcessName(), 0);
                String str = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date(System.currentTimeMillis()));
                if (sharedPreferences != null) {
                    int i10 = sharedPreferences.getInt(str, 0);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    if (editorEdit != null) {
                        editorEdit.putInt(str, i10 + 1);
                        editorEdit.apply();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m44754a(Map<String, String> map, boolean z10, boolean z11) {
        try {
            StringBuilder sb2 = new StringBuilder();
            if (!SamplingWhiteListUtil.isHitWL()) {
                sb2.append("0");
            } else {
                sb2.append("1");
            }
            sb2.append("|");
            sb2.append(NetManager.getNetConfigManager().getExtraRateFlag());
            if (map.size() != 0 && !z10 && z11) {
                sb2.append("|1");
            } else {
                sb2.append("|0");
            }
            sb2.append("|");
            sb2.append(new JSONObject(map).toString());
            return C8484a.m44786a(C8484a.m44788a(sb2.toString().getBytes(), ControllerCenter.getGlobalEnvStruct().getSecret().getBytes()));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private void m44758a(String str) {
        Map<String, Long> map;
        try {
            C8483d c8483dM44764c = C8471a.m44760a().m44764c(this.f41255b);
            if (c8483dM44764c == null || (map = c8483dM44764c.f41329E) == null) {
                return;
            }
            map.put(str, Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
