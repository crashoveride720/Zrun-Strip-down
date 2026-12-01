package com.baidu.navisdk.p159ui.routeguide.model;

import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6895j;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.navimageloader.C7376b;
import com.baidu.navisdk.util.navimageloader.InterfaceC7379e;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6935f {

    /* JADX INFO: renamed from: z */
    private static final String f33606z = "f";

    /* JADX INFO: renamed from: a */
    public C6895j f33607a;

    /* JADX INFO: renamed from: b */
    public String f33608b;

    /* JADX INFO: renamed from: c */
    public int f33609c;

    /* JADX INFO: renamed from: d */
    public int f33610d;

    /* JADX INFO: renamed from: e */
    public String f33611e;

    /* JADX INFO: renamed from: f */
    public String f33612f;

    /* JADX INFO: renamed from: g */
    public String f33613g;

    /* JADX INFO: renamed from: h */
    public int f33614h;

    /* JADX INFO: renamed from: i */
    public int f33615i;

    /* JADX INFO: renamed from: j */
    public int f33616j;

    /* JADX INFO: renamed from: k */
    public Drawable f33617k;

    /* JADX INFO: renamed from: l */
    public String f33618l;

    /* JADX INFO: renamed from: m */
    public int f33619m;

    /* JADX INFO: renamed from: n */
    public AbstractC6919t.e f33620n;

    /* JADX INFO: renamed from: o */
    public AbstractC6919t.d f33621o;

    /* JADX INFO: renamed from: p */
    public String f33622p;

    /* JADX INFO: renamed from: q */
    public C7376b f33623q;

    /* JADX INFO: renamed from: r */
    public InterfaceC7379e f33624r;

    /* JADX INFO: renamed from: s */
    public int f33625s;

    /* JADX INFO: renamed from: t */
    public int f33626t;

    /* JADX INFO: renamed from: u */
    public Handler f33627u;

    /* JADX INFO: renamed from: v */
    private c f33628v;

    /* JADX INFO: renamed from: w */
    public int f33629w;

    /* JADX INFO: renamed from: x */
    public CountDownTimer f33630x;

    /* JADX INFO: renamed from: y */
    public int f33631y;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.f$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1000) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6935f.f33606z, "AutoHide -> receiveAutoHideTime mHandler=" + toString() + ", mAutoHideTime=" + C6935f.this.f33610d + ", mView = " + C6935f.this.f33607a.toString());
            }
            C6823s.m34780f0().m34872b(C6935f.this.f33607a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.f$b */
    public class b extends CountDownTimer {
        public b(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6935f.f33606z, "onFinish!!!");
            }
            cancel();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C6935f.f33606z, "onTick --> millisUntilFinished = " + j10);
            }
            C6935f c6935f = C6935f.this;
            c6935f.f33631y = (int) j10;
            C6895j c6895j = c6935f.f33607a;
            if (c6895j != null) {
                c6895j.m35913a(j10);
            } else {
                cancel();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.f$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo34947a(int i10);
    }

    public C6935f(C6895j c6895j, String str, int i10, int i11, String str2, String str3, String str4, int i12, int i13, int i14, Drawable drawable, int i15, String str5, AbstractC6919t.e eVar, AbstractC6919t.d dVar, String str6, C7376b c7376b, InterfaceC7379e interfaceC7379e, int i16, int i17, c cVar, int i18) {
        this.f33627u = null;
        this.f33607a = c6895j;
        this.f33608b = str;
        this.f33609c = i10;
        this.f33610d = i11;
        this.f33611e = str2;
        this.f33612f = str3;
        this.f33613g = str4;
        this.f33614h = i12;
        this.f33615i = i13;
        this.f33616j = i14;
        this.f33617k = drawable;
        this.f33619m = i15;
        this.f33618l = str5;
        this.f33620n = eVar;
        this.f33621o = dVar;
        this.f33622p = str6;
        this.f33623q = c7376b;
        this.f33624r = interfaceC7379e;
        this.f33625s = i16;
        this.f33626t = i17;
        this.f33628v = cVar;
        this.f33629w = i18;
        this.f33627u = new a(Looper.getMainLooper());
        int i19 = this.f33610d;
        if (i19 > 0) {
            m36520a(i19);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m36520a(int i10) {
        if (i10 > 0) {
            this.f33630x = new b(i10, 1000L);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m36523b() {
        return (TextUtils.isEmpty(this.f33611e) && TextUtils.isEmpty(this.f33612f) && TextUtils.isEmpty(this.f33613g)) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public void m36524c() {
        this.f33607a = null;
        this.f33608b = null;
        this.f33609c = 0;
        this.f33610d = 0;
        this.f33611e = null;
        this.f33612f = null;
        this.f33613g = null;
        this.f33614h = 0;
        this.f33615i = 0;
        this.f33616j = 0;
        this.f33617k = null;
        this.f33618l = null;
        this.f33619m = 0;
        this.f33620n = null;
        this.f33621o = null;
        this.f33622p = null;
        this.f33623q = null;
        this.f33624r = null;
        this.f33625s = 0;
        this.f33626t = -1;
        this.f33628v = null;
        Handler handler = this.f33627u;
        if (handler != null) {
            handler.removeMessages(1000);
        }
        this.f33627u = null;
        this.f33629w = 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6935f) {
            C6935f c6935f = (C6935f) obj;
            if (!TextUtils.isEmpty(this.f33608b) && !TextUtils.isEmpty(c6935f.f33608b)) {
                return this.f33608b.equals(c6935f.f33608b);
            }
        }
        return super.equals(obj);
    }

    public String toString() {
        return "RGCommonNotificationModel{mID='" + this.f33608b + "', mMainTitleText='" + this.f33611e + "', mSubTitleText='" + this.f33612f + "', mThirdTitleText='" + this.f33613g + "', mThirdTitleColorId=" + this.f33616j + ", mNotificationType=" + this.f33625s + ", mSubTypeId=" + this.f33626t + ", mLottieAnimation=" + this.f33618l + '}';
    }

    /* JADX INFO: renamed from: a */
    public c m36522a() {
        return this.f33628v;
    }
}
