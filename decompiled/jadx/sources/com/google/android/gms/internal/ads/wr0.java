package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.ads.impl.R$string;
import com.google.android.gms.common.internal.C8690k;
import com.umeng.analytics.pro.C11869f;
import java.util.HashMap;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class wr0 extends FrameLayout implements mr0 {

    /* JADX INFO: renamed from: a */
    public final is0 f59255a;

    /* JADX INFO: renamed from: b */
    public final FrameLayout f59256b;

    /* JADX INFO: renamed from: c */
    public final View f59257c;

    /* JADX INFO: renamed from: d */
    public final r40 f59258d;

    /* JADX INFO: renamed from: e */
    public final ks0 f59259e;

    /* JADX INFO: renamed from: f */
    public final long f59260f;

    /* JADX INFO: renamed from: g */
    public final nr0 f59261g;

    /* JADX INFO: renamed from: h */
    public boolean f59262h;

    /* JADX INFO: renamed from: i */
    public boolean f59263i;

    /* JADX INFO: renamed from: j */
    public boolean f59264j;

    /* JADX INFO: renamed from: k */
    public boolean f59265k;

    /* JADX INFO: renamed from: l */
    public long f59266l;

    /* JADX INFO: renamed from: m */
    public long f59267m;

    /* JADX INFO: renamed from: n */
    public String f59268n;

    /* JADX INFO: renamed from: o */
    public String[] f59269o;

    /* JADX INFO: renamed from: p */
    public Bitmap f59270p;

    /* JADX INFO: renamed from: q */
    public final ImageView f59271q;

    /* JADX INFO: renamed from: r */
    public boolean f59272r;

    public wr0(Context context, is0 is0Var, int i10, boolean z10, r40 r40Var, hs0 hs0Var, j22 j22Var) {
        nr0 lr0Var;
        r40 r40Var2;
        nr0 hv0Var;
        super(context);
        this.f59255a = is0Var;
        this.f59258d = r40Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f59256b = frameLayout;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44133t)).booleanValue()) {
            frameLayout.setBackgroundColor(-16777216);
        }
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        C8690k.m45797i(is0Var.mo50850J0());
        or0 or0Var = is0Var.mo50850J0().f96649a;
        js0 js0Var = new js0(context, is0Var.mo50860f(), is0Var.mo50853M0(), r40Var, is0Var.mo50852L0());
        if (i10 == 3) {
            hv0Var = new hv0(context, js0Var);
            r40Var2 = r40Var;
        } else {
            if (i10 == 2) {
                lr0Var = new bt0(context, js0Var, is0Var, z10, or0.m53980a(is0Var), hs0Var, j22Var);
                r40Var2 = r40Var;
            } else {
                r40Var2 = r40Var;
                lr0Var = new lr0(context, is0Var, z10, or0.m53980a(is0Var), hs0Var, new js0(context, is0Var.mo50860f(), is0Var.mo50853M0(), r40Var, is0Var.mo50852L0()), j22Var);
            }
            hv0Var = lr0Var;
        }
        this.f59261g = hv0Var;
        View view = new View(context);
        this.f59257c = view;
        view.setBackgroundColor(0);
        frameLayout.addView(hv0Var, new FrameLayout.LayoutParams(-1, -1, 17));
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44242z0)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44188w0)).booleanValue()) {
            m57561g();
        }
        this.f59271q = new ImageView(context);
        this.f59260f = ((Long) C19327a0.m93451c().m58502d(b40.f43367B0)).longValue();
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f44224y0)).booleanValue();
        this.f59265k = zBooleanValue;
        if (r40Var2 != null) {
            r40Var2.m54948d("spinner_used", true != zBooleanValue ? "0" : "1");
        }
        this.f59259e = new ks0(this);
        hv0Var.mo47315h(this);
    }

    /* JADX INFO: renamed from: A */
    public final void m57550A() {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.mo47318k();
    }

    /* JADX INFO: renamed from: B */
    public final void m57551B(int i10) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.mo47322o(i10);
    }

    /* JADX INFO: renamed from: C */
    public final void m57552C() {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.f53472b.m53100a(true);
        nr0Var.mo47293N0();
    }

    /* JADX INFO: renamed from: D */
    public final void m57553D() {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.f53472b.m53100a(false);
        nr0Var.mo47293N0();
    }

    /* JADX INFO: renamed from: E */
    public final void m57554E(float f10) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.f53472b.m53101b(f10);
        nr0Var.mo47293N0();
    }

    /* JADX INFO: renamed from: F */
    public final void m57555F(int i10) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.mo47279A(i10);
    }

    /* JADX INFO: renamed from: G */
    public final void m57556G(int i10) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.mo47280B(i10);
    }

    /* JADX INFO: renamed from: H */
    public final void m57557H(int i10) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.mo47311d(i10);
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: H0 */
    public final void mo53074H0() {
        if (this.f59272r && this.f59270p != null && !m57567q()) {
            ImageView imageView = this.f59271q;
            imageView.setImageBitmap(this.f59270p);
            imageView.invalidate();
            FrameLayout frameLayout = this.f59256b;
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(imageView);
        }
        this.f59259e.m51930a();
        this.f59267m = this.f59266l;
        C21148d2.f102776l.post(new rr0(this));
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: J0 */
    public final void mo53075J0() {
        this.f59257c.setVisibility(4);
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.ur0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f58049a.m57565n();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: L0 */
    public final void mo53076L0() {
        if (this.f59262h && m57567q()) {
            this.f59256b.removeView(this.f59271q);
        }
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null || this.f59270p == null) {
            return;
        }
        long jMo89627a = C19070s.m92449o().mo89627a();
        if (nr0Var.getBitmap(this.f59270p) != null) {
            this.f59272r = true;
        }
        long jMo89627a2 = C19070s.m92449o().mo89627a() - jMo89627a;
        if (C21183m1.m98904m()) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(jMo89627a2).length() + 26);
            sb2.append("Spinner frame grab took ");
            sb2.append(jMo89627a2);
            sb2.append("ms");
            C21183m1.m98902k(sb2.toString());
        }
        if (jMo89627a2 > this.f59260f) {
            C0195o.m907f("Spinner frame grab crossed jank threshold! Suspending spinner.");
            this.f59265k = false;
            this.f59270p = null;
            r40 r40Var = this.f59258d;
            if (r40Var != null) {
                r40Var.m54948d("spinner_jank", Long.toString(jMo89627a2));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: a */
    public final void mo53077a(int i10, int i11) {
        if (this.f59265k) {
            s30 s30Var = b40.f43349A0;
            int iMax = Math.max(i10 / ((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue(), 1);
            int iMax2 = Math.max(i11 / ((Integer) C19327a0.m93451c().m58502d(s30Var)).intValue(), 1);
            Bitmap bitmap = this.f59270p;
            if (bitmap != null && bitmap.getWidth() == iMax && this.f59270p.getHeight() == iMax2) {
                return;
            }
            this.f59270p = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
            this.f59272r = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: b */
    public final void mo53078b(String str, String str2) {
        m57566o("exception", "what", "ExoPlayerAdapter exception", "extra", str2);
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: c */
    public final void mo53079c(String str, String str2) {
        m57566o(C11869f.f67394U, "what", str, "extra", str2);
    }

    /* JADX INFO: renamed from: d */
    public final void m57558d(int i10) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.mo47312e(i10);
    }

    /* JADX INFO: renamed from: e */
    public final void m57559e(int i10) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.mo47313f(i10);
    }

    /* JADX INFO: renamed from: f */
    public final void m57560f(MotionEvent motionEvent) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.dispatchTouchEvent(motionEvent);
    }

    public final void finalize() throws Throwable {
        try {
            this.f59259e.m51930a();
            final nr0 nr0Var = this.f59261g;
            if (nr0Var != null) {
                kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.tr0
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        nr0Var.mo47317j();
                    }
                });
            }
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m57561g() {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        TextView textView = new TextView(nr0Var.getContext());
        Resources resourcesM57510k = C19070s.m92446l().m57510k();
        textView.setText(String.valueOf(resourcesM57510k == null ? "AdMob - " : resourcesM57510k.getString(R$string.watermark_label_prefix)).concat(nr0Var.mo47314g()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        FrameLayout frameLayout = this.f59256b;
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.bringChildToFront(textView);
    }

    /* JADX INFO: renamed from: h */
    public final void m57562h() {
        this.f59259e.m51930a();
        nr0 nr0Var = this.f59261g;
        if (nr0Var != null) {
            nr0Var.mo47317j();
        }
        m57569s();
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: i */
    public final void mo53080i() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43540L2)).booleanValue()) {
            this.f59259e.m51930a();
        }
        m57566o("ended", new String[0]);
        m57569s();
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: j */
    public final void mo53081j() {
        m57566o("pause", new String[0]);
        m57569s();
        this.f59262h = false;
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: k */
    public final void mo53082k() {
        this.f59259e.m51931b();
        C21148d2.f102776l.post(new pr0(this));
    }

    /* JADX INFO: renamed from: l */
    public final void m57563l() {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        long jMo47321n = nr0Var.mo47321n();
        if (this.f59266l == jMo47321n || jMo47321n <= 0) {
            return;
        }
        float f10 = jMo47321n / 1000.0f;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue()) {
            m57566o("timeupdate", "time", String.valueOf(f10), "totalBytes", String.valueOf(nr0Var.mo47328u()), "qoeCachedBytes", String.valueOf(nr0Var.mo47327t()), "qoeLoadedBytes", String.valueOf(nr0Var.mo47326s()), "droppedFrames", String.valueOf(nr0Var.mo47329v()), "reportTime", String.valueOf(C19070s.m92449o().mo89628b()));
        } else {
            m57566o("timeupdate", "time", String.valueOf(f10));
        }
        this.f59266l = jMo47321n;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m57564m(boolean z10) {
        m57566o("windowFocusChanged", "hasWindowFocus", String.valueOf(z10));
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m57565n() {
        m57566o("firstFrameRendered", new String[0]);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(final boolean z10) {
        super.onWindowFocusChanged(z10);
        ks0 ks0Var = this.f59259e;
        if (z10) {
            ks0Var.m51931b();
        } else {
            ks0Var.m51930a();
            this.f59267m = this.f59266l;
        }
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.vr0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f58731a.m57564m(z10);
            }
        });
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.mr0
    public final void onWindowVisibilityChanged(int i10) {
        boolean z10;
        super.onWindowVisibilityChanged(i10);
        ks0 ks0Var = this.f59259e;
        if (i10 == 0) {
            ks0Var.m51931b();
            z10 = true;
        } else {
            ks0Var.m51930a();
            this.f59267m = this.f59266l;
            z10 = false;
        }
        C21148d2.f102776l.post(new sr0(this, z10));
    }

    @Override // com.google.android.gms.internal.ads.mr0
    /* JADX INFO: renamed from: p */
    public final void mo53083p() {
        nr0 nr0Var = this.f59261g;
        if (nr0Var != null && this.f59267m == 0) {
            m57566o("canplaythrough", "duration", String.valueOf(nr0Var.mo47320m() / 1000.0f), "videoWidth", String.valueOf(nr0Var.mo47324q()), "videoHeight", String.valueOf(nr0Var.mo47325r()));
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m57567q() {
        return this.f59271q.getParent() != null;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final void m57566o(String str, String... strArr) {
        HashMap map = new HashMap();
        Integer numM57570t = m57570t();
        if (numM57570t != null) {
            map.put("playerId", numM57570t.toString());
        }
        map.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                map.put(str2, str3);
                str2 = null;
            }
        }
        this.f59255a.mo54430i("onVideoEvent", map);
    }

    /* JADX INFO: renamed from: s */
    public final void m57569s() {
        is0 is0Var = this.f59255a;
        if (is0Var.mo50473I0() == null || !this.f59263i || this.f59264j) {
            return;
        }
        is0Var.mo50473I0().getWindow().clearFlags(128);
        this.f59263i = false;
    }

    /* JADX INFO: renamed from: t */
    public final Integer m57570t() {
        nr0 nr0Var = this.f59261g;
        if (nr0Var != null) {
            return nr0Var.mo47330w();
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public final void m57571u(int i10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44242z0)).booleanValue()) {
            this.f59256b.setBackgroundColor(i10);
            this.f59257c.setBackgroundColor(i10);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m57572v(int i10, int i11, int i12, int i13) {
        if (C21183m1.m98904m()) {
            int length = String.valueOf(i10).length();
            StringBuilder sb2 = new StringBuilder(length + 25 + String.valueOf(i11).length() + 3 + String.valueOf(i12).length() + 3 + String.valueOf(i13).length());
            sb2.append("Set video bounds to x:");
            sb2.append(i10);
            sb2.append(";y:");
            sb2.append(i11);
            sb2.append(";w:");
            sb2.append(i12);
            sb2.append(";h:");
            sb2.append(i13);
            C21183m1.m98902k(sb2.toString());
        }
        if (i12 == 0 || i13 == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i12, i13);
        layoutParams.setMargins(i10, i11, 0, 0);
        this.f59256b.setLayoutParams(layoutParams);
        requestLayout();
    }

    /* JADX INFO: renamed from: w */
    public final void m57573w(String str, String[] strArr) {
        this.f59268n = str;
        this.f59269o = strArr;
    }

    /* JADX INFO: renamed from: x */
    public final void m57574x(float f10, float f11) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var != null) {
            nr0Var.mo47323p(f10, f11);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m57575y(Integer num) {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        if (TextUtils.isEmpty(this.f59268n)) {
            m57566o("no_src", new String[0]);
        } else {
            nr0Var.mo47333z(this.f59268n, this.f59269o, num);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m57576z() {
        nr0 nr0Var = this.f59261g;
        if (nr0Var == null) {
            return;
        }
        nr0Var.mo47319l();
    }

    @Override // com.google.android.gms.internal.ads.mr0
    public final void zzc() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43540L2)).booleanValue()) {
            this.f59259e.m51931b();
        }
        is0 is0Var = this.f59255a;
        if (is0Var.mo50473I0() != null && !this.f59263i) {
            boolean z10 = (is0Var.mo50473I0().getWindow().getAttributes().flags & 128) != 0;
            this.f59264j = z10;
            if (!z10) {
                is0Var.mo50473I0().getWindow().addFlags(128);
                this.f59263i = true;
            }
        }
        this.f59262h = true;
    }
}
