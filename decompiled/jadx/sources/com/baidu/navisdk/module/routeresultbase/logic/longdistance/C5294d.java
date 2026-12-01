package com.baidu.navisdk.module.routeresultbase.logic.longdistance;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.baidunavis.maplayer.C3587d;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.InterfaceC3592i;
import com.baidu.mapframework.widget.MProgressDialog;
import com.baidu.mapframework.widget.MToast;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.module.routeresultbase.framework.utils.C5277a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.checkpoint.C5290a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.checkpoint.C5291b;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.city.C5293b;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.route.C5296b;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.service.C5297a;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.service.C5298b;
import com.baidu.navisdk.module.routeresultbase.logic.longdistance.weather.C5299a;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5307e;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5294d {

    /* JADX INFO: renamed from: f */
    private InterfaceC3592i f25827f;

    /* JADX INFO: renamed from: h */
    public int f25829h;

    /* JADX INFO: renamed from: y */
    private AbstractC7421f<String, String> f25846y;

    /* JADX INFO: renamed from: z */
    private AbstractRunnableC7425b f25847z;

    /* JADX INFO: renamed from: g */
    public int f25828g = 4;

    /* JADX INFO: renamed from: i */
    public boolean f25830i = false;

    /* JADX INFO: renamed from: j */
    public boolean f25831j = false;

    /* JADX INFO: renamed from: k */
    public boolean f25832k = false;

    /* JADX INFO: renamed from: l */
    public boolean f25833l = true;

    /* JADX INFO: renamed from: m */
    public boolean f25834m = false;

    /* JADX INFO: renamed from: n */
    public String f25835n = "";

    /* JADX INFO: renamed from: o */
    public double f25836o = 0.0d;

    /* JADX INFO: renamed from: p */
    public int f25837p = 1;

    /* JADX INFO: renamed from: q */
    public int f25838q = 0;

    /* JADX INFO: renamed from: r */
    public boolean f25839r = false;

    /* JADX INFO: renamed from: s */
    public int[] f25840s = new int[5];

    /* JADX INFO: renamed from: t */
    private C5297a f25841t = null;

    /* JADX INFO: renamed from: u */
    private C5290a f25842u = null;

    /* JADX INFO: renamed from: v */
    public int f25843v = 0;

    /* JADX INFO: renamed from: w */
    public int f25844w = 0;

    /* JADX INFO: renamed from: x */
    public boolean f25845x = true;

    /* JADX INFO: renamed from: A */
    private d f25821A = null;

    /* JADX INFO: renamed from: a */
    private final C5293b f25822a = new C5293b(this);

    /* JADX INFO: renamed from: b */
    private final C5296b f25823b = new C5296b(this);

    /* JADX INFO: renamed from: c */
    private final C5298b f25824c = new C5298b(this);

    /* JADX INFO: renamed from: d */
    private final C5299a f25825d = new C5299a(this);

    /* JADX INFO: renamed from: e */
    private final C5291b f25826e = new C5291b(this);

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f25848a;

        public a(boolean z10) {
            this.f25848a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            boolean zM25200a;
            C5294d.this.f25846y = null;
            if (C5294d.this.f25821A != null) {
                boolean z10 = this.f25848a;
                C5294d c5294d = C5294d.this;
                if (z10) {
                    i10 = c5294d.f25844w;
                    if (i10 != 0) {
                        c5294d.f25844w = 0;
                        c5294d.f25839r = false;
                    }
                    zM25200a = true;
                } else {
                    i10 = c5294d.f25844w;
                    zM25200a = c5294d.m25200a();
                }
                if (!C5307e.m25299c()) {
                    if (C4820j.m21710e()) {
                        MProgressDialog.dismiss();
                    }
                    C5294d.this.f25821A.mo19104a(i10, zM25200a, this.f25848a);
                } else if (i10 != 4) {
                    if (C4820j.m21710e()) {
                        MProgressDialog.dismiss();
                    }
                    C5294d.this.f25821A.mo19104a(i10, zM25200a, this.f25848a);
                }
            }
            C5294d.this.f25844w = 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.d$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NavLongDistanceController", "onMeteorDataArrive notify callback!!!");
            }
            if (C5294d.this.f25821A == null || !C5307e.m25299c()) {
                return;
            }
            C5294d.this.f25821A.mo19107a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.d$c */
    public class c extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f25851a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C7505c f25852b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Context context, C7505c c7505c) {
            super(str);
            this.f25851a = context;
            this.f25852b = c7505c;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            int iM15561c = C3588e.m15545k().m15561c();
            C5294d c5294d = C5294d.this;
            if (iM15561c != c5294d.f25828g) {
                c5294d.m25187r();
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "showLongDistanceLayer --> type = " + C5294d.this.f25843v);
            }
            C5294d c5294d2 = C5294d.this;
            int i10 = c5294d2.f25843v;
            if (i10 == 1) {
                c5294d2.f25822a.m25166a(this.f25851a, this.f25852b);
                return;
            }
            if (i10 == 2) {
                c5294d2.f25823b.m25222a(this.f25851a, this.f25852b);
                return;
            }
            if (i10 == 3) {
                c5294d2.f25841t = c5294d2.f25824c.m25227a(this.f25852b);
                C5294d.this.f25824c.m25230a(this.f25851a, this.f25852b);
                return;
            }
            if (i10 != 4) {
                if (i10 != 5) {
                    c5294d2.f25825d.m25252b(this.f25851a, this.f25852b);
                    return;
                } else {
                    c5294d2.f25842u = c5294d2.f25826e.m25155a(this.f25852b);
                    C5294d.this.f25826e.m25158a(this.f25851a, this.f25852b);
                    return;
                }
            }
            boolean zM25299c = C5307e.m25299c();
            C5294d c5294d3 = C5294d.this;
            if (zM25299c) {
                c5294d3.f25825d.m25243a(this.f25851a, this.f25852b);
            } else {
                c5294d3.f25825d.m25244a(this.f25851a, this.f25852b, C5294d.this.f25822a.f25816b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.d$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo19104a(int i10, boolean z10, boolean z11);

        /* JADX INFO: renamed from: a */
        void mo19107a(boolean z10);
    }

    /* JADX INFO: renamed from: c */
    private void m25176c(Context context, C3587d c3587d) {
        this.f25822a.m25166a(context, C5289c.m25139a(c3587d));
    }

    /* JADX INFO: renamed from: d */
    private void m25178d(Context context, C3587d c3587d) {
        C7505c c7505cM25139a = C5289c.m25139a(c3587d);
        C4907m c4907mM25238a = this.f25825d.m25238a(c7505cM25139a);
        if (c4907mM25238a != null) {
            if (c4907mM25238a.m22389e()) {
                C7411b.m39083r().m39087a("2.f.7.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            } else {
                C7411b.m39083r().m39087a("2.f.7.2", "3", null, null);
            }
        }
        this.f25825d.m25243a(context, c7505cM25139a);
    }

    /* JADX INFO: renamed from: e */
    private void m25180e(Context context, C3587d c3587d) {
        C7411b.m39083r().m39087a("2.f.7.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        this.f25825d.m25252b(context, C5289c.m25139a(c3587d));
    }

    /* JADX INFO: renamed from: f */
    private void m25182f(Context context, C3587d c3587d) {
        this.f25823b.m25222a(context, C5289c.m25139a(c3587d));
    }

    /* JADX INFO: renamed from: h */
    private void m25185h(Context context, C3587d c3587d) {
        this.f25825d.m25244a(context, C5289c.m25139a(c3587d), this.f25822a.f25816b);
    }

    /* JADX INFO: renamed from: q */
    private boolean m25186q() {
        if (C5307e.m25299c()) {
            return this.f25831j && this.f25830i;
        }
        return m25214n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m25187r() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavLongDistanceController", "updateDataByLevel --> mRouteNumber = " + this.f25837p);
        }
        if (this.f25830i) {
            double dM15562d = C3588e.m15545k().m15562d();
            if (dM15562d == 0.0d) {
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NavLongDistanceController", "updateDataByLevel units " + dM15562d);
            }
            this.f25822a.f25817c.clear();
            this.f25823b.f25865c.clear();
            this.f25824c.f25876c.clear();
            this.f25826e.f25804c.clear();
            for (int i10 = 0; i10 < this.f25837p; i10++) {
                this.f25836o = ((double) this.f25840s[i10]) / dM15562d;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("NavLongDistanceController", "updateDataByLevel --> routeIndex = " + i10 + ", routeDistance = " + this.f25840s[i10] + ", units = " + dM15562d + ", mCurrentLevelLength = " + this.f25836o);
                }
                this.f25822a.m25165a(i10, this.f25825d.f25877b);
                this.f25823b.m25221a(i10);
                this.f25824c.m25229a(i10);
                this.f25825d.m25242a(i10, this.f25828g);
                this.f25825d.m25251b(i10, this.f25828g);
                this.f25826e.m25157a(i10);
            }
            this.f25828g = C3588e.m15545k().m15561c();
        }
    }

    /* JADX INFO: renamed from: s */
    private void m25188s() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavLongDistanceController", "updateOnlyDataByLevelChange --> mRouteNumber = " + this.f25837p);
        }
        if (this.f25830i && C3588e.m15545k().m15561c() != this.f25828g) {
            this.f25822a.f25817c.clear();
            this.f25823b.f25865c.clear();
            this.f25824c.f25876c.clear();
            this.f25826e.f25804c.clear();
            double dM15562d = C3588e.m15545k().m15562d();
            if (dM15562d == 0.0d) {
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NavLongDistanceController", "updateOnlyDataByLevelChange units is " + dM15562d);
            }
            for (int i10 = 0; i10 < this.f25837p; i10++) {
                this.f25836o = ((double) this.f25840s[i10]) / dM15562d;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("NavLongDistanceController", "updateOnlyDataByLevelChange --> routeIndex = " + i10 + ", routeDistance = " + this.f25840s[i10] + ", units = " + dM15562d + ", mCurrentLevelLength = " + this.f25836o);
                }
                this.f25822a.m25165a(i10, this.f25825d.f25877b);
                this.f25823b.m25221a(i10);
                this.f25824c.m25229a(i10);
                this.f25825d.m25242a(i10, this.f25828g);
                this.f25825d.m25251b(i10, this.f25828g);
                this.f25826e.m25157a(i10);
            }
            this.f25828g = C3588e.m15545k().m15561c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25193a(Context context, C3587d c3587d) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavLongDistanceController", "handleItemUpdate --> type = " + this.f25843v + ", item = " + c3587d);
        }
        int i10 = this.f25843v;
        if (i10 == 1) {
            m25176c(context, c3587d);
            C7411b.m39083r().m39087a("2.f.6", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            return;
        }
        if (i10 == 2) {
            m25182f(context, c3587d);
            C7411b.m39083r().m39087a("2.f.6", "3", null, null);
            return;
        }
        if (i10 == 3) {
            m25184g(context, c3587d);
            C7411b.m39083r().m39087a("2.f.6", "1", null, null);
        } else {
            if (i10 == 4) {
                if (C5307e.m25299c()) {
                    m25178d(context, c3587d);
                } else {
                    m25185h(context, c3587d);
                }
                C7411b.m39083r().m39087a("2.f.6", "4", null, null);
                return;
            }
            if (i10 == 5) {
                m25173b(context, c3587d);
            } else {
                m25180e(context, c3587d);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25201b(Context context) {
        int iM15561c;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavLongDistanceController", "onMapLevelChanged --> context = " + context + ", mBrightTitle = " + this.f25835n);
        }
        if (this.f25830i) {
            if ((this.f25839r || C5307e.m25299c()) && (iM15561c = C3588e.m15545k().m15561c()) != this.f25828g) {
                LogUtil.m37974e("LongDistanceNaviModel", "onMapLevelChanged mapchange is " + iM15561c);
                m25188s();
                C7505c c7505cM25145b = C5289c.m25145b(this.f25835n);
                if (this.f25843v == 3 && TextUtils.isEmpty(this.f25835n)) {
                    c7505cM25145b = null;
                }
                m25194a(context, c7505cM25145b);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public String m25207g() {
        C4907m c4907mM25255d = this.f25825d.m25255d();
        if (c4907mM25255d == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        String str = c4907mM25255d.f23378c.f23386a;
        String str2 = c4907mM25255d.f23381f.f23400a;
        C4907m.c cVar = c4907mM25255d.f23380e;
        String str3 = cVar.f23394b;
        String str4 = cVar.f23396d;
        String str5 = cVar.f23397e;
        if (c4907mM25255d.f23376a == 0) {
            sb2.append("途经");
            sb2.append(str);
            sb2.append("时有");
            sb2.append(str2);
            sb2.append("，请谨慎驾驶");
            return sb2.toString();
        }
        boolean zM22391g = c4907mM25255d.m22391g();
        boolean zM22390f = c4907mM25255d.m22390f();
        if (zM22391g && zM22390f) {
            sb2.append("预计途径");
            sb2.append(str3);
            sb2.append("时有");
            sb2.append(str2);
            sb2.append("，");
            if (!TextUtils.isEmpty(str4)) {
                sb2.append(str4);
            }
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
                sb2.append("且");
            }
            if (!TextUtils.isEmpty(str5)) {
                sb2.append(str5);
            }
            if (!TextUtils.isEmpty(str4) || !TextUtils.isEmpty(str5)) {
                sb2.append("，");
            }
            sb2.append("请谨慎驾驶");
            return sb2.toString();
        }
        if (zM22391g) {
            sb2.append("途经");
            sb2.append(str3);
            sb2.append("时有");
            sb2.append(str2);
            sb2.append("，请谨慎驾驶");
            return sb2.toString();
        }
        if (!zM22390f) {
            return "";
        }
        if (TextUtils.isEmpty(str4) && TextUtils.isEmpty(str5)) {
            return "";
        }
        sb2.append("预计途径");
        sb2.append(str3);
        sb2.append("时");
        if (!TextUtils.isEmpty(str4)) {
            sb2.append(str4);
            sb2.append("，");
        }
        if (!TextUtils.isEmpty(str5)) {
            sb2.append(str5);
            sb2.append("，");
        }
        sb2.append("请谨慎驾驶");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    public C7505c m25209i() {
        C4907m c4907mM25255d = this.f25825d.m25255d();
        if (c4907mM25255d == null) {
            return null;
        }
        return c4907mM25255d.f23378c.f23389d;
    }

    /* JADX INFO: renamed from: j */
    public C5298b m25210j() {
        return this.f25824c;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC3592i m25211k() {
        return this.f25827f;
    }

    /* JADX INFO: renamed from: l */
    public C5299a m25212l() {
        return this.f25825d;
    }

    /* JADX INFO: renamed from: m */
    public void m25213m() {
        AbstractRunnableC7425b abstractRunnableC7425b = this.f25847z;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
            this.f25847z = null;
        }
        C3588e.m15545k().m15564f();
    }

    /* JADX INFO: renamed from: n */
    public boolean m25214n() {
        return this.f25832k && this.f25830i;
    }

    /* JADX INFO: renamed from: o */
    public void m25215o() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavLongDistanceController", "onMeteorDataArrive()");
        }
        this.f25831j = true;
        int iM15561c = C3588e.m15545k().m15561c();
        this.f25828g = iM15561c;
        this.f25825d.m25246a(this.f25830i, iM15561c);
        if (this.f25821A == null) {
            return;
        }
        C5277a.m25119a("NavLongDistanceController-onMeteorDataArrive", new b());
    }

    /* JADX INFO: renamed from: p */
    public void m25216p() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavLongDistanceController", "updateDataByRP --> mRouteNumber = " + this.f25837p);
        }
        if (this.f25830i) {
            this.f25822a.f25817c.clear();
            this.f25823b.f25865c.clear();
            this.f25824c.f25876c.clear();
            this.f25826e.f25804c.clear();
            double dM15562d = C3588e.m15545k().m15562d();
            if (dM15562d == 0.0d) {
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NavLongDistanceController", "updateDataByRP --> units is " + dM15562d);
            }
            for (int i10 = 0; i10 < this.f25837p; i10++) {
                this.f25836o = ((double) this.f25840s[i10]) / dM15562d;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("NavLongDistanceController", "updateDataByRP --> routeIndex = " + i10 + ", routeDistance = " + this.f25840s[i10] + ", units = " + dM15562d + ", mCurrentLevelLength = " + this.f25836o);
                }
                this.f25822a.m25165a(i10, this.f25825d.f25877b);
                this.f25823b.m25221a(i10);
                this.f25824c.m25229a(i10);
                this.f25826e.m25157a(i10);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public C5291b m25203c() {
        return this.f25826e;
    }

    /* JADX INFO: renamed from: f */
    public C5297a m25206f() {
        return this.f25841t;
    }

    /* JADX INFO: renamed from: h */
    public C5296b m25208h() {
        return this.f25823b;
    }

    /* JADX INFO: renamed from: e */
    public C5290a m25205e() {
        return this.f25842u;
    }

    /* JADX INFO: renamed from: d */
    public C5293b m25204d() {
        return this.f25822a;
    }

    /* JADX INFO: renamed from: b */
    private void m25173b(Context context, C3587d c3587d) {
        C7505c c7505cM25139a = C5289c.m25139a(c3587d);
        this.f25842u = this.f25826e.m25155a(c7505cM25139a);
        this.f25826e.m25158a(context, c7505cM25139a);
    }

    /* JADX INFO: renamed from: b */
    public boolean m25202b() {
        boolean z10 = this.f25830i && m25186q();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavLongDistanceController", "canShowMeteorAfterArrive --> ret = " + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public void m25195a(InterfaceC3592i interfaceC3592i) {
        this.f25827f = interfaceC3592i;
    }

    /* JADX INFO: renamed from: a */
    public void m25197a(C5297a c5297a) {
        this.f25841t = c5297a;
    }

    /* JADX INFO: renamed from: a */
    public void m25189a(int i10, Context context) {
        m25190a(i10, context, true);
    }

    /* JADX INFO: renamed from: a */
    public void m25190a(int i10, Context context, boolean z10) {
        LogUtil.m37974e("LongDistanceNaviModel", "onPassIconCLicked " + i10 + SystemInfoUtil.COMMA + this.f25839r);
        int i11 = this.f25843v;
        if (i11 != 4 && i11 != 0) {
            this.f25835n = "";
        }
        C7505c c7505cM25145b = null;
        if (!this.f25839r) {
            this.f25843v = i10;
            m25194a(context, (C7505c) null);
            return;
        }
        if (i11 == i10 && z10) {
            this.f25843v = 0;
            this.f25839r = false;
            m25213m();
            return;
        }
        this.f25843v = i10;
        if (i10 == 4 && this.f25825d.m25247a(this.f25838q)) {
            C7411b.m39083r().m39087a("2.f.7.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
            c7505cM25145b = C5289c.m25145b(this.f25835n);
            if (this.f25825d.m25248b(c7505cM25145b) == null) {
                c7505cM25145b = m25209i();
            }
        }
        m25194a(context, c7505cM25145b);
    }

    /* JADX INFO: renamed from: a */
    public void m25199a(boolean z10) {
        this.f25832k = true;
        this.f25828g = C3588e.m15545k().m15561c();
        m25216p();
        if (this.f25821A == null) {
            return;
        }
        AbstractC7421f<String, String> abstractC7421f = this.f25846y;
        if (abstractC7421f != null) {
            C5277a.m25120a((AbstractCallableC7422g<String, String>) abstractC7421f, false);
        }
        this.f25846y = C5277a.m25119a("NavLongDistanceController-onRoutePlanArrive", new a(z10));
    }

    /* JADX INFO: renamed from: a */
    public void m25192a(Context context, int i10) {
        C7505c c7505cM25209i;
        m25191a(context);
        m25188s();
        this.f25823b.m25221a(i10);
        if (this.f25843v == 4 && C5307e.m25299c()) {
            c7505cM25209i = m25209i();
            m25198a(c7505cM25209i);
        } else {
            c7505cM25209i = null;
        }
        m25194a(context, c7505cM25209i);
        if (this.f25843v == 3) {
            this.f25835n = "";
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25198a(C7505c c7505c) {
        if (c7505c != null) {
            this.f25835n = c7505c.m39802d() + SystemInfoUtil.COMMA + c7505c.m39801c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25191a(Context context) {
        int i10 = this.f25843v;
        if (i10 == 1) {
            if (this.f25822a.m25168c()) {
                return;
            }
            if (C4820j.m21710e()) {
                MToast.show("沿途没有大中型城市");
                return;
            } else {
                TipTool.toast("沿途没有大中型城市");
                return;
            }
        }
        if (i10 == 2) {
            if (this.f25823b.m25224c()) {
                return;
            }
            if (C4820j.m21710e()) {
                MToast.show(context, "沿途没有高速");
                return;
            } else {
                TipTool.toast("沿途没有高速");
                return;
            }
        }
        if (i10 != 3 || this.f25824c.m25234c()) {
            return;
        }
        if (C4820j.m21710e()) {
            MToast.show(context, "沿途没有服务区");
        } else {
            TipTool.toast("沿途没有服务区");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25194a(Context context, C7505c c7505c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavLongDistanceController", "showLongDistanceLayer --> ctx = " + context + ", point = " + c7505c);
            LogUtil.printCallStack();
        }
        if (BNRoutePlaner.getInstance().m20332B()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("NavLongDistanceController", "showLongDistanceLayer --> offline route plan, force hide long distance layer!");
            }
            m25213m();
            return;
        }
        AbstractRunnableC7425b abstractRunnableC7425b = this.f25847z;
        if (abstractRunnableC7425b != null) {
            C7424a.m39130a(abstractRunnableC7425b);
            this.f25847z = null;
        }
        c cVar = new c("NavLongDistanceController::showLayerRunnable", context, c7505c);
        this.f25847z = cVar;
        C7424a.m39137c(cVar);
    }

    /* JADX INFO: renamed from: a */
    public boolean m25200a() {
        boolean z10 = this.f25830i && m25214n() && this.f25834m;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("NavLongDistanceController", "canShowAfterArrive --> ret = " + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public void m25196a(d dVar) {
        this.f25821A = dVar;
    }

    /* JADX INFO: renamed from: g */
    private void m25184g(Context context, C3587d c3587d) {
        C7505c c7505cM25139a = C5289c.m25139a(c3587d);
        this.f25841t = this.f25824c.m25227a(c7505cM25139a);
        this.f25824c.m25230a(context, c7505cM25139a);
    }
}
