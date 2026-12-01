package p781zd;

import ae.C0195o;
import com.google.android.gms.internal.ads.C9306ok;
import com.google.android.gms.internal.ads.InterfaceC9119jk;
import java.util.Objects;

/* JADX INFO: renamed from: zd.h0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21162h0 implements InterfaceC9119jk {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f102815a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21170j0 f102816b;

    public C21162h0(C21182m0 c21182m0, String str, C21170j0 c21170j0) {
        this.f102815a = str;
        this.f102816b = c21170j0;
        Objects.requireNonNull(c21182m0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9119jk
    /* JADX INFO: renamed from: a */
    public final void mo51385a(C9306ok c9306ok) {
        String str = this.f102815a;
        String string = c9306ok.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(string).length());
        sb2.append("Failed to load URL: ");
        sb2.append(str);
        sb2.append("\n");
        sb2.append(string);
        String string2 = sb2.toString();
        int i10 = C21183m1.f102850b;
        C0195o.m907f(string2);
        this.f102816b.mo51852a(null);
    }
}
