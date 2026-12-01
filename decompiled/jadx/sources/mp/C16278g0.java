package mp;

import java.util.Iterator;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.C15562i;
import kp.C15564k;
import kp.InterfaceC15559f;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;

/* JADX INFO: renamed from: mp.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16278g0 extends C16285h2 {

    /* JADX INFO: renamed from: m */
    public final AbstractC15565l f85460m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC20227i f85461n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16278g0(final String str, final int i10) {
        super(str, null, i10, 2, null);
        str.getClass();
        this.f85460m = AbstractC15565l.b.f83417a;
        this.f85461n = C20228j.m95603a(new InterfaceC16556a() { // from class: mp.f0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16278g0.m82270u(i10, str, this);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public static InterfaceC15559f[] m82270u(int i10, String str, C16278g0 c16278g0) {
        InterfaceC15559f[] interfaceC15559fArr = new InterfaceC15559f[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15559fArr[i11] = C15564k.m80003e(str + '.' + c16278g0.mo79987f(i11), AbstractC15566m.d.f83421a, new InterfaceC15559f[0], null, 8, null);
        }
        return interfaceC15559fArr;
    }

    @Override // mp.C16285h2, kp.InterfaceC15559f
    /* JADX INFO: renamed from: d */
    public AbstractC15565l mo79985d() {
        return this.f85460m;
    }

    @Override // mp.C16285h2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof InterfaceC15559f)) {
            return false;
        }
        InterfaceC15559f interfaceC15559f = (InterfaceC15559f) obj;
        return interfaceC15559f.mo79985d() == AbstractC15565l.b.f83417a && C15526s.m79938b(mo79990i(), interfaceC15559f.mo79990i()) && C15526s.m79938b(C16260c2.m82225a(this), C16260c2.m82225a(interfaceC15559f));
    }

    @Override // mp.C16285h2, kp.InterfaceC15559f
    /* JADX INFO: renamed from: h */
    public InterfaceC15559f mo79989h(int i10) {
        return m82271v()[i10];
    }

    @Override // mp.C16285h2
    public int hashCode() {
        int iHashCode = mo79990i().hashCode();
        Iterator<String> it = C15562i.m79996b(this).iterator();
        int iHashCode2 = 1;
        while (it.hasNext()) {
            int i10 = iHashCode2 * 31;
            String next = it.next();
            iHashCode2 = i10 + (next != null ? next.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // mp.C16285h2
    public String toString() {
        return C20771a0.m97542h0(C15562i.m79996b(this), ", ", mo79990i() + '(', ")", 0, null, null, 56, null);
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC15559f[] m82271v() {
        return (InterfaceC15559f[]) this.f85461n.getValue();
    }
}
