package com.artillery.wechat.verification;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import bo.InterfaceC2014e;
import co.C2524c;
import com.artillery.wechat.exts.AbstractC2763b;
import com.artillery.wechat.model.SliderChallenge;
import com.artillery.wechat.model.SliderVerificationListener;
import com.artillery.wechat.model.SliderVerificationState;
import com.blankj.utilcode.util.C8196h;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.wechat.verification.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2872d {

    /* JADX INFO: renamed from: h */
    public static volatile boolean f13562h;

    /* JADX INFO: renamed from: i */
    public static volatile SliderChallenge f13563i;

    /* JADX INFO: renamed from: j */
    public static volatile String f13564j;

    /* JADX INFO: renamed from: a */
    public static final C2872d f13555a = new C2872d();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20877n0 f13556b = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: c */
    public static final Handler f13557c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    public static final AtomicBoolean f13558d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e */
    public static final C2869a f13559e = new C2869a(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: f */
    public static final CopyOnWriteArraySet f13560f = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: g */
    public static final C2870b f13561g = new C2870b();

    /* JADX INFO: renamed from: k */
    public static volatile SliderVerificationState f13565k = SliderVerificationState.IDLE;

    /* JADX INFO: renamed from: b */
    public static final void m12588b(SliderVerificationState sliderVerificationState) {
        Object objM95611b;
        if (f13565k == sliderVerificationState) {
            return;
        }
        f13565k = sliderVerificationState;
        Iterator it = f13560f.iterator();
        it.getClass();
        while (it.hasNext()) {
            SliderVerificationListener sliderVerificationListener = (SliderVerificationListener) it.next();
            try {
                C20233o.a aVar = C20233o.f100018b;
                sliderVerificationListener.onStateChanged(sliderVerificationState);
                objM95611b = C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            Throwable thM95614e = C20233o.m95614e(objM95611b);
            if (thM95614e != null) {
                AbstractC2763b.m11968a("滑块状态回调失败: " + thM95614e.getMessage(), null, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m12590f() {
        SliderVerificationActivity.Companion.m12568a();
    }

    /* JADX INFO: renamed from: a */
    public final void m12594a(String str, boolean z10) {
        Object objM95611b;
        str.getClass();
        if (C15526s.m79938b(f13564j, str)) {
            f13564j = null;
            f13563i = null;
            m12593a(SliderVerificationState.DISMISSED);
            if (z10) {
                try {
                    C20233o.a aVar = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(Boolean.valueOf(f13561g.m12579b()));
                } catch (Throwable th2) {
                    C20233o.a aVar2 = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
                }
                Throwable thM95614e = C20233o.m95614e(objM95611b);
                if (thM95614e != null) {
                    AbstractC2763b.m11968a("关闭滑块后重新获取二维码失败: " + thM95614e.getMessage(), null, 1, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12600c(String str) {
        str.getClass();
        if (f13562h || C19614g0.m93923o0(str) || C15526s.m79938b(str, f13564j)) {
            return;
        }
        SliderChallenge sliderChallenge = f13563i;
        if (!C15526s.m79938b(sliderChallenge != null ? sliderChallenge.getSourceUrl() : null, str) && f13558d.compareAndSet(false, true)) {
            m12593a(SliderVerificationState.REQUIRED);
            C20852i.m97865d(f13556b, null, null, new a(str, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: d */
    public final SliderVerificationState m12601d() {
        return f13565k;
    }

    /* JADX INFO: renamed from: e */
    public final void m12602e() {
        f13563i = null;
        f13564j = null;
        f13561g.m12577a();
        f13557c.post(new Runnable() { // from class: com.artillery.wechat.verification.l
            @Override // java.lang.Runnable
            public final void run() {
                C2872d.m12590f();
            }
        });
        m12593a(SliderVerificationState.IDLE);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12603g() {
        return f13562h;
    }

    /* JADX INFO: renamed from: com.artillery.wechat.verification.d$a */
    public static final class a extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13566a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f13567b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13567b = str;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new a(this.f13567b, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f13566a != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                SliderChallenge sliderChallengeM12576c = C2872d.f13559e.m12576c(this.f13567b);
                C2872d.f13564j = this.f13567b;
                C2872d.f13563i = sliderChallengeM12576c;
                C2872d.f13557c.post(new Runnable() { // from class: com.artillery.wechat.verification.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2872d.a.m12604a();
                    }
                });
            } catch (Throwable th2) {
                try {
                    AbstractC2763b.m11968a("滑块校验参数解析失败: " + th2.getMessage(), null, 1, null);
                    C2872d.f13555a.m12593a(SliderVerificationState.FAILED);
                } finally {
                    C2872d.f13558d.set(false);
                }
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: a */
        public static final void m12604a() {
            C2872d c2872d = C2872d.f13555a;
            Application applicationM43469a = C8196h.m43469a();
            applicationM43469a.getClass();
            c2872d.m12591a(applicationM43469a);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12599c(SliderVerificationListener sliderVerificationListener) {
        sliderVerificationListener.getClass();
        f13560f.remove(sliderVerificationListener);
    }

    /* JADX INFO: renamed from: b */
    public static final void m12587b(SliderVerificationListener sliderVerificationListener) {
        sliderVerificationListener.onStateChanged(f13565k);
    }

    /* JADX INFO: renamed from: b */
    public final void m12598b(String str) {
        str.getClass();
        if (C15526s.m79938b(f13564j, str)) {
            f13563i = null;
            f13561g.m12577a();
            m12593a(SliderVerificationState.COMPLETED);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12596a(boolean z10) {
        f13562h = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m12592a(final SliderVerificationListener sliderVerificationListener) {
        sliderVerificationListener.getClass();
        f13560f.add(sliderVerificationListener);
        f13557c.post(new Runnable() { // from class: com.artillery.wechat.verification.m
            @Override // java.lang.Runnable
            public final void run() {
                C2872d.m12587b(sliderVerificationListener);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m12595a(InterfaceC16556a interfaceC16556a) {
        f13563i = null;
        f13564j = null;
        C2870b c2870b = f13561g;
        c2870b.m12577a();
        SliderVerificationActivity.Companion.m12568a();
        if (interfaceC16556a != null) {
            c2870b.m12578a(interfaceC16556a);
        }
        m12593a(SliderVerificationState.IDLE);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12597a(Activity activity) {
        activity.getClass();
        SliderChallenge sliderChallenge = f13563i;
        if (sliderChallenge == null) {
            return false;
        }
        boolean zM12569a = SliderVerificationActivity.Companion.m12569a(activity, sliderChallenge);
        if (zM12569a) {
            f13563i = null;
            m12593a(SliderVerificationState.SHOWING);
        }
        return zM12569a;
    }

    /* JADX INFO: renamed from: a */
    public final void m12591a(Context context) {
        SliderChallenge sliderChallenge;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        if (runningAppProcessInfo.importance <= 100 && (sliderChallenge = f13563i) != null && SliderVerificationActivity.Companion.m12569a(context, sliderChallenge)) {
            f13563i = null;
            m12593a(SliderVerificationState.SHOWING);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12593a(final SliderVerificationState sliderVerificationState) {
        f13557c.post(new Runnable() { // from class: com.artillery.wechat.verification.n
            @Override // java.lang.Runnable
            public final void run() {
                C2872d.m12588b(sliderVerificationState);
            }
        });
    }
}
