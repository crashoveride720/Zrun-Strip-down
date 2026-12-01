package p345g4;

import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p026b4.C1516c;
import p416jg.C14895r;
import p472m3.C15876i0;
import p472m3.InterfaceC15891q;
import p567q2.C17555d0;
import p567q2.C17593z;
import p631t2.C18615i0;

/* JADX INFO: renamed from: g4.q */
/* JADX INFO: loaded from: classes.dex */
public final class C13843q {

    /* JADX INFO: renamed from: d */
    public static final C14895r f76976d = C14895r.m77309d(':');

    /* JADX INFO: renamed from: e */
    public static final C14895r f76977e = C14895r.m77309d('*');

    /* JADX INFO: renamed from: a */
    public final List<a> f76978a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f76979b = 0;

    /* JADX INFO: renamed from: c */
    public int f76980c;

    /* JADX INFO: renamed from: g4.q$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f76981a;

        /* JADX INFO: renamed from: b */
        public final long f76982b;

        /* JADX INFO: renamed from: c */
        public final int f76983c;

        public a(int i10, long j10, int i11) {
            this.f76981a = i10;
            this.f76982b = j10;
            this.f76983c = i11;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m73519b(String str) throws C17555d0 {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw C17555d0.m85644a("Invalid SEF name", null);
        }
    }

    /* JADX INFO: renamed from: f */
    public static C1516c m73520f(C18615i0 c18615i0, int i10) throws C17555d0 {
        ArrayList arrayList = new ArrayList();
        List<String> listM77311f = f76977e.m77311f(c18615i0.m90093I(i10));
        for (int i11 = 0; i11 < listM77311f.size(); i11++) {
            List<String> listM77311f2 = f76976d.m77311f(listM77311f.get(i11));
            if (listM77311f2.size() != 3) {
                throw C17555d0.m85644a(null, null);
            }
            try {
                arrayList.add(new C1516c.a(Long.parseLong(listM77311f2.get(0)), Long.parseLong(listM77311f2.get(1)), 1 << (Integer.parseInt(listM77311f2.get(2)) - 1)));
            } catch (NumberFormatException e10) {
                throw C17555d0.m85644a(null, e10);
            }
        }
        return new C1516c(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final void m73521a(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        C18615i0 c18615i0 = new C18615i0(8);
        interfaceC15891q.readFully(c18615i0.m90119f(), 0, 8);
        this.f76980c = c18615i0.m90136y() + 8;
        if (c18615i0.m90132u() != 1397048916) {
            c15876i0.f84255a = 0L;
        } else {
            c15876i0.f84255a = interfaceC15891q.getPosition() - ((long) (this.f76980c - 12));
            this.f76979b = 2;
        }
    }

    /* JADX INFO: renamed from: c */
    public int m73522c(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0, List<C17593z.a> list) throws IOException {
        int i10 = this.f76979b;
        long j10 = 0;
        if (i10 == 0) {
            long length = interfaceC15891q.getLength();
            if (length != -1 && length >= 8) {
                j10 = length - 8;
            }
            c15876i0.f84255a = j10;
            this.f76979b = 1;
        } else if (i10 == 1) {
            m73521a(interfaceC15891q, c15876i0);
        } else if (i10 == 2) {
            m73523d(interfaceC15891q, c15876i0);
        } else {
            if (i10 != 3) {
                C11759a0.m64510a();
                return 0;
            }
            m73524e(interfaceC15891q, list);
            c15876i0.f84255a = 0L;
        }
        return 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m73523d(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        long length = interfaceC15891q.getLength();
        int i10 = this.f76980c - 20;
        C18615i0 c18615i0 = new C18615i0(i10);
        interfaceC15891q.readFully(c18615i0.m90119f(), 0, i10);
        for (int i11 = 0; i11 < i10 / 12; i11++) {
            c18615i0.m90114b0(2);
            short sM90085A = c18615i0.m90085A();
            if (sM90085A == 2192 || sM90085A == 2816 || sM90085A == 2817 || sM90085A == 2819 || sM90085A == 2820) {
                this.f76978a.add(new a(sM90085A, (length - ((long) this.f76980c)) - ((long) c18615i0.m90136y()), c18615i0.m90136y()));
            } else {
                c18615i0.m90114b0(8);
            }
        }
        if (this.f76978a.isEmpty()) {
            c15876i0.f84255a = 0L;
        } else {
            this.f76979b = 3;
            c15876i0.f84255a = this.f76978a.get(0).f76982b;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m73524e(InterfaceC15891q interfaceC15891q, List<C17593z.a> list) throws IOException {
        long position = interfaceC15891q.getPosition();
        int length = (int) ((interfaceC15891q.getLength() - interfaceC15891q.getPosition()) - ((long) this.f76980c));
        C18615i0 c18615i0 = new C18615i0(length);
        interfaceC15891q.readFully(c18615i0.m90119f(), 0, length);
        for (int i10 = 0; i10 < this.f76978a.size(); i10++) {
            a aVar = this.f76978a.get(i10);
            c18615i0.m90112a0((int) (aVar.f76982b - position));
            c18615i0.m90114b0(4);
            int iM90136y = c18615i0.m90136y();
            int iM73519b = m73519b(c18615i0.m90093I(iM90136y));
            int i11 = aVar.f76983c - (iM90136y + 8);
            if (iM73519b == 2192) {
                list.add(m73520f(c18615i0, i11));
            } else if (iM73519b != 2816 && iM73519b != 2817 && iM73519b != 2819 && iM73519b != 2820) {
                C11759a0.m64510a();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m73525g() {
        this.f76978a.clear();
        this.f76979b = 0;
    }
}
