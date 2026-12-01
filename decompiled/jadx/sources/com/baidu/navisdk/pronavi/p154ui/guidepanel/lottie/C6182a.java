package com.baidu.navisdk.pronavi.p154ui.guidepanel.lottie;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.widget.C7060e;
import com.baidu.navisdk.pronavi.data.p138vm.C5531i;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.lottie.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6182a {

    /* JADX INFO: renamed from: a */
    private ViewGroup f28801a;

    /* JADX INFO: renamed from: b */
    private int f28802b;

    /* JADX INFO: renamed from: c */
    private final boolean f28803c;

    /* JADX INFO: renamed from: d */
    private LottieAnimationView f28804d;

    /* JADX INFO: renamed from: e */
    private C7060e f28805e;

    /* JADX INFO: renamed from: f */
    private int f28806f;

    /* JADX INFO: renamed from: g */
    private int f28807g;

    /* JADX INFO: renamed from: h */
    private final boolean f28808h;

    /* JADX INFO: renamed from: i */
    private int f28809i;

    static {
        new a(null);
    }

    public C6182a(ViewGroup viewGroup, int i10, boolean z10) {
        viewGroup.getClass();
        this.f28801a = viewGroup;
        this.f28802b = i10;
        this.f28803c = z10;
        this.f28806f = 1;
        this.f28807g = 1;
        this.f28808h = C6378a.f29433a.m31110k();
        m30187c();
    }

    /* JADX INFO: renamed from: b */
    private final void m30186b(int i10, int i11, boolean z10, boolean z11, int i12) {
        ImageView.ScaleType scaleType;
        LottieAnimationView lottieAnimationView = this.f28804d;
        if (lottieAnimationView == null) {
            return;
        }
        if (i10 == 4) {
            scaleType = ImageView.ScaleType.FIT_XY;
        } else {
            scaleType = ((z10 && i12 == 2) || z11 || i11 == 2 || i11 == 1) ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_END;
        }
        lottieAnimationView.setScaleType(scaleType);
    }

    /* JADX INFO: renamed from: c */
    private final void m30187c() {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f28801a.findViewById(this.f28802b);
        this.f28804d = lottieAnimationView;
        C7060e c7060e = this.f28805e;
        if (c7060e == null) {
            this.f28805e = new C7060e(this.f28804d, "RGGuide");
        } else {
            c7060e.m37724a(lottieAnimationView, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30191a(C5531i.b bVar) {
        bVar.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieHolder", "showLottieAnimator: " + bVar);
        }
        if (this.f28801a == null) {
            return;
        }
        int iM26948h = bVar.m26948h();
        this.f28809i = iM26948h;
        m30186b(iM26948h, this.f28806f, this.f28808h, this.f28803c, this.f28807g);
        m30184a(this.f28809i, this.f28806f, this.f28808h, this.f28803c, this.f28807g);
        m30185a(bVar.m26941c(), bVar.m26945e(), bVar.m26946f(), bVar.m26947g(), bVar.m26943d(), bVar.m26938b(), bVar.m26932a());
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.lottie.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ C6182a(ViewGroup viewGroup, int i10, boolean z10, int i11, C15509j c15509j) {
        this(viewGroup, i10, (i11 & 4) != 0 ? false : z10);
    }

    /* JADX INFO: renamed from: b */
    public final void m30192b() {
    }

    /* JADX INFO: renamed from: a */
    public final void m30188a() {
        C7060e c7060e = this.f28805e;
        if (c7060e != null) {
            c7060e.m37723a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30190a(ViewGroup viewGroup, int i10) {
        viewGroup.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieHolder", "onConfigurationChange: " + i10);
        }
        this.f28801a = viewGroup;
        this.f28807g = i10;
        m30187c();
    }

    /* JADX INFO: renamed from: a */
    public final void m30189a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGGuidePanelLottieHolder", "changeGuidePanelModel: " + i10);
        }
        this.f28802b = i10;
        this.f28806f = i11;
        m30187c();
    }

    /* JADX INFO: renamed from: a */
    private final void m30185a(String str, long j10, int i10, int i11, int i12, float f10, float f11) {
        int i13;
        int i14;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("playLottieAnimator: ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(j10);
            sb2.append(",  ");
            i13 = i10;
            sb2.append(i13);
            sb2.append(", ");
            i14 = i11;
            sb2.append(i14);
            enumC7268i.m38122e("RGGuidePanelLottieHolder", sb2.toString());
        } else {
            i13 = i10;
            i14 = i11;
        }
        C7060e c7060e = this.f28805e;
        if (c7060e != null) {
            c7060e.m37725a(str, j10, i13, i14, i12, f10, f11);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m30184a(int i10, int i11, boolean z10, boolean z11, int i12) {
        LottieAnimationView lottieAnimationView = this.f28804d;
        ViewGroup.LayoutParams layoutParams = lottieAnimationView != null ? lottieAnimationView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = (i11 != 2 || i10 == 4) ? 0 : JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_48dp);
        }
        LottieAnimationView lottieAnimationView2 = this.f28804d;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setLayoutParams(marginLayoutParams);
        }
        LottieAnimationView lottieAnimationView3 = this.f28804d;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.requestLayout();
        }
    }
}
