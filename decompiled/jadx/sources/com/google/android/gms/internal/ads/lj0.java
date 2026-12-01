package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class lj0 extends mj0 implements eb0 {

    /* JADX INFO: renamed from: c */
    public final sv0 f52021c;

    /* JADX INFO: renamed from: d */
    public final Context f52022d;

    /* JADX INFO: renamed from: e */
    public final WindowManager f52023e;

    /* JADX INFO: renamed from: f */
    public final h30 f52024f;

    /* JADX INFO: renamed from: g */
    public DisplayMetrics f52025g;

    /* JADX INFO: renamed from: h */
    public float f52026h;

    /* JADX INFO: renamed from: i */
    public int f52027i;

    /* JADX INFO: renamed from: j */
    public int f52028j;

    /* JADX INFO: renamed from: k */
    public int f52029k;

    /* JADX INFO: renamed from: l */
    public int f52030l;

    /* JADX INFO: renamed from: m */
    public int f52031m;

    /* JADX INFO: renamed from: n */
    public int f52032n;

    /* JADX INFO: renamed from: o */
    public int f52033o;

    public lj0(sv0 sv0Var, Context context, h30 h30Var) {
        super(sv0Var, "");
        this.f52027i = -1;
        this.f52028j = -1;
        this.f52030l = -1;
        this.f52031m = -1;
        this.f52032n = -1;
        this.f52033o = -1;
        this.f52021c = sv0Var;
        this.f52022d = context;
        this.f52024f = h30Var;
        this.f52023e = (WindowManager) context.getSystemService("window");
    }

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void mo46122a(Object obj, Map map) {
        JSONObject jSONObjectPut;
        this.f52025g = new DisplayMetrics();
        Display defaultDisplay = this.f52023e.getDefaultDisplay();
        defaultDisplay.getMetrics(this.f52025g);
        this.f52026h = this.f52025g.density;
        this.f52029k = defaultDisplay.getRotation();
        C19466x.m93622a();
        DisplayMetrics displayMetrics = this.f52025g;
        this.f52027i = C0186f.m852c(displayMetrics, displayMetrics.widthPixels);
        C19466x.m93622a();
        DisplayMetrics displayMetrics2 = this.f52025g;
        this.f52028j = C0186f.m852c(displayMetrics2, displayMetrics2.heightPixels);
        sv0 sv0Var = this.f52021c;
        Activity activityMo50473I0 = sv0Var.mo50473I0();
        if (activityMo50473I0 == null || activityMo50473I0.getWindow() == null) {
            this.f52030l = this.f52027i;
            this.f52031m = this.f52028j;
        } else {
            C19070s.m92441g();
            int[] iArrM98844v = C21148d2.m98844v(activityMo50473I0);
            C19466x.m93622a();
            this.f52030l = C0186f.m852c(this.f52025g, iArrM98844v[0]);
            C19466x.m93622a();
            this.f52031m = C0186f.m852c(this.f52025g, iArrM98844v[1]);
        }
        if (sv0Var.mo53638b().m50097g()) {
            this.f52032n = this.f52027i;
            this.f52033o = this.f52028j;
        } else {
            sv0Var.measure(0, 0);
        }
        m52848g(this.f52027i, this.f52028j, this.f52030l, this.f52031m, this.f52026h, this.f52029k);
        kj0 kj0Var = new kj0();
        h30 h30Var = this.f52024f;
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        kj0Var.m51837b(h30Var.m50153c(intent));
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("sms:"));
        kj0Var.m51836a(h30Var.m50153c(intent2));
        kj0Var.m51838c(h30Var.m50152b());
        kj0Var.m51839d(h30Var.m50151a());
        kj0Var.m51840e(true);
        boolean zM51841f = kj0Var.m51841f();
        boolean zM51842g = kj0Var.m51842g();
        boolean zM51843h = kj0Var.m51843h();
        boolean zM51844i = kj0Var.m51844i();
        try {
            jSONObjectPut = new JSONObject().put("sms", zM51841f).put("tel", zM51842g).put("calendar", zM51843h).put("storePicture", zM51844i).put("inlineVideo", kj0Var.m51845j());
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error occurred while obtaining the MRAID capabilities.", e10);
            jSONObjectPut = null;
        }
        sv0Var.mo54432j("onDeviceFeaturesReceived", jSONObjectPut);
        int[] iArr = new int[2];
        sv0Var.getLocationOnScreen(iArr);
        Context context = this.f52022d;
        m52311h(C19466x.m93622a().m868l(context, iArr[0]), C19466x.m93622a().m868l(context, iArr[1]));
        if (C0195o.m911j(2)) {
            C0195o.m906e("Dispatching Ready Event.");
        }
        m52844c(sv0Var.mo50860f().afmaVersion);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0060 A[PHI: r4
      0x0060: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:11:0x003f, B:17:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: h */
    public final void m52311h(int i10, int i11) {
        int i12;
        Context context = this.f52022d;
        int i13 = 0;
        if (context instanceof Activity) {
            C19070s.m92441g();
            i12 = C21148d2.m98845w((Activity) context)[0];
        } else {
            i12 = 0;
        }
        sv0 sv0Var = this.f52021c;
        if (sv0Var.mo53638b() == null || !sv0Var.mo53638b().m50097g()) {
            int width = sv0Var.getWidth();
            int height = sv0Var.getHeight();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43538L0)).booleanValue()) {
                if (width == 0) {
                    width = sv0Var.mo53638b() != null ? sv0Var.mo53638b().f48885c : 0;
                }
                if (height != 0) {
                    i13 = height;
                } else if (sv0Var.mo53638b() != null) {
                    i13 = sv0Var.mo53638b().f48884b;
                }
            } else {
                i13 = height;
            }
            this.f52032n = C19466x.m93622a().m868l(context, width);
            this.f52033o = C19466x.m93622a().m868l(context, i13);
        }
        m52846e(i10, i11 - i12, this.f52032n, this.f52033o);
        sv0Var.mo54418b0().mo48939z(i10, i11);
    }
}
