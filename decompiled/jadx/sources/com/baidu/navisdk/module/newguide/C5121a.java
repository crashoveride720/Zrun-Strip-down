package com.baidu.navisdk.module.newguide;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0762c1;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.abs.AbstractC5122a;
import com.baidu.navisdk.module.newguide.abs.AbstractC5123b;
import com.baidu.navisdk.module.newguide.abs.AbstractC5124c;
import com.baidu.navisdk.module.newguide.abs.AbstractC5125d;
import com.baidu.navisdk.module.newguide.abs.AbstractC5126e;
import com.baidu.navisdk.module.newguide.controllers.C5128b;
import com.baidu.navisdk.module.newguide.subviews.guides.C5183e;
import com.baidu.navisdk.module.newguide.subviews.guides.C5186h;
import com.baidu.navisdk.module.newguide.subviews.guides.C5187i;
import com.baidu.navisdk.module.newguide.subviews.guides.C5188j;
import com.baidu.navisdk.p159ui.routeguide.adapter.C6729a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6900n;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6901o;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6907q;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.ViewOnClickListenerC6887l;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.enlarge.InterfaceC6142b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.fuzzy.C6170c;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5121a {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private static final C5121a f24675a = new C5121a();
    }

    /* JADX INFO: renamed from: a */
    public void m23688a(View view, int i10) {
        if (view == null) {
            return;
        }
        C0762c1.m4027s0(view, C7080b.m37806f(i10));
    }

    /* JADX INFO: renamed from: b */
    public void m23691b(View view) {
        if (view == null) {
            return;
        }
        C0762c1.m4027s0(view, C7080b.m37806f(C4662R.drawable.bn_bg_rg_default_guide_view));
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC6142b m23692c(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        return new C6901o(context, viewGroup, interfaceC7030a);
    }

    /* JADX INFO: renamed from: d */
    public int m23694d() {
        return JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_default_top_guide_panel_height) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_15dp);
    }

    /* JADX INFO: renamed from: e */
    public AbstractC5125d m23696e(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        return new C5187i(context, viewGroup, interfaceC7030a);
    }

    /* JADX INFO: renamed from: f */
    public C6907q m23697f(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        return new C6907q(context, viewGroup, interfaceC7030a, 101);
    }

    /* JADX INFO: renamed from: g */
    public AbstractC5126e m23698g(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        return new C5188j(context, viewGroup, interfaceC7030a);
    }

    private C5121a() {
    }

    /* JADX INFO: renamed from: e */
    public static C5121a m23683e() {
        return b.f24675a;
    }

    /* JADX INFO: renamed from: c */
    public C6729a.d m23693c() {
        return new C6729a.d();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC5124c m23686a(View view) {
        return new C5128b(view);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC5123b m23685a(Context context, ViewGroup viewGroup, int i10) {
        return new C6170c(context, viewGroup, null, i10);
    }

    /* JADX INFO: renamed from: a */
    public C6900n m23687a(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        return new C5186h(context, viewGroup, interfaceC7030a);
    }

    /* JADX INFO: renamed from: b */
    public C6907q m23690b(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        return new C6907q(context, viewGroup, interfaceC7030a, 100);
    }

    /* JADX INFO: renamed from: a */
    public int m23684a() {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_new_control_panel_bottom_margin);
    }

    /* JADX INFO: renamed from: b */
    public ViewOnClickListenerC6887l.f m23689b() {
        return new ViewOnClickListenerC6887l.f();
    }

    /* JADX INFO: renamed from: d */
    public AbstractC5122a m23695d(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        return new C5183e(context, viewGroup, interfaceC7030a);
    }
}
