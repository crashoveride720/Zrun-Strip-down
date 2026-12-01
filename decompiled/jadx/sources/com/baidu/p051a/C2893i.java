package com.baidu.p051a;

import android.content.Context;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.a.i */
/* JADX INFO: loaded from: classes.dex */
public class C2893i implements C2891g.a {

    /* JADX INFO: renamed from: a */
    private final C2890f f13669a;

    /* JADX INFO: renamed from: b */
    private final C2884a f13670b;

    /* JADX INFO: renamed from: c */
    private final C2884a.a f13671c;

    /* JADX INFO: renamed from: d */
    private final C2891g f13672d;

    public C2893i(Context context) {
        C2884a c2884aM12606a = C2884a.m12606a(context);
        this.f13670b = c2884aM12606a;
        this.f13669a = c2884aM12606a.m12611a();
        this.f13671c = c2884aM12606a.m12619c();
        this.f13672d = c2884aM12606a.m12620d();
    }

    @Override // com.baidu.p051a.C2891g.a
    /* JADX INFO: renamed from: a */
    public void mo12717a(int i10, C2891g.d dVar, Map<String, C2891g.e> map, String str) {
        if (i10 != -1) {
            if (i10 != 0) {
                C2894j.m12725a("Internal error: async httpdns resolve completion get error ret(%d)", Integer.valueOf(i10));
            } else {
                for (Map.Entry<String, C2891g.e> entry : map.entrySet()) {
                    String key = entry.getKey();
                    C2891g.e value = entry.getValue();
                    if (value != null) {
                        C2890f.a aVar = new C2890f.a();
                        aVar.m12666a(value.m12724c());
                        aVar.m12670b(System.currentTimeMillis() / 1000);
                        aVar.m12667a(value.m12722a());
                        aVar.m12671b(value.m12723b());
                        this.f13669a.m12662a(key, aVar);
                    } else if (this.f13671c == C2884a.a.POLICY_TOLERANT) {
                        this.f13669a.m12665b(key);
                    }
                }
            }
        } else if (dVar.equals(C2891g.d.DNLIST_HOSTS) && this.f13671c == C2884a.a.POLICY_TOLERANT) {
            for (String str2 : str.split(SystemInfoUtil.COMMA)) {
                this.f13669a.m12665b(str2);
            }
        }
        if (this.f13670b.m12621e() <= 0 || this.f13672d.m12716f()) {
            return;
        }
        this.f13672d.m12710b(true);
        C2894j.m12725a("preResolve has finished", new Object[0]);
    }
}
