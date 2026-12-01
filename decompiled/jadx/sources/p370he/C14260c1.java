package p370he;

import com.google.android.gms.internal.ads.e22;
import com.google.android.gms.internal.ads.sn1;

/* JADX INFO: renamed from: he.c1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14260c1 implements sn1 {

    /* JADX INFO: renamed from: a */
    public final e22 f78801a;

    /* JADX INFO: renamed from: b */
    public final C14257b1 f78802b;

    /* JADX INFO: renamed from: c */
    public final String f78803c;

    public C14260c1(e22 e22Var, C14257b1 c14257b1, String str) {
        this.f78801a = e22Var;
        this.f78802b = c14257b1;
        this.f78803c = str;
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: a */
    public final void mo50627a(C14268f0 c14268f0) {
        if (c14268f0 == null) {
            return;
        }
        this.f78802b.m74980a(this.f78803c, c14268f0.f78817b, this.f78801a);
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: s */
    public final void mo50630s(String str) {
    }
}
