package cm;

import com.umeng.analytics.pro.C11807bt;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16265d2;
import mp.C16272f;
import mp.C16284h1;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import no.InterfaceC16556a;
import org.bouncycastle.i18n.ErrorBundle;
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

/* JADX INFO: renamed from: cm.g */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2257g {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC20227i<InterfaceC14675b<Object>>[] f10121f;

    /* JADX INFO: renamed from: a */
    public final String f10122a;

    /* JADX INFO: renamed from: b */
    public final List<String> f10123b;

    /* JADX INFO: renamed from: c */
    public final List<String> f10124c;

    /* JADX INFO: renamed from: d */
    public final long f10125d;

    /* JADX INFO: renamed from: e */
    public final String f10126e;

    /* JADX INFO: renamed from: cm.g$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C2257g> {

        /* JADX INFO: renamed from: a */
        public static final a f10127a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f10127a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.AudioSummarizationModel", aVar, 5);
            c16285h2.m82291n(ErrorBundle.SUMMARY_ENTRY, false);
            c16285h2.m82291n("keyPoints", false);
            c16285h2.m82291n("topics", false);
            c16285h2.m82291n("timestamp", false);
            c16285h2.m82291n(C11807bt.f67003N, true);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2257g deserialize(InterfaceC15834e interfaceC15834e) {
            int i10;
            String str;
            long j10;
            List list;
            List list2;
            String strMo80888H;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            InterfaceC20227i[] interfaceC20227iArr = C2257g.f10121f;
            String strMo80888H2 = null;
            if (interfaceC15832cMo80893c.mo80902o()) {
                String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                List list3 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 1, (InterfaceC14674a) interfaceC20227iArr[1].getValue(), null);
                List list4 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 2, (InterfaceC14674a) interfaceC20227iArr[2].getValue(), null);
                long jMo80896h = interfaceC15832cMo80893c.mo80896h(interfaceC15559f, 3);
                list2 = list4;
                str = strMo80888H3;
                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                i10 = 31;
                list = list3;
                j10 = jMo80896h;
            } else {
                long jMo80896h2 = 0;
                boolean z10 = true;
                int i11 = 0;
                List list5 = null;
                List list6 = null;
                String strMo80888H4 = null;
                while (z10) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    if (iMo80945g == -1) {
                        z10 = false;
                    } else if (iMo80945g == 0) {
                        strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        i11 |= 1;
                    } else if (iMo80945g == 1) {
                        list5 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 1, (InterfaceC14674a) interfaceC20227iArr[1].getValue(), list5);
                        i11 |= 2;
                    } else if (iMo80945g == 2) {
                        list6 = (List) interfaceC15832cMo80893c.mo80886F(interfaceC15559f, 2, (InterfaceC14674a) interfaceC20227iArr[2].getValue(), list6);
                        i11 |= 4;
                    } else if (iMo80945g == 3) {
                        jMo80896h2 = interfaceC15832cMo80893c.mo80896h(interfaceC15559f, 3);
                        i11 |= 8;
                    } else {
                        if (iMo80945g != 4) {
                            C14528d0.m75867a(iMo80945g);
                            return null;
                        }
                        strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                        i11 |= 16;
                    }
                }
                i10 = i11;
                str = strMo80888H2;
                j10 = jMo80896h2;
                list = list5;
                list2 = list6;
                strMo80888H = strMo80888H4;
            }
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2257g(i10, str, list, list2, j10, strMo80888H, null);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2257g c2257g) {
            interfaceC15835f.getClass();
            c2257g.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2257g.m9432j(c2257g, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b<?>[] childSerializers() {
            InterfaceC20227i[] interfaceC20227iArr = C2257g.f10121f;
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{c16360x2, interfaceC20227iArr[1].getValue(), interfaceC20227iArr[2].getValue(), C16284h1.f85469a, c16360x2};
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

    static {
        EnumC20229k enumC20229k = EnumC20229k.PUBLICATION;
        f10121f = new InterfaceC20227i[]{null, C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: cm.e
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2257g.m9429c();
            }
        }), C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: cm.f
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2257g.m9430d();
            }
        }), null, null};
    }

    public /* synthetic */ C2257g(int i10, String str, List list, List list2, long j10, String str2, C16340s2 c16340s2) {
        if (15 != (i10 & 15)) {
            C16265d2.m82246a(i10, 15, a.f10127a.getDescriptor());
        }
        this.f10122a = str;
        this.f10123b = list;
        this.f10124c = list2;
        this.f10125d = j10;
        if ((i10 & 16) == 0) {
            this.f10126e = "cn";
        } else {
            this.f10126e = str2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ InterfaceC14675b m9429c() {
        return new C16272f(C16360x2.f85588a);
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ InterfaceC14675b m9430d() {
        return new C16272f(C16360x2.f85588a);
    }

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ void m9432j(C2257g c2257g, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        InterfaceC20227i<InterfaceC14675b<Object>>[] interfaceC20227iArr = f10121f;
        interfaceC15833d.mo80917F(interfaceC15559f, 0, c2257g.f10122a);
        interfaceC15833d.mo80928k(interfaceC15559f, 1, interfaceC20227iArr[1].getValue(), c2257g.f10123b);
        interfaceC15833d.mo80928k(interfaceC15559f, 2, interfaceC20227iArr[2].getValue(), c2257g.f10124c);
        interfaceC15833d.mo80929l(interfaceC15559f, 3, c2257g.f10125d);
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 4) && C15526s.m79938b(c2257g.f10126e, "cn")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 4, c2257g.f10126e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2257g)) {
            return false;
        }
        C2257g c2257g = (C2257g) obj;
        return C15526s.m79938b(this.f10122a, c2257g.f10122a) && C15526s.m79938b(this.f10123b, c2257g.f10123b) && C15526s.m79938b(this.f10124c, c2257g.f10124c) && this.f10125d == c2257g.f10125d && C15526s.m79938b(this.f10126e, c2257g.f10126e);
    }

    /* JADX INFO: renamed from: f */
    public final List<String> m9433f() {
        return this.f10123b;
    }

    /* JADX INFO: renamed from: g */
    public final String m9434g() {
        return this.f10126e;
    }

    /* JADX INFO: renamed from: h */
    public final String m9435h() {
        return this.f10122a;
    }

    public int hashCode() {
        return (((((((this.f10122a.hashCode() * 31) + this.f10123b.hashCode()) * 31) + this.f10124c.hashCode()) * 31) + Long.hashCode(this.f10125d)) * 31) + this.f10126e.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final List<String> m9436i() {
        return this.f10124c;
    }

    public String toString() {
        return "AudioSummarizationModel(summary=" + this.f10122a + ", keyPoints=" + this.f10123b + ", topics=" + this.f10124c + ", timestamp=" + this.f10125d + ", language=" + this.f10126e + ")";
    }

    /* JADX INFO: renamed from: cm.g$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2257g> serializer() {
            return a.f10127a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2257g(String str, List<String> list, List<String> list2, long j10, String str2) {
        str.getClass();
        list.getClass();
        list2.getClass();
        str2.getClass();
        this.f10122a = str;
        this.f10123b = list;
        this.f10124c = list2;
        this.f10125d = j10;
        this.f10126e = str2;
    }
}
