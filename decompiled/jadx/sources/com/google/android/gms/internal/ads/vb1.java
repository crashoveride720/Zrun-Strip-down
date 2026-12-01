package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p370he.C14268f0;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class vb1 implements ai1, sn1 {

    /* JADX INFO: renamed from: a */
    public vl0 f58397a;

    /* JADX INFO: renamed from: c */
    public final Context f58399c;

    /* JADX INFO: renamed from: d */
    public final kb3 f58400d;

    /* JADX INFO: renamed from: e */
    public final VersionInfoParcel f58401e;

    /* JADX INFO: renamed from: f */
    public final Executor f58402f;

    /* JADX INFO: renamed from: g */
    public boolean f58403g = false;

    /* JADX INFO: renamed from: h */
    public boolean f58404h = false;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f58398b = new AtomicBoolean();

    public vb1(Context context, kb3 kb3Var, VersionInfoParcel versionInfoParcel, Executor executor) {
        this.f58399c = context;
        this.f58400d = kb3Var;
        this.f58401e = versionInfoParcel;
        this.f58402f = executor;
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
        m56916b();
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final void mo46270N(l53 l53Var) {
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: a */
    public final void mo50627a(C14268f0 c14268f0) {
        m56916b();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX INFO: renamed from: b */
    public final void m56916b() {
        vl0 vl0Var;
        int i10;
        qf0 qf0VarM50327b;
        if (!this.f58398b.getAndSet(true)) {
            if (((Boolean) e60.f46787o.m53280e()).booleanValue()) {
                i10 = 2;
            } else {
                i10 = 3;
                if (!((Boolean) e60.f46788p.m53280e()).booleanValue()) {
                    if (((Boolean) e60.f46786n.m53280e()).booleanValue()) {
                        try {
                            String strOptString = new JSONObject(C19070s.m92446l().m57519t().mo98911L0().m55209d()).optString("local_flag_write");
                            if (TextUtils.equals(strOptString, "client")) {
                                i10 = 2;
                            } else if (!TextUtils.equals(strOptString, "service")) {
                                i10 = 1;
                            }
                        } catch (JSONException unused) {
                        }
                    } else {
                        i10 = 1;
                    }
                }
            }
            int i11 = i10 - 1;
            if (i11 == 1) {
                qf0VarM50327b = C19070s.m92456v().m50327b(this.f58399c, VersionInfoParcel.forPackage(), this.f58400d);
            } else if (i11 == 2) {
                qf0VarM50327b = C19070s.m92456v().m50326a(this.f58399c, VersionInfoParcel.forPackage(), this.f58400d);
            }
            kf0 kf0Var = nf0.f53311a;
            this.f58397a = new yl0(this.f58399c, qf0VarM50327b.m54682a("google.afma.sdkConstants.getSdkConstants", kf0Var, kf0Var), this.f58401e, this.f58402f);
            this.f58403g = true;
        }
        if (this.f58403g && (vl0Var = this.f58397a) != null) {
            InterfaceFutureC16850n interfaceFutureC16850nMo56998b = vl0Var.mo56998b();
            if (!this.f58404h && ((Boolean) w50.f58920i.m53280e()).booleanValue()) {
                interfaceFutureC16850nMo56998b.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.ub1
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f57867a.m56917c();
                    }
                }, this.f58402f);
            }
            nq0.m53596a(interfaceFutureC16850nMo56998b, "persistFlagsClient", kq0.f51524h);
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m56917c() {
        m30.m52608e(this.f58399c);
        this.f58404h = true;
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: s */
    public final void mo50630s(String str) {
        m56916b();
    }
}
