package ie;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.bi5;
import com.google.android.gms.internal.ads.sh5;
import ge.C13943a;

/* JADX INFO: renamed from: ie.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C14614b implements sh5<C14613a> {

    /* JADX INFO: renamed from: a */
    public final bi5 f80045a;

    /* JADX INFO: renamed from: b */
    public final bi5 f80046b;

    /* JADX INFO: renamed from: c */
    public final bi5 f80047c;

    /* JADX INFO: renamed from: d */
    public final bi5 f80048d;

    /* JADX INFO: renamed from: e */
    public final bi5 f80049e;

    public C14614b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f80045a = bi5Var;
        this.f80046b = bi5Var2;
        this.f80047c = bi5Var3;
        this.f80048d = bi5Var4;
        this.f80049e = bi5Var5;
    }

    /* JADX INFO: renamed from: a */
    public static C14614b m76125a(bi5<Context> bi5Var, bi5<VersionInfoParcel> bi5Var2, bi5<PackageInfo> bi5Var3, bi5<String> bi5Var4, bi5<C13943a> bi5Var5) {
        return new C14614b(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    /* JADX INFO: renamed from: c */
    public static C14613a m76126c(Context context, VersionInfoParcel versionInfoParcel, PackageInfo packageInfo, String str, C13943a c13943a) {
        return new C14613a(context, versionInfoParcel, packageInfo, str, c13943a);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C14613a mo45900p() {
        return m76126c((Context) this.f80045a.mo45900p(), (VersionInfoParcel) this.f80046b.mo45900p(), (PackageInfo) this.f80047c.mo45900p(), (String) this.f80048d.mo45900p(), (C13943a) this.f80049e.mo45900p());
    }
}
