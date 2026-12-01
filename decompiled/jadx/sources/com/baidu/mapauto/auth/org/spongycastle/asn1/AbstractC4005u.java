package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.C4020a;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4005u extends AbstractC3996r implements Iterable<InterfaceC3953d> {

    /* JADX INFO: renamed from: a */
    public Vector f20042a = new Vector();

    /* JADX INFO: renamed from: b */
    public boolean f20043b = false;

    public AbstractC4005u(C3956e c3956e) {
        for (int i10 = 0; i10 != c3956e.m17319a(); i10++) {
            this.f20042a.addElement(c3956e.m17320a(i10));
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (!(abstractC3996r instanceof AbstractC4005u)) {
            return false;
        }
        AbstractC4005u abstractC4005u = (AbstractC4005u) abstractC3996r;
        if (this.f20042a.size() != abstractC4005u.f20042a.size()) {
            return false;
        }
        Enumeration enumerationElements = this.f20042a.elements();
        Enumeration enumerationElements2 = abstractC4005u.f20042a.elements();
        while (enumerationElements.hasMoreElements()) {
            InterfaceC3953d interfaceC3953d = (InterfaceC3953d) enumerationElements.nextElement();
            if (interfaceC3953d == null) {
                interfaceC3953d = C4003t0.f20038a;
            }
            InterfaceC3953d interfaceC3953d2 = (InterfaceC3953d) enumerationElements2.nextElement();
            if (interfaceC3953d2 == null) {
                interfaceC3953d2 = C4003t0.f20038a;
            }
            AbstractC3996r abstractC3996rMo17312c = interfaceC3953d.mo17312c();
            AbstractC3996r abstractC3996rMo17312c2 = interfaceC3953d2.mo17312c();
            if (abstractC3996rMo17312c != abstractC3996rMo17312c2 && !abstractC3996rMo17312c.equals(abstractC3996rMo17312c2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: g */
    public final AbstractC3996r mo17313g() throws IOException {
        if (this.f20043b) {
            C3949b1 c3949b1 = new C3949b1();
            c3949b1.f20042a = this.f20042a;
            return c3949b1;
        }
        Vector vector = new Vector();
        for (int i10 = 0; i10 != this.f20042a.size(); i10++) {
            vector.addElement(this.f20042a.elementAt(i10));
        }
        C3949b1 c3949b2 = new C3949b1();
        c3949b2.f20042a = vector;
        c3949b2.m17355i();
        return c3949b2;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: h */
    public final AbstractC3996r mo17314h() {
        C3982m1 c3982m1 = new C3982m1();
        c3982m1.f20042a = this.f20042a;
        return c3982m1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        Enumeration enumerationElements = this.f20042a.elements();
        int size = this.f20042a.size();
        while (enumerationElements.hasMoreElements()) {
            Object obj = (InterfaceC3953d) enumerationElements.nextElement();
            if (obj == null) {
                obj = C4003t0.f20038a;
            }
            size = (size * 17) ^ obj.hashCode();
        }
        return size;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: i */
    public final void m17355i() throws java.io.IOException {
        /*
            r15 = this;
            java.lang.String r0 = "cannot encode object added to SET"
            java.lang.String r1 = "DER"
            boolean r2 = r15.f20043b
            if (r2 != 0) goto L86
            r2 = 1
            r15.f20043b = r2
            java.util.Vector r3 = r15.f20042a
            int r3 = r3.size()
            if (r3 <= r2) goto L86
            java.util.Vector r3 = r15.f20042a
            int r3 = r3.size()
            int r3 = r3 - r2
            r4 = r2
        L1b:
            if (r4 == 0) goto L86
            java.util.Vector r4 = r15.f20042a
            r5 = 0
            java.lang.Object r4 = r4.elementAt(r5)
            com.baidu.mapauto.auth.org.spongycastle.asn1.d r4 = (com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d) r4
            com.baidu.mapauto.auth.org.spongycastle.asn1.r r4 = r4.mo17312c()     // Catch: java.io.IOException -> L83
            byte[] r4 = r4.m17331a(r1)     // Catch: java.io.IOException -> L83
            r7 = r4
            r4 = r5
            r6 = r4
            r8 = r6
        L32:
            if (r8 == r3) goto L80
            java.util.Vector r9 = r15.f20042a
            int r10 = r8 + 1
            java.lang.Object r9 = r9.elementAt(r10)
            com.baidu.mapauto.auth.org.spongycastle.asn1.d r9 = (com.baidu.mapauto.auth.org.spongycastle.asn1.InterfaceC3953d) r9
            com.baidu.mapauto.auth.org.spongycastle.asn1.r r9 = r9.mo17312c()     // Catch: java.io.IOException -> L7c
            byte[] r9 = r9.m17331a(r1)     // Catch: java.io.IOException -> L7c
            int r11 = r7.length
            int r12 = r9.length
            int r11 = java.lang.Math.min(r11, r12)
            r12 = r5
        L4d:
            if (r12 == r11) goto L5f
            r13 = r7[r12]
            r14 = r9[r12]
            if (r13 == r14) goto L5c
            r11 = r13 & 255(0xff, float:3.57E-43)
            r12 = r14 & 255(0xff, float:3.57E-43)
            if (r11 >= r12) goto L64
            goto L62
        L5c:
            int r12 = r12 + 1
            goto L4d
        L5f:
            int r12 = r7.length
            if (r11 != r12) goto L64
        L62:
            r7 = r9
            goto L7a
        L64:
            java.util.Vector r4 = r15.f20042a
            java.lang.Object r4 = r4.elementAt(r8)
            java.util.Vector r6 = r15.f20042a
            java.lang.Object r9 = r6.elementAt(r10)
            r6.setElementAt(r9, r8)
            java.util.Vector r6 = r15.f20042a
            r6.setElementAt(r4, r10)
            r6 = r2
            r4 = r8
        L7a:
            r8 = r10
            goto L32
        L7c:
            p490n6.C16412h0.m82600a(r0)
            return
        L80:
            r3 = r4
            r4 = r6
            goto L1b
        L83:
            p490n6.C16412h0.m82600a(r0)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC4005u.m17355i():void");
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC3953d> iterator() {
        InterfaceC3953d[] interfaceC3953dArr = new InterfaceC3953d[this.f20042a.size()];
        for (int i10 = 0; i10 != this.f20042a.size(); i10++) {
            interfaceC3953dArr[i10] = (InterfaceC3953d) this.f20042a.elementAt(i10);
        }
        return new C4020a.a(interfaceC3953dArr);
    }

    public final String toString() {
        return this.f20042a.toString();
    }

    public AbstractC4005u() {
    }
}
