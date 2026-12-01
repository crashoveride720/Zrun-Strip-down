package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p276d6.C13019d;
import p362h6.C14170p;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.b */
/* JADX INFO: loaded from: classes.dex */
public class C1292b {

    /* JADX INFO: renamed from: e */
    public static final String f6059e = AbstractC20542j.m96938f("ConstraintsCmdHandler");

    /* JADX INFO: renamed from: a */
    public final Context f6060a;

    /* JADX INFO: renamed from: b */
    public final int f6061b;

    /* JADX INFO: renamed from: c */
    public final C1294d f6062c;

    /* JADX INFO: renamed from: d */
    public final C13019d f6063d;

    public C1292b(Context context, int i10, C1294d c1294d) {
        this.f6060a = context;
        this.f6061b = i10;
        this.f6062c = c1294d;
        this.f6063d = new C13019d(context, c1294d.m6898f(), null);
    }

    /* JADX INFO: renamed from: a */
    public void m6889a() {
        List<C14170p> listMo74570d = this.f6062c.m6899g().m98470o().mo6857n().mo74570d();
        ConstraintProxy.m6871a(this.f6060a, listMo74570d);
        this.f6063d.m70163d(listMo74570d);
        ArrayList arrayList = new ArrayList(listMo74570d.size());
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C14170p c14170p : listMo74570d) {
            String str = c14170p.f78223a;
            if (jCurrentTimeMillis >= c14170p.m74561a() && (!c14170p.m74562b() || this.f6063d.m70162c(str))) {
                arrayList.add(c14170p);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = ((C14170p) it.next()).f78223a;
            Intent intentM6876b = C1291a.m6876b(this.f6060a, str2);
            AbstractC20542j.m96936c().mo96939a(f6059e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            C1294d c1294d = this.f6062c;
            c1294d.m6903k(new C1294d.b(c1294d, intentM6876b, this.f6061b));
        }
        this.f6063d.m70164e();
    }
}
