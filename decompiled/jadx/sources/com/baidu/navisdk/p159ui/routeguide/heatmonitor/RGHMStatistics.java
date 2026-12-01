package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.navisdk.apm.cpu.C4332a;
import com.baidu.navisdk.apm.cpu.C4333b;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.abtest.model.C4938g;
import com.baidu.navisdk.module.cpu.C5050a;
import com.baidu.navisdk.module.cpu.C5051b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.C7396i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class RGHMStatistics {

    /* JADX INFO: renamed from: a */
    private final Context f32434a;

    /* JADX INFO: renamed from: b */
    private final C6841f f32435b;

    /* JADX INFO: renamed from: e */
    private float f32438e;

    /* JADX INFO: renamed from: f */
    private float f32439f;

    /* JADX INFO: renamed from: k */
    private long f32444k;

    /* JADX INFO: renamed from: o */
    private List<C5050a> f32448o;

    /* JADX INFO: renamed from: p */
    private List<C5050a> f32449p;

    /* JADX INFO: renamed from: d */
    private boolean f32437d = false;

    /* JADX INFO: renamed from: g */
    private final SparseArray<Long> f32440g = new SparseArray<>();

    /* JADX INFO: renamed from: h */
    private final SparseArray<Long> f32441h = new SparseArray<>();

    /* JADX INFO: renamed from: i */
    private int f32442i = -1;

    /* JADX INFO: renamed from: j */
    private int f32443j = -1;

    /* JADX INFO: renamed from: l */
    private final JSONObject f32445l = new JSONObject();

    /* JADX INFO: renamed from: m */
    private final C4333b f32446m = new C4333b();

    /* JADX INFO: renamed from: n */
    private final BroadcastReceiver f32447n = new BroadcastReceiver() { // from class: com.baidu.navisdk.ui.routeguide.heatmonitor.RGHMStatistics.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getIntExtra("status", 1) == 2) {
                RGHMStatistics.this.f32437d = true;
            }
            RGHMStatistics rGHMStatistics = RGHMStatistics.this;
            rGHMStatistics.f32439f = rGHMStatistics.m35003a(intent);
        }
    };

    /* JADX INFO: renamed from: q */
    private long f32450q = -1;

    /* JADX INFO: renamed from: r */
    private long f32451r = -1;

    /* JADX INFO: renamed from: c */
    private final C4938g f32436c = C4938g.m22601s();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.RGHMStatistics$a */
    public class C6833a implements C4333b.e {
        public C6833a() {
        }

        @Override // com.baidu.navisdk.apm.cpu.C4333b.e
        /* JADX INFO: renamed from: a */
        public void mo19187a(List<C5051b> list) {
            RGHMStatistics rGHMStatistics = RGHMStatistics.this;
            rGHMStatistics.f32448o = rGHMStatistics.f32446m.m19184c();
            RGHMStatistics rGHMStatistics2 = RGHMStatistics.this;
            rGHMStatistics2.f32450q = rGHMStatistics2.f32446m.m19181a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.RGHMStatistics$b */
    public class C6834b implements C4333b.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32454a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4333b f32455b;

        public C6834b(int i10, C4333b c4333b) {
            this.f32454a = i10;
            this.f32455b = c4333b;
        }

        @Override // com.baidu.navisdk.apm.cpu.C4333b.e
        /* JADX INFO: renamed from: a */
        public void mo19187a(List<C5051b> list) {
            try {
                String str = String.format("l%dcpu", Integer.valueOf(this.f32454a));
                JSONObject jSONObject = new JSONObject();
                for (int i10 = 0; i10 < 5; i10++) {
                    C5051b c5051b = list.get(i10);
                    jSONObject.put(c5051b.m23272a(), c5051b.m23273b());
                }
                RGHMStatistics.this.f32445l.put(str, jSONObject);
                RGHMStatistics.this.f32449p = this.f32455b.m19185d();
                RGHMStatistics.this.f32451r = this.f32455b.m19183b();
            } catch (JSONException e10) {
                EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("RGHMStatistics", "onData(), e = " + e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.RGHMStatistics$c */
    public class C6835c extends AbstractC7421f<Long, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f32457a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ long f32458b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6835c(String str, Long l10, int i10, long j10) {
            super(str, l10);
            this.f32457a = i10;
            this.f32458b = j10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() throws Throwable {
            RGHMStatistics.this.f32436c.m22606b(this.f32457a, C4332a.m19170c() - this.f32458b);
            return null;
        }
    }

    public RGHMStatistics(Context context, C6841f c6841f) {
        this.f32434a = context;
        this.f32435b = c6841f;
    }

    /* JADX INFO: renamed from: c */
    private void m35015c(int i10) {
        C4333b c4333b = new C4333b();
        c4333b.m19182a(this.f32435b.m35059a().m35071d(), new C6834b(i10, c4333b));
    }

    /* JADX INFO: renamed from: d */
    private void m35017d() {
        List<C5051b> listM19172a;
        if (!this.f32435b.m35059a().m35072e() || (listM19172a = C4333b.m19172a(this.f32450q, this.f32451r, this.f32448o, this.f32449p)) == null || listM19172a.size() <= 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (int i10 = 0; i10 < 5; i10++) {
                C5051b c5051b = listM19172a.get(i10);
                jSONObject.put(c5051b.m23272a(), c5051b.m23273b());
            }
            this.f32445l.put(C11807bt.f67115w, jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m35018e() {
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - C7396i.f35451a) / 1000;
        float f10 = this.f32438e - this.f32439f;
        if (this.f32437d || jElapsedRealtime < 0 || f10 < LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        this.f32436c.m22602a((f10 / jElapsedRealtime) * 3600.0f);
    }

    /* JADX INFO: renamed from: f */
    private void m35019f() {
        String currentUUID = JNITrajectoryControl.sInstance.getCurrentUUID();
        boolean zIsEmpty = TextUtils.isEmpty(currentUUID);
        C4938g c4938g = this.f32436c;
        if (zIsEmpty) {
            c4938g.m22605a(0L);
        } else {
            c4938g.m22605a(JNITrajectoryControl.sInstance.getTrajectoryLength(currentUUID));
        }
    }

    /* JADX INFO: renamed from: g */
    private void m35020g() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f32444k;
        SparseArray<Long> sparseArray = this.f32441h;
        int i10 = this.f32442i;
        sparseArray.put(i10, Long.valueOf(sparseArray.get(i10, 0L).longValue() + jElapsedRealtime));
        long jLongValue = this.f32441h.get(0, 0L).longValue() + this.f32441h.get(1, 0L).longValue() + this.f32441h.get(2, 0L).longValue() + this.f32441h.get(3, 0L).longValue();
        if (jLongValue != 0) {
            this.f32436c.m22603a(0, (this.f32441h.get(0, 0L).longValue() * 100) / jLongValue);
            this.f32436c.m22603a(1, (this.f32441h.get(1, 0L).longValue() * 100) / jLongValue);
            this.f32436c.m22603a(2, (this.f32441h.get(2, 0L).longValue() * 100) / jLongValue);
            this.f32436c.m22603a(3, (this.f32441h.get(3, 0L).longValue() * 100) / jLongValue);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m35021h() {
        this.f32436c.m22607b((SystemClock.elapsedRealtime() - C7396i.f35451a) / 1000);
    }

    /* JADX INFO: renamed from: a */
    public void m35023a(int i10) throws Throwable {
        if (m35016c()) {
            if (this.f32440g.get(i10) == null) {
                this.f32440g.put(i10, Long.valueOf(SystemClock.elapsedRealtime()));
                this.f32436c.m22604a(i10, (SystemClock.elapsedRealtime() - C7396i.f35451a) / 1000);
                if (i10 >= 1) {
                    m35013b(i10);
                    m35015c(i10);
                }
                if (this.f32443j < i10) {
                    this.f32443j = i10;
                }
            }
            int i11 = this.f32442i;
            if (i11 == -1) {
                this.f32442i = i10;
                this.f32444k = SystemClock.elapsedRealtime();
            } else if (i11 != i10) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f32444k;
                SparseArray<Long> sparseArray = this.f32441h;
                int i12 = this.f32442i;
                sparseArray.put(i12, Long.valueOf(sparseArray.get(i12, 0L).longValue() + jElapsedRealtime));
                this.f32442i = i10;
                this.f32444k = SystemClock.elapsedRealtime();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35024b() {
        if (m35016c()) {
            this.f32434a.unregisterReceiver(this.f32447n);
            m35019f();
            m35021h();
            m35018e();
            this.f32436c.m22609c(this.f32437d);
            m35020g();
            m35017d();
            this.f32436c.m22608b(this.f32445l.toString());
            this.f32436c.m22610d(this.f32443j);
            this.f32436c.mo20600b(1);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m35016c() {
        C6841f c6841f = this.f32435b;
        return (c6841f == null || c6841f.m35061b() == EnumC6836a.CLOUND) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private void m35013b(int i10) throws Throwable {
        C7418c.m39119a().mo39124a(new C6835c("RGHMStatistics", null, i10, C4332a.m19170c()), new C7420e(99, 0), this.f32435b.m35059a().m35071d() * 1000);
    }

    /* JADX INFO: renamed from: a */
    public void m35022a() {
        if (m35016c()) {
            int i10 = Build.VERSION.SDK_INT;
            Context context = this.f32434a;
            Intent intentRegisterReceiver = i10 >= 33 ? context.registerReceiver(this.f32447n, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4) : context.registerReceiver(this.f32447n, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            this.f32438e = m35003a(intentRegisterReceiver);
            this.f32439f = m35003a(intentRegisterReceiver);
            if (this.f32435b.m35059a().m35072e()) {
                this.f32446m.m19182a(10, new C6833a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public float m35003a(Intent intent) {
        if (intent == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        int intExtra = intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0);
        int intExtra2 = intent.getIntExtra("scale", 100);
        if (intExtra2 != 0) {
            return (intExtra * 100) / intExtra2;
        }
        return 100.0f;
    }
}
