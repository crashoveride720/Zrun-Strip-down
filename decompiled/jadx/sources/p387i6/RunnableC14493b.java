package p387i6;

import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p362h6.C14155a;
import p362h6.C14164j;
import p362h6.C14170p;
import p362h6.C14173s;
import p362h6.InterfaceC14156b;
import p362h6.InterfaceC14171q;
import p748y5.AbstractC20542j;
import p748y5.AbstractC20552t;
import p748y5.C20550r;
import p748y5.EnumC20536d;
import p748y5.InterfaceC20545m;
import p774z5.C21075c;
import p774z5.C21078f;
import p774z5.C21079g;
import p774z5.C21081i;

/* JADX INFO: renamed from: i6.b */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC14493b implements Runnable {

    /* JADX INFO: renamed from: c */
    public static final String f79647c = AbstractC20542j.m96938f("EnqueueRunnable");

    /* JADX INFO: renamed from: a */
    public final C21079g f79648a;

    /* JADX INFO: renamed from: b */
    public final C21075c f79649b = new C21075c();

    public RunnableC14493b(C21079g c21079g) {
        this.f79648a = c21079g;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m75825b(C21079g c21079g) {
        boolean zM75826c = m75826c(c21079g.m98450g(), c21079g.m98449f(), (String[]) C21079g.m98443l(c21079g).toArray(new String[0]), c21079g.m98447d(), c21079g.m98445b());
        c21079g.m98453k();
        return zM75826c;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0135 A[PHI: r0 r8 r11 r12 r13
      0x0135: PHI (r0v1 java.lang.String[]) = 
      (r0v0 java.lang.String[])
      (r0v0 java.lang.String[])
      (r0v0 java.lang.String[])
      (r0v13 java.lang.String[])
      (r0v13 java.lang.String[])
     binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r8v2 boolean) = (r8v1 boolean), (r8v1 boolean), (r8v1 boolean), (r8v5 boolean), (r8v6 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r11v2 boolean) = (r11v1 boolean), (r11v1 boolean), (r11v1 boolean), (r11v4 boolean), (r11v4 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r12v2 boolean) = (r12v1 boolean), (r12v1 boolean), (r12v1 boolean), (r12v5 boolean), (r12v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v1 boolean), (r13v5 boolean), (r13v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    public static boolean m75826c(C21081i c21081i, List<? extends AbstractC20552t> list, String[] strArr, String str, EnumC20536d enumC20536d) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseM98470o = c21081i.m98470o();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = false;
            z11 = false;
            z12 = true;
            for (String str2 : strArr2) {
                C14170p c14170pMo74574h = workDatabaseM98470o.mo6857n().mo74574h(str2);
                if (c14170pMo74574h == null) {
                    AbstractC20542j.m96936c().mo96940b(f79647c, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                C20550r.a aVar = c14170pMo74574h.f78224b;
                z12 &= aVar == C20550r.a.SUCCEEDED;
                if (aVar == C20550r.a.FAILED) {
                    z11 = true;
                } else if (aVar == C20550r.a.CANCELLED) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            z13 = false;
        } else {
            List<C14170p.b> listMo74580n = workDatabaseM98470o.mo6857n().mo74580n(str);
            if (listMo74580n.isEmpty()) {
                z13 = false;
            } else if (enumC20536d == EnumC20536d.APPEND || enumC20536d == EnumC20536d.APPEND_OR_REPLACE) {
                InterfaceC14156b interfaceC14156bMo6852f = workDatabaseM98470o.mo6852f();
                List arrayList = new ArrayList();
                for (C14170p.b bVar : listMo74580n) {
                    if (!interfaceC14156bMo6852f.mo74544d(bVar.f78241a)) {
                        C20550r.a aVar2 = bVar.f78242b;
                        boolean z15 = (aVar2 == C20550r.a.SUCCEEDED) & z12;
                        if (aVar2 == C20550r.a.FAILED) {
                            z11 = true;
                        } else if (aVar2 == C20550r.a.CANCELLED) {
                            z10 = true;
                        }
                        arrayList.add(bVar.f78241a);
                        z12 = z15;
                    }
                }
                if (enumC20536d == EnumC20536d.APPEND_OR_REPLACE && (z10 || z11)) {
                    InterfaceC14171q interfaceC14171qMo6857n = workDatabaseM98470o.mo6857n();
                    Iterator<C14170p.b> it = interfaceC14171qMo6857n.mo74580n(str).iterator();
                    while (it.hasNext()) {
                        interfaceC14171qMo6857n.mo74567a(it.next().f78241a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z10 = false;
                    z11 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z14 = strArr2.length > 0;
                z13 = false;
            } else {
                if (enumC20536d == EnumC20536d.KEEP) {
                    Iterator<C14170p.b> it2 = listMo74580n.iterator();
                    while (it2.hasNext()) {
                        C20550r.a aVar3 = it2.next().f78242b;
                        if (aVar3 == C20550r.a.ENQUEUED || aVar3 == C20550r.a.RUNNING) {
                            return false;
                        }
                    }
                }
                AbstractRunnableC14492a.m75818c(str, c21081i, false).run();
                InterfaceC14171q interfaceC14171qMo6857n2 = workDatabaseM98470o.mo6857n();
                Iterator<C14170p.b> it3 = listMo74580n.iterator();
                while (it3.hasNext()) {
                    interfaceC14171qMo6857n2.mo74567a(it3.next().f78241a);
                }
                z13 = true;
            }
        }
        Iterator<? extends AbstractC20552t> it4 = list.iterator();
        while (it4.hasNext()) {
            AbstractC20552t next = it4.next();
            C14170p c14170pM96960c = next.m96960c();
            if (!z14 || z12) {
                if (c14170pM96960c.m74564d()) {
                    c14170pM96960c.f78236n = 0L;
                } else {
                    c14170pM96960c.f78236n = jCurrentTimeMillis;
                }
            } else if (z11) {
                c14170pM96960c.f78224b = C20550r.a.FAILED;
            } else if (z10) {
                c14170pM96960c.f78224b = C20550r.a.CANCELLED;
            } else {
                c14170pM96960c.f78224b = C20550r.a.BLOCKED;
            }
            if (c14170pM96960c.f78224b == C20550r.a.ENQUEUED) {
                z13 = true;
            }
            workDatabaseM98470o.mo6857n().mo74571e(c14170pM96960c);
            if (z14) {
                int length = strArr2.length;
                int i10 = 0;
                while (i10 < length) {
                    workDatabaseM98470o.mo6852f().mo74541a(new C14155a(next.m96958a(), strArr2[i10]));
                    i10++;
                    strArr2 = strArr2;
                    it4 = it4;
                }
            }
            String[] strArr3 = strArr2;
            Iterator<? extends AbstractC20552t> it5 = it4;
            Iterator<String> it6 = next.m96959b().iterator();
            while (it6.hasNext()) {
                workDatabaseM98470o.mo6858o().mo74590b(new C14173s(it6.next(), next.m96958a()));
            }
            if (!zIsEmpty) {
                workDatabaseM98470o.mo6855l().mo74555b(new C14164j(str, next.m96958a()));
            }
            strArr2 = strArr3;
            it4 = it5;
        }
        return z13;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m75827e(C21079g c21079g) {
        List<C21079g> listM98448e = c21079g.m98448e();
        boolean z10 = false;
        if (listM98448e != null) {
            boolean zM75827e = false;
            for (C21079g c21079g2 : listM98448e) {
                if (c21079g2.m98452j()) {
                    AbstractC20542j.m96936c().mo96943h(f79647c, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", c21079g2.m98446c())), new Throwable[0]);
                } else {
                    zM75827e |= m75827e(c21079g2);
                }
            }
            z10 = zM75827e;
        }
        return m75825b(c21079g) | z10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m75828a() {
        WorkDatabase workDatabaseM98470o = this.f79648a.m98450g().m98470o();
        workDatabaseM98470o.beginTransaction();
        try {
            boolean zM75827e = m75827e(this.f79648a);
            workDatabaseM98470o.setTransactionSuccessful();
            return zM75827e;
        } finally {
            workDatabaseM98470o.endTransaction();
        }
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC20545m m75829d() {
        return this.f79649b;
    }

    /* JADX INFO: renamed from: f */
    public void m75830f() {
        C21081i c21081iM98450g = this.f79648a.m98450g();
        C21078f.m98441b(c21081iM98450g.m98466i(), c21081iM98450g.m98470o(), c21081iM98450g.m98469n());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f79648a.m98451h()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f79648a));
            }
            if (m75828a()) {
                C14498g.m75839a(this.f79648a.m98450g().m98465h(), RescheduleReceiver.class, true);
                m75830f();
            }
            this.f79649b.m98427a(InterfaceC20545m.f101189a);
        } catch (Throwable th2) {
            this.f79649b.m98427a(new InterfaceC20545m.b.a(th2));
        }
    }
}
