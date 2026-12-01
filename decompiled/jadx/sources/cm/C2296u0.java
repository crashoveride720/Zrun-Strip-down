package cm;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: renamed from: cm.u0 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j
public final class C2296u0 {
    public static final b Companion = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f10338a;

    /* JADX INFO: renamed from: b */
    public final String f10339b;

    /* JADX INFO: renamed from: c */
    public final String f10340c;

    /* JADX INFO: renamed from: d */
    public final String f10341d;

    public /* synthetic */ C2296u0(int i10, String str, String str2, String str3, String str4, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.f10338a = "";
        } else {
            this.f10338a = str;
        }
        if ((i10 & 2) == 0) {
            this.f10339b = "";
        } else {
            this.f10339b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f10340c = "";
        } else {
            this.f10340c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f10341d = "";
        } else {
            this.f10341d = str4;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ void m9594d(C2296u0 c2296u0, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(c2296u0.f10338a, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, c2296u0.f10338a);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || !C15526s.m79938b(c2296u0.f10339b, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 1, c2296u0.f10339b);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(c2296u0.f10340c, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, c2296u0.f10340c);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 3) && C15526s.m79938b(c2296u0.f10341d, "")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 3, c2296u0.f10341d);
    }

    /* JADX INFO: renamed from: a */
    public final String m9595a() {
        return this.f10338a;
    }

    /* JADX INFO: renamed from: b */
    public final String m9596b() {
        return this.f10339b;
    }

    /* JADX INFO: renamed from: c */
    public final String m9597c() {
        return this.f10341d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2296u0)) {
            return false;
        }
        C2296u0 c2296u0 = (C2296u0) obj;
        return C15526s.m79938b(this.f10338a, c2296u0.f10338a) && C15526s.m79938b(this.f10339b, c2296u0.f10339b) && C15526s.m79938b(this.f10340c, c2296u0.f10340c) && C15526s.m79938b(this.f10341d, c2296u0.f10341d);
    }

    public int hashCode() {
        return (((((this.f10338a.hashCode() * 31) + this.f10339b.hashCode()) * 31) + this.f10340c.hashCode()) * 31) + this.f10341d.hashCode();
    }

    public String toString() {
        return "OTAConfigModelItem(curSerial=" + this.f10338a + ", newSerial=" + this.f10339b + ", updateMode=" + this.f10340c + ", version=" + this.f10341d + ")";
    }

    /* JADX INFO: renamed from: cm.u0$b */
    public static final class b {
        public b() {
        }

        public final InterfaceC14675b<C2296u0> serializer() {
            return a.f10342a;
        }

        public /* synthetic */ b(C15509j c15509j) {
            this();
        }
    }

    public C2296u0() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C15509j) null);
    }

    public C2296u0(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f10338a = str;
        this.f10339b = str2;
        this.f10340c = str3;
        this.f10341d = str4;
    }

    public /* synthetic */ C2296u0(String str, String str2, String str3, String str4, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
    }
}
