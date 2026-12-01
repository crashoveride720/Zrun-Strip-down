package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class c04 implements mz3 {

    /* JADX INFO: renamed from: a */
    public final Context f44987a;

    /* JADX INFO: renamed from: b */
    public final ExecutorService f44988b;

    /* JADX INFO: renamed from: c */
    public final qq3 f44989c;

    /* JADX INFO: renamed from: d */
    public final String f44990d;

    /* JADX INFO: renamed from: e */
    public final String f44991e;

    /* JADX INFO: renamed from: f */
    public final a34 f44992f;

    /* JADX INFO: renamed from: g */
    public final e04 f44993g;

    /* JADX INFO: renamed from: h */
    public final int f44994h;

    public c04(Context context, ExecutorService executorService, np3 np3Var, qq3 qq3Var, a34 a34Var, e04 e04Var) {
        this.f44987a = context;
        this.f44988b = executorService;
        this.f44989c = qq3Var;
        this.f44992f = a34Var;
        this.f44993g = e04Var;
        this.f44990d = np3Var.m53544B0();
        this.f44994h = C9504tv.m56340b(mp3.m53060a(np3Var.m53579u0()));
        this.f44991e = np3Var.m53550H0().m52415h0();
    }

    /* JADX INFO: renamed from: d */
    public static cs3 m47452d(int i10) {
        bs3 bs3VarM47917i0 = cs3.m47917i0();
        bs3VarM47917i0.m47266D(i10);
        return (cs3) bs3VarM47917i0.m48133v();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ cs3 m47453a(pq3 pq3Var) {
        if (pq3Var.mo54363k() != 200) {
            this.f44992f.m46007c(ErrorCode.ERROR_NET_EXCEPTION, new String(C8899dm.m48274a(), StandardCharsets.UTF_8));
            return m47452d(7);
        }
        try {
            String strMo54364p = pq3Var.mo54364p();
            if (TextUtils.isEmpty(strMo54364p)) {
                this.f44992f.m46006b(ErrorCode.ERROR_INVALID_RESULT);
                return m47452d(8);
            }
            C9167kv c9167kvM52047h0 = C9167kv.m52047h0(mq3.m53071b(strMo54364p, true), t85.m56048c());
            if (c9167kvM52047h0.m52049f0().m57170h0() && c9167kvM52047h0.m52049f0().m57168f0()) {
                if (!this.f44993g.m48468a(c9167kvM52047h0)) {
                    this.f44992f.m46006b(ErrorCode.ERROR_AUDIO_RECORD);
                    return m47452d(12);
                }
                bs3 bs3VarM47917i0 = cs3.m47917i0();
                ds3 ds3VarM48837l0 = es3.m48837l0();
                ds3VarM48837l0.m48347B(c9167kvM52047h0.m52049f0().m57169g0());
                ds3VarM48837l0.m48349D(c9167kvM52047h0.m52050g0());
                bs3VarM47917i0.m47263A((es3) ds3VarM48837l0.m48133v());
                bs3VarM47917i0.m47264B(c9167kvM52047h0.m52049f0().m57171i0());
                bs3VarM47917i0.m47266D(2);
                return (cs3) bs3VarM47917i0.m48133v();
            }
            this.f44992f.m46006b(ErrorCode.ERROR_INVALID_RESULT);
            return m47452d(8);
        } catch (Throwable th2) {
            this.f44992f.m46008d(ErrorCode.ERROR_NO_MATCH, th2);
            return m47452d(6);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ cs3 m47454b(UnknownHostException unknownHostException) {
        this.f44992f.m46006b(ErrorCode.ERROR_NO_SPEECH);
        return m47452d(13);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ cs3 m47455c(SocketException socketException) {
        this.f44992f.m46006b(ErrorCode.ERROR_SPEECH_TIMEOUT);
        return m47452d(13);
    }

    @Override // com.google.android.gms.internal.ads.mz3
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo47456k() {
        int i10;
        C9057hv c9057hvM50909f0 = C9093iv.m50909f0();
        byte[] bArrM48274a = C8899dm.m48274a();
        c85 c85Var = c85.f45180b;
        c9057hvM50909f0.m50442A(c85.m47680F(bArrM48274a, 0, bArrM48274a.length));
        c9057hvM50909f0.m50443B(Build.VERSION.SDK_INT);
        c9057hvM50909f0.m50444C(Build.MODEL);
        Context context = this.f44987a;
        c9057hvM50909f0.m50445D(context.getPackageName());
        try {
            i10 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i10 = -1;
        }
        qq3 qq3Var = this.f44989c;
        a34 a34Var = this.f44992f;
        c9057hvM50909f0.m50446E(i10);
        c9057hvM50909f0.m50447F(this.f44990d);
        c9057hvM50909f0.m50448G(3);
        c9057hvM50909f0.m50449H(this.f44994h);
        ze4 ze4Var = (ze4) jf4.m51324g((ze4) jf4.m51324g((ze4) jf4.m51328k(ze4.m58686C(qq3Var.mo54796h(Uri.parse(this.f44991e).buildUpon().appendQueryParameter("aspq", mq3.m53070a(((C9093iv) c9057hvM50909f0.m48133v()).m51687e(), true)).build().toString())), new x54() { // from class: com.google.android.gms.internal.ads.b04
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f43300a.m47453a((pq3) obj);
            }
        }, this.f44988b), UnknownHostException.class, new x54() { // from class: com.google.android.gms.internal.ads.yz3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f60625a.m47454b((UnknownHostException) obj);
            }
        }, ag4.m46226a()), SocketException.class, new x54() { // from class: com.google.android.gms.internal.ads.zz3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f61625a.m47455c((SocketException) obj);
            }
        }, ag4.m46226a());
        a34Var.m46009e(ErrorCode.ERROR_NETWORK_TIMEOUT, ze4Var);
        return ze4Var;
    }
}
