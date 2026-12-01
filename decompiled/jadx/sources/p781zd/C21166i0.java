package p781zd;

import ae.C0192l;
import com.google.android.gms.internal.ads.C9120jl;
import com.google.android.gms.internal.ads.C9230mj;
import com.google.android.gms.internal.ads.InterfaceC9119jk;
import com.google.android.gms.internal.ads.InterfaceC9156kk;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: zd.i0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21166i0 extends C9120jl {

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ byte[] f102820o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Map f102821p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C0192l f102822q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21166i0(C21182m0 c21182m0, int i10, String str, InterfaceC9156kk interfaceC9156kk, InterfaceC9119jk interfaceC9119jk, byte[] bArr, Map map, C0192l c0192l) {
        super(i10, str, interfaceC9156kk, interfaceC9119jk);
        this.f102820o = bArr;
        this.f102821p = map;
        this.f102822q = c0192l;
        Objects.requireNonNull(c21182m0);
    }

    @Override // com.google.android.gms.internal.ads.C9120jl
    /* JADX INFO: renamed from: C */
    public final void mo51387C(String str) {
        this.f102822q.m889e(str);
        super.mo51387C(str);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8971fk
    /* JADX INFO: renamed from: o */
    public final Map mo49314o() throws C9230mj {
        Map map = this.f102821p;
        return map == null ? Collections.EMPTY_MAP : map;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8971fk
    /* JADX INFO: renamed from: q */
    public final byte[] mo49315q() throws C9230mj {
        byte[] bArr = this.f102820o;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8971fk
    /* JADX INFO: renamed from: v */
    public final /* bridge */ /* synthetic */ void mo49320v(Object obj) {
        mo51387C((String) obj);
    }
}
