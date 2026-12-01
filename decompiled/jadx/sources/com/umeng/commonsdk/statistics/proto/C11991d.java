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
import com.umeng.analytics.pro.C11838cw;
import com.umeng.analytics.pro.C11840cy;
import com.umeng.analytics.pro.C11843d0;
import com.umeng.analytics.pro.C11844da;
import com.umeng.analytics.pro.C11845db;
import com.umeng.analytics.pro.C11847dd;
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

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.d */
/* JADX INFO: loaded from: classes3.dex */
public class C11991d implements InterfaceC11823ch<C11991d, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final Map<e, C11835ct> f68406d;

    /* JADX INFO: renamed from: e */
    private static final long f68407e = 2846460275012375038L;

    /* JADX INFO: renamed from: f */
    private static final C11855dl f68408f = new C11855dl("Imprint");

    /* JADX INFO: renamed from: g */
    private static final C11845db f68409g = new C11845db("property", (byte) 13, 1);

    /* JADX INFO: renamed from: h */
    private static final C11845db f68410h = new C11845db("version", (byte) 8, 2);

    /* JADX INFO: renamed from: i */
    private static final C11845db f68411i = new C11845db("checksum", (byte) 11, 3);

    /* JADX INFO: renamed from: j */
    private static final Map<Class<? extends InterfaceC11858do>, InterfaceC11859dp> f68412j;

    /* JADX INFO: renamed from: k */
    private static final int f68413k = 0;

    /* JADX INFO: renamed from: a */
    public Map<String, C11992e> f68414a;

    /* JADX INFO: renamed from: b */
    public int f68415b;

    /* JADX INFO: renamed from: c */
    public String f68416c;

    /* JADX INFO: renamed from: l */
    private byte f68417l;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.d$a */
    public static class a extends AbstractC11860dq<C11991d> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11991d c11991d) throws C11829cn {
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
                        } else if (b10 == 11) {
                            c11991d.f68416c = abstractC11850dg.mo64985z();
                            c11991d.m65856c(true);
                        } else {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        }
                    } else if (b10 == 8) {
                        c11991d.f68415b = abstractC11850dg.mo64982w();
                        c11991d.m65854b(true);
                    } else {
                        C11853dj.m65023a(abstractC11850dg, b10);
                    }
                } else if (b10 == 13) {
                    C11847dd c11847ddMo64973n = abstractC11850dg.mo64973n();
                    c11991d.f68414a = new HashMap(c11847ddMo64973n.f67326c * 2);
                    for (int i10 = 0; i10 < c11847ddMo64973n.f67326c; i10++) {
                        String strMo64985z = abstractC11850dg.mo64985z();
                        C11992e c11992e = new C11992e();
                        c11992e.read(abstractC11850dg);
                        c11991d.f68414a.put(strMo64985z, c11992e);
                    }
                    abstractC11850dg.mo64974o();
                    c11991d.m65851a(true);
                } else {
                    C11853dj.m65023a(abstractC11850dg, b10);
                }
                abstractC11850dg.mo64972m();
            }
            abstractC11850dg.mo64970k();
            if (c11991d.m65861h()) {
                c11991d.m65865l();
            } else {
                C11815c0.m64821a("Required field 'version' was not found in serialized data! Struct: ", this);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11991d c11991d) throws C11829cn {
            c11991d.m65865l();
            abstractC11850dg.mo64953a(C11991d.f68408f);
            if (c11991d.f68414a != null) {
                abstractC11850dg.mo64948a(C11991d.f68409g);
                abstractC11850dg.mo64950a(new C11847dd((byte) 11, (byte) 12, c11991d.f68414a.size()));
                for (Map.Entry<String, C11992e> entry : c11991d.f68414a.entrySet()) {
                    abstractC11850dg.mo64954a(entry.getKey());
                    entry.getValue().write(abstractC11850dg);
                }
                abstractC11850dg.mo64964e();
                abstractC11850dg.mo64960c();
            }
            abstractC11850dg.mo64948a(C11991d.f68410h);
            abstractC11850dg.mo64946a(c11991d.f68415b);
            abstractC11850dg.mo64960c();
            if (c11991d.f68416c != null) {
                abstractC11850dg.mo64948a(C11991d.f68411i);
                abstractC11850dg.mo64954a(c11991d.f68416c);
                abstractC11850dg.mo64960c();
            }
            abstractC11850dg.mo64962d();
            abstractC11850dg.mo64959b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.d$b */
    public static class b implements InterfaceC11859dp {
        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo64783b() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.d$c */
    public static class c extends AbstractC11861dr<C11991d> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11991d c11991d) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            c11856dm.mo64946a(c11991d.f68414a.size());
            for (Map.Entry<String, C11992e> entry : c11991d.f68414a.entrySet()) {
                c11856dm.mo64954a(entry.getKey());
                entry.getValue().write(c11856dm);
            }
            c11856dm.mo64946a(c11991d.f68415b);
            c11856dm.mo64954a(c11991d.f68416c);
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11991d c11991d) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            C11847dd c11847dd = new C11847dd((byte) 11, (byte) 12, c11856dm.mo64982w());
            c11991d.f68414a = new HashMap(c11847dd.f67326c * 2);
            for (int i10 = 0; i10 < c11847dd.f67326c; i10++) {
                String strMo64985z = c11856dm.mo64985z();
                C11992e c11992e = new C11992e();
                c11992e.read(c11856dm);
                c11991d.f68414a.put(strMo64985z, c11992e);
            }
            c11991d.m65851a(true);
            c11991d.f68415b = c11856dm.mo64982w();
            c11991d.m65854b(true);
            c11991d.f68416c = c11856dm.mo64985z();
            c11991d.m65856c(true);
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.d$d */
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
        f68412j = map;
        map.put(AbstractC11860dq.class, new b());
        map.put(AbstractC11861dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.PROPERTY, new C11835ct("property", (byte) 1, new C11838cw((byte) 13, new C11836cu((byte) 11), new C11840cy((byte) 12, C11992e.class))));
        enumMap.put(e.VERSION, new C11835ct("version", (byte) 1, new C11836cu((byte) 8)));
        enumMap.put(e.CHECKSUM, new C11835ct("checksum", (byte) 1, new C11836cu((byte) 11)));
        Map<e, C11835ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f68406d = mapUnmodifiableMap;
        C11835ct.m64935a(C11991d.class, mapUnmodifiableMap);
    }

    public C11991d(C11991d c11991d) {
        this.f68417l = (byte) 0;
        this.f68417l = c11991d.f68417l;
        if (c11991d.m65858e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, C11992e> entry : c11991d.f68414a.entrySet()) {
                map.put(entry.getKey(), new C11992e(entry.getValue()));
            }
            this.f68414a = map;
        }
        this.f68415b = c11991d.f68415b;
        if (c11991d.m65864k()) {
            this.f68416c = c11991d.f68416c;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65840a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f68417l = (byte) 0;
            read(new C11844da(new C11862ds(objectInputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public int m65852b() {
        Map<String, C11992e> map = this.f68414a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* JADX INFO: renamed from: c */
    public void m65856c(boolean z10) {
        if (z10) {
            return;
        }
        this.f68416c = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void clear() {
        this.f68414a = null;
        m65854b(false);
        this.f68415b = 0;
        this.f68416c = null;
    }

    /* JADX INFO: renamed from: d */
    public void m65857d() {
        this.f68414a = null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m65858e() {
        return this.f68414a != null;
    }

    /* JADX INFO: renamed from: f */
    public int m65859f() {
        return this.f68415b;
    }

    /* JADX INFO: renamed from: g */
    public void m65860g() {
        this.f68417l = C11820ce.m64853b(this.f68417l, 0);
    }

    /* JADX INFO: renamed from: h */
    public boolean m65861h() {
        return C11820ce.m64849a(this.f68417l, 0);
    }

    /* JADX INFO: renamed from: i */
    public String m65862i() {
        return this.f68416c;
    }

    /* JADX INFO: renamed from: j */
    public void m65863j() {
        this.f68416c = null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m65864k() {
        return this.f68416c != null;
    }

    /* JADX INFO: renamed from: l */
    public void m65865l() throws C11829cn {
        if (this.f68414a == null) {
            throw new C11851dh("Required field 'property' was not present! Struct: " + toString());
        }
        if (this.f68416c != null) {
            return;
        }
        throw new C11851dh("Required field 'checksum' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void read(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68412j.get(abstractC11850dg.mo65019D()).mo64783b().mo64781b(abstractC11850dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Imprint(property:");
        Map<String, C11992e> map = this.f68414a;
        if (map == null) {
            sb2.append("null");
        } else {
            sb2.append(map);
        }
        sb2.append(", ");
        sb2.append("version:");
        sb2.append(this.f68415b);
        sb2.append(", ");
        sb2.append("checksum:");
        String str = this.f68416c;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void write(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68412j.get(abstractC11850dg.mo65019D()).mo64783b().mo64779a(abstractC11850dg, this);
    }

    /* JADX INFO: renamed from: c */
    public Map<String, C11992e> m65855c() {
        return this.f68414a;
    }

    /* JADX INFO: renamed from: b */
    public void m65854b(boolean z10) {
        this.f68417l = C11820ce.m64841a(this.f68417l, 0, z10);
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i10) {
        return e.m65872a(i10);
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.d$e */
    public enum e implements InterfaceC11830co {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d */
        private static final Map<String, e> f68421d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f68423e;

        /* JADX INFO: renamed from: f */
        private final String f68424f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f68421d.put(eVar.mo64791b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f68423e = s10;
            this.f68424f = str;
        }

        /* JADX INFO: renamed from: a */
        public static e m65872a(int i10) {
            if (i10 == 1) {
                return PROPERTY;
            }
            if (i10 == 2) {
                return VERSION;
            }
            if (i10 != 3) {
                return null;
            }
            return CHECKSUM;
        }

        /* JADX INFO: renamed from: b */
        public static e m65874b(int i10) {
            e eVarM65872a = m65872a(i10);
            if (eVarM65872a != null) {
                return eVarM65872a;
            }
            C11843d0.m64994a("Field ", i10, " doesn't exist!");
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: b */
        public String mo64791b() {
            return this.f68424f;
        }

        /* JADX INFO: renamed from: a */
        public static e m65873a(String str) {
            return f68421d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: a */
        public short mo64790a() {
            return this.f68423e;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65850a(String str, C11992e c11992e) {
        if (this.f68414a == null) {
            this.f68414a = new HashMap();
        }
        this.f68414a.put(str, c11992e);
    }

    /* JADX INFO: renamed from: a */
    public C11991d m65849a(Map<String, C11992e> map) {
        this.f68414a = map;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m65851a(boolean z10) {
        if (z10) {
            return;
        }
        this.f68414a = null;
    }

    /* JADX INFO: renamed from: a */
    public C11991d m65847a(int i10) {
        this.f68415b = i10;
        m65854b(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C11991d m65848a(String str) {
        this.f68416c = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m65841a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C11844da(new C11862ds(objectOutputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11991d deepCopy() {
        return new C11991d(this);
    }

    public C11991d(Map<String, C11992e> map, int i10, String str) {
        this();
        this.f68414a = map;
        this.f68415b = i10;
        m65854b(true);
        this.f68416c = str;
    }

    public C11991d() {
        this.f68417l = (byte) 0;
    }
}
