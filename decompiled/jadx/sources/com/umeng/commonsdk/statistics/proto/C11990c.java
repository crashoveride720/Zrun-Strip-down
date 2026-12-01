package com.umeng.commonsdk.statistics.proto;

import com.baidu.p055ar.C2923a0;
import com.umeng.analytics.pro.AbstractC11850dg;
import com.umeng.analytics.pro.AbstractC11860dq;
import com.umeng.analytics.pro.AbstractC11861dr;
import com.umeng.analytics.pro.C11829cn;
import com.umeng.analytics.pro.C11835ct;
import com.umeng.analytics.pro.C11836cu;
import com.umeng.analytics.pro.C11837cv;
import com.umeng.analytics.pro.C11838cw;
import com.umeng.analytics.pro.C11840cy;
import com.umeng.analytics.pro.C11843d0;
import com.umeng.analytics.pro.C11844da;
import com.umeng.analytics.pro.C11845db;
import com.umeng.analytics.pro.C11846dc;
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
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c */
/* JADX INFO: loaded from: classes3.dex */
public class C11990c implements InterfaceC11823ch<C11990c, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final Map<e, C11835ct> f68388d;

    /* JADX INFO: renamed from: e */
    private static final long f68389e = -5764118265293965743L;

    /* JADX INFO: renamed from: f */
    private static final C11855dl f68390f = new C11855dl("IdTracking");

    /* JADX INFO: renamed from: g */
    private static final C11845db f68391g = new C11845db("snapshots", (byte) 13, 1);

    /* JADX INFO: renamed from: h */
    private static final C11845db f68392h = new C11845db("journals", (byte) 15, 2);

    /* JADX INFO: renamed from: i */
    private static final C11845db f68393i = new C11845db("checksum", (byte) 11, 3);

    /* JADX INFO: renamed from: j */
    private static final Map<Class<? extends InterfaceC11858do>, InterfaceC11859dp> f68394j;

    /* JADX INFO: renamed from: a */
    public Map<String, C11989b> f68395a;

    /* JADX INFO: renamed from: b */
    public List<C11988a> f68396b;

    /* JADX INFO: renamed from: c */
    public String f68397c;

    /* JADX INFO: renamed from: k */
    private e[] f68398k;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c$a */
    public static class a extends AbstractC11860dq<C11990c> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11990c c11990c) throws C11829cn {
            abstractC11850dg.mo64969j();
            while (true) {
                C11845db c11845dbMo64971l = abstractC11850dg.mo64971l();
                byte b10 = c11845dbMo64971l.f67320b;
                if (b10 == 0) {
                    abstractC11850dg.mo64970k();
                    c11990c.m65830n();
                    return;
                }
                short s10 = c11845dbMo64971l.f67321c;
                int i10 = 0;
                if (s10 != 1) {
                    if (s10 != 2) {
                        if (s10 != 3) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else if (b10 == 11) {
                            c11990c.f68397c = abstractC11850dg.mo64985z();
                            c11990c.m65819c(true);
                        } else {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        }
                    } else if (b10 == 15) {
                        C11846dc c11846dcMo64975p = abstractC11850dg.mo64975p();
                        c11990c.f68396b = new ArrayList(c11846dcMo64975p.f67323b);
                        while (i10 < c11846dcMo64975p.f67323b) {
                            C11988a c11988a = new C11988a();
                            c11988a.read(abstractC11850dg);
                            c11990c.f68396b.add(c11988a);
                            i10++;
                        }
                        abstractC11850dg.mo64976q();
                        c11990c.m65817b(true);
                    } else {
                        C11853dj.m65023a(abstractC11850dg, b10);
                    }
                } else if (b10 == 13) {
                    C11847dd c11847ddMo64973n = abstractC11850dg.mo64973n();
                    c11990c.f68395a = new HashMap(c11847ddMo64973n.f67326c * 2);
                    while (i10 < c11847ddMo64973n.f67326c) {
                        String strMo64985z = abstractC11850dg.mo64985z();
                        C11989b c11989b = new C11989b();
                        c11989b.read(abstractC11850dg);
                        c11990c.f68395a.put(strMo64985z, c11989b);
                        i10++;
                    }
                    abstractC11850dg.mo64974o();
                    c11990c.m65815a(true);
                } else {
                    C11853dj.m65023a(abstractC11850dg, b10);
                }
                abstractC11850dg.mo64972m();
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11990c c11990c) throws C11829cn {
            c11990c.m65830n();
            abstractC11850dg.mo64953a(C11990c.f68390f);
            if (c11990c.f68395a != null) {
                abstractC11850dg.mo64948a(C11990c.f68391g);
                abstractC11850dg.mo64950a(new C11847dd((byte) 11, (byte) 12, c11990c.f68395a.size()));
                for (Map.Entry<String, C11989b> entry : c11990c.f68395a.entrySet()) {
                    abstractC11850dg.mo64954a(entry.getKey());
                    entry.getValue().write(abstractC11850dg);
                }
                abstractC11850dg.mo64964e();
                abstractC11850dg.mo64960c();
            }
            if (c11990c.f68396b != null && c11990c.m65826j()) {
                abstractC11850dg.mo64948a(C11990c.f68392h);
                abstractC11850dg.mo64949a(new C11846dc((byte) 12, c11990c.f68396b.size()));
                Iterator<C11988a> it = c11990c.f68396b.iterator();
                while (it.hasNext()) {
                    it.next().write(abstractC11850dg);
                }
                abstractC11850dg.mo64965f();
                abstractC11850dg.mo64960c();
            }
            if (c11990c.f68397c != null && c11990c.m65829m()) {
                abstractC11850dg.mo64948a(C11990c.f68393i);
                abstractC11850dg.mo64954a(c11990c.f68397c);
                abstractC11850dg.mo64960c();
            }
            abstractC11850dg.mo64962d();
            abstractC11850dg.mo64959b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c$b */
    public static class b implements InterfaceC11859dp {
        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo64783b() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c$c */
    public static class c extends AbstractC11861dr<C11990c> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11990c c11990c) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            c11856dm.mo64946a(c11990c.f68395a.size());
            for (Map.Entry<String, C11989b> entry : c11990c.f68395a.entrySet()) {
                c11856dm.mo64954a(entry.getKey());
                entry.getValue().write(c11856dm);
            }
            BitSet bitSet = new BitSet();
            if (c11990c.m65826j()) {
                bitSet.set(0);
            }
            if (c11990c.m65829m()) {
                bitSet.set(1);
            }
            c11856dm.m65027a(bitSet, 2);
            if (c11990c.m65826j()) {
                c11856dm.mo64946a(c11990c.f68396b.size());
                Iterator<C11988a> it = c11990c.f68396b.iterator();
                while (it.hasNext()) {
                    it.next().write(c11856dm);
                }
            }
            if (c11990c.m65829m()) {
                c11856dm.mo64954a(c11990c.f68397c);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11990c c11990c) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            C11847dd c11847dd = new C11847dd((byte) 11, (byte) 12, c11856dm.mo64982w());
            c11990c.f68395a = new HashMap(c11847dd.f67326c * 2);
            for (int i10 = 0; i10 < c11847dd.f67326c; i10++) {
                String strMo64985z = c11856dm.mo64985z();
                C11989b c11989b = new C11989b();
                c11989b.read(c11856dm);
                c11990c.f68395a.put(strMo64985z, c11989b);
            }
            c11990c.m65815a(true);
            BitSet bitSetM65028b = c11856dm.m65028b(2);
            if (bitSetM65028b.get(0)) {
                C11846dc c11846dc = new C11846dc((byte) 12, c11856dm.mo64982w());
                c11990c.f68396b = new ArrayList(c11846dc.f67323b);
                for (int i11 = 0; i11 < c11846dc.f67323b; i11++) {
                    C11988a c11988a = new C11988a();
                    c11988a.read(c11856dm);
                    c11990c.f68396b.add(c11988a);
                }
                c11990c.m65817b(true);
            }
            if (bitSetM65028b.get(1)) {
                c11990c.f68397c = c11856dm.mo64985z();
                c11990c.m65819c(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c$d */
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
        f68394j = map;
        map.put(AbstractC11860dq.class, new b());
        map.put(AbstractC11861dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.SNAPSHOTS, new C11835ct("snapshots", (byte) 1, new C11838cw((byte) 13, new C11836cu((byte) 11), new C11840cy((byte) 12, C11989b.class))));
        enumMap.put(e.JOURNALS, new C11835ct("journals", (byte) 2, new C11837cv((byte) 15, new C11840cy((byte) 12, C11988a.class))));
        enumMap.put(e.CHECKSUM, new C11835ct("checksum", (byte) 2, new C11836cu((byte) 11)));
        Map<e, C11835ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f68388d = mapUnmodifiableMap;
        C11835ct.m64935a(C11990c.class, mapUnmodifiableMap);
    }

    public C11990c(C11990c c11990c) {
        this.f68398k = new e[]{e.JOURNALS, e.CHECKSUM};
        if (c11990c.m65821e()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, C11989b> entry : c11990c.f68395a.entrySet()) {
                map.put(entry.getKey(), new C11989b(entry.getValue()));
            }
            this.f68395a = map;
        }
        if (c11990c.m65826j()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C11988a> it = c11990c.f68396b.iterator();
            while (it.hasNext()) {
                arrayList.add(new C11988a(it.next()));
            }
            this.f68396b = arrayList;
        }
        if (c11990c.m65829m()) {
            this.f68397c = c11990c.f68397c;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m65803a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C11844da(new C11862ds(objectOutputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public int m65816b() {
        Map<String, C11989b> map = this.f68395a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* JADX INFO: renamed from: c */
    public void m65819c(boolean z10) {
        if (z10) {
            return;
        }
        this.f68397c = null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void clear() {
        this.f68395a = null;
        this.f68396b = null;
        this.f68397c = null;
    }

    /* JADX INFO: renamed from: d */
    public void m65820d() {
        this.f68395a = null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m65821e() {
        return this.f68395a != null;
    }

    /* JADX INFO: renamed from: f */
    public int m65822f() {
        List<C11988a> list = this.f68396b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: g */
    public Iterator<C11988a> m65823g() {
        List<C11988a> list = this.f68396b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    /* JADX INFO: renamed from: h */
    public List<C11988a> m65824h() {
        return this.f68396b;
    }

    /* JADX INFO: renamed from: i */
    public void m65825i() {
        this.f68396b = null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m65826j() {
        return this.f68396b != null;
    }

    /* JADX INFO: renamed from: k */
    public String m65827k() {
        return this.f68397c;
    }

    /* JADX INFO: renamed from: l */
    public void m65828l() {
        this.f68397c = null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m65829m() {
        return this.f68397c != null;
    }

    /* JADX INFO: renamed from: n */
    public void m65830n() throws C11829cn {
        if (this.f68395a != null) {
            return;
        }
        throw new C11851dh("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void read(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68394j.get(abstractC11850dg.mo65019D()).mo64783b().mo64781b(abstractC11850dg, this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IdTracking(snapshots:");
        Map<String, C11989b> map = this.f68395a;
        if (map == null) {
            sb2.append("null");
        } else {
            sb2.append(map);
        }
        if (m65826j()) {
            sb2.append(", ");
            sb2.append("journals:");
            List<C11988a> list = this.f68396b;
            if (list == null) {
                sb2.append("null");
            } else {
                sb2.append(list);
            }
        }
        if (m65829m()) {
            sb2.append(", ");
            sb2.append("checksum:");
            String str = this.f68397c;
            if (str == null) {
                sb2.append("null");
            } else {
                sb2.append(str);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void write(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f68394j.get(abstractC11850dg.mo65019D()).mo64783b().mo64779a(abstractC11850dg, this);
    }

    /* JADX INFO: renamed from: c */
    public Map<String, C11989b> m65818c() {
        return this.f68395a;
    }

    /* JADX INFO: renamed from: b */
    public void m65817b(boolean z10) {
        if (z10) {
            return;
        }
        this.f68396b = null;
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.proto.c$e */
    public enum e implements InterfaceC11830co {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d */
        private static final Map<String, e> f68402d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f68404e;

        /* JADX INFO: renamed from: f */
        private final String f68405f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f68402d.put(eVar.mo64791b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f68404e = s10;
            this.f68405f = str;
        }

        /* JADX INFO: renamed from: a */
        public static e m65837a(int i10) {
            if (i10 == 1) {
                return SNAPSHOTS;
            }
            if (i10 == 2) {
                return JOURNALS;
            }
            if (i10 != 3) {
                return null;
            }
            return CHECKSUM;
        }

        /* JADX INFO: renamed from: b */
        public static e m65839b(int i10) {
            e eVarM65837a = m65837a(i10);
            if (eVarM65837a != null) {
                return eVarM65837a;
            }
            C11843d0.m64994a("Field ", i10, " doesn't exist!");
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: b */
        public String mo64791b() {
            return this.f68405f;
        }

        /* JADX INFO: renamed from: a */
        public static e m65838a(String str) {
            return f68402d.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: a */
        public short mo64790a() {
            return this.f68404e;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m65814a(String str, C11989b c11989b) {
        if (this.f68395a == null) {
            this.f68395a = new HashMap();
        }
        this.f68395a.put(str, c11989b);
    }

    /* JADX INFO: renamed from: a */
    public C11990c m65812a(Map<String, C11989b> map) {
        this.f68395a = map;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m65815a(boolean z10) {
        if (z10) {
            return;
        }
        this.f68395a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m65813a(C11988a c11988a) {
        if (this.f68396b == null) {
            this.f68396b = new ArrayList();
        }
        this.f68396b.add(c11988a);
    }

    /* JADX INFO: renamed from: a */
    public C11990c m65811a(List<C11988a> list) {
        this.f68396b = list;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C11990c m65810a(String str) {
        this.f68397c = str;
        return this;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i10) {
        return e.m65837a(i10);
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11990c deepCopy() {
        return new C11990c(this);
    }

    /* JADX INFO: renamed from: a */
    private void m65802a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            read(new C11844da(new C11862ds(objectInputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    public C11990c(Map<String, C11989b> map) {
        this();
        this.f68395a = map;
    }

    public C11990c() {
        this.f68398k = new e[]{e.JOURNALS, e.CHECKSUM};
    }
}
