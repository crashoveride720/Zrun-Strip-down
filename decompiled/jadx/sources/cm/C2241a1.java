package cm;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16285h2;
import mp.C16340s2;
import mp.C16360x2;
import mp.InterfaceC16308m0;
import org.bouncycastle.i18n.MessageBundle;
import p389i8.C14528d0;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: cm.a1 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2241a1 {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f10017a;

    /* JADX INFO: renamed from: b */
    public final String f10018b;

    /* JADX INFO: renamed from: c */
    public final String f10019c;

    /* JADX INFO: renamed from: d */
    public final String f10020d;

    /* JADX INFO: renamed from: e */
    public final String f10021e;

    /* JADX INFO: renamed from: f */
    public final String f10022f;

    /* JADX INFO: renamed from: cm.a1$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C2241a1> {

        /* JADX INFO: renamed from: a */
        public static final a f10023a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f10023a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.ScheduleDataItem", aVar, 6);
            c16285h2.m82291n(MessageBundle.TITLE_ENTRY, true);
            c16285h2.m82291n("date", true);
            c16285h2.m82291n("time", true);
            c16285h2.m82291n("repeat", true);
            c16285h2.m82291n("repeat_type", true);
            c16285h2.m82291n("next_time", true);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2241a1 deserialize(InterfaceC15834e interfaceC15834e) {
            String strMo80888H;
            String strMo80888H2;
            String str;
            String str2;
            String str3;
            String str4;
            int i10;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            if (interfaceC15832cMo80893c.mo80902o()) {
                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                String strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                String strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
                str = strMo80888H5;
                str2 = strMo80888H6;
                str3 = strMo80888H4;
                str4 = strMo80888H3;
                i10 = 63;
            } else {
                strMo80888H = null;
                String strMo80888H7 = null;
                String strMo80888H8 = null;
                String strMo80888H9 = null;
                String strMo80888H10 = null;
                String strMo80888H11 = null;
                boolean z10 = true;
                int i11 = 0;
                while (z10) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    switch (iMo80945g) {
                        case -1:
                            z10 = false;
                            break;
                        case 0:
                            strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                            i11 |= 1;
                            break;
                        case 1:
                            strMo80888H11 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                            i11 |= 2;
                            break;
                        case 2:
                            strMo80888H10 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                            i11 |= 4;
                            break;
                        case 3:
                            strMo80888H8 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                            i11 |= 8;
                            break;
                        case 4:
                            strMo80888H9 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 4);
                            i11 |= 16;
                            break;
                        case 5:
                            strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 5);
                            i11 |= 32;
                            break;
                        default:
                            C14528d0.m75867a(iMo80945g);
                            return null;
                    }
                }
                strMo80888H2 = strMo80888H7;
                str = strMo80888H8;
                str2 = strMo80888H9;
                str3 = strMo80888H10;
                str4 = strMo80888H11;
                i10 = i11;
            }
            String str5 = strMo80888H;
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2241a1(i10, str5, str4, str3, str, str2, strMo80888H2, (C16340s2) null);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2241a1 c2241a1) {
            interfaceC15835f.getClass();
            c2241a1.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2241a1.m9361c(c2241a1, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }

        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b<?>[] childSerializers() {
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, c16360x2, c16360x2, c16360x2};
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

    public /* synthetic */ C2241a1(int i10, String str, String str2, String str3, String str4, String str5, String str6, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.f10017a = "";
        } else {
            this.f10017a = str;
        }
        if ((i10 & 2) == 0) {
            this.f10018b = "";
        } else {
            this.f10018b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f10019c = "";
        } else {
            this.f10019c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f10020d = "0";
        } else {
            this.f10020d = str4;
        }
        if ((i10 & 16) == 0) {
            this.f10021e = "";
        } else {
            this.f10021e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f10022f = "";
        } else {
            this.f10022f = str6;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m9361c(C2241a1 c2241a1, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(c2241a1.f10017a, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c2241a1.f10017a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(c2241a1.f10018b, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, c2241a1.f10018b);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(c2241a1.f10019c, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, c2241a1.f10019c);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || !C15526s.m79938b(c2241a1.f10020d, "0")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 3, c2241a1.f10020d);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || !C15526s.m79938b(c2241a1.f10021e, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 4, c2241a1.f10021e);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 5) && C15526s.m79938b(c2241a1.f10022f, "")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 5, c2241a1.f10022f);
    }

    /* JADX INFO: renamed from: a */
    public final String m9362a() {
        return this.f10022f;
    }

    /* JADX INFO: renamed from: b */
    public final String m9363b() {
        return this.f10017a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2241a1)) {
            return false;
        }
        C2241a1 c2241a1 = (C2241a1) obj;
        return C15526s.m79938b(this.f10017a, c2241a1.f10017a) && C15526s.m79938b(this.f10018b, c2241a1.f10018b) && C15526s.m79938b(this.f10019c, c2241a1.f10019c) && C15526s.m79938b(this.f10020d, c2241a1.f10020d) && C15526s.m79938b(this.f10021e, c2241a1.f10021e) && C15526s.m79938b(this.f10022f, c2241a1.f10022f);
    }

    public int hashCode() {
        return (((((((((this.f10017a.hashCode() * 31) + this.f10018b.hashCode()) * 31) + this.f10019c.hashCode()) * 31) + this.f10020d.hashCode()) * 31) + this.f10021e.hashCode()) * 31) + this.f10022f.hashCode();
    }

    public String toString() {
        return "ScheduleDataItem(title=" + this.f10017a + ", date=" + this.f10018b + ", time=" + this.f10019c + ", repeat=" + this.f10020d + ", repeat_type=" + this.f10021e + ", next_time=" + this.f10022f + ")";
    }

    /* JADX INFO: renamed from: cm.a1$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2241a1> serializer() {
            return a.f10023a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2241a1() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 63, (C15509j) null);
    }

    public C2241a1(String str, String str2, String str3, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.f10017a = str;
        this.f10018b = str2;
        this.f10019c = str3;
        this.f10020d = str4;
        this.f10021e = str5;
        this.f10022f = str6;
    }

    public /* synthetic */ C2241a1(String str, String str2, String str3, String str4, String str5, String str6, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "0" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? "" : str6);
    }
}
