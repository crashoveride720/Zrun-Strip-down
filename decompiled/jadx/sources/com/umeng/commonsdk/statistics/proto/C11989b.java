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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b */
/* JADX INFO: loaded from: classes3.dex */
public class C11989b implements InterfaceC11823ch<C11989b, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final Map<e, C11835ct> f68368d;

    /* JADX INFO: renamed from: e */
    private static final long f68369e = -6496538196005191531L;

    /* JADX INFO: renamed from: f */
    private static final C11855dl f68370f = new C11855dl("IdSnapshot");

    /* JADX INFO: renamed from: g */
    private static final C11845db f68371g = new C11845db("identity", (byte) 11, 1);

    /* JADX INFO: renamed from: h */
    private static final C11845db f68372h = new C11845db("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i */
    private static final C11845db f68373i = new C11845db("version", (byte) 8, 3);

    /* JADX INFO: renamed from: j */
    private static final Map<Class<? extends InterfaceC11858do>, InterfaceC11859dp> f68374j;

    /* JADX INFO: renamed from: k */
    private static final int f68375k = 0;

    /* JADX INFO: renamed from: l */
    private static final int f68376l = 1;

    /* JADX INFO: renamed from: a */
    public String f68377a;

    /* JADX INFO: renamed from: b */
    public long f68378b;

    /* JADX INFO: renamed from: c */
    public int f68379c;

    /* JADX INFO: renamed from: m */
    private byte f68380m;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b$a */
    public static class a extends AbstractC11860dq<C11989b> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11989b c11989b) throws C11829cn {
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
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else if (b10 == 8) {
                            c11989b.f68379c = abstractC11850dg.mo64982w();
                            c11989b.m65784c(true);
                        } else {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        }
                    } else if (b10 == 10) {
                        c11989b.f68378b = abstractC11850dg.mo64983x();
                        c11989b.m65782b(true);
                    } else {
                        C11853dj.m65023a(abstractC11850dg, b10);
                    }
                } else if (b10 == 11) {
                    c11989b.f68377a = abstractC11850dg.mo64985z();
                    c11989b.m65779a(true);
                } else {
                    C11853dj.m65023a(abstractC11850dg, b10);
                }
                abstractC11850dg.mo64972m();
            }
            abstractC11850dg.mo64970k();
            if (!c11989b.m65788g()) {
                C11815c0.m64821a("Required field 'ts' was not found in serialized data! Struct: ", this);
            } else if (c11989b.m65791j()) {
                c11989b.m65792k();
            } else {
                C11815c0.m64821a("Required field 'version' was not found in serialized data! Struct: ", this);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11989b c11989b) throws C11829cn {
            c11989b.m65792k();
            abstractC11850dg.mo64953a(C11989b.f68370f);
            if (c11989b.f68377a != null) {
                abstractC11850dg.mo64948a(C11989b.f68371g);
                abstractC11850dg.mo64954a(c11989b.f68377a);
                abstractC11850dg.mo64960c();
            }
            abstractC11850dg.mo64948a(C11989b.f68372h);
            abstractC11850dg.mo64947a(c11989b.f68378b);
            abstractC11850dg.mo64960c();
            abstractC11850dg.mo64948a(C11989b.f68373i);
            abstractC11850dg.mo64946a(c11989b.f68379c);
            abstractC11850dg.mo64960c();
            abstractC11850dg.mo64962d();
            abstractC11850dg.mo64959b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b$b */
    public static class b implements InterfaceC11859dp {
        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo64783b() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b$c */
    public static class c extends AbstractC11861dr<C11989b> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11989b c11989b) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            c11856dm.mo64954a(c11989b.f68377a);
            c11856dm.mo64947a(c11989b.f68378b);
            c11856dm.mo64946a(c11989b.f68379c);
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11989b c11989b) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            c11989b.f68377a = c11856dm.mo64985z();
            c11989b.m65779a(true);
            c11989b.f68378b = c11856dm.mo64983x();
            c11989b.m65782b(true);
            c11989b.f68379c = c11856dm.mo64982w();
            c11989b.m65784c(true);
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b$d */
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
        f68374j = map;
        map.put(AbstractC11860dq.class, new b());
        map.put(AbstractC11861dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.IDENTITY, new C11835ct("identity", (byte) 1, new C11836cu((byte) 11)));
        enumMap.put(e.TS, new C11835ct("ts", (byte) 1, new C11836cu((byte) 10)));
        enumMap.put(e.VERSION, new C11835ct("version", (byte) 1, new C11836cu((byte) 8)));
        Map<e, C11835ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f68368d = mapUnmodifiableMap;
        C11835ct.m64935a(C11989b.class, mapUnmodifiableMap);
    }

    public C11989b(C11989b c11989b) {
        this.f68380m = (byte) 0;
        this.f68380m = c11989b.f68380m;
        if (c11989b.m65785d()) {
            this.f68377a = c11989b.f68377a;
        }
        this.f68378b = c11989b.f68378b;
        this.f68379c = c11989b.f68379c;
    }

    /* JADX INFO: renamed from: a */
    private void m65769a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f68380m = (byte) 0;
            read(new C11844da(new C11862ds(objectInputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m65782b(boolean z10) {
        this.f68380m = C11820ce.m64841a(this.f68380m, 0, z10);
    }

    /* JADX INFO: renamed from: c */
    public void m65784c(boolean z10) {
        this.f68380m = C11820ce.m64841a(this.f68380m, 1, z10);
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void clear() {
        this.f68377a = null;
        m65782b(false);
        this.f68378b = 0L;
        m65784c(false);
        this.f68379c = 0;
    }

    /* JADX INFO: renamed from: d */
    public boolean m65785d() {
        return this.f68377a != null;
    }

    /* JADX INFO: renamed from: e */
    public long m65786e() {
        return this.f68378b;
    }

    /* JADX INFO: renamed from: f */
    public void m65787f() {
        this.f68380m = C11820ce.m64853b(this.f68380m, 0);
    }

    /* JADX INFO: renamed from: g */
    public boolean m65788g() {
        return C11820ce.m64849a(this.f68380m, 0);
    }

    /* JADX INFO: renamed from: h */
    public int m65789h() {
        return this.f68379c;
    }

    /* JADX INFO: renamed from: i */
    public void m65790i() {
        this.f68380m = C11820ce.m64853b(this.f68380m, 1);
    }

    /* JADX INFO: renamed from: j */
    public boolean m65791j() {
        return C11820ce.m64849a(this.f68380m, 1);
    }

    /* JADX INFO: renamed from: k */
    public void m65792k() throws C11829cn {
        if (this.f68377a != null) {
            return;
        }
        throw new C11851dh("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void read(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68374j.get(abstractC11850dg.mo65019D()).mo64783b().mo64781b(abstractC11850dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IdSnapshot(identity:");
        String str = this.f68377a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(", ");
        sb2.append("ts:");
        sb2.append(this.f68378b);
        sb2.append(", ");
        sb2.append("version:");
        sb2.append(this.f68379c);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void write(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68374j.get(abstractC11850dg.mo65019D()).mo64783b().mo64779a(abstractC11850dg, this);
    }

    /* JADX INFO: renamed from: b */
    public String m65781b() {
        return this.f68377a;
    }

    /* JADX INFO: renamed from: c */
    public void m65783c() {
        this.f68377a = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i10) {
        return e.m65799a(i10);
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.b$e */
    public enum e implements InterfaceC11830co {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");


        /* JADX INFO: renamed from: d */
        private static final Map<String, e> f68384d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f68386e;

        /* JADX INFO: renamed from: f */
        private final String f68387f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f68384d.put(eVar.mo64791b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f68386e = s10;
            this.f68387f = str;
        }

        /* JADX INFO: renamed from: a */
        public static e m65799a(int i10) {
            if (i10 == 1) {
                return IDENTITY;
            }
            if (i10 == 2) {
                return TS;
            }
            if (i10 != 3) {
                return null;
            }
            return VERSION;
        }

        /* JADX INFO: renamed from: b */
        public static e m65801b(int i10) {
            e eVarM65799a = m65799a(i10);
            if (eVarM65799a != null) {
                return eVarM65799a;
            }
            C11843d0.m64994a("Field ", i10, " doesn't exist!");
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: b */
        public String mo64791b() {
            return this.f68387f;
        }

        /* JADX INFO: renamed from: a */
        public static e m65800a(String str) {
            return f68384d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: a */
        public short mo64790a() {
            return this.f68386e;
        }
    }

    /* JADX INFO: renamed from: a */
    public C11989b m65778a(String str) {
        this.f68377a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m65779a(boolean z10) {
        if (z10) {
            return;
        }
        this.f68377a = null;
    }

    /* JADX INFO: renamed from: a */
    public C11989b m65777a(long j10) {
        this.f68378b = j10;
        m65782b(true);
        return this;
    }

    public C11989b(String str, long j10, int i10) {
        this();
        this.f68377a = str;
        this.f68378b = j10;
        m65782b(true);
        this.f68379c = i10;
        m65784c(true);
    }

    /* JADX INFO: renamed from: a */
    public C11989b m65776a(int i10) {
        this.f68379c = i10;
        m65784c(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m65770a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C11844da(new C11862ds(objectOutputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11989b deepCopy() {
        return new C11989b(this);
    }

    public C11989b() {
        this.f68380m = (byte) 0;
    }
}
