package com.google.android.gms.internal.ads;

import ae.C0186f;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Arrays;
import p680vd.C19327a0;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes4.dex */
public final class ky0 implements InterfaceC8831bs {

    /* JADX INFO: renamed from: a */
    public final Context f51724a;

    /* JADX INFO: renamed from: b */
    public final ip3 f51725b;

    public ky0(Context context, VersionInfoParcel versionInfoParcel) {
        this.f51724a = context;
        int iM52070k = m52070k(((Integer) C19327a0.m93451c().m58502d(b40.f43541L3)).intValue());
        iq3 iq3VarM51455j0 = jq3.m51455j0();
        iq3VarM51455j0.m50824A(((Float) C19327a0.m93451c().m58502d(b40.f43660S3)).floatValue());
        jq3 jq3Var = (jq3) iq3VarM51455j0.m48133v();
        kq3 kq3VarM52410m0 = lq3.m52410m0();
        kq3VarM52410m0.m51890A(((Boolean) C19327a0.m93451c().m58502d(b40.f43677T3)).booleanValue());
        kq3VarM52410m0.m51891B(((Long) C19327a0.m93451c().m58502d(b40.f43711V3)).longValue());
        lq3 lq3Var = (lq3) kq3VarM52410m0.m48133v();
        lp3 lp3VarM53541W0 = np3.m53541W0();
        lp3VarM53541W0.m52398M(iM52070k);
        lp3VarM53541W0.m52399N(m52070k(((Integer) C19327a0.m93451c().m58502d(b40.f43558M3)).intValue()));
        lp3VarM53541W0.m52389D(versionInfoParcel.afmaVersion);
        lp3VarM53541W0.m52400O(3);
        lp3VarM53541W0.m52386A(((Boolean) C19327a0.m93451c().m58502d(b40.f44119s3)).booleanValue());
        lp3VarM53541W0.m52387B(((Boolean) C19327a0.m93451c().m58502d(b40.f43728W3)).booleanValue());
        lp3VarM53541W0.m52388C(((Boolean) C19327a0.m93451c().m58502d(b40.f43745X3)).booleanValue());
        lp3VarM53541W0.m52397L(((Boolean) C19327a0.m93451c().m58502d(b40.f43762Y3)).booleanValue());
        lp3VarM53541W0.m52395J(((Integer) C19327a0.m93451c().m58502d(b40.f43490I3)).intValue() == -1);
        lp3VarM53541W0.m52394I(((Integer) C19327a0.m93451c().m58502d(b40.f43524K3)).intValue());
        lp3VarM53541W0.m52392G(((Long) C19327a0.m93451c().m58502d(b40.f43694U3)).longValue());
        lp3VarM53541W0.m52391F(((Integer) C19327a0.m93451c().m58502d(b40.f43507J3)).intValue());
        lp3VarM53541W0.m52390E(jq3Var);
        lp3VarM53541W0.m52393H(lq3Var);
        lp3VarM53541W0.m52396K(((Boolean) C19327a0.m93451c().m58502d(b40.f43371B4)).booleanValue());
        ip3 ip3VarM50803a = ip3.m50803a(context, kq0.f51517a, (np3) lp3VarM53541W0.m48133v());
        this.f51725b = ip3VarM50803a;
        ip3VarM50803a.m50804b();
    }

    /* JADX INFO: renamed from: k */
    public static int m52070k(int i10) {
        if (i10 != 1) {
            return i10 != 3 ? 3 : 4;
        }
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    @Deprecated
    /* JADX INFO: renamed from: a */
    public final void mo47241a(int i10, int i11, int i12) {
        C19466x.m93622a();
        Context context = this.f51724a;
        float fM854e = C0186f.m854e(context, i10);
        C19466x.m93622a();
        float fM854e2 = C0186f.m854e(context, i11);
        ip3 ip3Var = this.f51725b;
        long j10 = i12;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, j10, 0, fM854e, fM854e2, 0);
        ip3Var.m50809g(motionEventObtain);
        motionEventObtain.recycle();
        C19466x.m93622a();
        float fM854e3 = C0186f.m854e(context, i10);
        C19466x.m93622a();
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, j10, 2, fM854e3, C0186f.m854e(context, i11), 0);
        ip3Var.m50809g(motionEventObtain2);
        motionEventObtain2.recycle();
        C19466x.m93622a();
        float fM854e4 = C0186f.m854e(context, i10);
        C19466x.m93622a();
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, j10, 1, fM854e4, C0186f.m854e(context, i11), 0);
        ip3Var.m50809g(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: b */
    public final String mo47242b(Context context) {
        return this.f51725b.m50805c(context);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: c */
    public final String mo47243c(Context context) {
        return this.f51725b.m50805c(context);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: d */
    public final String mo47244d(Context context, String str, View view) {
        return this.f51725b.m50807e(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: e */
    public final void mo47245e(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        this.f51725b.m50809g(motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: f */
    public final String mo47246f(Context context, String str, View view, Activity activity) {
        return this.f51725b.m50807e(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: g */
    public final void mo47247g(StackTraceElement[] stackTraceElementArr) {
        this.f51725b.m50808f(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: h */
    public final void mo47248h(View view) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: i */
    public final String mo47249i(Context context, View view, Activity activity) {
        return this.f51725b.m50806d(context, null, view, activity);
    }

    /* JADX INFO: renamed from: j */
    public final String m52071j() {
        int iM50810h = this.f51725b.m50810h() - 1;
        if (iM50810h == 1) {
            return "1.0";
        }
        if (iM50810h != 2) {
            return iM50810h != 3 ? "uns" : "3.0";
        }
        return "2.0";
    }
}
