package com.baidu.navisdk.util.statistic;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.statistics.AbstractC4593d;
import com.baidu.navisdk.comapi.statistics.AbstractC4595f;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.statistics.InterfaceC5338b;
import com.baidu.navisdk.util.common.C7277m0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.datacheck.C7391a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.jieli.jl_rcsp.constant.WatchConstant;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.u */
/* JADX INFO: loaded from: classes3.dex */
public class C7409u extends AbstractC4595f implements InterfaceC5338b {

    /* JADX INFO: renamed from: X */
    private static C7409u f35506X;

    /* JADX INFO: renamed from: A */
    public long f35507A;

    /* JADX INFO: renamed from: B */
    public int f35508B;

    /* JADX INFO: renamed from: C */
    public String f35509C;

    /* JADX INFO: renamed from: D */
    public int f35510D;

    /* JADX INFO: renamed from: E */
    public String f35511E;

    /* JADX INFO: renamed from: F */
    public int f35512F;

    /* JADX INFO: renamed from: G */
    public int f35513G;

    /* JADX INFO: renamed from: H */
    public int f35514H;

    /* JADX INFO: renamed from: I */
    private String f35515I;

    /* JADX INFO: renamed from: J */
    public boolean f35516J;

    /* JADX INFO: renamed from: K */
    public boolean f35517K;

    /* JADX INFO: renamed from: L */
    private int f35518L;

    /* JADX INFO: renamed from: M */
    private boolean f35519M;

    /* JADX INFO: renamed from: N */
    public int f35520N;

    /* JADX INFO: renamed from: O */
    public int f35521O;

    /* JADX INFO: renamed from: P */
    public String f35522P;

    /* JADX INFO: renamed from: Q */
    private String f35523Q;

    /* JADX INFO: renamed from: R */
    private int f35524R;

    /* JADX INFO: renamed from: S */
    public int f35525S;

    /* JADX INFO: renamed from: T */
    public int f35526T;

    /* JADX INFO: renamed from: U */
    public boolean f35527U;

    /* JADX INFO: renamed from: V */
    public boolean f35528V;

    /* JADX INFO: renamed from: W */
    private final Bundle f35529W;

    /* JADX INFO: renamed from: j */
    public String f35530j;

    /* JADX INFO: renamed from: k */
    int f35531k;

    /* JADX INFO: renamed from: l */
    public int f35532l;

    /* JADX INFO: renamed from: m */
    public int f35533m;

    /* JADX INFO: renamed from: n */
    public int f35534n;

    /* JADX INFO: renamed from: o */
    private Long f35535o;

    /* JADX INFO: renamed from: p */
    private Long f35536p;

    /* JADX INFO: renamed from: q */
    public Long f35537q;

    /* JADX INFO: renamed from: r */
    public Long f35538r;

    /* JADX INFO: renamed from: s */
    public Long f35539s;

    /* JADX INFO: renamed from: t */
    public long f35540t;

    /* JADX INFO: renamed from: u */
    public long f35541u;

    /* JADX INFO: renamed from: v */
    private Long f35542v;

    /* JADX INFO: renamed from: w */
    private Long f35543w;

    /* JADX INFO: renamed from: x */
    public int f35544x;

    /* JADX INFO: renamed from: y */
    public int f35545y;

    /* JADX INFO: renamed from: z */
    public long f35546z;

    public C7409u(AbstractC4593d abstractC4593d) {
        super(abstractC4593d);
        this.f35530j = "1";
        this.f35531k = 4;
        this.f35532l = 0;
        this.f35533m = 0;
        this.f35535o = 0L;
        this.f35536p = 0L;
        this.f35537q = 0L;
        this.f35538r = 0L;
        this.f35539s = 0L;
        this.f35542v = 0L;
        this.f35543w = 0L;
        this.f35544x = 0;
        this.f35509C = "null";
        this.f35511E = "null";
        this.f35513G = -1;
        this.f35515I = null;
        this.f35518L = -1;
        this.f35519M = true;
        this.f35520N = 0;
        this.f35521O = 0;
        this.f35522P = null;
        this.f35523Q = null;
        this.f35524R = 0;
        this.f35525S = 0;
        this.f35526T = 0;
        this.f35527U = false;
        this.f35528V = false;
        this.f35529W = new Bundle();
    }

