package com.baidu.navisdk.util.statistic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.base.C4984b;
import com.baidu.navisdk.module.base.C4985c;
import com.baidu.navisdk.module.statistics.InterfaceC5338b;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.ccg.C11902a;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class LightNaviStatItem extends AbstractC4595f implements InterfaceC5338b {

    /* JADX INFO: renamed from: p0 */
    private static LightNaviStatItem f35251p0;

    /* JADX INFO: renamed from: A */
    private float f35252A;

    /* JADX INFO: renamed from: B */
    private boolean f35253B;

    /* JADX INFO: renamed from: C */
    private BroadcastReceiver f35254C;

    /* JADX INFO: renamed from: D */
    private Intent f35255D;

    /* JADX INFO: renamed from: E */
    private long f35256E;

    /* JADX INFO: renamed from: F */
    private Bundle f35257F;

    /* JADX INFO: renamed from: G */
    private Bundle f35258G;

    /* JADX INFO: renamed from: H */
    private long f35259H;

    /* JADX INFO: renamed from: I */
    private long f35260I;

    /* JADX INFO: renamed from: J */
    private long f35261J;

    /* JADX INFO: renamed from: K */
    private int f35262K;

    /* JADX INFO: renamed from: L */
    private int f35263L;

    /* JADX INFO: renamed from: M */
    private int f35264M;

    /* JADX INFO: renamed from: N */
    private boolean f35265N;

    /* JADX INFO: renamed from: O */
    private long f35266O;

    /* JADX INFO: renamed from: P */
    private long f35267P;

    /* JADX INFO: renamed from: Q */
    public int f35268Q;

    /* JADX INFO: renamed from: R */
    public int f35269R;

    /* JADX INFO: renamed from: S */
    public int f35270S;

    /* JADX INFO: renamed from: T */
    public int f35271T;

    /* JADX INFO: renamed from: U */
    public int f35272U;

    /* JADX INFO: renamed from: V */
    public int f35273V;

    /* JADX INFO: renamed from: W */
    public int f35274W;

    /* JADX INFO: renamed from: X */
    public int f35275X;

    /* JADX INFO: renamed from: Y */
    public int f35276Y;

    /* JADX INFO: renamed from: Z */
    public int f35277Z;

    /* JADX INFO: renamed from: a0 */
    public int f35278a0;

    /* JADX INFO: renamed from: b0 */
    public int f35279b0;

    /* JADX INFO: renamed from: c0 */
    public int f35280c0;

    /* JADX INFO: renamed from: d0 */
    public int f35281d0;

    /* JADX INFO: renamed from: e0 */
    public int f35282e0;

    /* JADX INFO: renamed from: f0 */
    public int f35283f0;

    /* JADX INFO: renamed from: g0 */
    public int f35284g0;

    /* JADX INFO: renamed from: h0 */
    public int f35285h0;

    /* JADX INFO: renamed from: i0 */
    public int f35286i0;

    /* JADX INFO: renamed from: j */
    private long f35287j;

    /* JADX INFO: renamed from: j0 */
    public int f35288j0;

    /* JADX INFO: renamed from: k */
    private long f35289k;

    /* JADX INFO: renamed from: k0 */
    public int f35290k0;

    /* JADX INFO: renamed from: l */
    private int f35291l;

    /* JADX INFO: renamed from: l0 */
    public int f35292l0;

    /* JADX INFO: renamed from: m */
    private boolean f35293m;

    /* JADX INFO: renamed from: m0 */
    public int f35294m0;

    /* JADX INFO: renamed from: n */
    private long f35295n;

    /* JADX INFO: renamed from: n0 */
    public int f35296n0;

    /* JADX INFO: renamed from: o */
    private int f35297o;

    /* JADX INFO: renamed from: o0 */
    private String f35298o0;

    /* JADX INFO: renamed from: p */
    private int f35299p;

    /* JADX INFO: renamed from: q */
    private long f35300q;

    /* JADX INFO: renamed from: r */
    private long f35301r;

    /* JADX INFO: renamed from: s */
    private boolean f35302s;

    /* JADX INFO: renamed from: t */
    private long f35303t;

    /* JADX INFO: renamed from: u */
    private long f35304u;

    /* JADX INFO: renamed from: v */
    private long f35305v;

    /* JADX INFO: renamed from: w */
    private String f35306w;

    /* JADX INFO: renamed from: x */
    private int f35307x;

    /* JADX INFO: renamed from: y */
    private long f35308y;

    /* JADX INFO: renamed from: z */
    private float f35309z;

    private LightNaviStatItem(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35291l = 8;
        this.f35293m = false;
        this.f35295n = 0L;
        this.f35297o = 0;
        this.f35299p = 0;
        this.f35300q = -1L;
        this.f35301r = 0L;
        this.f35302s = false;
        this.f35307x = 0;
        this.f35308y = 0L;
        this.f35309z = LlmConfig.TEMPERATURE_MIN;
        this.f35252A = LlmConfig.TEMPERATURE_MIN;
        this.f35253B = false;
        this.f35254C = null;
        this.f35255D = null;
        this.f35256E = 0L;
        this.f35257F = new Bundle();
        this.f35258G = new Bundle();
        this.f35259H = 0L;
        this.f35260I = 0L;
        this.f35261J = 0L;
        this.f35262K = 0;
        this.f35263L = 3;
        this.f35264M = -1;
        this.f35265N = false;
        this.f35266O = System.currentTimeMillis();
        this.f35267P = 0L;
        this.f35268Q = -1;
        this.f35269R = -1;
        this.f35270S = -1;
        this.f35271T = -1;
        this.f35272U = -1;
        this.f35273V = -1;
        this.f35274W = -1;
        this.f35275X = -1;
        this.f35276Y = -1;
        this.f35277Z = -1;
        this.f35278a0 = -1;
        this.f35279b0 = -1;
        this.f35280c0 = -1;
        this.f35281d0 = -1;
        this.f35282e0 = -1;
        this.f35283f0 = -1;
        this.f35284g0 = -1;
        this.f35285h0 = -1;
        this.f35286i0 = -1;
        this.f35288j0 = -1;
        this.f35290k0 = -1;
        this.f35292l0 = -1;
        this.f35294m0 = -1;
        this.f35296n0 = -1;
        this.f35298o0 = null;
    }

    /* JADX INFO: renamed from: q */
    private void m38871q() {
        m20605c(C11902a.f67825j, "1");
    }

    /* JADX INFO: renamed from: r */
    private void m38872r() {
        LogUtil.m37974e("Statistics-LightNaviStatItem", "endtStat battery after :" + this.f35252A);
        if (this.f35254C == null || C4665a.m20958c().m20959a() == null) {
            return;
        }
        try {
            C4665a.m20958c().m20959a().unregisterReceiver(this.f35254C);
            LogUtil.m37974e("Statistics-LightNaviStatItem", "ipo stat startStat battery has unregistered :");
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: s */
    public static LightNaviStatItem m38873s() {
        if (f35251p0 == null) {
            synchronized (LightNaviStatItem.class) {
                try {
                    if (f35251p0 == null) {
                        f35251p0 = new LightNaviStatItem(C4591b.m20535f());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35251p0;
    }

    /* JADX INFO: renamed from: t */
    private long m38874t() {
        int iMyUid = Process.myUid();
        long uidRxBytes = TrafficStats.getUidRxBytes(iMyUid);
        long uidTxBytes = TrafficStats.getUidTxBytes(iMyUid);
        if (uidRxBytes <= 0) {
            uidRxBytes = 0;
        }
        if (uidTxBytes <= 0) {
            uidTxBytes = 0;
        }
        return uidRxBytes + uidTxBytes;
    }

    /* JADX INFO: renamed from: a */
    public void m38875a(String str, String str2, boolean z10) {
        if (z10) {
            m20601b(str, str2);
        } else {
            m20605c(str, str2);
        }
        super.m20596a(false);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        m38872r();
        m38871q();
        m20605c("start_route", this.f35291l + "");
        m20605c("rou_dis", this.f35289k + "");
        m20605c("rou_time", this.f35287j + "");
        long j10 = this.f35261J / 1000;
        Long lValueOf = Long.valueOf(j10);
        m20605c("real_time", lValueOf + "");
        m20605c("real_dis", this.f35295n + "");
        LogUtil.m37974e("Statistics-LightNaviStatItem", "NaviStatItem onevent beforeNavi = " + this.f35309z + " afterNavi = " + this.f35252A + " duration = " + lValueOf + " mHasCharge = " + this.f35253B);
        if (!this.f35253B) {
            float f10 = this.f35309z - this.f35252A;
            if (j10 > 0 && f10 >= LlmConfig.TEMPERATURE_MIN) {
                m20605c("bph", ((f10 / j10) * 3600.0f) + "");
            }
        }
        m20605c("loc_time", this.f35300q + "");
        m20605c("lost_times", this.f35297o + "");
        m20605c("out_times", this.f35299p + "");
        m20605c("ps0", this.f35307x + "");
        m20605c("pss", C7398k.m38988c().m38989a() + "");
        m20605c("df", Double.valueOf((double) ((m38874t() - this.f35308y) / 1024)) + "");
        C7387c.m38937d().m38938a();
        m20605c("jph", C7387c.m38937d().m38939b() + "");
        m20605c("hasData", (this.f35302s ? 1 : 0) + "");
        m20605c("dest_dis", this.f35301r + "");
        m20605c("bt", (this.f35256E / 1000) + "");
        m20605c("entry", this.f35263L + "");
        m20605c("city", this.f35264M + "");
        m20605c("ipo", (this.f35261J / 1000) + "");
        m20605c("ipof", (this.f35259H / 1000) + "");
        m20605c("ipol", (this.f35260I / 1000) + "");
        String str = this.f35306w;
        if (str != null) {
            m20601b("vid", str);
        }
        this.f35262K = C7257c0.m38012a(C4665a.m20958c().m20959a());
        m20605c("nt", this.f35262K + "");
        if (this.f35298o0 != null) {
            m20605c("ssid", this.f35298o0 + "");
        }
        if (this.f35272U >= 0) {
            m20605c("dd_still_sample_fail", this.f35268Q + "");
            m20605c("dd_driving_sample_fail", this.f35269R + "");
            m20605c("dd_train", this.f35270S + "");
            m20605c("dd_train_fail", this.f35271T + "");
            m20605c("dd_infer", this.f35272U + "");
            m20605c("dd_infer_fail", this.f35273V + "");
            m20605c("dd_infer_recall", this.f35274W + "");
            m20605c("dd_first_verify", this.f35275X + "");
            m20605c("dd_first_verify_fail", this.f35276Y + "");
            m20605c("dd_period_verify", this.f35277Z + "");
            m20605c("dd_period_verify_fail", this.f35278a0 + "");
            m20605c("dd_infer_stop_right", this.f35282e0 + "");
            m20605c("dd_infer_stop_all", this.f35283f0 + "");
            m20605c("dd_open_stop_all", this.f35284g0 + "");
            if (this.f35288j0 > 0) {
                m20605c("dd_infer_stop_right_rate", this.f35288j0 + "");
            }
            if (this.f35285h0 > 0) {
                m20605c("dd_infer_right_rate", this.f35285h0 + "");
            }
        }
        if (this.f35279b0 > 0) {
            m20605c("dd_simple_infer", this.f35279b0 + "");
            m20605c("dd_simple_infer_fail", this.f35280c0 + "");
            m20605c("dd_simple_invalidate_model", this.f35281d0 + "");
            if (this.f35290k0 > 0) {
                m20605c("dd_infer_simple_stop_right_rate", this.f35290k0 + "");
            }
            if (this.f35286i0 > 0) {
                m20605c("dd_infer_simple_right_rate", this.f35286i0 + "");
            }
        }
        if (this.f35292l0 > 0) {
            m20605c("dd_not_zero", this.f35292l0 + "");
        }
        if (this.f35294m0 > 0) {
            m20605c("dd_turn_advance", this.f35294m0 + "");
        }
        if (this.f35296n0 > 0) {
            m20605c("dd_check_yaw", this.f35296n0 + "");
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-LightNaviStatItem", "onEvent->actParams: " + m20616m());
        }
        super.mo20600b(i10);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: c */
    public String mo20603c() {
        return "50003_Light";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50003";
    }

    /* JADX INFO: renamed from: e */
    public void m38877e(String str, String str2) {
        m38875a(str, str2, false);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-LightNaviStatItem";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: i */
    public int mo20612i() {
        return 0;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: l */
    public void mo20615l() {
        super.mo20615l();
        this.f35287j = 0L;
        this.f35289k = 0L;
        this.f35308y = 0L;
        this.f35293m = false;
        this.f35295n = 0L;
        this.f35297o = 0;
        this.f35299p = 0;
        this.f35300q = -1L;
        this.f35301r = 0L;
        this.f35303t = 0L;
        this.f35302s = false;
        this.f35304u = 0L;
        this.f35305v = 0L;
        this.f35309z = LlmConfig.TEMPERATURE_MIN;
        this.f35252A = LlmConfig.TEMPERATURE_MIN;
        this.f35255D = null;
        this.f35254C = null;
        this.f35253B = false;
        this.f35307x = 0;
        this.f35306w = null;
        this.f35256E = 0L;
        this.f35257F.clear();
        this.f35258G.clear();
        this.f35298o0 = null;
        this.f35259H = 0L;
        this.f35260I = 0L;
        this.f35261J = 0L;
        this.f35262K = 0;
        this.f35268Q = -1;
        this.f35269R = -1;
        this.f35270S = -1;
        this.f35271T = -1;
        this.f35272U = -1;
        this.f35273V = -1;
        this.f35274W = -1;
        this.f35275X = -1;
        this.f35276Y = -1;
        this.f35277Z = -1;
        this.f35278a0 = -1;
        this.f35279b0 = -1;
        this.f35280c0 = -1;
        this.f35281d0 = -1;
        this.f35282e0 = -1;
        this.f35283f0 = -1;
        this.f35284g0 = -1;
        this.f35265N = false;
        this.f35266O = System.currentTimeMillis();
        this.f35267P = 0L;
    }

    /* JADX INFO: renamed from: n */
    public void m38878n() {
        this.f35299p++;
        m38877e("out_times", this.f35299p + "");
    }

    /* JADX INFO: renamed from: o */
    public void m38879o() {
        if (this.f35293m) {
            return;
        }
        this.f35293m = true;
        SystemClock.elapsedRealtime();
        this.f35300q = (SystemClock.elapsedRealtime() - C7396i.f35452b) / 1000;
        SystemClock.elapsedRealtime();
        SystemClock.elapsedRealtime();
        m20605c("loc_time", this.f35300q + "");
    }

    /* JADX INFO: renamed from: p */
    public void m38880p() {
        m38871q();
        this.f35307x = C7398k.m38988c().m38989a();
        this.f35308y = m38874t();
        if (this.f35254C == null) {
            this.f35254C = new BroadcastReceiver() { // from class: com.baidu.navisdk.util.statistic.LightNaviStatItem.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (intent != null) {
                        if (intent.getIntExtra("status", 1) == 2) {
                            if (!LightNaviStatItem.this.f35253B) {
                                LightNaviStatItem.this.f35253B = true;
                            }
                            LogUtil.m37974e("Statistics-LightNaviStatItem", "startStat battery has charge  :" + LightNaviStatItem.this.f35253B);
                        }
                        LightNaviStatItem lightNaviStatItem = LightNaviStatItem.this;
                        lightNaviStatItem.f35252A = lightNaviStatItem.m38866a(intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0), intent.getIntExtra("scale", 100));
                    }
                }
            };
        }
        if (this.f35254C != null && C4665a.m20958c().m20959a() != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                this.f35255D = C4665a.m20958c().m20959a().registerReceiver(this.f35254C, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
            } else {
                this.f35255D = C4665a.m20958c().m20959a().registerReceiver(this.f35254C, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            }
            LogUtil.m37974e("Statistics-LightNaviStatItem", "ipo stat startStat battery has registered :");
            Intent intent = this.f35255D;
            if (intent != null) {
                this.f35309z = m38866a(intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0), this.f35255D.getIntExtra("scale", 100));
            }
        }
        LogUtil.m37974e("Statistics-LightNaviStatItem", "startStat battery before :" + this.f35309z);
        this.f35256E = 0L;
        if (C4820j.m21710e()) {
            this.f35302s = C4985c.m22814a();
        }
        this.f35264M = C4984b.m22813a();
        m20605c("city", this.f35264M + "");
        m20605c("ps0", this.f35307x + "");
        m20605c("hasData", (this.f35302s ? 1 : 0) + "");
        m20596a(false);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: e */
    public int mo20608e() {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public float m38866a(int i10, int i11) {
        if (i11 != 0) {
            return (i10 * 100) / i11;
        }
        return 100.0f;
    }

    /* JADX INFO: renamed from: b */
    public void m38876b(String str) {
        m38877e("hp_mode", str);
    }
}
