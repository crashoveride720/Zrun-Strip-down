package p774z5;

import android.content.Context;
import androidx.work.C1284a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import p044c6.C2134e;
import p362h6.C14170p;
import p362h6.InterfaceC14171q;
import p387i6.C14498g;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: z5.f */
/* JADX INFO: loaded from: classes.dex */
public class C21078f {

    /* JADX INFO: renamed from: a */
    public static final String f102428a = AbstractC20542j.m96938f("Schedulers");

    /* JADX INFO: renamed from: a */
    public static InterfaceC21077e m98440a(Context context, C21081i c21081i) {
        C2134e c2134e = new C2134e(context, c21081i);
        C14498g.m75839a(context, SystemJobService.class, true);
        AbstractC20542j.m96936c().mo96939a(f102428a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return c2134e;
    }

    /* JADX INFO: renamed from: b */
    public static void m98441b(C1284a c1284a, WorkDatabase workDatabase, List<InterfaceC21077e> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC14171q interfaceC14171qMo6857n = workDatabase.mo6857n();
        workDatabase.beginTransaction();
        try {
            List<C14170p> listMo74581o = interfaceC14171qMo6857n.mo74581o(c1284a.m6825h());
            List<C14170p> listMo74577k = interfaceC14171qMo6857n.mo74577k(200);
            if (listMo74581o != null && listMo74581o.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator<C14170p> it = listMo74581o.iterator();
                while (it.hasNext()) {
                    interfaceC14171qMo6857n.mo74579m(it.next().f78223a, jCurrentTimeMillis);
                }
            }
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (listMo74581o != null && listMo74581o.size() > 0) {
                C14170p[] c14170pArr = (C14170p[]) listMo74581o.toArray(new C14170p[listMo74581o.size()]);
                for (InterfaceC21077e interfaceC21077e : list) {
                    if (interfaceC21077e.mo707c()) {
                        interfaceC21077e.mo710f(c14170pArr);
                    }
                }
            }
            if (listMo74577k == null || listMo74577k.size() <= 0) {
                return;
            }
            C14170p[] c14170pArr2 = (C14170p[]) listMo74577k.toArray(new C14170p[listMo74577k.size()]);
            for (InterfaceC21077e interfaceC21077e2 : list) {
                if (!interfaceC21077e2.mo707c()) {
                    interfaceC21077e2.mo710f(c14170pArr2);
                }
            }
        } catch (Throwable th2) {
            workDatabase.endTransaction();
            throw th2;
        }
    }
}
