package mp;

import java.lang.Enum;
import java.util.Arrays;
import kp.InterfaceC15559f;
import no.InterfaceC16556a;
import p399ip.C14684k;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p765yn.C20796n;

/* JADX INFO: renamed from: mp.i0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16288i0<T extends Enum<T>> implements InterfaceC14675b<T> {

    /* JADX INFO: renamed from: a */
    public final T[] f85487a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15559f f85488b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f85489c;

    public C16288i0(final String str, T[] tArr) {
        str.getClass();
        tArr.getClass();
        this.f85487a = tArr;
        this.f85489c = C20228j.m95603a(new InterfaceC16556a() { // from class: mp.h0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16288i0.m82300b(this.f85467a, str);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC15559f m82300b(C16288i0 c16288i0, String str) {
        InterfaceC15559f interfaceC15559f = c16288i0.f85488b;
        return interfaceC15559f == null ? c16288i0.m82301c(str) : interfaceC15559f;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC15559f m82301c(String str) {
        C16278g0 c16278g0 = new C16278g0(str, this.f85487a.length);
        for (T t10 : this.f85487a) {
            C16285h2.m82289o(c16278g0, t10.name(), false, 2, null);
        }
        return c16278g0;
    }

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public T deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        int iMo80900m = interfaceC15834e.mo80900m(getDescriptor());
        if (iMo80900m >= 0) {
            T[] tArr = this.f85487a;
            if (iMo80900m < tArr.length) {
                return tArr[iMo80900m];
            }
        }
        throw new C14684k(iMo80900m + " is not among valid " + getDescriptor().mo79990i() + " enum values, values size is " + this.f85487a.length);
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, T t10) {
        interfaceC15835f.getClass();
        t10.getClass();
        int iM97675Q = C20796n.m97675Q(this.f85487a, t10);
        if (iM97675Q != -1) {
            interfaceC15835f.mo80946E(getDescriptor(), iM97675Q);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(t10);
        String strMo79990i = getDescriptor().mo79990i();
        String string = Arrays.toString(this.f85487a);
        string.getClass();
        sb2.append(" is not a valid enum ");
        sb2.append(strMo79990i);
        sb2.append(", must be one of ");
        sb2.append(string);
        throw new C14684k(sb2.toString());
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return (InterfaceC15559f) this.f85489c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().mo79990i() + '>';
    }
}
