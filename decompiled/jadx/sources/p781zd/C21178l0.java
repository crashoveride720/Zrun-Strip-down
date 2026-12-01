package p781zd;

import ae.C0192l;
import com.google.android.gms.internal.ads.AbstractC8971fk;
import com.google.android.gms.internal.ads.C8785ak;
import com.google.android.gms.internal.ads.C8860cl;
import com.google.android.gms.internal.ads.C9194lk;
import com.google.android.gms.internal.ads.qq0;
import java.util.Map;

/* JADX INFO: renamed from: zd.l0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21178l0 extends AbstractC8971fk {

    /* JADX INFO: renamed from: m */
    public final qq0 f102841m;

    /* JADX INFO: renamed from: n */
    public final C0192l f102842n;

    public C21178l0(String str, Map map, qq0 qq0Var) {
        super(0, str, new C21174k0(qq0Var));
        this.f102841m = qq0Var;
        C0192l c0192l = new C0192l(null);
        this.f102842n = c0192l;
        c0192l.m886b(str, "GET", null, null);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8971fk
    /* JADX INFO: renamed from: u */
    public final C9194lk mo49319u(C8785ak c8785ak) {
        return C9194lk.m52325a(c8785ak, C8860cl.m47823a(c8785ak));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8971fk
    /* JADX INFO: renamed from: v */
    public final /* bridge */ /* synthetic */ void mo49320v(Object obj) {
        C8785ak c8785ak = (C8785ak) obj;
        Map map = c8785ak.f42808c;
        int i10 = c8785ak.f42806a;
        C0192l c0192l = this.f102842n;
        c0192l.m888d(map, i10);
        byte[] bArr = c8785ak.f42807b;
        if (C0192l.m880j() && bArr != null) {
            c0192l.m890f(bArr);
        }
        this.f102841m.m54791c(c8785ak);
    }
}
