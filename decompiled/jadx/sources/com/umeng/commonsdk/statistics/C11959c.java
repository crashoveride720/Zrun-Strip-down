package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C11826ck;
import com.umeng.analytics.pro.C11841cz;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C11934a;
import com.umeng.commonsdk.internal.C11935b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C11956d;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.C11970f;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.C11978a;
import com.umeng.commonsdk.statistics.internal.C11980c;
import com.umeng.commonsdk.statistics.internal.InterfaceC11981d;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.statistics.proto.Response;
import com.umeng.commonsdk.utils.C11995c;
import java.io.File;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11959c {

    /* JADX INFO: renamed from: b */
    private static final int f68238b = 1;

    /* JADX INFO: renamed from: c */
    private static final int f68239c = 2;

    /* JADX INFO: renamed from: d */
    private static final int f68240d = 3;

    /* JADX INFO: renamed from: o */
    private static final String f68241o = "thtstart";

    /* JADX INFO: renamed from: p */
    private static final String f68242p = "gkvc";

    /* JADX INFO: renamed from: q */
    private static final String f68243q = "ekvc";

    /* JADX INFO: renamed from: a */
    String f68244a;

    /* JADX INFO: renamed from: f */
    private C11980c f68246f;

    /* JADX INFO: renamed from: g */
    private ImprintHandler f68247g;

    /* JADX INFO: renamed from: h */
    private C11970f f68248h;

    /* JADX INFO: renamed from: i */
    private ImprintHandler.C11964a f68249i;

    /* JADX INFO: renamed from: k */
    private Defcon f68251k;

    /* JADX INFO: renamed from: l */
    private long f68252l;

    /* JADX INFO: renamed from: m */
    private int f68253m;

    /* JADX INFO: renamed from: n */
    private int f68254n;

    /* JADX INFO: renamed from: r */
    private Context f68255r;

    /* JADX INFO: renamed from: e */
    private final int f68245e = 1;

    /* JADX INFO: renamed from: j */
    private ABTest f68250j = null;

    public C11959c(Context context) {
        this.f68248h = null;
        this.f68249i = null;
        this.f68251k = null;
        this.f68252l = 0L;
        this.f68253m = 0;
        this.f68254n = 0;
        this.f68244a = null;
        this.f68255r = context;
        this.f68249i = ImprintHandler.getImprintService(context).m65662c();
        this.f68251k = Defcon.getService(this.f68255r);
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(this.f68255r);
        this.f68252l = sharedPreferences.getLong(f68241o, 0L);
        this.f68253m = sharedPreferences.getInt(f68242p, 0);
        this.f68254n = sharedPreferences.getInt(f68243q, 0);
        this.f68244a = UMEnvelopeBuild.imprintProperty(this.f68255r, "track_list", null);
        ImprintHandler imprintService = ImprintHandler.getImprintService(this.f68255r);
        this.f68247g = imprintService;
        imprintService.m65656a(new InterfaceC11981d() { // from class: com.umeng.commonsdk.statistics.c.1
            @Override // com.umeng.commonsdk.statistics.internal.InterfaceC11981d
            public void onImprintChanged(ImprintHandler.C11964a c11964a) {
                C11959c.this.f68251k.onImprintChanged(c11964a);
                C11959c c11959c = C11959c.this;
                c11959c.f68244a = UMEnvelopeBuild.imprintProperty(c11959c.f68255r, "track_list", null);
            }
        });
        if (!UMConfigure.needSendZcfgEnv(this.f68255r)) {
            this.f68248h = C11970f.m65679a(this.f68255r);
        }
        C11980c c11980c = new C11980c(this.f68255r);
        this.f68246f = c11980c;
        c11980c.m65718a(StatTracer.getInstance(this.f68255r));
    }

    /* JADX INFO: renamed from: a */
    public boolean m65560a(File file) {
        String strM65535c;
        if (file == null) {
            return false;
        }
        try {
            byte[] byteArray = UMFrUtils.toByteArray(file.getPath());
            if (byteArray == null) {
                return false;
            }
            String name = file.getName();
            if (TextUtils.isEmpty(name)) {
                return false;
            }
            C11978a c11978aM65700a = C11978a.m65700a(this.f68255r);
            c11978aM65700a.m65709e(name);
            boolean zM65704a = c11978aM65700a.m65704a(name);
            boolean zM65706b = c11978aM65700a.m65706b(name);
            boolean zM65707c = c11978aM65700a.m65707c(name);
            boolean zM65708d = c11978aM65700a.m65708d(name);
            String strM65537d = C11956d.m65537d(name);
            if (!TextUtils.isEmpty(strM65537d)) {
                strM65535c = C11956d.m65535c(strM65537d);
            } else if (zM65708d) {
                strM65535c = UMServerURL.SILENT_HEART_BEAT;
            } else {
                strM65535c = zM65707c ? UMServerURL.ZCFG_PATH : UMServerURL.PATH_ANALYTICS;
            }
            byte[] bArrM65720a = this.f68246f.m65720a(byteArray, zM65704a, zM65707c, strM65535c);
            int iM65557a = bArrM65720a == null ? 1 : m65557a(bArrM65720a);
            if (UMConfigure.isDebugLog()) {
                if (zM65708d && iM65557a == 2) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "heart beat req: succeed.");
                } else if (zM65707c && iM65557a == 2) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Zero req: succeed.");
                } else if (zM65706b && iM65557a == 2) {
                    MLog.m65561d("本次启动数据: 发送成功!");
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Send instant data: succeed.");
                } else if (zM65704a && iM65557a == 2) {
                    MLog.m65561d("普通统计数据: 发送成功!");
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Send analytics data: succeed.");
                } else if (iM65557a == 2) {
                    UMRTLog.m65380i(UMRTLog.RTLOG_TAG, "Inner req: succeed.");
                }
            }
            if (iM65557a == 2) {
                C11970f c11970f = this.f68248h;
                if (c11970f != null) {
                    c11970f.m65690e();
                }
                StatTracer.getInstance(this.f68255r).saveSate();
                if (zM65708d) {
                    String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f68255r, "iss", "");
                    if (!TextUtils.isEmpty(strImprintProperty)) {
                        if ("1".equalsIgnoreCase(strImprintProperty)) {
                            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 更新静默心跳最后一次成功请求时间.");
                            C11995c.m65923a(this.f68255r, System.currentTimeMillis());
                        } else if ("0".equalsIgnoreCase(strImprintProperty)) {
                            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 静默模式 -> 正常模式。重置 last req time");
                            C11995c.m65923a(this.f68255r, 0L);
                            C11995c.m65928d(this.f68255r);
                        }
                    }
                }
            } else if (iM65557a == 3) {
                StatTracer.getInstance(this.f68255r).saveSate();
                if (zM65707c) {
                    FieldManager.m65353a().m65355a(this.f68255r);
                    UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "--->>> 零号报文应答内容报错!!! ，特殊处理!，继续正常流程。");
                    Context context = this.f68255r;
                    UMWorkDispatch.sendEvent(context, C11934a.f68117s, C11935b.m65413a(context).m65414a(), null);
                    return true;
                }
            }
            return iM65557a == 2;
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(this.f68255r, th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private int m65557a(byte[] bArr) {
        Response response = new Response();
        try {
            new C11826ck(new C11841cz.a()).m64893a(response, bArr);
            if (response.resp_code == 1) {
                this.f68247g.m65661b(response.getImprint());
                this.f68247g.m65663d();
            }
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(this.f68255r, th2);
        }
        return response.resp_code == 1 ? 2 : 3;
    }
}
