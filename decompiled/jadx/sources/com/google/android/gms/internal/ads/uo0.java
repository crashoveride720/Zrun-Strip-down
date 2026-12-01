package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class uo0 {

    /* JADX INFO: renamed from: a */
    public static uo0 f58026a;

    /* JADX INFO: renamed from: b */
    public static synchronized uo0 m56657b(Context context) {
        try {
            uo0 uo0Var = f58026a;
            if (uo0Var != null) {
                return uo0Var;
            }
            Context applicationContext = context.getApplicationContext();
            b40.m46816a(applicationContext);
            InterfaceC21190o1 interfaceC21190o1M57519t = C19070s.m92446l().m57519t();
            interfaceC21190o1M57519t.mo98928g(applicationContext);
            oo0 oo0Var = new oo0(null);
            oo0Var.m53958a(applicationContext);
            oo0Var.m53959b(C19070s.m92449o());
            oo0Var.m53960c(interfaceC21190o1M57519t);
            oo0Var.m53961d(C19070s.m92438d());
            uo0 uo0VarM53962e = oo0Var.m53962e();
            f58026a = uo0VarM53962e;
            ((io0) ((po0) uo0VarM53962e).f54576e.mo45900p()).m50795a();
            final zo0 zo0Var = (zo0) ((po0) f58026a).f54581j.mo45900p();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44009m1)).booleanValue()) {
                C19070s.m92441g();
                final Map mapM98829i0 = C21148d2.m98829i0((String) C19327a0.m93451c().m58502d(b40.f44027n1));
                Iterator it = mapM98829i0.keySet().iterator();
                while (it.hasNext()) {
                    zo0Var.m58756b((String) it.next());
                }
                zo0Var.m58755a(new xo0() { // from class: com.google.android.gms.internal.ads.yo0
                    @Override // com.google.android.gms.internal.ads.xo0
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo57919a(SharedPreferences sharedPreferences, String str, String str2) {
                        zo0Var.m58757c(mapM98829i0, sharedPreferences, str, str2);
                    }
                });
            }
            return f58026a;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract mo0 mo54341a();
}
