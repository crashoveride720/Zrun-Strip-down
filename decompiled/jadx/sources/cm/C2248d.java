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

/* JADX INFO: renamed from: cm.d */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2248d {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f10074a;

    /* JADX INFO: renamed from: b */
    public final String f10075b;

    /* JADX INFO: renamed from: c */
    public final String f10076c;

    /* JADX INFO: renamed from: d */
    public final String f10077d;

    /* JADX INFO: renamed from: cm.d$a */
    public static final /* synthetic */ class a implements InterfaceC16308m0<C2248d> {

        /* JADX INFO: renamed from: a */
        public static final a f10078a;
        private static final InterfaceC15559f descriptor;

        static {
            a aVar = new a();
            f10078a = aVar;
            C16285h2 c16285h2 = new C16285h2("com.zijun.zrun.model.AlarmDataItem", aVar, 4);
            c16285h2.m82291n(MessageBundle.TITLE_ENTRY, true);
            c16285h2.m82291n("time", true);
            c16285h2.m82291n("type", true);
            c16285h2.m82291n("alarmMsg", true);
            descriptor = c16285h2;
        }

        @Override // p399ip.InterfaceC14674a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2248d deserialize(InterfaceC15834e interfaceC15834e) {
            String strMo80888H;
            String strMo80888H2;
            String str;
            String str2;
            int i10;
            interfaceC15834e.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(interfaceC15559f);
            if (interfaceC15832cMo80893c.mo80902o()) {
                strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                String strMo80888H3 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                String strMo80888H4 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                strMo80888H2 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                str = strMo80888H4;
                str2 = strMo80888H3;
                i10 = 15;
            } else {
                strMo80888H = null;
                String strMo80888H5 = null;
                String strMo80888H6 = null;
                String strMo80888H7 = null;
                boolean z10 = true;
                int i11 = 0;
                while (z10) {
                    int iMo80945g = interfaceC15832cMo80893c.mo80945g(interfaceC15559f);
                    if (iMo80945g == -1) {
                        z10 = false;
                    } else if (iMo80945g == 0) {
                        strMo80888H = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 0);
                        i11 |= 1;
                    } else if (iMo80945g == 1) {
                        strMo80888H7 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 1);
                        i11 |= 2;
                    } else if (iMo80945g == 2) {
                        strMo80888H6 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 2);
                        i11 |= 4;
                    } else {
                        if (iMo80945g != 3) {
                            C14528d0.m75867a(iMo80945g);
                            return null;
                        }
                        strMo80888H5 = interfaceC15832cMo80893c.mo80888H(interfaceC15559f, 3);
                        i11 |= 8;
                    }
                }
                strMo80888H2 = strMo80888H5;
                str = strMo80888H6;
                str2 = strMo80888H7;
                i10 = i11;
            }
            String str3 = strMo80888H;
            interfaceC15832cMo80893c.mo80892a(interfaceC15559f);
            return new C2248d(i10, str3, str2, str, strMo80888H2, (C16340s2) null);
        }

        @Override // p399ip.InterfaceC14685l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC15835f interfaceC15835f, C2248d c2248d) {
            interfaceC15835f.getClass();
            c2248d.getClass();
            InterfaceC15559f interfaceC15559f = descriptor;
            InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(interfaceC15559f);
            C2248d.m9386c(c2248d, interfaceC15833dMo80921c, interfaceC15559f);
            interfaceC15833dMo80921c.mo80920a(interfaceC15559f);
        }

        @Override // mp.InterfaceC16308m0
        public final InterfaceC14675b<?>[] childSerializers() {
            C16360x2 c16360x2 = C16360x2.f85588a;
            return new InterfaceC14675b[]{c16360x2, c16360x2, c16360x2, c16360x2};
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

    public /* synthetic */ C2248d(int i10, String str, String str2, String str3, String str4, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.f10074a = "";
        } else {
            this.f10074a = str;
        }
        if ((i10 & 2) == 0) {
            this.f10075b = "";
        } else {
            this.f10075b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f10076c = "one";
        } else {
            this.f10076c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f10077d = "";
        } else {
            this.f10077d = str4;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ void m9386c(C2248d c2248d, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(c2248d.f10074a, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c2248d.f10074a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(c2248d.f10075b, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, c2248d.f10075b);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(c2248d.f10076c, "one")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, c2248d.f10076c);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && C15526s.m79938b(c2248d.f10077d, "")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 3, c2248d.f10077d);
    }

    /* JADX INFO: renamed from: a */
    public final String m9387a() {
        return this.f10075b;
    }

    /* JADX INFO: renamed from: b */
    public final String m9388b() {
        return this.f10076c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2248d)) {
            return false;
        }
        C2248d c2248d = (C2248d) obj;
        return C15526s.m79938b(this.f10074a, c2248d.f10074a) && C15526s.m79938b(this.f10075b, c2248d.f10075b) && C15526s.m79938b(this.f10076c, c2248d.f10076c) && C15526s.m79938b(this.f10077d, c2248d.f10077d);
    }

    public int hashCode() {
        return (((((this.f10074a.hashCode() * 31) + this.f10075b.hashCode()) * 31) + this.f10076c.hashCode()) * 31) + this.f10077d.hashCode();
    }

    public String toString() {
        return "AlarmDataItem(title=" + this.f10074a + ", time=" + this.f10075b + ", type=" + this.f10076c + ", alarmMsg=" + this.f10077d + ")";
    }

    /* JADX INFO: renamed from: cm.d$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2248d> serializer() {
            return a.f10078a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2248d() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C15509j) null);
    }

    public C2248d(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f10074a = str;
        this.f10075b = str2;
        this.f10076c = str3;
        this.f10077d = str4;
    }

    public /* synthetic */ C2248d(String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "one" : str3, (i10 & 8) != 0 ? "" : str4);
    }
}
