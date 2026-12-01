package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.concurrent.Executor;
import p604rd.C18097f;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p781zd.C21183m1;
import p781zd.C21204t0;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class gt1 {

    /* JADX INFO: renamed from: k */
    public static final ImageView.ScaleType f48558k = ImageView.ScaleType.CENTER_INSIDE;

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f48559a;

    /* JADX INFO: renamed from: b */
    public final t53 f48560b;

    /* JADX INFO: renamed from: c */
    public final ls1 f48561c;

    /* JADX INFO: renamed from: d */
    public final gs1 f48562d;

    /* JADX INFO: renamed from: e */
    public final ut1 f48563e;

    /* JADX INFO: renamed from: f */
    public final cu1 f48564f;

    /* JADX INFO: renamed from: g */
    public final Executor f48565g;

    /* JADX INFO: renamed from: h */
    public final Executor f48566h;

    /* JADX INFO: renamed from: i */
    public final zzbmv f48567i;

    /* JADX INFO: renamed from: j */
    public final ds1 f48568j;

    public gt1(InterfaceC21190o1 interfaceC21190o1, t53 t53Var, ls1 ls1Var, gs1 gs1Var, ut1 ut1Var, cu1 cu1Var, Executor executor, Executor executor2, ds1 ds1Var) {
        this.f48559a = interfaceC21190o1;
        this.f48560b = t53Var;
        this.f48567i = t53Var.f56833j;
        this.f48561c = ls1Var;
        this.f48562d = gs1Var;
        this.f48563e = ut1Var;
        this.f48564f = cu1Var;
        this.f48565g = executor;
        this.f48566h = executor2;
        this.f48568j = ds1Var;
    }

    /* JADX INFO: renamed from: h */
    public static void m49938h(RelativeLayout.LayoutParams layoutParams, int i10) {
        if (i10 == 0) {
            layoutParams.addRule(10);
            layoutParams.addRule(9);
        } else if (i10 == 2) {
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        } else if (i10 != 3) {
            layoutParams.addRule(10);
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(12);
            layoutParams.addRule(9);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m49939a(final fu1 fu1Var) {
        this.f48565g.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ft1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f47735a.m49944f(fu1Var);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m49940b(fu1 fu1Var) {
        ut1 ut1Var;
        if (fu1Var == null || (ut1Var = this.f48563e) == null || fu1Var.mo47358o2() == null || !this.f48561c.mo51934b()) {
            return;
        }
        try {
            fu1Var.mo47358o2().addView(ut1Var.m56703a());
        } catch (iw0 e10) {
            C21183m1.m98903l("web view can not be obtained", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m49941c(fu1 fu1Var) {
        if (fu1Var == null) {
            return;
        }
        Context context = fu1Var.mo47354d4().getContext();
        if (C21204t0.m98981i(context, this.f48561c.f52162a)) {
            if (!(context instanceof Activity)) {
                int i10 = C21183m1.f102850b;
                C0195o.m902a("Activity context is needed for policy validator.");
                return;
            }
            cu1 cu1Var = this.f48564f;
            if (cu1Var == null || fu1Var.mo47358o2() == null) {
                return;
            }
            try {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.addView(cu1Var.m47944a(fu1Var.mo47358o2(), windowManager), C21204t0.m98983k());
            } catch (iw0 e10) {
                C21183m1.m98903l("web view can not be obtained", e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m49942d(ViewGroup viewGroup) {
        return m49946i(viewGroup, true);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m49943e(ViewGroup viewGroup) {
        return m49946i(viewGroup, false);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m49944f(fu1 fu1Var) {
        ViewGroup viewGroup;
        View viewM49894a;
        final ViewGroup viewGroup2;
        q70 q70VarM48343a;
        Drawable drawable;
        ls1 ls1Var = this.f48561c;
        if (!ls1Var.mo51937e() && !ls1Var.mo51935c()) {
            viewGroup = null;
            break;
        }
        String[] strArr = {"1098", "3011"};
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                viewGroup = null;
                break;
            }
            View viewMo47341L = fu1Var.mo47341L(strArr[i10]);
            if (viewMo47341L instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewMo47341L;
                break;
            }
            i10++;
        }
        Context context = fu1Var.mo47354d4().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        gs1 gs1Var = this.f48562d;
        if (gs1Var.m49894a() != null) {
            viewM49894a = gs1Var.m49894a();
            zzbmv zzbmvVar = this.f48567i;
            if (zzbmvVar != null && viewGroup == null) {
                m49938h(layoutParams, zzbmvVar.zze);
                viewM49894a.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (gs1Var.m49919m0() instanceof b70) {
            b70 b70Var = (b70) gs1Var.m49919m0();
            if (viewGroup == null) {
                m49938h(layoutParams, b70Var.m46851c6());
                viewGroup = null;
            }
            View c70Var = new c70(context, b70Var, layoutParams);
            c70Var.setContentDescription((CharSequence) C19327a0.m93451c().m58502d(b40.f43729W4));
            viewM49894a = c70Var;
        } else {
            viewM49894a = null;
        }
        if (viewM49894a != null) {
            if (viewM49894a.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewM49894a.getParent()).removeView(viewM49894a);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(viewM49894a);
            } else {
                C18097f c18097f = new C18097f(fu1Var.mo47354d4().getContext());
                c18097f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                c18097f.addView(viewM49894a);
                FrameLayout frameLayoutMo47358o2 = fu1Var.mo47358o2();
                if (frameLayoutMo47358o2 != null) {
                    frameLayoutMo47358o2.addView(c18097f);
                }
            }
            fu1Var.mo47351b2(fu1Var.mo47340K0(), viewM49894a, true);
        }
        m94 m94Var = bt1.f44703o;
        int size = m94Var.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                viewGroup2 = null;
                break;
            }
            View viewMo47341L2 = fu1Var.mo47341L((String) m94Var.get(i11));
            i11++;
            if (viewMo47341L2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewMo47341L2;
                break;
            }
        }
        this.f48566h.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.et1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f47122a.m49945g(viewGroup2);
            }
        });
        if (viewGroup2 == null) {
            return;
        }
        if (m49946i(viewGroup2, true)) {
            if (gs1Var.m49926t() != null) {
                gs1Var.m49926t().mo54414Y0(new dt1(fu1Var, viewGroup2));
                return;
            }
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43600Ob)).booleanValue() && m49946i(viewGroup2, false)) {
            if (gs1Var.m49927u() != null) {
                gs1Var.m49927u().mo54414Y0(new dt1(fu1Var, viewGroup2));
                return;
            }
            return;
        }
        viewGroup2.removeAllViews();
        View viewMo47354d4 = fu1Var.mo47354d4();
        Context context2 = viewMo47354d4 != null ? viewMo47354d4.getContext() : null;
        if (context2 == null || (q70VarM48343a = this.f48568j.m48343a()) == null) {
            return;
        }
        try {
            InterfaceC19071a interfaceC19071aMo53610e = q70VarM48343a.mo53610e();
            if (interfaceC19071aMo53610e == null || (drawable = (Drawable) BinderC19072b.m92463z0(interfaceC19071aMo53610e)) == null) {
                return;
            }
            ImageView imageView = new ImageView(context2);
            imageView.setImageDrawable(drawable);
            InterfaceC19071a interfaceC19071aMo47343M0 = fu1Var.mo47343M0();
            if (interfaceC19071aMo47343M0 == null) {
                imageView.setScaleType(f48558k);
            } else if (((Boolean) C19327a0.m93451c().m58502d(b40.f44141t7)).booleanValue()) {
                imageView.setScaleType((ImageView.ScaleType) BinderC19072b.m92463z0(interfaceC19071aMo47343M0));
            } else {
                imageView.setScaleType(f48558k);
            }
            imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            viewGroup2.addView(imageView);
        } catch (RemoteException unused) {
            int i12 = C21183m1.f102850b;
            C0195o.m907f("Could not get main image drawable");
        }
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m49945g(ViewGroup viewGroup) {
        gs1 gs1Var = this.f48562d;
        if (gs1Var.m49912j() != null) {
            boolean z10 = viewGroup != null;
            if (gs1Var.m49915k0() == 2 || gs1Var.m49915k0() == 1) {
                this.f48559a.mo98950z(this.f48560b.f56830g, String.valueOf(gs1Var.m49915k0()), z10);
            } else if (gs1Var.m49915k0() == 6) {
                InterfaceC21190o1 interfaceC21190o1 = this.f48559a;
                String str = this.f48560b.f56830g;
                interfaceC21190o1.mo98950z(str, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, z10);
                interfaceC21190o1.mo98950z(str, "1", z10);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m49946i(ViewGroup viewGroup, boolean z10) {
        gs1 gs1Var = this.f48562d;
        View viewM49912j = z10 ? gs1Var.m49912j() : gs1Var.m49914k();
        if (viewM49912j == null) {
            return false;
        }
        viewGroup.removeAllViews();
        if (viewM49912j.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewM49912j.getParent()).removeView(viewM49912j);
        }
        viewGroup.addView(viewM49912j, ((Boolean) C19327a0.m93451c().m58502d(b40.f43763Y4)).booleanValue() ? new FrameLayout.LayoutParams(-1, -1, 17) : new FrameLayout.LayoutParams(-2, -2, 17));
        return true;
    }
}
