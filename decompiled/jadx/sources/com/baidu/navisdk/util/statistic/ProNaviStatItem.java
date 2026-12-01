package com.baidu.navisdk.util.statistic;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.abtest.model.C4938g;
import com.baidu.navisdk.module.base.C4984b;
import com.baidu.navisdk.module.base.C4985c;
import com.baidu.navisdk.module.block.C4986a;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.perform.C5205b;
import com.baidu.navisdk.module.statistics.InterfaceC5338b;
import com.baidu.navisdk.util.common.C7253a0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7290t;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ProNaviStatItem extends AbstractC4595f implements InterfaceC5338b {

    /* JADX INFO: renamed from: U0 */
    private static ProNaviStatItem f35313U0;

    /* JADX INFO: renamed from: A */
    private String f35314A;

    /* JADX INFO: renamed from: A0 */
    public int f35315A0;

    /* JADX INFO: renamed from: B */
    public long f35316B;

    /* JADX INFO: renamed from: B0 */
    public int f35317B0;

    /* JADX INFO: renamed from: C */
    private long f35318C;

    /* JADX INFO: renamed from: C0 */
    public int f35319C0;

    /* JADX INFO: renamed from: D */
    public long f35320D;

    /* JADX INFO: renamed from: D0 */
    public int f35321D0;

    /* JADX INFO: renamed from: E */
    private long f35322E;

    /* JADX INFO: renamed from: E0 */
    public int f35323E0;

    /* JADX INFO: renamed from: F */
    public long f35324F;

    /* JADX INFO: renamed from: F0 */
    public int f35325F0;

    /* JADX INFO: renamed from: G */
    private long f35326G;

    /* JADX INFO: renamed from: G0 */
    public int f35327G0;

    /* JADX INFO: renamed from: H */
    public long f35328H;

    /* JADX INFO: renamed from: H0 */
    public int f35329H0;

    /* JADX INFO: renamed from: I */
    private long f35330I;

    /* JADX INFO: renamed from: I0 */
    public long f35331I0;

    /* JADX INFO: renamed from: J */
    private int f35332J;

    /* JADX INFO: renamed from: J0 */
    private long f35333J0;

    /* JADX INFO: renamed from: K */
    private int f35334K;

    /* JADX INFO: renamed from: K0 */
    public long f35335K0;

    /* JADX INFO: renamed from: L */
    private long f35336L;

    /* JADX INFO: renamed from: L0 */
    private long f35337L0;

    /* JADX INFO: renamed from: M */
    private long f35338M;

    /* JADX INFO: renamed from: M0 */
    public long f35339M0;

    /* JADX INFO: renamed from: N */
    private float f35340N;

    /* JADX INFO: renamed from: N0 */
    private long f35341N0;

    /* JADX INFO: renamed from: O */
    private float f35342O;

    /* JADX INFO: renamed from: O0 */
    private long f35343O0;

    /* JADX INFO: renamed from: P */
    private boolean f35344P;

    /* JADX INFO: renamed from: P0 */
    private long f35345P0;

    /* JADX INFO: renamed from: Q */
    private BroadcastReceiver f35346Q;

    /* JADX INFO: renamed from: Q0 */
    private int f35347Q0;

    /* JADX INFO: renamed from: R */
    private Intent f35348R;

    /* JADX INFO: renamed from: R0 */
    private int f35349R0;

    /* JADX INFO: renamed from: S */
    private long f35350S;

    /* JADX INFO: renamed from: S0 */
    private long f35351S0;

    /* JADX INFO: renamed from: T */
    private int f35352T;

    /* JADX INFO: renamed from: T0 */
    private int f35353T0;

    /* JADX INFO: renamed from: U */
    private boolean f35354U;

    /* JADX INFO: renamed from: V */
    private long f35355V;

    /* JADX INFO: renamed from: W */
    private long f35356W;

    /* JADX INFO: renamed from: X */
    private int f35357X;

    /* JADX INFO: renamed from: Y */
    private long f35358Y;

    /* JADX INFO: renamed from: Z */
    private long f35359Z;

    /* JADX INFO: renamed from: a0 */
    private long f35360a0;

    /* JADX INFO: renamed from: b0 */
    private long f35361b0;

    /* JADX INFO: renamed from: c0 */
    private long f35362c0;

    /* JADX INFO: renamed from: d0 */
    private long f35363d0;

    /* JADX INFO: renamed from: e0 */
    private int f35364e0;

    /* JADX INFO: renamed from: f0 */
    private int f35365f0;

    /* JADX INFO: renamed from: g0 */
    private String f35366g0;

    /* JADX INFO: renamed from: h0 */
    private String f35367h0;

    /* JADX INFO: renamed from: i0 */
    private int f35368i0;

    /* JADX INFO: renamed from: j */
    private int f35369j;

    /* JADX INFO: renamed from: j0 */
    private int f35370j0;

    /* JADX INFO: renamed from: k */
    public int f35371k;

    /* JADX INFO: renamed from: k0 */
    public int f35372k0;

    /* JADX INFO: renamed from: l */
    public long f35373l;

    /* JADX INFO: renamed from: l0 */
    public int f35374l0;

    /* JADX INFO: renamed from: m */
    public long f35375m;

    /* JADX INFO: renamed from: m0 */
    public int f35376m0;

    /* JADX INFO: renamed from: n */
    public boolean f35377n;

    /* JADX INFO: renamed from: n0 */
    public int f35378n0;

    /* JADX INFO: renamed from: o */
    private long f35379o;

    /* JADX INFO: renamed from: o0 */
    public int f35380o0;

    /* JADX INFO: renamed from: p */
    private int f35381p;

    /* JADX INFO: renamed from: p0 */
    public int f35382p0;

    /* JADX INFO: renamed from: q */
    private int f35383q;

    /* JADX INFO: renamed from: q0 */
    public int f35384q0;

    /* JADX INFO: renamed from: r */
    public long f35385r;

    /* JADX INFO: renamed from: r0 */
    public int f35386r0;

    /* JADX INFO: renamed from: s */
    private long f35387s;

    /* JADX INFO: renamed from: s0 */
    public int f35388s0;

    /* JADX INFO: renamed from: t */
    private boolean f35389t;

    /* JADX INFO: renamed from: t0 */
    public int f35390t0;

    /* JADX INFO: renamed from: u */
    public long f35391u;

    /* JADX INFO: renamed from: u0 */
    public int f35392u0;

    /* JADX INFO: renamed from: v */
    public long f35393v;

    /* JADX INFO: renamed from: v0 */
    public int f35394v0;

    /* JADX INFO: renamed from: w */
    public long f35395w;

    /* JADX INFO: renamed from: w0 */
    public int f35396w0;

    /* JADX INFO: renamed from: x */
    private int f35397x;

    /* JADX INFO: renamed from: x0 */
    public int f35398x0;

    /* JADX INFO: renamed from: y */
    private int f35399y;

    /* JADX INFO: renamed from: y0 */
    public int f35400y0;

    /* JADX INFO: renamed from: z */
    private String f35401z;

    /* JADX INFO: renamed from: z0 */
    public int f35402z0;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.ProNaviStatItem$a */
    public class C7384a extends AbstractRunnableC7425b {
        public C7384a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            ProNaviStatItem.this.m38882J();
        }
    }

    private ProNaviStatItem(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35369j = 0;
        this.f35371k = 1;
        this.f35377n = false;
        this.f35379o = 0L;
        this.f35381p = 0;
        this.f35383q = 0;
        this.f35385r = -1L;
        this.f35387s = 0L;
        this.f35389t = false;
        this.f35399y = 0;
        this.f35316B = 0L;
        this.f35318C = 0L;
        this.f35320D = 0L;
        this.f35322E = 0L;
        this.f35324F = 0L;
        this.f35326G = 0L;
        this.f35328H = 0L;
        this.f35330I = 0L;
        this.f35332J = 0;
        this.f35334K = 0;
        this.f35336L = 0L;
        this.f35338M = 0L;
        this.f35340N = LlmConfig.TEMPERATURE_MIN;
        this.f35342O = LlmConfig.TEMPERATURE_MIN;
        this.f35344P = false;
        this.f35346Q = null;
        this.f35348R = null;
        this.f35350S = 0L;
        this.f35352T = 0;
        this.f35354U = false;
        this.f35355V = System.currentTimeMillis();
        this.f35356W = 0L;
        this.f35357X = -1;
        this.f35358Y = -1L;
        this.f35359Z = -1L;
        this.f35360a0 = -1L;
        this.f35361b0 = -1L;
        this.f35362c0 = 0L;
        this.f35363d0 = 0L;
        this.f35364e0 = 0;
        this.f35365f0 = -1;
        this.f35366g0 = null;
        this.f35367h0 = "";
        this.f35368i0 = -1;
        this.f35370j0 = 0;
        this.f35372k0 = -1;
        this.f35374l0 = -1;
        this.f35376m0 = -1;
        this.f35378n0 = -1;
        this.f35380o0 = -1;
        this.f35382p0 = -1;
        this.f35384q0 = -1;
        this.f35386r0 = -1;
        this.f35388s0 = -1;
        this.f35390t0 = -1;
        this.f35392u0 = -1;
        this.f35394v0 = -1;
        this.f35396w0 = -1;
        this.f35398x0 = -1;
        this.f35400y0 = -1;
        this.f35402z0 = -1;
        this.f35315A0 = -1;
        this.f35317B0 = -1;
        this.f35319C0 = -1;
        this.f35321D0 = -1;
        this.f35323E0 = -1;
        this.f35325F0 = -1;
        this.f35327G0 = -1;
        this.f35329H0 = -1;
        this.f35331I0 = 0L;
        this.f35333J0 = 0L;
        this.f35335K0 = 0L;
        this.f35337L0 = 0L;
        this.f35339M0 = 0L;
        this.f35341N0 = 0L;
        this.f35343O0 = 0L;
        this.f35345P0 = 0L;
        this.f35347Q0 = 0;
        this.f35349R0 = 0;
        this.f35351S0 = 0L;
        this.f35353T0 = 0;
    }

    /* JADX INFO: renamed from: I */
    private void m38881I() {
        for (Map.Entry<String, Long> entry : C4986a.f23846d.entrySet()) {
            m20605c(entry.getKey(), String.valueOf(entry.getValue()));
        }
        m20605c("page_medium_block_count", C4986a.m22815b().f23847a.toString());
        m20605c("page_serious_block_count", C4986a.m22815b().f23848b.toString());
        m20605c("page_fatal_block_count", C4986a.m22815b().f23849c.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public void m38882J() {
        m20605c("entry", String.valueOf(0));
        m20605c("device_info", C7290t.m38287c());
        m20605c("cpu_count", String.valueOf(C7290t.m38285b()));
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a != null) {
            m20605c("cpu_name", C7290t.m38282a(contextM20959a));
            m20605c("cpu_max_freq", C7290t.m38286b(contextM20959a));
            ActivityManager.MemoryInfo memoryInfoM37980a = C7253a0.m37980a(contextM20959a);
            m20605c("device_total_memory", String.valueOf(memoryInfoM37980a.totalMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
            m20605c("device_avail_memory", String.valueOf(memoryInfoM37980a.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED));
        }
        for (Map.Entry<String, Long> entry : C5205b.f25367c.entrySet()) {
            m20605c(entry.getKey(), String.valueOf(entry.getValue()));
        }
        m20605c("navi_page_preload", String.valueOf(C5205b.f25372h));
        m20605c("rr_enter_top_card_init", String.valueOf(C5205b.f25371g));
        C5205b.f25372h = 0;
        C5205b.f25371g = 1;
        m20605c("device_perf_level", String.valueOf(C5032a.m23099b().m23101a("device_perf_level", -1)));
        C4938g c4938gM22601s = C4938g.m22601s();
        if (c4938gM22601s != null) {
            m20605c("navi_ab_heat_monitor_plan", String.valueOf(c4938gM22601s.mo22593o()));
        }
        long jM24642g = C5205b.m24642g("cost_maps_start_time");
        if (jM24642g > 0) {
            BNSettingManager.setMapsStartTime(jM24642g);
        }
        m20605c(SettingParams.Key.MAPS_INIT_TIME, String.valueOf(BNSettingManager.getMapsStartTime()));
        m20596a(false);
    }

    /* JADX INFO: renamed from: K */
    private void m38883K() {
        LogUtil.m37974e("Statistics-ProNaviStatItem", "endtStat battery after :" + this.f35342O);
        if (this.f35346Q == null || C4665a.m20958c().m20959a() == null) {
            return;
        }
        try {
            C4665a.m20958c().m20959a().unregisterReceiver(this.f35346Q);
            LogUtil.m37974e("Statistics-ProNaviStatItem", "stat startStat battery has unregistered :");
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: L */
    public static synchronized ProNaviStatItem m38884L() {
        try {
            if (f35313U0 == null) {
                synchronized (ProNaviStatItem.class) {
                    try {
                        if (f35313U0 == null) {
                            f35313U0 = new ProNaviStatItem(C4591b.m20535f());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f35313U0;
    }

    /* JADX INFO: renamed from: M */
    private long m38885M() {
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

    /* JADX INFO: renamed from: A */
    public void m38892A() {
        if (this.f35326G != 0) {
            this.f35324F += SystemClock.elapsedRealtime() - this.f35326G;
            m38912e("fullt", (this.f35324F / 1000) + "");
        }
        this.f35326G = 0L;
    }

    /* JADX INFO: renamed from: B */
    public void m38893B() {
        if (this.f35322E != 0) {
            this.f35320D += SystemClock.elapsedRealtime() - this.f35322E;
            m38912e("land", (this.f35320D / 1000) + "");
        }
        this.f35322E = 0L;
    }

    /* JADX INFO: renamed from: C */
    public void m38894C() {
        if (this.f35330I != 0) {
            this.f35328H += SystemClock.elapsedRealtime() - this.f35330I;
            m38912e("nort", (this.f35328H / 1000) + "");
        }
        this.f35330I = 0L;
    }

    /* JADX INFO: renamed from: D */
    public void m38895D() {
        this.f35326G = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: E */
    public void m38896E() {
        this.f35322E = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: F */
    public void m38897F() {
        if (this.f35330I != 0) {
            m38894C();
        }
        this.f35330I = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: G */
    public void m38898G() {
        this.f35354U = true;
        this.f35355V = System.currentTimeMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX INFO: renamed from: H */
    public void m38899H() {
        int iM38989a = C7398k.m38988c().m38989a();
        this.f35334K = iM38989a;
        this.f35336L = iM38989a;
        m20605c("ps0", this.f35334K + "");
        m20605c("pss_max", this.f35336L + "");
        if (C5032a.m23099b().m23110b("is_open_perform_monitor", false)) {
            C7424a.m39131a((AbstractRunnableC7425b) new C7384a("Statistics-ProNaviStatItem_CommonProfile"), 10001);
        }
        this.f35338M = m38885M();
        m38883K();
        if (this.f35346Q == null) {
            this.f35346Q = new BroadcastReceiver() { // from class: com.baidu.navisdk.util.statistic.ProNaviStatItem.2
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (intent != null) {
                        if (intent.getIntExtra("status", 1) == 2) {
                            if (!ProNaviStatItem.this.f35344P) {
                                ProNaviStatItem.this.f35344P = true;
                            }
                            LogUtil.m37974e("Statistics-ProNaviStatItem", "startStat battery has charge  :" + ProNaviStatItem.this.f35344P);
                        }
                        ProNaviStatItem proNaviStatItem = ProNaviStatItem.this;
                        proNaviStatItem.f35342O = proNaviStatItem.m38886a(intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0), intent.getIntExtra("scale", 100));
                    }
                }
            };
        }
        if (this.f35346Q != null && C4665a.m20958c().m20959a() != null) {
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    this.f35348R = C4665a.m20958c().m20959a().registerReceiver(this.f35346Q, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
                } else {
                    this.f35348R = C4665a.m20958c().m20959a().registerReceiver(this.f35346Q, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (this.f35348R != null) {
                LogUtil.m37974e("Statistics-ProNaviStatItem", "startStat battery has registered :");
                this.f35340N = m38886a(this.f35348R.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0), this.f35348R.getIntExtra("scale", 100));
            }
        }
        LogUtil.m37974e("Statistics-ProNaviStatItem", "startStat battery before :" + this.f35340N);
        this.f35363d0 = 0L;
        this.f35362c0 = 0L;
        this.f35350S = 0L;
        ?? r10 = (C4820j.m21710e() && C4985c.m22814a()) ? 1 : 0;
        this.f35389t = r10;
        m20605c("hasData", ((int) r10) + "");
        this.f35365f0 = C4984b.m22813a();
        m20605c("city", this.f35365f0 + "");
        m20596a(false);
    }

    /* JADX INFO: renamed from: a */
    public void m38901a(long j10, long j11) {
        this.f35373l = j10;
        this.f35375m = j11;
        m20605c("rou_dis", this.f35375m + "");
        m20605c("rou_time", this.f35373l + "");
        m20596a(false);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: b */
    public void mo20600b(int i10) {
        m38883K();
        if (this.f35357X >= 0 && this.f35358Y >= 0) {
            m20605c("inittime_type", this.f35357X + "");
            m20605c("inittime", this.f35358Y + "");
        }
        m20605c("start_route", this.f35371k + "");
        m20605c("rou_dis", this.f35375m + "");
        m20605c("rou_time", this.f35373l + "");
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - C7396i.f35451a) / 1000;
        Long lValueOf = Long.valueOf(jElapsedRealtime);
        m20605c("real_time", lValueOf + "");
        m20605c("real_dis", this.f35379o + "");
        LogUtil.m37974e("Statistics-ProNaviStatItem", "NaviStatItem onevent beforeNavi = " + this.f35340N + " afterNavi = " + this.f35342O + " duration = " + lValueOf + " mHasCharge = " + this.f35344P);
        if (!this.f35344P) {
            float f10 = this.f35340N - this.f35342O;
            if (jElapsedRealtime > 0 && f10 >= LlmConfig.TEMPERATURE_MIN) {
                m20605c("bph", ((f10 / jElapsedRealtime) * 3600.0f) + "");
            }
            m20605c("bbn", this.f35340N + "");
            m20605c("ban", this.f35342O + "");
        }
        m20605c("loc_time", this.f35385r + "");
        m20605c("lost_times", this.f35381p + "");
        m20605c("out_times", this.f35383q + "");
        m20605c("ps0", this.f35334K + "");
        int iM38989a = C7398k.m38988c().m38989a();
        m20605c("pss", iM38989a + "");
        m20605c("pss_max", Math.max((long) iM38989a, this.f35336L) + "");
        m20605c("df", Double.valueOf((double) ((m38885M() - this.f35338M) / 1024)) + "");
        C7387c.m38937d().m38938a();
        m20605c("jph", C7387c.m38937d().m38939b() + "");
        m20605c("hasData", (this.f35389t ? 1 : 0) + "");
        m20605c("dest_dis", this.f35387s + "");
        m20605c("bt", (this.f35350S / 1000) + "");
        m20605c("entry", this.f35364e0 + "");
        m20605c("city", this.f35365f0 + "");
        if (!C7283p0.m38228d(this.f35401z)) {
            m20601b("pn", this.f35401z + "");
        }
        m20601b("cld", this.f35399y + "");
        if (this.f35314A != null) {
            m20601b("vid", this.f35314A + "");
        }
        m20605c("nt", this.f35332J + "");
        m20605c("land", (this.f35320D / 1000) + "");
        m20605c("fullt", (this.f35324F / 1000) + "");
        m20605c("nort", (this.f35328H / 1000) + "");
        if (this.f35366g0 != null) {
            m20605c("ssid", this.f35366g0 + "");
        }
        C7283p0.m38228d(this.f35367h0);
        m20605c("pp_all_time", this.f35359Z + "");
        m20605c("pp_en_time", this.f35360a0 + "");
        m20605c("pp_ns_time", this.f35361b0 + "");
        if (this.f35368i0 >= 0) {
            m20605c("parking_service", this.f35368i0 + "");
        }
        m20605c("navifinish_mode", this.f35370j0 + "");
        if (this.f35380o0 >= 0) {
            m20605c("dd_still_sample_fail", this.f35372k0 + "");
            m20605c("dd_driving_sample_fail", this.f35374l0 + "");
            m20605c("dd_train", this.f35376m0 + "");
            m20605c("dd_train_fail", this.f35378n0 + "");
            m20605c("dd_infer", this.f35380o0 + "");
            m20605c("dd_infer_fail", this.f35382p0 + "");
            m20605c("dd_infer_recall", this.f35384q0 + "");
            m20605c("dd_first_verify", this.f35386r0 + "");
            m20605c("dd_first_verify_fail", this.f35388s0 + "");
            m20605c("dd_period_verify", this.f35390t0 + "");
            m20605c("dd_period_verify_fail", this.f35392u0 + "");
            m20605c("dd_infer_stop_right", this.f35400y0 + "");
            m20605c("dd_infer_stop_all", this.f35402z0 + "");
            m20605c("dd_open_stop_all", this.f35315A0 + "");
            if (this.f35321D0 > 0) {
                m20605c("dd_infer_stop_right_rate", this.f35321D0 + "");
            }
            if (this.f35317B0 > 0) {
                m20605c("dd_infer_right_rate", this.f35317B0 + "");
            }
        }
        if (this.f35394v0 > 0) {
            m20605c("dd_simple_infer", this.f35394v0 + "");
            m20605c("dd_simple_infer_fail", this.f35396w0 + "");
            m20605c("dd_simple_invalidate_model", this.f35398x0 + "");
            if (this.f35323E0 > 0) {
                m20605c("dd_infer_simple_stop_right_rate", this.f35323E0 + "");
            }
            if (this.f35319C0 > 0) {
                m20605c("dd_infer_simple_right_rate", this.f35319C0 + "");
            }
        }
        if (this.f35325F0 > 0) {
            m20605c("dd_not_zero", this.f35325F0 + "");
        }
        if (this.f35327G0 > 0) {
            m20605c("dd_turn_advance", this.f35327G0 + "");
        }
        if (this.f35329H0 > 0) {
            m20605c("dd_check_yaw", this.f35329H0 + "");
        }
        m20605c("device_info", C7290t.m38287c());
        m20605c("ar_real_time", (this.f35335K0 / 1000) + "");
        m20605c("ar_portrait", (this.f35331I0 / 1000) + "");
        m20605c("ar_full", (this.f35339M0 / 1000) + "");
        if (BNSettingManager.isNoviceMode()) {
            m20605c("new_comer", "1");
        }
        if (C4986a.m22815b().m22816a()) {
            m38881I();
        }
        m20605c("hd_time", (this.f35343O0 / 1000) + "");
        m20605c("hd_dis", this.f35347Q0 + "");
        m20605c("normal_hd_time", (this.f35351S0 / 1000) + "");
        m20605c("normal_hd_dis", this.f35353T0 + "");
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ProNaviStatItem", "onEvent->actParams: " + m20616m());
        }
        super.mo20600b(i10);
    }

    /* JADX INFO: renamed from: c */
    public void m38905c(long j10) {
        this.f35379o = j10;
        m38912e("real_dis", this.f35379o + "");
    }

    /* JADX INFO: renamed from: d */
    public void m38908d(long j10) {
        m20605c("dd_train_time", Long.toString(j10));
        m20596a(false);
    }

    /* JADX INFO: renamed from: e */
    public void m38910e(int i10) {
        String str = this.f35397x + WatchConstant.FAT_FS_ROOT + i10;
        this.f35401z = str;
        m38902a("pn", str, true);
    }

    /* JADX INFO: renamed from: f */
    public void m38913f(int i10) {
        this.f35364e0 = i10;
        m38912e("entry", this.f35364e0 + "");
    }

    /* JADX INFO: renamed from: g */
    public void m38914g(int i10) {
        int i11;
        if (this.f35345P0 != 0) {
            this.f35343O0 += SystemClock.elapsedRealtime() - this.f35345P0;
            m38912e("hd_time", (this.f35343O0 / 1000) + "");
        }
        this.f35345P0 = 0L;
        int i12 = this.f35349R0;
        if (i12 != 0 && (i11 = i12 - i10) > 0) {
            this.f35347Q0 += i11;
            m38912e("hd_dis", this.f35347Q0 + "");
        }
        this.f35349R0 = 0;
    }

    /* JADX INFO: renamed from: h */
    public void m38915h(int i10) {
        this.f35345P0 = SystemClock.elapsedRealtime();
        this.f35349R0 = i10;
    }

    /* JADX INFO: renamed from: i */
    public void m38916i(int i10) {
        this.f35370j0 = i10;
        m38912e("navifinish_mode", this.f35370j0 + "");
    }

    /* JADX INFO: renamed from: j */
    public void m38917j(int i10) {
        this.f35332J = i10;
        m38912e("nt", this.f35332J + "");
    }

    /* JADX INFO: renamed from: k */
    public void m38918k(int i10) {
        this.f35368i0 = i10;
        if (i10 >= 0) {
            m38912e("parking_service", this.f35368i0 + "");
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: l */
    public void mo20615l() {
        super.mo20615l();
        this.f35357X = -1;
        this.f35358Y = -1L;
        this.f35371k = 1;
        this.f35373l = 0L;
        this.f35375m = 0L;
        this.f35338M = 0L;
        this.f35377n = false;
        this.f35379o = 0L;
        this.f35381p = 0;
        this.f35383q = 0;
        this.f35385r = -1L;
        this.f35387s = 0L;
        this.f35391u = 0L;
        this.f35389t = false;
        this.f35393v = 0L;
        this.f35395w = 0L;
        this.f35340N = LlmConfig.TEMPERATURE_MIN;
        this.f35342O = LlmConfig.TEMPERATURE_MIN;
        this.f35348R = null;
        this.f35346Q = null;
        this.f35344P = false;
        this.f35334K = 0;
        this.f35397x = 0;
        this.f35399y = 0;
        this.f35401z = null;
        this.f35314A = null;
        this.f35316B = 0L;
        this.f35318C = 0L;
        this.f35320D = 0L;
        this.f35322E = 0L;
        this.f35324F = 0L;
        this.f35326G = 0L;
        this.f35328H = 0L;
        this.f35330I = 0L;
        this.f35350S = 0L;
        this.f35362c0 = 0L;
        this.f35363d0 = 0L;
        this.f35332J = 0;
        this.f35366g0 = null;
        this.f35367h0 = "";
        this.f35359Z = -1L;
        this.f35360a0 = -1L;
        this.f35361b0 = -1L;
        this.f35368i0 = -1;
        this.f35370j0 = 1;
        this.f35372k0 = -1;
        this.f35374l0 = -1;
        this.f35376m0 = -1;
        this.f35378n0 = -1;
        this.f35380o0 = -1;
        this.f35382p0 = -1;
        this.f35384q0 = -1;
        this.f35386r0 = -1;
        this.f35388s0 = -1;
        this.f35390t0 = -1;
        this.f35392u0 = -1;
        this.f35394v0 = -1;
        this.f35396w0 = -1;
        this.f35398x0 = -1;
        this.f35400y0 = -1;
        this.f35402z0 = -1;
        this.f35315A0 = -1;
        this.f35352T = 0;
        this.f35354U = false;
        this.f35355V = System.currentTimeMillis();
        this.f35356W = 0L;
        this.f35339M0 = 0L;
        this.f35341N0 = 0L;
        this.f35331I0 = 0L;
        this.f35333J0 = 0L;
        this.f35335K0 = 0L;
        this.f35337L0 = 0L;
        this.f35343O0 = 0L;
        this.f35345P0 = 0L;
        this.f35347Q0 = 0;
        this.f35349R0 = 0;
        this.f35351S0 = 0L;
        this.f35353T0 = 0;
    }

    /* JADX INFO: renamed from: n */
    public void m38920n() {
        this.f35397x++;
    }

    /* JADX INFO: renamed from: o */
    public void m38921o() {
        this.f35381p++;
        m38912e("lost_times", this.f35381p + "");
    }

    /* JADX INFO: renamed from: p */
    public void m38922p() {
        this.f35383q++;
        m38912e("out_times", this.f35383q + "");
    }

    /* JADX INFO: renamed from: q */
    public void m38923q() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Statistics-ProNaviStatItem", "calcNaviPeriodStatistics->");
        }
        m20605c("real_time", Long.valueOf((SystemClock.elapsedRealtime() - C7396i.f35451a) / 1000) + "");
        Double dValueOf = Double.valueOf((double) ((m38885M() - this.f35338M) / 1024));
        m20605c("df", dValueOf + "");
        C7411b.m39083r().mo21702a("3.0.4.1783", dValueOf + "");
        int iM38989a = C7398k.m38988c().m38989a();
        m20605c("pss", iM38989a + "");
        this.f35336L = Math.max((long) iM38989a, this.f35336L);
        m20605c("pss_max", this.f35336L + "");
        m20605c("lost_times", this.f35381p + "");
        m20605c("out_times", this.f35383q + "");
        m20605c("bt", (this.f35350S / 1000) + "");
        if (!C7283p0.m38228d(this.f35401z)) {
            m20601b("pn", this.f35401z + "");
        }
        m20601b("cld", this.f35399y + "");
        m20605c("nt", this.f35332J + "");
        m20605c("land", (this.f35320D / 1000) + "");
        m20605c("fullt", (this.f35324F / 1000) + "");
        m20605c("nort", (this.f35328H / 1000) + "");
        m20605c("ar_full", (this.f35339M0 / 1000) + "");
        m20605c("ar_portrait", (this.f35331I0 / 1000) + "");
        m20605c("ar_real_time", (this.f35335K0 / 1000) + "");
        m20605c("hd_time", (this.f35343O0 / 1000) + "");
        m20605c("hd_dis", this.f35347Q0 + "");
        m20605c("normal_hd_time", (this.f35351S0 / 1000) + "");
        m20605c("normal_hd_dis", this.f35353T0 + "");
        String strM38990b = C7398k.m38988c().m38990b();
        C7411b.m39083r().mo21702a("3.0.4.1782", strM38990b != null ? strM38990b : "");
        m20596a(false);
    }

    /* JADX INFO: renamed from: r */
    public void m38924r() {
        if (this.f35354U) {
            this.f35354U = false;
            long jCurrentTimeMillis = this.f35356W + (System.currentTimeMillis() - this.f35355V);
            this.f35356W = jCurrentTimeMillis;
            m38912e("lost_totaltime", Long.toString(jCurrentTimeMillis / 1000));
        }
    }

    /* JADX INFO: renamed from: s */
    public void m38925s() {
        if (this.f35364e0 == 4) {
            this.f35359Z = C7405r.m39027a("sdk_routeguide_refresh_firstinfo") - C7405r.m39027a("map_poi_click_start");
            this.f35360a0 = C7405r.m39027a("sdk_routeguide_refresh_firstinfo") - C7405r.m39027a("sdk_start_lib_routeplan");
            this.f35361b0 = C7405r.m39027a("lib_network_server");
            m20605c("pp_all_time", this.f35359Z + "");
            m20605c("pp_en_time", this.f35360a0 + "");
            m20605c("pp_ns_time", this.f35361b0 + "");
            m20596a(false);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m38926t() {
        if (this.f35362c0 == 0) {
            this.f35363d0 = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m38927u() {
        if (this.f35363d0 != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f35362c0 = jElapsedRealtime;
            this.f35350S += jElapsedRealtime - this.f35363d0;
            m20605c("bt", (this.f35350S / 1000) + "");
        }
        this.f35363d0 = 0L;
        this.f35362c0 = 0L;
        m20596a(false);
    }

    /* JADX INFO: renamed from: v */
    public void m38928v() {
        if (this.f35377n) {
            return;
        }
        this.f35377n = true;
        SystemClock.elapsedRealtime();
        this.f35385r = (SystemClock.elapsedRealtime() - C7396i.f35451a) / 1000;
        m20605c("loc_time", this.f35385r + "");
        SystemClock.elapsedRealtime();
        SystemClock.elapsedRealtime();
        m20596a(false);
    }

    /* JADX INFO: renamed from: w */
    public void m38929w() {
        if (this.f35341N0 != 0) {
            this.f35339M0 += SystemClock.elapsedRealtime() - this.f35341N0;
            m38912e("ar_full", (this.f35339M0 / 1000) + "");
        }
        this.f35341N0 = 0L;
    }

    /* JADX INFO: renamed from: x */
    public void m38930x() {
        if (this.f35333J0 != 0) {
            this.f35331I0 += SystemClock.elapsedRealtime() - this.f35333J0;
            m38912e("ar_portrait", (this.f35331I0 / 1000) + "");
        }
        this.f35333J0 = 0L;
    }

    /* JADX INFO: renamed from: y */
    public void m38931y() {
        if (this.f35337L0 != 0) {
            this.f35335K0 += SystemClock.elapsedRealtime() - this.f35337L0;
            m38912e("ar_real_time", (this.f35335K0 / 1000) + "");
        }
        this.f35337L0 = 0L;
    }

    /* JADX INFO: renamed from: z */
    public void m38932z() {
        if (this.f35318C != 0) {
            this.f35316B += SystemClock.elapsedRealtime() - this.f35318C;
        }
        this.f35318C = 0L;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-ProNaviStatItem";
    }

    /* JADX INFO: renamed from: d */
    public void m38907d(int i10) {
        this.f35352T = i10;
        m20605c("dft", Integer.toString(i10));
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50003";
    }

    /* JADX INFO: renamed from: d */
    public void m38909d(String str) {
        this.f35366g0 = str;
        if (str != null) {
            m38912e("ssid", str);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m38906c(String str) {
        m38912e("dfd", str);
    }

    /* JADX INFO: renamed from: e */
    public void m38912e(String str, String str2) {
        m38902a(str, str2, false);
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: e */
    public int mo20608e() {
        return 1;
    }

    /* JADX INFO: renamed from: e */
    public void m38911e(String str) {
        this.f35314A = str;
        if (str != null) {
            m38902a("vid", str, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38902a(String str, String str2, boolean z10) {
        if (z10) {
            m20601b(str, str2);
        } else {
            m20605c(str, str2);
        }
        super.m20596a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public float m38886a(int i10, int i11) {
        if (i11 != 0) {
            return (i10 * 100) / i11;
        }
        return 100.0f;
    }

    /* JADX INFO: renamed from: a */
    public void m38900a(long j10) {
        this.f35387s = j10;
        m38912e("dest_dis", this.f35387s + "");
    }

    /* JADX INFO: renamed from: l */
    public void m38919l(int i10) {
        if (this.f35369j == 0) {
            this.f35371k = i10;
            m38912e("start_route", this.f35371k + "");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m38903b(long j10) {
        m20605c(SettingParams.Key.TTS_COPY_TIME, Long.toString(j10));
        m20596a(false);
    }

    /* JADX INFO: renamed from: b */
    public void m38904b(String str) {
        m38912e("hp_mode", str);
    }
}
