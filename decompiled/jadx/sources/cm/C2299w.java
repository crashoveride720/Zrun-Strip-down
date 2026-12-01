package cm;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16272f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import no.InterfaceC16556a;
import p389i8.C14528d0;
import p399ip.InterfaceC14674a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: cm.w */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2299w {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f10348d = {null, null, C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: cm.v
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2299w.m9608b();
        }
    })};

    /* JADX INFO: renamed from: a */
    public final String f10349a;

    /* JADX INFO: renamed from: b */
    public final String f10350b;

    /* JADX INFO: renamed from: c */
    public final List<String> f10351c;

    /* JADX INFO: renamed from: cm.w$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C2299w> {

        /* JADX INFO: renamed from: a */
        public static final a f10352a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f10352a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.DialPreviewResponse", aVar, 3);
            c16285h2.m82291n("code", false);
            c16285h2.m82291n("msg", false);
            c16285h2.m82291n("data", false);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2299w deserialize(InterfaceC15834e interfaceC15834e) {
            int i10;
            String str;
            String str2;
            List list;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            InterfaceC20227i[] interfaceC20227iArr = C2299w.f10348d;
            String strMo80888H = null;
            if (interfaceC15832cMo80893c.mo80902o()) {
                String strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                list = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 2, (InterfaceC14674a) interfaceC20227iArr[2].getValue(), null);
                str = strMo80888H2;
                i10 = 7;
                str2 = strMo80888H3;
            } else {
                boolean z10 = true;
                int i11 = 0;
                String strMo80888H4 = null;
                List list2 = null;
                while (z10) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    if (iMo80945g == -1) {
                        z10 = false;
                    } else if (iMo80945g == 0) {
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        i11 |= 1;
                    } else if (iMo80945g == 1) {
                        strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        i11 |= 2;
                    } else {
                        if (iMo80945g != 2) {
                            C14528d0.m75867a(iMo80945g);
                            return null;
                        }
                        list2 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 2, (InterfaceC14674a) interfaceC20227iArr[2].getValue(), list2);
                        i11 |= 4;
                    }
                }
                i10 = i11;
                str = strMo80888H;
                str2 = strMo80888H4;
                list = list2;
            }
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2299w(i10, str, str2, list, null);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2299w c2299w) {
            interfaceC15835f.getClass();
            c2299w.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2299w.m9610e(c2299w, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b<?>[] childSerializers() {
            InterfaceC20227i[] interfaceC20227iArr = C2299w.f10348d;
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{c16360x2, c16360x2, interfaceC20227iArr[2].getValue()};
        }

        @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
        public final InterfaceC15559f getDescriptor() {
            return descriptor;
        }

        @Override // mp.InterfaceC16308m0
        public InterfaceC14675b<?>[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }
    }

    public /* synthetic */ C2299w(int i10, String str, String str2, List list, C16340s2 c16340s2) {
        if (7 != (i10 & 7)) {
            C16265d2.m82246a(i10, 7, a.f10352a.getDescriptor());
        }
        this.f10349a = str;
        this.f10350b = str2;
        this.f10351c = list;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ InterfaceC14675b m9608b() {
        return new C16272f(C16360x2.f85588a);
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ void m9610e(C2299w c2299w, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f10348d;
        interfaceC15833d.mo80917F(interfaceC15559f, 0, c2299w.f10349a);
        interfaceC15833d.mo80917F(interfaceC15559f, 1, c2299w.f10350b);
        interfaceC15833d.mo80928k(interfaceC15559f, 2, interfaceC20227iArr[2].getValue(), c2299w.f10351c);
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m9611d() {
        return this.f10351c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2299w)) {
            return false;
        }
        C2299w c2299w = (C2299w) obj;
        return C15526s.m79938b(this.f10349a, c2299w.f10349a) && C15526s.m79938b(this.f10350b, c2299w.f10350b) && C15526s.m79938b(this.f10351c, c2299w.f10351c);
    }

    public int hashCode() {
        return (((this.f10349a.hashCode() * 31) + this.f10350b.hashCode()) * 31) + this.f10351c.hashCode();
    }

    public String toString() {
        return "DialPreviewResponse(code=" + this.f10349a + ", msg=" + this.f10350b + ", data=" + this.f10351c + ")";
    }

    /* JADX INFO: renamed from: cm.w$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2299w> serializer() {
            return a.f10352a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }
}
