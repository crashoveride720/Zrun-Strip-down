package p781zd;

import ae.C0201u;
import ae.C0202v;
import android.content.Context;
import com.google.android.gms.internal.ads.ed3;
import com.google.android.gms.internal.ads.fd3;
import com.google.android.gms.internal.ads.kq0;
import p657ud.C19070s;

/* JADX INFO: renamed from: zd.u0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21207u0 extends AbstractC21138b0 {

    /* JADX INFO: renamed from: c */
    public final C0201u f102921c;

    /* JADX INFO: renamed from: d */
    public final String f102922d;

    /* JADX INFO: renamed from: e */
    public final C0202v f102923e;

    public C21207u0(Context context, String str, String str2, fd3 fd3Var, C0202v c0202v) {
        this.f102921c = new C0201u(context, C19070s.m92441g().m98852P(context, str));
        this.f102922d = str2;
        this.f102923e = c0202v;
    }

    @Override // p781zd.AbstractC21138b0
    /* JADX INFO: renamed from: a */
    public final void mo54001a() {
        C0202v c0202v = this.f102923e;
        C0201u c0201u = this.f102921c;
        if (c0202v != null) {
            new ed3(c0202v.m924a(), c0201u, kq0.f51521e, null, null).m48672a(this.f102922d);
        } else {
            c0201u.m919b(this.f102922d, null);
        }
    }
}
