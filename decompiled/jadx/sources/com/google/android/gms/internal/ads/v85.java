package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class v85 extends u85 {
    @Override // com.google.android.gms.internal.ads.u85
    /* JADX INFO: renamed from: a */
    public final void mo56438a(p85 p85Var, Map.Entry entry) throws IOException {
        g95 g95Var = (g95) entry.getKey();
        if (!g95Var.f48234c) {
            fc5 fc5Var = fc5.f47461c;
            switch (g95Var.f48233b.ordinal()) {
                case 0:
                    p85Var.m54175s(g95Var.f48232a, ((Double) entry.getValue()).doubleValue());
                    break;
                case 1:
                    p85Var.m54174r(g95Var.f48232a, ((Float) entry.getValue()).floatValue());
                    break;
                case 2:
                    p85Var.m54172p(g95Var.f48232a, ((Long) entry.getValue()).longValue());
                    break;
                case 3:
                    p85Var.m54177u(g95Var.f48232a, ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    p85Var.m54178v(g95Var.f48232a, ((Integer) entry.getValue()).intValue());
                    break;
                case 5:
                    p85Var.m54179w(g95Var.f48232a, ((Long) entry.getValue()).longValue());
                    break;
                case 6:
                    p85Var.m54180x(g95Var.f48232a, ((Integer) entry.getValue()).intValue());
                    break;
                case 7:
                    p85Var.m54181y(g95Var.f48232a, ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 8:
                    p85Var.m54182z(g95Var.f48232a, (String) entry.getValue());
                    break;
                case 9:
                    p85Var.m54150F(g95Var.f48232a, entry.getValue(), ab5.m46159a().m46160b(((l95) entry.getValue()).getClass()));
                    break;
                case 10:
                    p85Var.m54149E(g95Var.f48232a, entry.getValue(), ab5.m46159a().m46160b(((l95) entry.getValue()).getClass()));
                    break;
                case 11:
                    p85Var.m54145A(g95Var.f48232a, (c85) entry.getValue());
                    break;
                case 12:
                    p85Var.m54146B(g95Var.f48232a, ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    p85Var.m54178v(g95Var.f48232a, ((Integer) entry.getValue()).intValue());
                    break;
                case 14:
                    p85Var.m54171o(g95Var.f48232a, ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    p85Var.m54173q(g95Var.f48232a, ((Long) entry.getValue()).longValue());
                    break;
                case 16:
                    p85Var.m54147C(g95Var.f48232a, ((Integer) entry.getValue()).intValue());
                    break;
                case 17:
                    p85Var.m54148D(g95Var.f48232a, ((Long) entry.getValue()).longValue());
                    break;
            }
        }
        fc5 fc5Var2 = fc5.f47461c;
        switch (g95Var.f48233b.ordinal()) {
            case 0:
                jb5.m51233i(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 1:
                jb5.m51234j(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 2:
                jb5.m51235k(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 3:
                jb5.m51236l(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 4:
                jb5.m51240p(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 5:
                jb5.m51238n(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 6:
                jb5.m51243s(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 7:
                jb5.m51246v(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 8:
                jb5.m51247w(g95Var.f48232a, (List) entry.getValue(), p85Var);
                break;
            case 9:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    jb5.m51250z(g95Var.f48232a, (List) entry.getValue(), p85Var, ab5.m46159a().m46160b(((l95) list.get(0)).getClass()));
                    break;
                }
                break;
            case 10:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    jb5.m51249y(g95Var.f48232a, (List) entry.getValue(), p85Var, ab5.m46159a().m46160b(((l95) list2.get(0)).getClass()));
                    break;
                }
                break;
            case 11:
                jb5.m51248x(g95Var.f48232a, (List) entry.getValue(), p85Var);
                break;
            case 12:
                jb5.m51241q(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 13:
                jb5.m51240p(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 14:
                jb5.m51244t(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 15:
                jb5.m51239o(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 16:
                jb5.m51242r(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
            case 17:
                jb5.m51237m(g95Var.f48232a, (List) entry.getValue(), p85Var, g95Var.f48235d);
                break;
        }
    }
}
