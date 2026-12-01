package p781zd;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.ads.c50;
import com.google.android.gms.internal.ads.d50;
import com.google.android.gms.internal.ads.hi5;
import java.util.Objects;
import p501o.C16619d;

/* JADX INFO: renamed from: zd.s1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21202s1 implements c50 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ d50 f102902a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f102903b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f102904c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Uri f102905d;

    public C21202s1(C21148d2 c21148d2, d50 d50Var, Bundle bundle, Context context, Uri uri) {
        this.f102902a = d50Var;
        this.f102903b = bundle;
        this.f102904c = context;
        this.f102905d = uri;
        Objects.requireNonNull(c21148d2);
    }

    @Override // com.google.android.gms.internal.ads.c50
    /* JADX INFO: renamed from: k */
    public final void mo47633k() {
        d50 d50Var = this.f102902a;
        C16619d.d dVar = new C16619d.d(d50Var.m48064c());
        C21148d2.m98806J(dVar, this.f102903b);
        C16619d c16619dM83286a = dVar.m83286a();
        Intent intent = c16619dM83286a.f86409a;
        Context context = this.f102904c;
        intent.setPackage(hi5.m50365a(context));
        c16619dM83286a.m83282a(context, this.f102905d);
        d50Var.m48063b((Activity) context);
    }
}
