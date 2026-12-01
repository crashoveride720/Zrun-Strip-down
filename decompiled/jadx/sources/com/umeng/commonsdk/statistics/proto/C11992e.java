package com.umeng.commonsdk.statistics.proto;

import com.baidu.p055ar.C2923a0;
import com.umeng.analytics.pro.AbstractC11850dg;
import com.umeng.analytics.pro.AbstractC11860dq;
import com.umeng.analytics.pro.AbstractC11861dr;
import com.umeng.analytics.pro.C11820ce;
import com.umeng.analytics.pro.C11829cn;
import com.umeng.analytics.pro.C11835ct;
import com.umeng.analytics.pro.C11836cu;
import com.umeng.analytics.pro.C11843d0;
import com.umeng.analytics.pro.C11844da;
import com.umeng.analytics.pro.C11845db;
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

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e */
/* JADX INFO: loaded from: classes3.dex */
public class C11992e implements InterfaceC11823ch<C11992e, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final Map<e, C11835ct> f68425d;

    /* JADX INFO: renamed from: e */
    private static final long f68426e = 7501688097813630241L;

    /* JADX INFO: renamed from: f */
    private static final C11855dl f68427f = new C11855dl("ImprintValue");

    /* JADX INFO: renamed from: g */
    private static final C11845db f68428g = new C11845db("value", (byte) 11, 1);

    /* JADX INFO: renamed from: h */
    private static final C11845db f68429h = new C11845db("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i */
    private static final C11845db f68430i = new C11845db("guid", (byte) 11, 3);

    /* JADX INFO: renamed from: j */
    private static final Map<Class<? extends InterfaceC11858do>, InterfaceC11859dp> f68431j;

    /* JADX INFO: renamed from: k */
    private static final int f68432k = 0;

    /* JADX INFO: renamed from: a */
    public String f68433a;

    /* JADX INFO: renamed from: b */
    public long f68434b;

    /* JADX INFO: renamed from: c */
    public String f68435c;

    /* JADX INFO: renamed from: l */
    private byte f68436l;

    /* JADX INFO: renamed from: m */
    private e[] f68437m;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e$a */
    public static class a extends AbstractC11860dq<C11992e> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11992e c11992e) throws C11829cn {
            abstractC11850dg.mo64969j();
            while (true) {
                C11845db c11845dbMo64971l = abstractC11850dg.mo64971l();
                byte b10 = c11845dbMo64971l.f67320b;
                if (b10 == 0) {
                    abstractC11850dg.mo64970k();
                    c11992e.m65898k();
                    return;
                }
                short s10 = c11845dbMo64971l.f67321c;
                if (s10 != 1) {
                    if (s10 != 2) {
                        if (s10 != 3) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else if (b10 == 11) {
                            c11992e.f68435c = abstractC11850dg.mo64985z();
                            c11992e.m65890c(true);
                        } else {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        }
                    } else if (b10 == 10) {
                        c11992e.f68434b = abstractC11850dg.mo64983x();
                        c11992e.m65888b(true);
                    } else {
                        C11853dj.m65023a(abstractC11850dg, b10);
                    }
                } else if (b10 == 11) {
                    c11992e.f68433a = abstractC11850dg.mo64985z();
                    c11992e.m65885a(true);
                } else {
                    C11853dj.m65023a(abstractC11850dg, b10);
                }
                abstractC11850dg.mo64972m();
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11992e c11992e) throws C11829cn {
            c11992e.m65898k();
            abstractC11850dg.mo64953a(C11992e.f68427f);
            if (c11992e.f68433a != null && c11992e.m65891d()) {
                abstractC11850dg.mo64948a(C11992e.f68428g);
                abstractC11850dg.mo64954a(c11992e.f68433a);
                abstractC11850dg.mo64960c();
            }
            if (c11992e.m65894g()) {
                abstractC11850dg.mo64948a(C11992e.f68429h);
                abstractC11850dg.mo64947a(c11992e.f68434b);
                abstractC11850dg.mo64960c();
            }
            if (c11992e.f68435c != null && c11992e.m65897j()) {
                abstractC11850dg.mo64948a(C11992e.f68430i);
                abstractC11850dg.mo64954a(c11992e.f68435c);
                abstractC11850dg.mo64960c();
            }
            abstractC11850dg.mo64962d();
            abstractC11850dg.mo64959b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e$b */
    public static class b implements InterfaceC11859dp {
        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo64783b() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e$c */
    public static class c extends AbstractC11861dr<C11992e> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11992e c11992e) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            BitSet bitSet = new BitSet();
            if (c11992e.m65891d()) {
                bitSet.set(0);
            }
            if (c11992e.m65894g()) {
                bitSet.set(1);
            }
            if (c11992e.m65897j()) {
                bitSet.set(2);
            }
            c11856dm.m65027a(bitSet, 3);
            if (c11992e.m65891d()) {
                c11856dm.mo64954a(c11992e.f68433a);
            }
            if (c11992e.m65894g()) {
                c11856dm.mo64947a(c11992e.f68434b);
            }
            if (c11992e.m65897j()) {
                c11856dm.mo64954a(c11992e.f68435c);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11992e c11992e) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            BitSet bitSetM65028b = c11856dm.m65028b(3);
            if (bitSetM65028b.get(0)) {
                c11992e.f68433a = c11856dm.mo64985z();
                c11992e.m65885a(true);
            }
            if (bitSetM65028b.get(1)) {
                c11992e.f68434b = c11856dm.mo64983x();
                c11992e.m65888b(true);
            }
            if (bitSetM65028b.get(2)) {
                c11992e.f68435c = c11856dm.mo64985z();
                c11992e.m65890c(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e$d */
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
        f68431j = map;
        map.put(AbstractC11860dq.class, new b());
        map.put(AbstractC11861dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.VALUE, new C11835ct("value", (byte) 2, new C11836cu((byte) 11)));
        enumMap.put(e.TS, new C11835ct("ts", (byte) 2, new C11836cu((byte) 10)));
        enumMap.put(e.GUID, new C11835ct("guid", (byte) 2, new C11836cu((byte) 11)));
        Map<e, C11835ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f68425d = mapUnmodifiableMap;
        C11835ct.m64935a(C11992e.class, mapUnmodifiableMap);
    }

    public C11992e(C11992e c11992e) {
        this.f68436l = (byte) 0;
        this.f68437m = new e[]{e.VALUE, e.TS, e.GUID};
        this.f68436l = c11992e.f68436l;
        if (c11992e.m65891d()) {
            this.f68433a = c11992e.f68433a;
        }
        this.f68434b = c11992e.f68434b;
        if (c11992e.m65897j()) {
            this.f68435c = c11992e.f68435c;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65875a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f68436l = (byte) 0;
            read(new C11844da(new C11862ds(objectInputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m65888b(boolean z10) {
        this.f68436l = C11820ce.m64841a(this.f68436l, 0, z10);
    }

    /* JADX INFO: renamed from: c */
    public void m65890c(boolean z10) {
        if (z10) {
            return;
        }
        this.f68435c = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void clear() {
        this.f68433a = null;
        m65888b(false);
        this.f68434b = 0L;
        this.f68435c = null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m65891d() {
        return this.f68433a != null;
    }

    /* JADX INFO: renamed from: e */
    public long m65892e() {
        return this.f68434b;
    }

    /* JADX INFO: renamed from: f */
    public void m65893f() {
        this.f68436l = C11820ce.m64853b(this.f68436l, 0);
    }

    /* JADX INFO: renamed from: g */
    public boolean m65894g() {
        return C11820ce.m64849a(this.f68436l, 0);
    }

    /* JADX INFO: renamed from: h */
    public String m65895h() {
        return this.f68435c;
    }

    /* JADX INFO: renamed from: i */
    public void m65896i() {
        this.f68435c = null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m65897j() {
        return this.f68435c != null;
    }

    /* JADX INFO: renamed from: k */
    public void m65898k() throws C11829cn {
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void read(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68431j.get(abstractC11850dg.mo65019D()).mo64783b().mo64781b(abstractC11850dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ImprintValue(");
        if (m65891d()) {
            sb2.append("value:");
            String str = this.f68433a;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
            sb2.append(", ");
        }
        sb2.append("ts:");
        sb2.append(this.f68434b);
        sb2.append(", ");
        sb2.append("guid:");
        String str2 = this.f68435c;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void write(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68431j.get(abstractC11850dg.mo65019D()).mo64783b().mo64779a(abstractC11850dg, this);
    }

    /* JADX INFO: renamed from: c */
    public void m65889c() {
        this.f68433a = null;
    }

    /* JADX INFO: renamed from: b */
    public String m65887b() {
        return this.f68433a;
    }

    /* JADX INFO: renamed from: b */
    public C11992e m65886b(String str) {
        this.f68435c = str;
        return this;
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.e$e */
    public enum e implements InterfaceC11830co {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");


        /* JADX INFO: renamed from: d */
        private static final Map<String, e> f68441d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f68443e;

        /* JADX INFO: renamed from: f */
        private final String f68444f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f68441d.put(eVar.mo64791b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f68443e = s10;
            this.f68444f = str;
        }

        /* JADX INFO: renamed from: a */
        public static e m65905a(int i10) {
            if (i10 == 1) {
                return VALUE;
            }
            if (i10 == 2) {
                return TS;
            }
            if (i10 != 3) {
                return null;
            }
            return GUID;
        }

        /* JADX INFO: renamed from: b */
        public static e m65907b(int i10) {
            e eVarM65905a = m65905a(i10);
            if (eVarM65905a != null) {
                return eVarM65905a;
            }
            C11843d0.m64994a("Field ", i10, " doesn't exist!");
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: b */
        public String mo64791b() {
            return this.f68444f;
        }

        /* JADX INFO: renamed from: a */
        public static e m65906a(String str) {
            return f68441d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: a */
        public short mo64790a() {
            return this.f68443e;
        }
    }

    /* JADX INFO: renamed from: a */
    public C11992e m65884a(String str) {
        this.f68433a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m65885a(boolean z10) {
        if (z10) {
            return;
        }
        this.f68433a = null;
    }

    /* JADX INFO: renamed from: a */
    public C11992e m65883a(long j10) {
        this.f68434b = j10;
        m65888b(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i10) {
        return e.m65905a(i10);
    }

    /* JADX INFO: renamed from: a */
    private void m65876a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C11844da(new C11862ds(objectOutputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11992e deepCopy() {
        return new C11992e(this);
    }

    public C11992e(long j10, String str) {
        this();
        this.f68434b = j10;
        m65888b(true);
        this.f68435c = str;
    }

    public C11992e() {
        this.f68436l = (byte) 0;
        this.f68437m = new e[]{e.VALUE, e.TS, e.GUID};
    }
}
