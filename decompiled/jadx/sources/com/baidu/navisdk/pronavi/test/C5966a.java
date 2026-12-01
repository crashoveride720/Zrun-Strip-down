package com.baidu.navisdk.pronavi.test;

import android.animation.ValueAnimator;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.test.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5966a {

    /* JADX INFO: renamed from: c */
    public static final a f28176c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final C5966a f28177d = b.f28180a.m29050a();

    /* JADX INFO: renamed from: a */
    private boolean f28178a;

    /* JADX INFO: renamed from: b */
    private ValueAnimator f28179b;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.test.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f28180a = new b();

        /* JADX INFO: renamed from: b */
        private static final C5966a f28181b = new C5966a(null);

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public final C5966a m29050a() {
            return f28181b;
        }
    }

    public /* synthetic */ C5966a(C15509j c15509j) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m29043a(C5966a c5966a, ValueAnimator valueAnimator) {
        c5966a.getClass();
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            C3582i.m15514a("null cannot be cast to non-null type kotlin.Int");
            return;
        }
        int iIntValue = ((Integer) animatedValue).intValue();
        if (iIntValue == 180) {
            c5966a.m29046c();
        } else {
            C7439b.m39154a(4384, iIntValue, iIntValue * 2);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m29046c() {
        if (EnumC7268i.PRO_NAV.m38120d()) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "区间测速---关 ");
        }
        this.f28178a = false;
        ValueAnimator valueAnimator = this.f28179b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        C7439b.m39154a(4385, 0, 0);
    }

    /* JADX INFO: renamed from: d */
    private final void m29047d() {
        if (EnumC7268i.PRO_NAV.m38120d()) {
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "区间测速---开 ");
        }
        C7439b.m39154a(4383, 140, 3000);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 160);
        this.f28179b = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(120000L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.pronavi.test.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    C5966a.m29043a(this.f28182a, valueAnimator);
                }
            });
            valueAnimatorOfInt.start();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.test.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5966a m29049a() {
            return C5966a.f28177d;
        }

        private a() {
        }
    }

    private C5966a() {
    }

    /* JADX INFO: renamed from: a */
    public final void m29048a() {
        boolean z10 = this.f28178a;
        this.f28178a = !z10;
        if (z10) {
            m29046c();
        } else {
            m29047d();
        }
    }
}
