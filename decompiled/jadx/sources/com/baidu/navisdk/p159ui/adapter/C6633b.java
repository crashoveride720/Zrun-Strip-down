package com.baidu.navisdk.p159ui.adapter;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.baidu.navisdk.util.p168i.InterfaceC7346a;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.adapter.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C6633b implements InterfaceC7346a {

    /* JADX INFO: renamed from: a */
    private DisplayMetrics f31349a;

    /* JADX INFO: renamed from: b */
    private int f31350b;

    /* JADX INFO: renamed from: c */
    private int f31351c;

    /* JADX INFO: renamed from: d */
    private int f31352d;

    /* JADX INFO: renamed from: e */
    private int f31353e;

    /* JADX INFO: renamed from: f */
    private boolean f31354f;

    static {
        new a(null);
    }

    @Override // com.baidu.navisdk.util.p168i.InterfaceC7346a
    public int getHeightPixels() {
        return this.f31351c;
    }

    @Override // com.baidu.navisdk.util.p168i.InterfaceC7346a
    public int getWidthPixels() {
        return this.f31350b;
    }

    @Override // com.baidu.navisdk.util.p168i.InterfaceC7346a
    public void init(Activity activity, int i10) {
        if (activity == null) {
            return;
        }
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        this.f31349a = displayMetrics;
        if (displayMetrics == null) {
            return;
        }
        int i11 = displayMetrics.widthPixels;
        displayMetrics.getClass();
        int i12 = displayMetrics.heightPixels;
        if (i11 == this.f31350b && i12 == this.f31351c) {
            return;
        }
        this.f31350b = i11;
        this.f31351c = i12;
        DisplayMetrics displayMetrics2 = this.f31349a;
        displayMetrics2.getClass();
        float f10 = displayMetrics2.density;
        DisplayMetrics displayMetrics3 = this.f31349a;
        displayMetrics3.getClass();
        int i13 = displayMetrics3.densityDpi;
        DisplayMetrics displayMetrics4 = new DisplayMetrics();
        Object systemService = activity.getSystemService("window");
        if (systemService == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.WindowManager");
            return;
        }
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics4);
        int i14 = displayMetrics4.widthPixels;
        this.f31352d = i14;
        int i15 = displayMetrics4.heightPixels;
        this.f31353e = i15;
        if (i10 == 2) {
            this.f31354f = i14 > this.f31350b;
        } else {
            this.f31354f = i15 > this.f31351c;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.adapter.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }
}
