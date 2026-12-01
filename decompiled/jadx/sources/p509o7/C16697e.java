package p509o7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: o7.e */
/* JADX INFO: loaded from: classes.dex */
public class C16697e {

    /* JADX INFO: renamed from: c */
    public static final C16697e f86670c = new C16697e("COMPOSITION");

    /* JADX INFO: renamed from: a */
    public final List<String> f86671a;

    /* JADX INFO: renamed from: b */
    public InterfaceC16698f f86672b;

    public C16697e(C16697e c16697e) {
        this.f86671a = new ArrayList(c16697e.f86671a);
        this.f86672b = c16697e.f86672b;
    }

    /* JADX INFO: renamed from: a */
    public C16697e m83560a(String str) {
        C16697e c16697e = new C16697e(this);
        c16697e.f86671a.add(str);
        return c16697e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m83561b() {
        List<String> list = this.f86671a;
        return list.get(list.size() - 1).equals("**");
    }

    /* JADX INFO: renamed from: c */
    public boolean m83562c(String str, int i10) {
        if (i10 >= this.f86671a.size()) {
            return false;
        }
        boolean z10 = i10 == this.f86671a.size() - 1;
        String str2 = this.f86671a.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.f86671a.size() + (-2) && m83561b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z10 && this.f86671a.get(i10 + 1).equals(str)) {
            return i10 == this.f86671a.size() + (-2) || (i10 == this.f86671a.size() + (-3) && m83561b());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.f86671a.size() - 1) {
            return false;
        }
        return this.f86671a.get(i11).equals(str);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC16698f m83563d() {
        return this.f86672b;
    }

    /* JADX INFO: renamed from: e */
    public int m83564e(String str, int i10) {
        if (m83565f(str)) {
            return 0;
        }
        if (this.f86671a.get(i10).equals("**")) {
            return (i10 != this.f86671a.size() - 1 && this.f86671a.get(i10 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C16697e c16697e = (C16697e) obj;
            if (!this.f86671a.equals(c16697e.f86671a)) {
                return false;
            }
            InterfaceC16698f interfaceC16698f = this.f86672b;
            InterfaceC16698f interfaceC16698f2 = c16697e.f86672b;
            if (interfaceC16698f != null) {
                return interfaceC16698f.equals(interfaceC16698f2);
            }
            if (interfaceC16698f2 == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m83565f(String str) {
        return "__container".equals(str);
    }

    /* JADX INFO: renamed from: g */
    public boolean m83566g(String str, int i10) {
        if (m83565f(str)) {
            return true;
        }
        if (i10 >= this.f86671a.size()) {
            return false;
        }
        return this.f86671a.get(i10).equals(str) || this.f86671a.get(i10).equals("**") || this.f86671a.get(i10).equals("*");
    }

    /* JADX INFO: renamed from: h */
    public boolean m83567h(String str, int i10) {
        return "__container".equals(str) || i10 < this.f86671a.size() - 1 || this.f86671a.get(i10).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f86671a.hashCode() * 31;
        InterfaceC16698f interfaceC16698f = this.f86672b;
        return iHashCode + (interfaceC16698f != null ? interfaceC16698f.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public C16697e m83568i(InterfaceC16698f interfaceC16698f) {
        C16697e c16697e = new C16697e(this);
        c16697e.f86672b = interfaceC16698f;
        return c16697e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.f86671a);
        sb2.append(",resolved=");
        sb2.append(this.f86672b != null);
        sb2.append('}');
        return sb2.toString();
    }

    public C16697e(String... strArr) {
        this.f86671a = Arrays.asList(strArr);
    }
}
