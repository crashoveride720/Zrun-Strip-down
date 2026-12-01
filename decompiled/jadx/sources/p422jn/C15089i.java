package p422jn;

import androidx.lifecycle.C1064x0;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import kotlin.jvm.internal.C15509j;
import ml.InterfaceC16135n4;
import nl.C16522u;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2033g0;
import p035bp.InterfaceC2041k0;
import p585ql.AbstractC17748k1;
import p585ql.AbstractC17751l1;
import p585ql.C17726d0;
import p585ql.C17745j1;
import p765yn.C20803r;
import p789zl.C21275b0;

/* JADX INFO: renamed from: jn.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C15089i extends C1637f {

    /* JADX INFO: renamed from: x */
    public static final a f81714x = new a(null);

    /* JADX INFO: renamed from: s */
    public final InterfaceC16135n4 f81715s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<List<C16522u>> f81716t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2026d<List<C16522u>> f81717u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<AbstractC17748k1> f81718v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2021a0<AbstractC17751l1> f81719w;

    public C15089i() {
        InterfaceC16135n4 interfaceC16135n4Mo66950x = C17726d0.f90531a.m86442b().mo66950x();
        this.f81715s = interfaceC16135n4Mo66950x;
        this.f81716t = C2030f.m8692F(interfaceC16135n4Mo66950x.mo81973f(), C1064x0.m5375a(this), InterfaceC2033g0.f9327a.m8727d(), C20803r.m97725l());
        this.f81717u = interfaceC16135n4Mo66950x.mo81971d(System.currentTimeMillis(), 20);
        C17745j1.a aVar = C17745j1.f90597u;
        this.f81718v = aVar.m86536a().m86517B();
        this.f81719w = aVar.m86536a().m86519D();
    }

    /* JADX INFO: renamed from: R */
    public final InterfaceC2026d<List<C16522u>> m78081R() {
        return this.f81717u;
    }

    /* JADX INFO: renamed from: S */
    public final InterfaceC2041k0<List<C16522u>> m78082S() {
        return this.f81716t;
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC2041k0<AbstractC17748k1> m78083T() {
        return this.f81718v;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0028 A[RETURN] */
    /* JADX INFO: renamed from: U */
    public final int m78084U(List<C16522u> list, long j10) {
        int iNextIndex;
        list.getClass();
        ListIterator<C16522u> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (listIterator.previous().m83073a() < j10) {
                iNextIndex = listIterator.nextIndex();
                if (iNextIndex >= 0) {
                    return iNextIndex;
                }
                return 0;
            }
        }
        iNextIndex = -1;
        if (iNextIndex >= 0) {
            return iNextIndex;
        }
        return 0;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2021a0<AbstractC17751l1> m78085V() {
        return this.f81719w;
    }

    /* JADX INFO: renamed from: W */
    public final void m78086W(String str) {
        str.getClass();
        C21275b0 c21275b0 = C21275b0.f103086a;
        String strM99174n = c21275b0.m99174n("kv_sr_user_id", "");
        strM99174n.getClass();
        if (strM99174n.length() == 0) {
            strM99174n = UUID.randomUUID().toString();
            c21275b0.m99175p("kv_sr_user_id", strM99174n);
        }
        C17745j1.m86491M(C17745j1.f90597u.m86536a(), str, strM99174n, null, 4, null);
    }

    /* JADX INFO: renamed from: jn.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
