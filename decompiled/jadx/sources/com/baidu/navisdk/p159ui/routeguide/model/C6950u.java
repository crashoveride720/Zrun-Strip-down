package com.baidu.navisdk.p159ui.routeguide.model;

import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.text.TextUtils;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.navimageloader.C7376b;
import com.baidu.navisdk.util.navimageloader.InterfaceC7379e;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.u */
/* JADX INFO: loaded from: classes3.dex */
public class C6950u {

    /* JADX INFO: renamed from: o */
    private static final String f33802o = C6935f.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public C6920u f33803a;

    /* JADX INFO: renamed from: b */
    public String f33804b;

    /* JADX INFO: renamed from: c */
    public int f33805c;

    /* JADX INFO: renamed from: d */
    public CharSequence f33806d;

    /* JADX INFO: renamed from: e */
    public CountDownTimer f33807e;

    /* JADX INFO: renamed from: f */
    public int f33808f;

    /* JADX INFO: renamed from: g */
    public boolean f33809g;

    /* JADX INFO: renamed from: h */
    public int f33810h = 0;

    /* JADX INFO: renamed from: i */
    public boolean f33811i;

    /* JADX INFO: renamed from: j */
    public boolean f33812j;

    /* JADX INFO: renamed from: k */
    public boolean f33813k;

    /* JADX INFO: renamed from: l */
    public boolean f33814l;

    /* JADX INFO: renamed from: m */
    public boolean f33815m;

    /* JADX INFO: renamed from: n */
    public boolean f33816n;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.u$a */
    public class a extends CountDownTimer {
        public a(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6950u.f33802o, "onFinish!!!");
            }
            C6920u c6920u = C6950u.this.f33803a;
            if (c6920u != null && c6920u.m36238R() != null && C6950u.this.f33803a.m36238R().getParent() != null) {
                C6823s.m34780f0().m34873b(C6950u.this.f33803a);
            } else if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6950u.f33802o, "onFinish!!! no execute");
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6950u.f33802o, "onTick --> millisUntilFinished = " + j10);
            }
            C6950u.this.f33810h = (int) (j10 / 1000);
            C6823s.m34780f0().m34903d(C6950u.this.f33803a);
        }
    }

    public C6950u(C6920u c6920u, String str, int i10, int i11, CharSequence charSequence, String str2, CharSequence charSequence2, CharSequence charSequence3, int i12, int i13, int i14, int i15, String str3, String str4, int i16, int i17, Drawable drawable, int i18, Drawable drawable2, Drawable drawable3, C6920u.l lVar, AbstractC6919t.e eVar, AbstractC6919t.d dVar, String str5, C7376b c7376b, InterfaceC7379e interfaceC7379e, int i19, boolean z10, boolean z11, int i20, boolean z12, boolean z13, int i21, List<C6920u.k> list, C5249e c5249e, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19) {
        this.f33807e = null;
        this.f33803a = c6920u;
        this.f33804b = str;
        this.f33805c = i11;
        this.f33806d = charSequence;
        this.f33808f = i19;
        this.f33809g = z10;
        this.f33811i = z12;
        this.f33812j = z13;
        this.f33813k = z15;
        this.f33814l = z17;
        this.f33815m = z18;
        this.f33816n = z19;
        this.f33807e = new a(this.f33805c, 1000L);
    }

    /* JADX INFO: renamed from: a */
    public void m36816a() {
        this.f33803a = null;
        this.f33804b = null;
        this.f33805c = 0;
        this.f33806d = null;
        this.f33808f = 0;
        this.f33809g = false;
        CountDownTimer countDownTimer = this.f33807e;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f33807e = null;
        this.f33810h = 0;
        this.f33811i = false;
        this.f33812j = false;
        this.f33814l = false;
        this.f33815m = false;
        this.f33816n = false;
    }

    /* JADX INFO: renamed from: b */
    public void m36817b() {
        CountDownTimer countDownTimer = this.f33807e;
        if (countDownTimer == null || this.f33805c <= 0) {
            return;
        }
        countDownTimer.cancel();
        this.f33807e.start();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6935f) {
            C6935f c6935f = (C6935f) obj;
            if (!TextUtils.isEmpty(this.f33804b) && !TextUtils.isEmpty(c6935f.f33608b)) {
                return this.f33804b.equals(c6935f.f33608b);
            }
        }
        return super.equals(obj);
    }
}
