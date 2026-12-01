package com.baidu.mapauto.auth.org.spongycastle.asn1;

import androidx.recyclerview.widget.C1178w;
import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.s */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3999s extends AbstractC3996r implements Iterable<InterfaceC3953d> {

    /* JADX INFO: renamed from: a */
    public Vector f20035a = new Vector();

    public AbstractC3999s(C3956e c3956e) {
        for (int i10 = 0; i10 != c3956e.m17319a(); i10++) {
            this.f20035a.addElement(c3956e.m17320a(i10));
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC3999s m17351a(Object obj) {
        if (obj == null || (obj instanceof AbstractC3999s)) {
            return (AbstractC3999s) obj;
        }
        if (obj instanceof InterfaceC4002t) {
            return m17351a((Object) ((InterfaceC4002t) obj).mo17312c());
        }
        if (obj instanceof byte[]) {
            try {
                return m17351a((Object) AbstractC3996r.m17349a((byte[]) obj));
            } catch (IOException e10) {
                C1178w.m6392a(C3930a.m17285a("failed to construct sequence from byte[]: "), e10.getMessage());
                return null;
            }
        }
        if (obj instanceof InterfaceC3953d) {
            AbstractC3996r abstractC3996rMo17312c = ((InterfaceC3953d) obj).mo17312c();
            if (abstractC3996rMo17312c instanceof AbstractC3999s) {
                return (AbstractC3999s) abstractC3996rMo17312c;
            }
        }
        C1178w.m6392a(C3930a.m17285a("unknown object in getInstance: "), obj.getClass().getName());
        return null;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: g */
    public AbstractC3996r mo17313g() {
        C4019z0 c4019z0 = new C4019z0();
        c4019z0.f20035a = this.f20035a;
        return c4019z0;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: h */
    public AbstractC3996r mo17314h() {
        C3979l1 c3979l1 = new C3979l1();
        c3979l1.f20035a = this.f20035a;
        return c3979l1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        Enumeration enumerationMo17353i = mo17353i();
        int size = size();
        while (enumerationMo17353i.hasMoreElements()) {
            size = (size * 17) ^ ((InterfaceC3953d) enumerationMo17353i.nextElement()).hashCode();
        }
        return size;
    }

    /* JADX INFO: renamed from: i */
    public Enumeration mo17353i() {
        return this.f20035a.elements();
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC3953d> iterator() {
        InterfaceC3953d[] interfaceC3953dArr = new InterfaceC3953d[size()];
        for (int i10 = 0; i10 != size(); i10++) {
            interfaceC3953dArr[i10] = mo17352a(i10);
        }
        return new C4020a.a(interfaceC3953dArr);
    }

    public int size() {
        return this.f20035a.size();
    }

    public final String toString() {
        return this.f20035a.toString();
    }

    public AbstractC3999s() {
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (!(abstractC3996r instanceof AbstractC3999s)) {
            return false;
        }
        AbstractC3999s abstractC3999s = (AbstractC3999s) abstractC3996r;
        if (size() != abstractC3999s.size()) {
            return false;
        }
        Enumeration enumerationMo17353i = mo17353i();
        Enumeration enumerationMo17353i2 = abstractC3999s.mo17353i();
        while (enumerationMo17353i.hasMoreElements()) {
            InterfaceC3953d interfaceC3953d = (InterfaceC3953d) enumerationMo17353i.nextElement();
            InterfaceC3953d interfaceC3953d2 = (InterfaceC3953d) enumerationMo17353i2.nextElement();
            AbstractC3996r abstractC3996rMo17312c = interfaceC3953d.mo17312c();
            AbstractC3996r abstractC3996rMo17312c2 = interfaceC3953d2.mo17312c();
            if (abstractC3996rMo17312c != abstractC3996rMo17312c2 && !abstractC3996rMo17312c.equals(abstractC3996rMo17312c2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC3953d mo17352a(int i10) {
        return (InterfaceC3953d) this.f20035a.elementAt(i10);
    }
}
