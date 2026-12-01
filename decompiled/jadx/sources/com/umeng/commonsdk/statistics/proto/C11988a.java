package com.umeng.commonsdk.statistics.proto;

import com.baidu.p055ar.C2923a0;
import com.umeng.analytics.pro.AbstractC11850dg;
import com.umeng.analytics.pro.AbstractC11860dq;
import com.umeng.analytics.pro.AbstractC11861dr;
import com.umeng.analytics.pro.C11815c0;
import com.umeng.analytics.pro.C11820ce;
import com.umeng.analytics.pro.C11829cn;
import com.umeng.analytics.pro.C11835ct;
import com.umeng.analytics.pro.C11836cu;
import com.umeng.analytics.pro.C11843d0;
import com.umeng.analytics.pro.C11844da;
import com.umeng.analytics.pro.C11845db;
import com.umeng.analytics.pro.C11851dh;
import com.umeng.analytics.pro.C11853dj;
import com.umeng.analytics.pro.C11855dl;
import com.umeng.analytics.pro.C11856dm;
import com.umeng.analytics.pro.C11862ds;
import com.umeng.analytics.pro.InterfaceC11823ch;
import com.umeng.analytics.pro.InterfaceC11830co;
import com.umeng.analytics.pro.InterfaceC11858do;
import com.umeng.analytics.pro.InterfaceC11859dp;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11988a implements InterfaceC11823ch<C11988a, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: e */
    public static final Map<e, C11835ct> f68345e;

    /* JADX INFO: renamed from: f */
    private static final long f68346f = 9132678615281394583L;

    /* JADX INFO: renamed from: g */
    private static final C11855dl f68347g = new C11855dl("IdJournal");

    /* JADX INFO: renamed from: h */
    private static final C11845db f68348h = new C11845db("domain", (byte) 11, 1);

    /* JADX INFO: renamed from: i */
    private static final C11845db f68349i = new C11845db("old_id", (byte) 11, 2);

    /* JADX INFO: renamed from: j */
    private static final C11845db f68350j = new C11845db("new_id", (byte) 11, 3);

    /* JADX INFO: renamed from: k */
    private static final C11845db f68351k = new C11845db("ts", (byte) 10, 4);

    /* JADX INFO: renamed from: l */
    private static final Map<Class<? extends InterfaceC11858do>, InterfaceC11859dp> f68352l;

    /* JADX INFO: renamed from: m */
    private static final int f68353m = 0;

    /* JADX INFO: renamed from: a */
    public String f68354a;

    /* JADX INFO: renamed from: b */
    public String f68355b;

    /* JADX INFO: renamed from: c */
    public String f68356c;

    /* JADX INFO: renamed from: d */
    public long f68357d;

    /* JADX INFO: renamed from: n */
    private byte f68358n;

    /* JADX INFO: renamed from: o */
    private e[] f68359o;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a$a */
    public static class a extends AbstractC11860dq<C11988a> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11988a c11988a) throws C11829cn {
            abstractC11850dg.mo64969j();
            while (true) {
                C11845db c11845dbMo64971l = abstractC11850dg.mo64971l();
                byte b10 = c11845dbMo64971l.f67320b;
                if (b10 == 0) {
                    break;
                }
                short s10 = c11845dbMo64971l.f67321c;
                if (s10 != 1) {
                    if (s10 != 2) {
                        if (s10 != 3) {
                            if (s10 != 4) {
                                C11853dj.m65023a(abstractC11850dg, b10);
                            } else if (b10 == 10) {
                                c11988a.f68357d = abstractC11850dg.mo64983x();
                                c11988a.m65748d(true);
                            } else {
                                C11853dj.m65023a(abstractC11850dg, b10);
                            }
                        } else if (b10 == 11) {
                            c11988a.f68356c = abstractC11850dg.mo64985z();
                            c11988a.m65747c(true);
                        } else {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        }
                    } else if (b10 == 11) {
                        c11988a.f68355b = abstractC11850dg.mo64985z();
                        c11988a.m65744b(true);
                    } else {
                        C11853dj.m65023a(abstractC11850dg, b10);
                    }
                } else if (b10 == 11) {
                    c11988a.f68354a = abstractC11850dg.mo64985z();
                    c11988a.m65741a(true);
                } else {
                    C11853dj.m65023a(abstractC11850dg, b10);
                }
                abstractC11850dg.mo64972m();
            }
            abstractC11850dg.mo64970k();
            if (c11988a.m65758m()) {
                c11988a.m65759n();
            } else {
                C11815c0.m64821a("Required field 'ts' was not found in serialized data! Struct: ", this);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11988a c11988a) throws C11829cn {
            c11988a.m65759n();
            abstractC11850dg.mo64953a(C11988a.f68347g);
            if (c11988a.f68354a != null) {
                abstractC11850dg.mo64948a(C11988a.f68348h);
                abstractC11850dg.mo64954a(c11988a.f68354a);
                abstractC11850dg.mo64960c();
            }
            if (c11988a.f68355b != null && c11988a.m65752g()) {
                abstractC11850dg.mo64948a(C11988a.f68349i);
                abstractC11850dg.mo64954a(c11988a.f68355b);
                abstractC11850dg.mo64960c();
            }
            if (c11988a.f68356c != null) {
                abstractC11850dg.mo64948a(C11988a.f68350j);
                abstractC11850dg.mo64954a(c11988a.f68356c);
                abstractC11850dg.mo64960c();
            }
            abstractC11850dg.mo64948a(C11988a.f68351k);
            abstractC11850dg.mo64947a(c11988a.f68357d);
            abstractC11850dg.mo64960c();
            abstractC11850dg.mo64962d();
            abstractC11850dg.mo64959b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a$b */
    public static class b implements InterfaceC11859dp {
        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo64783b() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a$c */
    public static class c extends AbstractC11861dr<C11988a> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11988a c11988a) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            c11856dm.mo64954a(c11988a.f68354a);
            c11856dm.mo64954a(c11988a.f68356c);
            c11856dm.mo64947a(c11988a.f68357d);
            BitSet bitSet = new BitSet();
            if (c11988a.m65752g()) {
                bitSet.set(0);
            }
            c11856dm.m65027a(bitSet, 1);
            if (c11988a.m65752g()) {
                c11856dm.mo64954a(c11988a.f68355b);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11988a c11988a) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            c11988a.f68354a = c11856dm.mo64985z();
            c11988a.m65741a(true);
            c11988a.f68356c = c11856dm.mo64985z();
            c11988a.m65747c(true);
            c11988a.f68357d = c11856dm.mo64983x();
            c11988a.m65748d(true);
            if (c11856dm.m65028b(1).get(0)) {
                c11988a.f68355b = c11856dm.mo64985z();
                c11988a.m65744b(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a$d */
    public static class d implements InterfaceC11859dp {
        private d() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c mo64783b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        f68352l = map;
        map.put(AbstractC11860dq.class, new b());
        map.put(AbstractC11861dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.DOMAIN, new C11835ct("domain", (byte) 1, new C11836cu((byte) 11)));
        enumMap.put(e.OLD_ID, new C11835ct("old_id", (byte) 2, new C11836cu((byte) 11)));
        enumMap.put(e.NEW_ID, new C11835ct("new_id", (byte) 1, new C11836cu((byte) 11)));
        enumMap.put(e.TS, new C11835ct("ts", (byte) 1, new C11836cu((byte) 10)));
        Map<e, C11835ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f68345e = mapUnmodifiableMap;
        C11835ct.m64935a(C11988a.class, mapUnmodifiableMap);
    }

    public C11988a(C11988a c11988a) {
        this.f68358n = (byte) 0;
        this.f68359o = new e[]{e.OLD_ID};
        this.f68358n = c11988a.f68358n;
        if (c11988a.m65749d()) {
            this.f68354a = c11988a.f68354a;
        }
        if (c11988a.m65752g()) {
            this.f68355b = c11988a.f68355b;
        }
        if (c11988a.m65755j()) {
            this.f68356c = c11988a.f68356c;
        }
        this.f68357d = c11988a.f68357d;
    }

    /* JADX INFO: renamed from: a */
    private void m65730a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f68358n = (byte) 0;
            read(new C11844da(new C11862ds(objectInputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m65744b(boolean z10) {
        if (z10) {
            return;
        }
        this.f68355b = null;
    }

    /* JADX INFO: renamed from: c */
    public void m65747c(boolean z10) {
        if (z10) {
            return;
        }
        this.f68356c = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void clear() {
        this.f68354a = null;
        this.f68355b = null;
        this.f68356c = null;
        m65748d(false);
        this.f68357d = 0L;
    }

    /* JADX INFO: renamed from: d */
    public void m65748d(boolean z10) {
        this.f68358n = C11820ce.m64841a(this.f68358n, 0, z10);
    }

    /* JADX INFO: renamed from: e */
    public String m65750e() {
        return this.f68355b;
    }

    /* JADX INFO: renamed from: f */
    public void m65751f() {
        this.f68355b = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m65752g() {
        return this.f68355b != null;
    }

    /* JADX INFO: renamed from: h */
    public String m65753h() {
        return this.f68356c;
    }

    /* JADX INFO: renamed from: i */
    public void m65754i() {
        this.f68356c = null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m65755j() {
        return this.f68356c != null;
    }

    /* JADX INFO: renamed from: k */
    public long m65756k() {
        return this.f68357d;
    }

    /* JADX INFO: renamed from: l */
    public void m65757l() {
        this.f68358n = C11820ce.m64853b(this.f68358n, 0);
    }

    /* JADX INFO: renamed from: m */
    public boolean m65758m() {
        return C11820ce.m64849a(this.f68358n, 0);
    }

    /* JADX INFO: renamed from: n */
    public void m65759n() throws C11829cn {
        if (this.f68354a == null) {
            throw new C11851dh("Required field 'domain' was not present! Struct: " + toString());
        }
        if (this.f68356c != null) {
            return;
        }
        throw new C11851dh("Required field 'new_id' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void read(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68352l.get(abstractC11850dg.mo65019D()).mo64783b().mo64781b(abstractC11850dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IdJournal(domain:");
        String str = this.f68354a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        if (m65752g()) {
            sb2.append(", ");
            sb2.append("old_id:");
            String str2 = this.f68355b;
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append(str2);
            }
        }
        sb2.append(", ");
        sb2.append("new_id:");
        String str3 = this.f68356c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("ts:");
        sb2.append(this.f68357d);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void write(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68352l.get(abstractC11850dg.mo65019D()).mo64783b().mo64779a(abstractC11850dg, this);
    }

    /* JADX INFO: renamed from: b */
    public C11988a m65742b(String str) {
        this.f68355b = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C11988a m65745c(String str) {
        this.f68356c = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m65743b() {
        return this.f68354a;
    }

    /* JADX INFO: renamed from: c */
    public void m65746c() {
        this.f68354a = null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m65749d() {
        return this.f68354a != null;
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.a$e */
    public enum e implements InterfaceC11830co {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");


        /* JADX INFO: renamed from: e */
        private static final Map<String, e> f68364e = new HashMap();

        /* JADX INFO: renamed from: f */
        private final short f68366f;

        /* JADX INFO: renamed from: g */
        private final String f68367g;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f68364e.put(eVar.mo64791b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f68366f = s10;
            this.f68367g = str;
        }

        /* JADX INFO: renamed from: a */
        public static e m65766a(int i10) {
            if (i10 == 1) {
                return DOMAIN;
            }
            if (i10 == 2) {
                return OLD_ID;
            }
            if (i10 == 3) {
                return NEW_ID;
            }
            if (i10 != 4) {
                return null;
            }
            return TS;
        }

        /* JADX INFO: renamed from: b */
        public static e m65768b(int i10) {
            e eVarM65766a = m65766a(i10);
            if (eVarM65766a != null) {
                return eVarM65766a;
            }
            C11843d0.m64994a("Field ", i10, " doesn't exist!");
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: b */
        public String mo64791b() {
            return this.f68367g;
        }

        /* JADX INFO: renamed from: a */
        public static e m65767a(String str) {
            return f68364e.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: a */
        public short mo64790a() {
            return this.f68366f;
        }
    }

    /* JADX INFO: renamed from: a */
    public C11988a m65740a(String str) {
        this.f68354a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m65741a(boolean z10) {
        if (z10) {
            return;
        }
        this.f68354a = null;
    }

    /* JADX INFO: renamed from: a */
    public C11988a m65739a(long j10) {
        this.f68357d = j10;
        m65748d(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i10) {
        return e.m65766a(i10);
    }

    /* JADX INFO: renamed from: a */
    private void m65731a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C11844da(new C11862ds(objectOutputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11988a deepCopy() {
        return new C11988a(this);
    }

    public C11988a(String str, String str2, long j10) {
        this();
        this.f68354a = str;
        this.f68356c = str2;
        this.f68357d = j10;
        m65748d(true);
    }

    public C11988a() {
        this.f68358n = (byte) 0;
        this.f68359o = new e[]{e.OLD_ID};
    }
}
