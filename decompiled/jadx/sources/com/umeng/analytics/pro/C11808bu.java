package com.umeng.analytics.pro;

import com.baidu.p055ar.C2923a0;
import com.umeng.ccg.C11902a;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bu */
/* JADX INFO: loaded from: classes3.dex */
public class C11808bu implements InterfaceC11823ch<C11808bu, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: A */
    private static final int f67119A = 2;

    /* JADX INFO: renamed from: B */
    private static final int f67120B = 3;

    /* JADX INFO: renamed from: k */
    public static final Map<e, C11835ct> f67121k;

    /* JADX INFO: renamed from: l */
    private static final long f67122l = 420342210744516016L;

    /* JADX INFO: renamed from: m */
    private static final C11855dl f67123m = new C11855dl("UMEnvelope");

    /* JADX INFO: renamed from: n */
    private static final C11845db f67124n = new C11845db("version", (byte) 11, 1);

    /* JADX INFO: renamed from: o */
    private static final C11845db f67125o = new C11845db("address", (byte) 11, 2);

    /* JADX INFO: renamed from: p */
    private static final C11845db f67126p = new C11845db(C11902a.f67839x, (byte) 11, 3);

    /* JADX INFO: renamed from: q */
    private static final C11845db f67127q = new C11845db("serial_num", (byte) 8, 4);

    /* JADX INFO: renamed from: r */
    private static final C11845db f67128r = new C11845db("ts_secs", (byte) 8, 5);

    /* JADX INFO: renamed from: s */
    private static final C11845db f67129s = new C11845db("length", (byte) 8, 6);

    /* JADX INFO: renamed from: t */
    private static final C11845db f67130t = new C11845db("entity", (byte) 11, 7);

    /* JADX INFO: renamed from: u */
    private static final C11845db f67131u = new C11845db("guid", (byte) 11, 8);

    /* JADX INFO: renamed from: v */
    private static final C11845db f67132v = new C11845db("checksum", (byte) 11, 9);

    /* JADX INFO: renamed from: w */
    private static final C11845db f67133w = new C11845db("codex", (byte) 8, 10);

    /* JADX INFO: renamed from: x */
    private static final Map<Class<? extends InterfaceC11858do>, InterfaceC11859dp> f67134x;

    /* JADX INFO: renamed from: y */
    private static final int f67135y = 0;

    /* JADX INFO: renamed from: z */
    private static final int f67136z = 1;

    /* JADX INFO: renamed from: C */
    private byte f67137C;

    /* JADX INFO: renamed from: D */
    private e[] f67138D;

    /* JADX INFO: renamed from: a */
    public String f67139a;

    /* JADX INFO: renamed from: b */
    public String f67140b;

    /* JADX INFO: renamed from: c */
    public String f67141c;

    /* JADX INFO: renamed from: d */
    public int f67142d;

    /* JADX INFO: renamed from: e */
    public int f67143e;

    /* JADX INFO: renamed from: f */
    public int f67144f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f67145g;

    /* JADX INFO: renamed from: h */
    public String f67146h;

    /* JADX INFO: renamed from: i */
    public String f67147i;

    /* JADX INFO: renamed from: j */
    public int f67148j;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bu$a */
    public static class a extends AbstractC11860dq<C11808bu> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11808bu c11808bu) throws C11829cn {
            abstractC11850dg.mo64969j();
            while (true) {
                C11845db c11845dbMo64971l = abstractC11850dg.mo64971l();
                byte b10 = c11845dbMo64971l.f67320b;
                if (b10 == 0) {
                    abstractC11850dg.mo64970k();
                    if (!c11808bu.m64764m()) {
                        C11815c0.m64821a("Required field 'serial_num' was not found in serialized data! Struct: ", this);
                        return;
                    }
                    if (!c11808bu.m64767p()) {
                        C11815c0.m64821a("Required field 'ts_secs' was not found in serialized data! Struct: ", this);
                        return;
                    } else if (c11808bu.m64770s()) {
                        c11808bu.m64729G();
                        return;
                    } else {
                        C11815c0.m64821a("Required field 'length' was not found in serialized data! Struct: ", this);
                        return;
                    }
                }
                switch (c11845dbMo64971l.f67321c) {
                    case 1:
                        if (b10 != 11) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67139a = abstractC11850dg.mo64985z();
                            c11808bu.m64735a(true);
                        }
                        break;
                    case 2:
                        if (b10 != 11) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67140b = abstractC11850dg.mo64985z();
                            c11808bu.m64739b(true);
                        }
                        break;
                    case 3:
                        if (b10 != 11) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67141c = abstractC11850dg.mo64985z();
                            c11808bu.m64743c(true);
                        }
                        break;
                    case 4:
                        if (b10 != 8) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67142d = abstractC11850dg.mo64982w();
                            c11808bu.m64746d(true);
                        }
                        break;
                    case 5:
                        if (b10 != 8) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67143e = abstractC11850dg.mo64982w();
                            c11808bu.m64751e(true);
                        }
                        break;
                    case 6:
                        if (b10 != 8) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67144f = abstractC11850dg.mo64982w();
                            c11808bu.m64753f(true);
                        }
                        break;
                    case 7:
                        if (b10 != 11) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67145g = abstractC11850dg.mo64942A();
                            c11808bu.m64754g(true);
                        }
                        break;
                    case 8:
                        if (b10 != 11) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67146h = abstractC11850dg.mo64985z();
                            c11808bu.m64757h(true);
                        }
                        break;
                    case 9:
                        if (b10 != 11) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67147i = abstractC11850dg.mo64985z();
                            c11808bu.m64759i(true);
                        }
                        break;
                    case 10:
                        if (b10 != 8) {
                            C11853dj.m65023a(abstractC11850dg, b10);
                        } else {
                            c11808bu.f67148j = abstractC11850dg.mo64982w();
                            c11808bu.m64760j(true);
                        }
                        break;
                    default:
                        C11853dj.m65023a(abstractC11850dg, b10);
                        break;
                }
                abstractC11850dg.mo64972m();
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11808bu c11808bu) throws C11829cn {
            c11808bu.m64729G();
            abstractC11850dg.mo64953a(C11808bu.f67123m);
            if (c11808bu.f67139a != null) {
                abstractC11850dg.mo64948a(C11808bu.f67124n);
                abstractC11850dg.mo64954a(c11808bu.f67139a);
                abstractC11850dg.mo64960c();
            }
            if (c11808bu.f67140b != null) {
                abstractC11850dg.mo64948a(C11808bu.f67125o);
                abstractC11850dg.mo64954a(c11808bu.f67140b);
                abstractC11850dg.mo64960c();
            }
            if (c11808bu.f67141c != null) {
                abstractC11850dg.mo64948a(C11808bu.f67126p);
                abstractC11850dg.mo64954a(c11808bu.f67141c);
                abstractC11850dg.mo64960c();
            }
            abstractC11850dg.mo64948a(C11808bu.f67127q);
            abstractC11850dg.mo64946a(c11808bu.f67142d);
            abstractC11850dg.mo64960c();
            abstractC11850dg.mo64948a(C11808bu.f67128r);
            abstractC11850dg.mo64946a(c11808bu.f67143e);
            abstractC11850dg.mo64960c();
            abstractC11850dg.mo64948a(C11808bu.f67129s);
            abstractC11850dg.mo64946a(c11808bu.f67144f);
            abstractC11850dg.mo64960c();
            if (c11808bu.f67145g != null) {
                abstractC11850dg.mo64948a(C11808bu.f67130t);
                abstractC11850dg.mo64955a(c11808bu.f67145g);
                abstractC11850dg.mo64960c();
            }
            if (c11808bu.f67146h != null) {
                abstractC11850dg.mo64948a(C11808bu.f67131u);
                abstractC11850dg.mo64954a(c11808bu.f67146h);
                abstractC11850dg.mo64960c();
            }
            if (c11808bu.f67147i != null) {
                abstractC11850dg.mo64948a(C11808bu.f67132v);
                abstractC11850dg.mo64954a(c11808bu.f67147i);
                abstractC11850dg.mo64960c();
            }
            if (c11808bu.m64728F()) {
                abstractC11850dg.mo64948a(C11808bu.f67133w);
                abstractC11850dg.mo64946a(c11808bu.f67148j);
                abstractC11850dg.mo64960c();
            }
            abstractC11850dg.mo64962d();
            abstractC11850dg.mo64959b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bu$b */
    public static class b implements InterfaceC11859dp {
        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11859dp
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo64783b() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bu$c */
    public static class c extends AbstractC11861dr<C11808bu> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo64779a(AbstractC11850dg abstractC11850dg, C11808bu c11808bu) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            c11856dm.mo64954a(c11808bu.f67139a);
            c11856dm.mo64954a(c11808bu.f67140b);
            c11856dm.mo64954a(c11808bu.f67141c);
            c11856dm.mo64946a(c11808bu.f67142d);
            c11856dm.mo64946a(c11808bu.f67143e);
            c11856dm.mo64946a(c11808bu.f67144f);
            c11856dm.mo64955a(c11808bu.f67145g);
            c11856dm.mo64954a(c11808bu.f67146h);
            c11856dm.mo64954a(c11808bu.f67147i);
            BitSet bitSet = new BitSet();
            if (c11808bu.m64728F()) {
                bitSet.set(0);
            }
            c11856dm.m65027a(bitSet, 1);
            if (c11808bu.m64728F()) {
                c11856dm.mo64946a(c11808bu.f67148j);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC11858do
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo64781b(AbstractC11850dg abstractC11850dg, C11808bu c11808bu) throws C11829cn {
            C11856dm c11856dm = (C11856dm) abstractC11850dg;
            c11808bu.f67139a = c11856dm.mo64985z();
            c11808bu.m64735a(true);
            c11808bu.f67140b = c11856dm.mo64985z();
            c11808bu.m64739b(true);
            c11808bu.f67141c = c11856dm.mo64985z();
            c11808bu.m64743c(true);
            c11808bu.f67142d = c11856dm.mo64982w();
            c11808bu.m64746d(true);
            c11808bu.f67143e = c11856dm.mo64982w();
            c11808bu.m64751e(true);
            c11808bu.f67144f = c11856dm.mo64982w();
            c11808bu.m64753f(true);
            c11808bu.f67145g = c11856dm.mo64942A();
            c11808bu.m64754g(true);
            c11808bu.f67146h = c11856dm.mo64985z();
            c11808bu.m64757h(true);
            c11808bu.f67147i = c11856dm.mo64985z();
            c11808bu.m64759i(true);
            if (c11856dm.m65028b(1).get(0)) {
                c11808bu.f67148j = c11856dm.mo64982w();
                c11808bu.m64760j(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bu$d */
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
        f67134x = map;
        map.put(AbstractC11860dq.class, new b());
        map.put(AbstractC11861dr.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.VERSION, new C11835ct("version", (byte) 1, new C11836cu((byte) 11)));
        enumMap.put(e.ADDRESS, new C11835ct("address", (byte) 1, new C11836cu((byte) 11)));
        enumMap.put(e.SIGNATURE, new C11835ct(C11902a.f67839x, (byte) 1, new C11836cu((byte) 11)));
        enumMap.put(e.SERIAL_NUM, new C11835ct("serial_num", (byte) 1, new C11836cu((byte) 8)));
        enumMap.put(e.TS_SECS, new C11835ct("ts_secs", (byte) 1, new C11836cu((byte) 8)));
        enumMap.put(e.LENGTH, new C11835ct("length", (byte) 1, new C11836cu((byte) 8)));
        enumMap.put(e.ENTITY, new C11835ct("entity", (byte) 1, new C11836cu((byte) 11, true)));
        enumMap.put(e.GUID, new C11835ct("guid", (byte) 1, new C11836cu((byte) 11)));
        enumMap.put(e.CHECKSUM, new C11835ct("checksum", (byte) 1, new C11836cu((byte) 11)));
        enumMap.put(e.CODEX, new C11835ct("codex", (byte) 2, new C11836cu((byte) 8)));
        Map<e, C11835ct> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        f67121k = mapUnmodifiableMap;
        C11835ct.m64935a(C11808bu.class, mapUnmodifiableMap);
    }

    public C11808bu(C11808bu c11808bu) {
        this.f67137C = (byte) 0;
        this.f67138D = new e[]{e.CODEX};
        this.f67137C = c11808bu.f67137C;
        if (c11808bu.m64747d()) {
            this.f67139a = c11808bu.f67139a;
        }
        if (c11808bu.m64755g()) {
            this.f67140b = c11808bu.f67140b;
        }
        if (c11808bu.m64761j()) {
            this.f67141c = c11808bu.f67141c;
        }
        this.f67142d = c11808bu.f67142d;
        this.f67143e = c11808bu.f67143e;
        this.f67144f = c11808bu.f67144f;
        if (c11808bu.m64774w()) {
            this.f67145g = C11824ci.m64885d(c11808bu.f67145g);
        }
        if (c11808bu.m64777z()) {
            this.f67146h = c11808bu.f67146h;
        }
        if (c11808bu.m64725C()) {
            this.f67147i = c11808bu.f67147i;
        }
        this.f67148j = c11808bu.f67148j;
    }

    /* JADX INFO: renamed from: a */
    private void m64721a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f67137C = (byte) 0;
            read(new C11844da(new C11862ds(objectInputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: A */
    public String m64723A() {
        return this.f67147i;
    }

    /* JADX INFO: renamed from: B */
    public void m64724B() {
        this.f67147i = null;
    }

    /* JADX INFO: renamed from: C */
    public boolean m64725C() {
        return this.f67147i != null;
    }

    /* JADX INFO: renamed from: D */
    public int m64726D() {
        return this.f67148j;
    }

    /* JADX INFO: renamed from: E */
    public void m64727E() {
        this.f67137C = C11820ce.m64853b(this.f67137C, 3);
    }

    /* JADX INFO: renamed from: F */
    public boolean m64728F() {
        return C11820ce.m64849a(this.f67137C, 3);
    }

    /* JADX INFO: renamed from: G */
    public void m64729G() throws C11829cn {
        if (this.f67139a == null) {
            C11787b0.m64639a("Required field 'version' was not present! Struct: ", this);
            return;
        }
        if (this.f67140b == null) {
            C11787b0.m64639a("Required field 'address' was not present! Struct: ", this);
            return;
        }
        if (this.f67141c == null) {
            C11787b0.m64639a("Required field 'signature' was not present! Struct: ", this);
            return;
        }
        if (this.f67145g == null) {
            C11787b0.m64639a("Required field 'entity' was not present! Struct: ", this);
        } else if (this.f67146h == null) {
            C11787b0.m64639a("Required field 'guid' was not present! Struct: ", this);
        } else {
            if (this.f67147i != null) {
                return;
            }
            C11787b0.m64639a("Required field 'checksum' was not present! Struct: ", this);
        }
    }

    /* JADX INFO: renamed from: b */
    public C11808bu m64736b(int i10) {
        this.f67143e = i10;
        m64751e(true);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C11808bu m64740c(int i10) {
        this.f67144f = i10;
        m64753f(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void clear() {
        this.f67139a = null;
        this.f67140b = null;
        this.f67141c = null;
        m64746d(false);
        this.f67142d = 0;
        m64751e(false);
        this.f67143e = 0;
        m64753f(false);
        this.f67144f = 0;
        this.f67145g = null;
        this.f67146h = null;
        this.f67147i = null;
        m64760j(false);
        this.f67148j = 0;
    }

    /* JADX INFO: renamed from: d */
    public void m64746d(boolean z10) {
        this.f67137C = C11820ce.m64841a(this.f67137C, 0, z10);
    }

    /* JADX INFO: renamed from: e */
    public void m64751e(boolean z10) {
        this.f67137C = C11820ce.m64841a(this.f67137C, 1, z10);
    }

    /* JADX INFO: renamed from: f */
    public void m64753f(boolean z10) {
        this.f67137C = C11820ce.m64841a(this.f67137C, 2, z10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m64755g() {
        return this.f67140b != null;
    }

    /* JADX INFO: renamed from: h */
    public void m64757h(boolean z10) {
        if (z10) {
            return;
        }
        this.f67146h = null;
    }

    /* JADX INFO: renamed from: i */
    public void m64759i(boolean z10) {
        if (z10) {
            return;
        }
        this.f67147i = null;
    }

    /* JADX INFO: renamed from: j */
    public void m64760j(boolean z10) {
        this.f67137C = C11820ce.m64841a(this.f67137C, 3, z10);
    }

    /* JADX INFO: renamed from: k */
    public int m64762k() {
        return this.f67142d;
    }

    /* JADX INFO: renamed from: l */
    public void m64763l() {
        this.f67137C = C11820ce.m64853b(this.f67137C, 0);
    }

    /* JADX INFO: renamed from: m */
    public boolean m64764m() {
        return C11820ce.m64849a(this.f67137C, 0);
    }

    /* JADX INFO: renamed from: n */
    public int m64765n() {
        return this.f67143e;
    }

    /* JADX INFO: renamed from: o */
    public void m64766o() {
        this.f67137C = C11820ce.m64853b(this.f67137C, 1);
    }

    /* JADX INFO: renamed from: p */
    public boolean m64767p() {
        return C11820ce.m64849a(this.f67137C, 1);
    }

    /* JADX INFO: renamed from: q */
    public int m64768q() {
        return this.f67144f;
    }

    /* JADX INFO: renamed from: r */
    public void m64769r() {
        this.f67137C = C11820ce.m64853b(this.f67137C, 2);
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void read(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f67134x.get(abstractC11850dg.mo65019D()).mo64783b().mo64781b(abstractC11850dg, this);
    }

    /* JADX INFO: renamed from: s */
    public boolean m64770s() {
        return C11820ce.m64849a(this.f67137C, 2);
    }

    /* JADX INFO: renamed from: t */
    public byte[] m64771t() {
        m64733a(C11824ci.m64884c(this.f67145g));
        ByteBuffer byteBuffer = this.f67145g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("UMEnvelope(");
        sb2.append("version:");
        String str = this.f67139a;
        if (str == null) {
            sb2.append("null");
        } else {
            sb2.append(str);
        }
        sb2.append(", ");
        sb2.append("address:");
        String str2 = this.f67140b;
        if (str2 == null) {
            sb2.append("null");
        } else {
            sb2.append(str2);
        }
        sb2.append(", ");
        sb2.append("signature:");
        String str3 = this.f67141c;
        if (str3 == null) {
            sb2.append("null");
        } else {
            sb2.append(str3);
        }
        sb2.append(", ");
        sb2.append("serial_num:");
        sb2.append(this.f67142d);
        sb2.append(", ");
        sb2.append("ts_secs:");
        sb2.append(this.f67143e);
        sb2.append(", ");
        sb2.append("length:");
        sb2.append(this.f67144f);
        sb2.append(", ");
        sb2.append("entity:");
        ByteBuffer byteBuffer = this.f67145g;
        if (byteBuffer == null) {
            sb2.append("null");
        } else {
            C11824ci.m64880a(byteBuffer, sb2);
        }
        sb2.append(", ");
        sb2.append("guid:");
        String str4 = this.f67146h;
        if (str4 == null) {
            sb2.append("null");
        } else {
            sb2.append(str4);
        }
        sb2.append(", ");
        sb2.append("checksum:");
        String str5 = this.f67147i;
        if (str5 == null) {
            sb2.append("null");
        } else {
            sb2.append(str5);
        }
        if (m64728F()) {
            sb2.append(", ");
            sb2.append("codex:");
            sb2.append(this.f67148j);
        }
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public ByteBuffer m64772u() {
        return this.f67145g;
    }

    /* JADX INFO: renamed from: v */
    public void m64773v() {
        this.f67145g = null;
    }

    /* JADX INFO: renamed from: w */
    public boolean m64774w() {
        return this.f67145g != null;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    public void write(AbstractC11850dg abstractC11850dg) throws C11829cn {
        f67134x.get(abstractC11850dg.mo65019D()).mo64783b().mo64779a(abstractC11850dg, this);
    }

    /* JADX INFO: renamed from: x */
    public String m64775x() {
        return this.f67146h;
    }

    /* JADX INFO: renamed from: y */
    public void m64776y() {
        this.f67146h = null;
    }

    /* JADX INFO: renamed from: z */
    public boolean m64777z() {
        return this.f67146h != null;
    }

    /* JADX INFO: renamed from: h */
    public String m64756h() {
        return this.f67141c;
    }

    /* JADX INFO: renamed from: i */
    public void m64758i() {
        this.f67141c = null;
    }

    /* JADX INFO: renamed from: b */
    public C11808bu m64737b(String str) {
        this.f67140b = str;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C11808bu m64741c(String str) {
        this.f67141c = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m64739b(boolean z10) {
        if (z10) {
            return;
        }
        this.f67140b = null;
    }

    /* JADX INFO: renamed from: c */
    public void m64743c(boolean z10) {
        if (z10) {
            return;
        }
        this.f67141c = null;
    }

    /* JADX INFO: renamed from: g */
    public void m64754g(boolean z10) {
        if (z10) {
            return;
        }
        this.f67145g = null;
    }

    /* JADX INFO: renamed from: b */
    public String m64738b() {
        return this.f67139a;
    }

    /* JADX INFO: renamed from: c */
    public void m64742c() {
        this.f67139a = null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m64747d() {
        return this.f67139a != null;
    }

    /* JADX INFO: renamed from: e */
    public String m64750e() {
        return this.f67140b;
    }

    /* JADX INFO: renamed from: f */
    public void m64752f() {
        this.f67140b = null;
    }

    /* JADX INFO: renamed from: j */
    public boolean m64761j() {
        return this.f67141c != null;
    }

    /* JADX INFO: renamed from: d */
    public C11808bu m64745d(String str) {
        this.f67146h = str;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C11808bu m64749e(String str) {
        this.f67147i = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C11808bu m64744d(int i10) {
        this.f67148j = i10;
        m64760j(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e fieldForId(int i10) {
        return e.m64787a(i10);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bu$e */
    public enum e implements InterfaceC11830co {
        VERSION(1, "version"),
        ADDRESS(2, "address"),
        SIGNATURE(3, C11902a.f67839x),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");


        /* JADX INFO: renamed from: k */
        private static final Map<String, e> f67159k = new HashMap();

        /* JADX INFO: renamed from: l */
        private final short f67161l;

        /* JADX INFO: renamed from: m */
        private final String f67162m;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f67159k.put(eVar.mo64791b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f67161l = s10;
            this.f67162m = str;
        }

        /* JADX INFO: renamed from: a */
        public static e m64787a(int i10) {
            switch (i10) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m64789b(int i10) {
            e eVarM64787a = m64787a(i10);
            if (eVarM64787a != null) {
                return eVarM64787a;
            }
            C11843d0.m64994a("Field ", i10, " doesn't exist!");
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: b */
        public String mo64791b() {
            return this.f67162m;
        }

        /* JADX INFO: renamed from: a */
        public static e m64788a(String str) {
            return f67159k.get(str);
        }

        @Override // com.umeng.analytics.pro.InterfaceC11830co
        /* JADX INFO: renamed from: a */
        public short mo64790a() {
            return this.f67161l;
        }
    }

    /* JADX INFO: renamed from: a */
    public C11808bu m64732a(String str) {
        this.f67139a = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public void m64735a(boolean z10) {
        if (z10) {
            return;
        }
        this.f67139a = null;
    }

    /* JADX INFO: renamed from: a */
    public C11808bu m64731a(int i10) {
        this.f67142d = i10;
        m64746d(true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C11808bu m64734a(byte[] bArr) {
        m64733a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C11808bu m64733a(ByteBuffer byteBuffer) {
        this.f67145g = byteBuffer;
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m64722a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C11844da(new C11862ds(objectOutputStream)));
        } catch (C11829cn e10) {
            C2923a0.m12816a(e10.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11823ch
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11808bu deepCopy() {
        return new C11808bu(this);
    }

    public C11808bu(String str, String str2, String str3, int i10, int i11, int i12, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f67139a = str;
        this.f67140b = str2;
        this.f67141c = str3;
        this.f67142d = i10;
        m64746d(true);
        this.f67143e = i11;
        m64751e(true);
        this.f67144f = i12;
        m64753f(true);
        this.f67145g = byteBuffer;
        this.f67146h = str4;
        this.f67147i = str5;
    }

    public C11808bu() {
        this.f67137C = (byte) 0;
        this.f67138D = new e[]{e.CODEX};
    }
}
