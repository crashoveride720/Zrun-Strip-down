package com.baidu.navisdk.framework.vmsr;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7288s;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4784d implements InterfaceC4792l {

    /* JADX INFO: renamed from: U */
    protected float[][] f22552U;

    /* JADX INFO: renamed from: V */
    protected float[][] f22553V;

    /* JADX INFO: renamed from: e0 */
    protected Context f22567e0;

    /* JADX INFO: renamed from: f0 */
    protected InterfaceC4793m f22569f0;

    /* JADX INFO: renamed from: a */
    public float f22558a = 0.0015f;

    /* JADX INFO: renamed from: b */
    public boolean f22560b = false;

    /* JADX INFO: renamed from: c */
    public boolean f22562c = true;

    /* JADX INFO: renamed from: d */
    public boolean f22564d = false;

    /* JADX INFO: renamed from: e */
    public float f22566e = 15.0f;

    /* JADX INFO: renamed from: f */
    public float f22568f = 30.0f;

    /* JADX INFO: renamed from: g */
    public int f22570g = 3;

    /* JADX INFO: renamed from: h */
    protected int f22572h = 180;

    /* JADX INFO: renamed from: i */
    protected float[] f22574i = {LlmConfig.TEMPERATURE_MIN, 1.0f};

    /* JADX INFO: renamed from: j */
    protected float[] f22576j = {15.0f, 40.0f};

    /* JADX INFO: renamed from: k */
    public float f22577k = 0.002f;

    /* JADX INFO: renamed from: l */
    public String[] f22578l = null;

    /* JADX INFO: renamed from: m */
    public long f22579m = 0;

    /* JADX INFO: renamed from: n */
    public int f22580n = -1;

    /* JADX INFO: renamed from: o */
    public volatile int f22581o = -1;

    /* JADX INFO: renamed from: p */
    public volatile int f22582p = -1;

    /* JADX INFO: renamed from: q */
    public volatile int f22583q = -1;

    /* JADX INFO: renamed from: r */
    public volatile int f22584r = -1;

    /* JADX INFO: renamed from: s */
    public volatile int f22585s = -1;

    /* JADX INFO: renamed from: t */
    public volatile int f22586t = -1;

    /* JADX INFO: renamed from: u */
    public volatile int f22587u = -1;

    /* JADX INFO: renamed from: v */
    public volatile int f22588v = -1;

    /* JADX INFO: renamed from: w */
    public volatile int f22589w = -1;

    /* JADX INFO: renamed from: x */
    public volatile int f22590x = -1;

    /* JADX INFO: renamed from: y */
    protected volatile int f22591y = 0;

    /* JADX INFO: renamed from: z */
    protected volatile int f22592z = 0;

    /* JADX INFO: renamed from: A */
    protected volatile float f22532A = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: B */
    public volatile int f22533B = 0;

    /* JADX INFO: renamed from: C */
    public volatile int f22534C = 0;

    /* JADX INFO: renamed from: D */
    public volatile int f22535D = 0;

    /* JADX INFO: renamed from: E */
    public volatile int f22536E = 0;

    /* JADX INFO: renamed from: F */
    public volatile int f22537F = 0;

    /* JADX INFO: renamed from: G */
    public int f22538G = -1;

    /* JADX INFO: renamed from: H */
    public int f22539H = -1;

    /* JADX INFO: renamed from: I */
    protected String[] f22540I = {"", ""};

    /* JADX INFO: renamed from: J */
    protected float[] f22541J = {1.0f, 1.0f};

    /* JADX INFO: renamed from: K */
    protected long f22542K = 0;

    /* JADX INFO: renamed from: L */
    protected int[] f22543L = {-1, -1, -1};

    /* JADX INFO: renamed from: M */
    protected int[] f22544M = {-1, -1, -1};

    /* JADX INFO: renamed from: N */
    protected int[] f22545N = {-1, -1, -1};

    /* JADX INFO: renamed from: O */
    protected int[] f22546O = {-1, -1, -1};

    /* JADX INFO: renamed from: P */
    protected volatile boolean f22547P = false;

    /* JADX INFO: renamed from: Q */
    protected volatile boolean f22548Q = false;

    /* JADX INFO: renamed from: R */
    private float f22549R = -1.0f;

    /* JADX INFO: renamed from: S */
    private long f22550S = 0;

    /* JADX INFO: renamed from: T */
    private C4791k[] f22551T = new C4791k[5];

    /* JADX INFO: renamed from: W */
    protected float[] f22554W = new float[3];

    /* JADX INFO: renamed from: X */
    protected float[] f22555X = new float[3];

    /* JADX INFO: renamed from: Y */
    protected float[] f22556Y = new float[3];

    /* JADX INFO: renamed from: Z */
    protected float f22557Z = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: a0 */
    protected float f22559a0 = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: b0 */
    protected float f22561b0 = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: c0 */
    protected float f22563c0 = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: d0 */
    public boolean f22565d0 = false;

    /* JADX INFO: renamed from: g0 */
    protected Handler f22571g0 = new HandlerC7426a();

    /* JADX INFO: renamed from: h0 */
    private long f22573h0 = 0;

    /* JADX INFO: renamed from: i0 */
    private boolean f22575i0 = false;

    public AbstractC4784d(Context context) {
        this.f22567e0 = context;
        this.f22551T[0] = new C4791k();
        this.f22551T[1] = new C4791k();
        this.f22551T[2] = new C4791k();
        this.f22551T[3] = new C4791k();
        this.f22551T[4] = new C4791k();
    }

    /* JADX INFO: renamed from: u */
    public static String m21554u() {
        String str = Build.MODEL;
        if (str == null || str.length() == 0) {
            str = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        return str.trim();
    }

    /* JADX INFO: renamed from: a */
    public int m21555a(int i10) {
        if (TextUtils.isEmpty(this.f22540I[1]) && TextUtils.isEmpty(this.f22540I[0])) {
            return i10;
        }
        if (i10 == 8) {
            return !this.f22540I[1].equals("M") ? 16 : 8;
        }
        if (i10 != 32) {
            return 0;
        }
        if (!this.f22540I[1].equals("S")) {
            return 16;
        }
        if (!this.f22564d || !C4800t.m21664a(m21567e(), 3)) {
            return 32;
        }
        if (!LogUtil.LOGGABLE) {
            return 2;
        }
        LogUtil.m37974e("Vmsr", "isMoveForResult true");
        return 2;
    }

    /* JADX INFO: renamed from: b */
    public void m21559b(float f10, float f11, int i10) {
        C4791k[] c4791kArr = this.f22551T;
        C4791k c4791k = c4791kArr[0];
        C4791k c4791k2 = c4791kArr[1];
        c4791k.f22620a = c4791k2.f22620a;
        c4791k.f22621b = c4791k2.f22621b;
        c4791k.f22622c = c4791k2.f22622c;
        C4791k c4791k3 = c4791kArr[2];
        c4791k2.f22620a = c4791k3.f22620a;
        c4791k2.f22621b = c4791k3.f22621b;
        c4791k2.f22622c = c4791k3.f22622c;
        C4791k c4791k4 = c4791kArr[3];
        c4791k3.f22620a = c4791k4.f22620a;
        c4791k3.f22621b = c4791k4.f22621b;
        c4791k3.f22622c = c4791k4.f22622c;
        C4791k c4791k5 = c4791kArr[4];
        c4791k4.f22620a = c4791k5.f22620a;
        c4791k4.f22621b = c4791k5.f22621b;
        c4791k4.f22622c = c4791k5.f22622c;
        c4791k5.f22620a = f10;
        c4791k5.f22621b = f11;
        c4791k5.f22622c = i10;
    }

    /* JADX INFO: renamed from: c */
    public boolean m21563c(int i10) {
        C4791k[] c4791kArrM21567e = m21567e();
        int length = c4791kArrM21567e.length;
        for (int i11 = length - 1; i11 >= length - i10; i11--) {
            C4791k c4791k = c4791kArrM21567e[i11];
            if (c4791k.f22622c <= 4 || c4791k.f22621b >= 30.0f || Math.round(c4791k.f22620a) < 0 || c4791kArrM21567e[i11].f22620a > this.f22574i[1]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m21565d(int i10) {
        C4791k[] c4791kArrM21567e = m21567e();
        int length = c4791kArrM21567e.length;
        for (int i11 = length - 1; i11 >= length - i10; i11--) {
            C4791k c4791k = c4791kArrM21567e[i11];
            if (c4791k.f22622c <= 4 || c4791k.f22621b >= 15.0f || c4791k.f22620a < this.f22576j[0]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m21566e(int i10) {
        float fM21568f = m21568f();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "updateStatData curSpeed = " + fM21568f);
        }
        this.f22584r++;
        this.f22591y++;
        if (C4800t.m21667d(fM21568f)) {
            this.f22537F++;
        }
        if (i10 == 8) {
            this.f22533B++;
            if (C4800t.m21665b(fM21568f) || C4800t.m21663a(fM21568f)) {
                this.f22586t++;
                this.f22534C++;
            } else {
                this.f22585s++;
                this.f22592z++;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "recode move error speed = " + fM21568f);
                }
            }
        } else if (i10 != 16) {
            if (i10 == 32) {
                this.f22535D++;
                if (C4800t.m21667d(fM21568f)) {
                    this.f22586t++;
                    this.f22536E++;
                } else if (C4800t.m21663a(fM21568f)) {
                    this.f22586t++;
                    this.f22535D--;
                } else {
                    this.f22585s++;
                    this.f22592z++;
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("Vmsr", "recode stop error speed = " + fM21568f);
                    }
                }
            }
        } else if (C4800t.m21666c(fM21568f) || C4800t.m21663a(fM21568f)) {
            this.f22586t++;
        } else {
            this.f22585s++;
            this.f22592z++;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("Vmsr", "recode slow error speed = " + fM21568f);
            }
        }
        this.f22532A = this.f22592z / this.f22591y;
    }

    /* JADX INFO: renamed from: f */
    public float m21568f() {
        if (SystemClock.elapsedRealtime() - this.f22550S < 2000) {
            return this.f22549R;
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: g */
    public boolean m21569g() {
        return Math.round(m21568f()) >= 0 && m21568f() <= this.f22574i[1];
    }

    /* JADX INFO: renamed from: h */
    public boolean m21570h() {
        return this.f22575i0 || SystemClock.elapsedRealtime() - this.f22573h0 < 10000;
    }

    /* JADX INFO: renamed from: i */
    public boolean m21571i() {
        return this.f22547P;
    }

    /* JADX INFO: renamed from: j */
    public final void m21572j() {
        int[] iArr = this.f22543L;
        int i10 = iArr[0];
        if (i10 >= 0 || iArr[1] >= 0 || iArr[2] >= 0) {
            int[] iArr2 = this.f22544M;
            int i11 = iArr2[0];
            if (i11 < 0 && iArr2[1] < 0 && iArr2[2] < 0) {
                iArr2[0] = i10;
                iArr2[1] = iArr[1];
                iArr2[2] = iArr[2];
                return;
            }
            if (this.f22545N[0] < Math.abs(i10 - i11)) {
                this.f22545N[0] = Math.abs(this.f22543L[0] - this.f22544M[0]);
            }
            if (this.f22545N[1] < Math.abs(this.f22543L[1] - this.f22544M[1])) {
                this.f22545N[1] = Math.abs(this.f22543L[1] - this.f22544M[1]);
            }
            if (this.f22545N[2] < Math.abs(this.f22543L[2] - this.f22544M[2])) {
                this.f22545N[2] = Math.abs(this.f22543L[2] - this.f22544M[2]);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m21573k() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "onBackground");
        }
        this.f22575i0 = true;
    }

    /* JADX INFO: renamed from: l */
    public void m21574l() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "onForground");
        }
        this.f22575i0 = false;
    }

    /* JADX INFO: renamed from: m */
    public void mo21575m() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "onUserEvent mAutoPredictionStarted:" + this.f22547P);
        }
        if (this.f22547P) {
            InterfaceC4793m interfaceC4793m = this.f22569f0;
            if (mo21544a()) {
                if (interfaceC4793m != null) {
                    interfaceC4793m.mo21585a(4);
                }
            } else if (interfaceC4793m != null) {
                interfaceC4793m.mo21585a(1);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m21576n() {
        int[] iArr = this.f22543L;
        iArr[0] = -1;
        iArr[1] = -1;
        iArr[2] = -1;
        int[] iArr2 = this.f22544M;
        iArr2[0] = -1;
        iArr2[1] = -1;
        iArr2[2] = -1;
        int[] iArr3 = this.f22545N;
        iArr3[0] = -1;
        iArr3[1] = -1;
        iArr3[2] = -1;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo21545o() {
        this.f22581o = 0;
        this.f22582p = 0;
        this.f22583q = 0;
        this.f22584r = 0;
        this.f22585s = 0;
        this.f22586t = 0;
        this.f22587u = 0;
        this.f22588v = 0;
        this.f22589w = 0;
        this.f22590x = 0;
        this.f22535D = 0;
        this.f22536E = 0;
        this.f22533B = 0;
        this.f22534C = 0;
        this.f22580n = 0;
        this.f22538G = 0;
        this.f22539H = 0;
        this.f22537F = 0;
        this.f22591y = 0;
        this.f22592z = 0;
        this.f22532A = LlmConfig.TEMPERATURE_MIN;
        this.f22558a = Math.min(0.0015f, this.f22577k);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void mo21546p() {
        this.f22548Q = true;
        this.f22591y = 0;
        this.f22592z = 0;
        this.f22532A = LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: q */
    public void mo21547q() {
        this.f22547P = true;
        String[] strArr = this.f22540I;
        strArr[0] = "";
        strArr[1] = "";
    }

    /* JADX INFO: renamed from: r */
    public void mo21548r() {
        this.f22548Q = false;
    }

    /* JADX INFO: renamed from: s */
    public void mo21549s() {
        this.f22547P = false;
    }

    /* JADX INFO: renamed from: t */
    public void m21577t() {
        this.f22569f0 = null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m21564d() {
        int[] iArr = this.f22545N;
        float f10 = iArr[0];
        float f11 = this.f22566e;
        return f10 <= f11 && ((float) iArr[1]) <= f11 && ((float) iArr[2]) <= f11;
    }

    /* JADX INFO: renamed from: c */
    public boolean m21562c() {
        return C4790j.m21584a(this.f22552U, 0.25f);
    }

    /* JADX INFO: renamed from: b */
    public boolean m21561b(int i10) {
        C4791k[] c4791kArrM21567e = m21567e();
        int length = c4791kArrM21567e.length;
        for (int i11 = length - 1; i11 >= length - i10; i11--) {
            C4791k c4791k = c4791kArrM21567e[i11];
            if (c4791k.f22622c > 4 && c4791k.f22621b < 15.0f) {
                float f10 = c4791k.f22620a;
                float[] fArr = this.f22576j;
                if (f10 >= fArr[0] && f10 <= fArr[1]) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m21560b() {
        int[] iArr = this.f22545N;
        float f10 = iArr[0];
        float f11 = this.f22568f;
        return f10 <= f11 && ((float) iArr[1]) <= f11 && ((float) iArr[2]) <= f11;
    }

    /* JADX INFO: renamed from: a */
    public void m21557a(int i10, KeyEvent keyEvent) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "onKeyDown keyCode:" + i10 + ", event:" + keyEvent.getAction());
        }
        this.f22573h0 = SystemClock.elapsedRealtime();
        mo21575m();
    }

    /* JADX INFO: renamed from: a */
    public void m21558a(InterfaceC4793m interfaceC4793m) {
        this.f22569f0 = interfaceC4793m;
    }

    /* JADX INFO: renamed from: a */
    public static void m21553a(float[][] fArr, String str, int i10) {
        if (LogUtil.LOGGABLE) {
            Log.e("Vmsr", "Exporting");
            String strM21513a = C4782b.m21513a(fArr, 0, i10);
            String str2 = str + C7288s.m38273c();
            String str3 = C7285q0.m38240j().m38247c() + File.separator + "vmsr";
            SDKDebugFileUtil.get(str3, str2, false, false).add(strM21513a);
            SDKDebugFileUtil.end(str3, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21556a(int i10, float f10) {
        float[] fArr = this.f22541J;
        fArr[0] = fArr[1];
        fArr[1] = f10;
        String[] strArr = this.f22540I;
        strArr[0] = strArr[1];
        strArr[1] = i10 == 32 ? "S" : "M";
    }

    /* JADX INFO: renamed from: a */
    public void mo21543a(float f10, float f11, int i10) {
        this.f22549R = f10 * 3.6f;
        this.f22550S = SystemClock.elapsedRealtime();
        m21559b(this.f22549R, f11, i10);
        if (m21571i()) {
            this.f22538G++;
            if (C4800t.m21667d(m21568f())) {
                this.f22539H++;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public C4791k[] m21567e() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f22550S > 2000) {
            m21559b(-1.0f, -1.0f, -1);
        }
        if (jElapsedRealtime - this.f22550S > 3000) {
            m21559b(-1.0f, -1.0f, -1);
        }
        if (jElapsedRealtime - this.f22550S > 4000) {
            m21559b(-1.0f, -1.0f, -1);
        }
        if (jElapsedRealtime - this.f22550S > 5000) {
            m21559b(-1.0f, -1.0f, -1);
        }
        if (jElapsedRealtime - this.f22550S > 6000) {
            m21559b(-1.0f, -1.0f, -1);
        }
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("getHistoryGpsInfo");
            for (int i10 = 0; i10 < this.f22551T.length; i10++) {
                sb2.append(" gps");
                sb2.append(i10);
                sb2.append("(");
                sb2.append(this.f22551T[i10].f22620a);
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(this.f22551T[i10].f22621b);
                sb2.append(SystemInfoUtil.COMMA);
                sb2.append(this.f22551T[i10].f22622c);
                sb2.append(")");
            }
            LogUtil.m37974e("Vmsr", sb2.toString());
        }
        return this.f22551T;
    }
}
