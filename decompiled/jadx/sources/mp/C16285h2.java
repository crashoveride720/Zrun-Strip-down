package mp;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.InterfaceC15559f;
import no.InterfaceC16556a;
import p399ip.InterfaceC14675b;
import p614rp.C18237m;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20795m0;
import p765yn.C20803r;

/* JADX INFO: renamed from: mp.h2 */
/* JADX INFO: loaded from: classes5.dex */
public class C16285h2 implements InterfaceC15559f, InterfaceC16312n {

    /* JADX INFO: renamed from: a */
    public final String f85471a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16308m0<?> f85472b;

    /* JADX INFO: renamed from: c */
    public final int f85473c;

    /* JADX INFO: renamed from: d */
    public int f85474d;

    /* JADX INFO: renamed from: e */
    public final String[] f85475e;

    /* JADX INFO: renamed from: f */
    public final List<Annotation>[] f85476f;

    /* JADX INFO: renamed from: g */
    public List<Annotation> f85477g;

    /* JADX INFO: renamed from: h */
    public final boolean[] f85478h;

    /* JADX INFO: renamed from: i */
    public Map<String, Integer> f85479i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC20227i f85480j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC20227i f85481k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC20227i f85482l;

    public C16285h2(String str, InterfaceC16308m0<?> interfaceC16308m0, int i10) {
        str.getClass();
        this.f85471a = str;
        this.f85472b = interfaceC16308m0;
        this.f85473c = i10;
        this.f85474d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f85475e = strArr;
        int i12 = this.f85473c;
        this.f85476f = new List[i12];
        this.f85478h = new boolean[i12];
        this.f85479i = C20795m0.m97642h();
        EnumC20229k enumC20229k = EnumC20229k.PUBLICATION;
        this.f85480j = C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: mp.e2
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16285h2.m82288m(this.f85447a);
            }
        });
        this.f85481k = C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: mp.f2
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16285h2.m82287l(this.f85456a);
            }
        });
        this.f85482l = C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: mp.g2
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return Integer.valueOf(C16285h2.m82286k(this.f85463a));
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public static int m82286k(C16285h2 c16285h2) {
        return C16295j2.m82321b(c16285h2, c16285h2.m82294r());
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC15559f[] m82287l(C16285h2 c16285h2) {
        ArrayList arrayList;
        InterfaceC14675b<?>[] interfaceC14675bArrTypeParametersSerializers;
        InterfaceC16308m0<?> interfaceC16308m0 = c16285h2.f85472b;
        if (interfaceC16308m0 == null || (interfaceC14675bArrTypeParametersSerializers = interfaceC16308m0.typeParametersSerializers()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(interfaceC14675bArrTypeParametersSerializers.length);
            for (InterfaceC14675b<?> interfaceC14675b : interfaceC14675bArrTypeParametersSerializers) {
                arrayList.add(interfaceC14675b.getDescriptor());
            }
        }
        return C16260c2.m82226b(arrayList);
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC14675b[] m82288m(C16285h2 c16285h2) {
        InterfaceC14675b<?>[] interfaceC14675bArrChildSerializers;
        InterfaceC16308m0<?> interfaceC16308m0 = c16285h2.f85472b;
        return (interfaceC16308m0 == null || (interfaceC14675bArrChildSerializers = interfaceC16308m0.childSerializers()) == null) ? C16300k2.f85505a : interfaceC14675bArrChildSerializers;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m82289o(C16285h2 c16285h2, String str, boolean z10, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: addElement");
            return;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        c16285h2.m82291n(str, z10);
    }

    /* JADX INFO: renamed from: s */
    private final int m82290s() {
        return ((Number) this.f85482l.getValue()).intValue();
    }

    @Override // mp.InterfaceC16312n
    /* JADX INFO: renamed from: a */
    public Set<String> mo79993a() {
        return this.f85479i.keySet();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: b */
    public boolean mo79983b() {
        return super.mo79983b();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: c */
    public int mo79984c(String str) {
        str.getClass();
        Integer num = this.f85479i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: d */
    public AbstractC15565l mo79985d() {
        return AbstractC15566m.a.f83418a;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: e */
    public final int mo79986e() {
        return this.f85473c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16285h2)) {
            return false;
        }
        InterfaceC15559f interfaceC15559f = (InterfaceC15559f) obj;
        if (!C15526s.m79938b(mo79990i(), interfaceC15559f.mo79990i()) || !Arrays.equals(m82294r(), ((C16285h2) obj).m82294r()) || mo79986e() != interfaceC15559f.mo79986e()) {
            return false;
        }
        int iMo79986e = mo79986e();
        for (int i10 = 0; i10 < iMo79986e; i10++) {
            if (!C15526s.m79938b(mo79989h(i10).mo79990i(), interfaceC15559f.mo79989h(i10).mo79990i()) || !C15526s.m79938b(mo79989h(i10).mo79985d(), interfaceC15559f.mo79989h(i10).mo79985d())) {
                return false;
            }
        }
        return true;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: f */
    public String mo79987f(int i10) {
        return this.f85475e[i10];
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: g */
    public List<Annotation> mo79988g(int i10) {
        List<Annotation> list = this.f85476f[i10];
        return list == null ? C20803r.m97725l() : list;
    }

    @Override // kp.InterfaceC15559f
    public List<Annotation> getAnnotations() {
        List<Annotation> list = this.f85477g;
        return list == null ? C20803r.m97725l() : list;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: h */
    public InterfaceC15559f mo79989h(int i10) {
        return m82293q()[i10].getDescriptor();
    }

    public int hashCode() {
        return m82290s();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: i */
    public String mo79990i() {
        return this.f85471a;
    }

    @Override // kp.InterfaceC15559f
    public boolean isInline() {
        return super.isInline();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: j */
    public boolean mo79991j(int i10) {
        return this.f85478h[i10];
    }

    /* JADX INFO: renamed from: n */
    public final void m82291n(String str, boolean z10) {
        str.getClass();
        String[] strArr = this.f85475e;
        int i10 = this.f85474d + 1;
        this.f85474d = i10;
        strArr[i10] = str;
        this.f85478h[i10] = z10;
        this.f85476f[i10] = null;
        if (i10 == this.f85473c - 1) {
            this.f85479i = m82292p();
        }
    }

    /* JADX INFO: renamed from: p */
    public final Map<String, Integer> m82292p() {
        HashMap map = new HashMap();
        int length = this.f85475e.length;
        for (int i10 = 0; i10 < length; i10++) {
            map.put(this.f85475e[i10], Integer.valueOf(i10));
        }
        return map;
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC14675b<?>[] m82293q() {
        return (InterfaceC14675b[]) this.f85480j.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC15559f[] m82294r() {
        return (InterfaceC15559f[]) this.f85481k.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m82295t(Annotation annotation) {
        annotation.getClass();
        List<Annotation> arrayList = this.f85476f[this.f85474d];
        if (arrayList == null) {
            arrayList = new ArrayList<>(1);
            this.f85476f[this.f85474d] = arrayList;
        }
        arrayList.add(annotation);
    }

    public String toString() {
        return C16295j2.m82322c(this);
    }

    public /* synthetic */ C16285h2(String str, InterfaceC16308m0 interfaceC16308m0, int i10, int i11, C15509j c15509j) {
        this(str, (i11 & 2) != 0 ? null : interfaceC16308m0, i10);
    }
}