    /* JADX INFO: renamed from: s */
    private boolean m39050s() {
        if (m39069q()) {
            LogUtil.m37974e("Statistics-RoutePlanStatItem", "addEventParams() not stat. return for not event!!!");
            return false;
        }
        if (m39070r()) {
            LogUtil.m37974e("Statistics-RoutePlanStatItem", "addEventParams() for preCalc");
        }
        if (C7283p0.m38228d(this.f35523Q)) {
            this.f35523Q = BNRoutePlaner.getInstance().m20340a("", "");
        }
        m20605c("ssid", this.f35523Q);
        m39051t();
        m20605c("cal_type", this.f35530j);
        String str = this.f35530j;
        if (str == null) {
            str = "null";
        }
        m39049e("cal_type", str);
        Long lM39053v = m39053v();
        m20605c("re_time", Long.toString(lM39053v.longValue()));
        m39048a("re_time", lM39053v.longValue());
        if (this.f35534n <= 0) {
            this.f35534n = BNRoutePlaner.getInstance().m20373t();
        }
        m20605c("rou_ret", Integer.toString(this.f35534n));
        m39047a("rou_ret", this.f35534n);
        m20605c("start_from", Integer.toString(this.f35508B));
        m39047a("start_from", this.f35508B);
        m20605c("start_loc_time", this.f35509C);
        m39049e("start_loc_time", this.f35509C);
        m20605c("end_from", Integer.toString(this.f35510D));
        m39047a("end_from", this.f35510D);
        m20605c("end_loc_time", this.f35511E);
        m39049e("end_loc_time", this.f35511E);
        m20605c("rou_entry", Integer.toString(this.f35532l));
        m39047a("rou_entry", this.f35532l);
        m20605c("new_comer", Integer.toString(this.f35524R));
        m39047a("new_comer", this.f35524R);
        if (C4666b.m21092w() == this.f35533m) {
            m20605c("rou_defsort", "1");
            m39047a("rou_defsort", 1);
        } else {
            m20605c("rou_defsort", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            m39047a("rou_defsort", 2);
        }
        if (this.f35519M) {
            m20605c("sel_times", Integer.toString(this.f35514H));
            m39047a("sel_times", this.f35514H);
            int i10 = this.f35517K ? this.f35545y + 1 : 0;
            m20605c("sel_pos", i10 + WatchConstant.FAT_FS_ROOT + this.f35534n);
            m39049e("sel_pos", i10 + WatchConstant.FAT_FS_ROOT + this.f35534n);
            m20605c("switch_time", Long.toString(this.f35507A - this.f35546z));
            m39048a("switch_time", this.f35507A - this.f35546z);
            m20605c("switch_time", Long.toString(this.f35507A - this.f35546z));
            m20605c("rou_dis", Long.toString(this.f35541u));
            m20605c("rou_time", Long.toString(this.f35540t));
        } else {
            m20605c("rou_dis", Long.toString(this.f35541u));
            m20605c("rou_time", Long.toString(this.f35540t));
            LogUtil.m37974e("Statistics-RoutePlanStatItem", "do nothing come from in navi or map route");
        }
        m20605c("rou_way", String.valueOf(this.f35531k));
        m39047a("rou_way", this.f35531k);
        m20605c("loc_type", Integer.toString(this.f35512F));
        m39047a("loc_type", this.f35512F);
        m20605c("has_s", Integer.toString(this.f35513G));
        m20605c("os_src", this.f35515I);
        m39049e("os_src", this.f35515I);
        long jLongValue = this.f35543w.longValue() - this.f35542v.longValue();
        m20605c("entotal_time", Long.toString(jLongValue));
        m39048a("entotal_time", jLongValue);
        m20605c("en_time", Long.toString(this.f35538r.longValue()));
        m39048a("en_time", this.f35538r.longValue());
        m20605c("ennt_time", Long.toString(this.f35537q.longValue()));
        m39049e("ennt_time", Long.toString(this.f35537q.longValue()));
        m20605c("ser_time", Long.toString(this.f35539s.longValue()));
        m39048a("ser_time", this.f35539s.longValue());
        m20605c("nt", Integer.toString(this.f35544x));
        m39047a("nt", this.f35544x);
        m20605c("carno_type", Integer.toString(this.f35520N));
        m39047a("carno_type", this.f35520N);
        m39054w();
        m20605c("sub_prefer", Integer.toString(this.f35521O));
        m39047a("sub_prefer", this.f35521O);
        if (!TextUtils.isEmpty(this.f35522P)) {
            m20605c("car_number", this.f35522P);
            m39049e("car_number", this.f35522P);
        }
        m20605c("route_charge_prefer", Integer.toString(this.f35525S));
        m39047a("route_charge_prefer", this.f35525S);
        m20605c("enNaviType", Integer.toString(this.f35526T));
        m39047a("enNaviType", this.f35526T);
        m20605c("bReRoute", Boolean.toString(this.f35527U));
        m39049e("bReRoute", Boolean.toString(this.f35527U));
        return true;
    }

    /* JADX INFO: renamed from: t */
    private void m39051t() {
        if (this.f35531k == 7) {
            this.f35515I = "1";
        } else {
            this.f35515I = "0";
        }
    }

    /* JADX INFO: renamed from: u */
    public static C7409u m39052u() {
        if (f35506X == null) {
            synchronized (C7409u.class) {
                try {
                    if (f35506X == null) {
                        f35506X = new C7409u(C4591b.m20535f());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35506X;
    }

    /* JADX INFO: renamed from: v */
    private Long m39053v() {
        if (this.f35535o.longValue() == 0 || this.f35536p.longValue() <= 0) {
            return -1L;
        }
        long jLongValue = this.f35535o.longValue() - this.f35536p.longValue();
        Long lValueOf = Long.valueOf(jLongValue);
        if (jLongValue < 0) {
            return -1L;
        }
        return lValueOf;
    }

    /* JADX INFO: renamed from: w */
    private void m39054w() {
        m20605c("rou_tag", Integer.toString(this.f35533m));
        try {
            m39047a("rou_tag", this.f35533m);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("statRoutePlanTag Exception :", e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39056a(Long l10) {
        if (this.f35543w.longValue() == 0) {
            this.f35543w = l10;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m39057b(Long l10) {
        this.f35542v = l10;
    }

    /* JADX INFO: renamed from: c */
    public void m39059c(String str) {
        this.f35523Q = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m20605c("ssid", str);
    }

    /* JADX INFO: renamed from: d */
    public boolean m39061d(int i10) {
        switch (i10) {
            case 2:
            case 5:
            case 15:
            case 22:
            case 26:
            case 28:
            case 32:
            case 35:
            case 37:
            case 39:
            case 102:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m39062e(int i10) {
        if (m39050s()) {
            super.m20614k();
            C7391a.m38971a().m38972a(this);
            mo20615l();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m39063f(int i10) {
        this.f35531k = i10;
    }

    /* JADX INFO: renamed from: g */
    public void m39064g(int i10) {
        synchronized (this) {
            int i11 = this.f35531k;
            if (i11 != 31 && i11 != 42) {
                this.f35518L = i10;
                m20605c("rou_ret", "-" + this.f35518L);
                m39047a("rou_ret", -this.f35518L);
                C7277m0.m38172a().m38177a(-this.f35518L);
                m39054w();
                String str = this.f35530j;
                if (str == null) {
                    str = "null";
                }
                m20605c("cal_type", str);
                if (i10 < 5000) {
                    Long lM39053v = m39053v();
                    m20605c("re_time", Long.toString(lM39053v.longValue()));
                    m39048a("re_time", lM39053v.longValue());
                }
                m20605c("rou_way", String.valueOf(this.f35531k));
                m39047a("rou_way", this.f35531k);
                m20605c("rou_entry", Integer.toString(this.f35532l));
                m39047a("rou_entry", this.f35532l);
                m20605c("has_s", Integer.toString(this.f35513G));
                m20605c("nt", Integer.toString(this.f35544x));
                m39047a("nt", this.f35544x);
                super.m20614k();
                C7391a.m38971a().m38972a(this);
                mo20615l();
                return;
            }
            mo20615l();
        }
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: h */
    public String mo20611h() {
        return "Statistics-RoutePlanStatItem";
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: l */
    public void mo20615l() {
        super.mo20615l();
        this.f35523Q = null;
        this.f35530j = "1";
        this.f35514H = 0;
        this.f35545y = 0;
        this.f35535o = 0L;
        this.f35540t = 0L;
        this.f35541u = 0L;
        this.f35517K = false;
        this.f35534n = 0;
        this.f35507A = 0L;
        this.f35546z = 0L;
        this.f35531k = 3;
        this.f35512F = 0;
        this.f35519M = true;
        this.f35513G = -1;
        this.f35508B = -1;
        this.f35509C = "null";
        this.f35510D = -1;
        this.f35511E = "null";
        this.f35532l = -1;
        this.f35536p = 0L;
        this.f35537q = 0L;
        this.f35538r = 0L;
        this.f35539s = 0L;
        this.f35542v = 0L;
        this.f35543w = 0L;
        this.f35544x = 0;
        this.f35521O = 0;
        this.f35522P = null;
        this.f35528V = false;
        this.f35524R = 0;
        this.f35525S = 0;
        this.f35526T = 0;
        this.f35527U = false;
        synchronized (this) {
            this.f35518L = -1;
        }
        try {
            this.f35529W.clear();
        } catch (Exception unused) {
        }
        LogUtil.m37974e("Statistics-RoutePlanStatItem", "stat test route plan response time onCreateView");
    }

    /* JADX INFO: renamed from: n */
    public void m39066n() {
        if (m39050s()) {
            m20596a(true);
        }
    }

    /* JADX INFO: renamed from: o */
    public String m39067o() {
        return this.f35530j;
    }

    /* JADX INFO: renamed from: p */
    public int m39068p() {
        return this.f35531k;
    }

    /* JADX INFO: renamed from: q */
    public boolean m39069q() {
        return this.f35542v.longValue() == 0;
    }

    /* JADX INFO: renamed from: r */
    public boolean m39070r() {
        int i10 = this.f35531k;
        return i10 == 31 || i10 == 42;
    }

    /* JADX INFO: renamed from: b */
    public void m39058b(String str) {
        this.f35530j = str;
    }

    /* JADX INFO: renamed from: h */
    public void m39065h(int i10) {
        this.f35524R = i10;
    }

    @Override // com.baidu.navisdk.comapi.statistics.AbstractC4595f
    /* JADX INFO: renamed from: d */
    public String mo20606d() {
        return "50002";
    }

    /* JADX INFO: renamed from: c */
    public void m39060c(boolean z10) {
        this.f35519M = z10;
    }

    /* JADX INFO: renamed from: a */
    private void m39047a(String str, int i10) {
        try {
            Bundle bundle = this.f35529W;
            if (bundle != null) {
                bundle.putInt(str, i10);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m39048a(String str, long j10) {
        try {
            Bundle bundle = this.f35529W;
            if (bundle != null) {
                bundle.putLong(str, j10);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39055a(long j10, long j11) {
        this.f35540t = j10;
        this.f35541u = j11;
    }

    /* JADX INFO: renamed from: e */
    private void m39049e(String str, String str2) {
        try {
            Bundle bundle = this.f35529W;
            if (bundle != null) {
                bundle.putString(str, str2);
            }
        } catch (Exception unused) {
        }
    }
}
