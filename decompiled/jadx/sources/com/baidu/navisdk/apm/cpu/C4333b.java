package com.baidu.navisdk.apm.cpu;

import com.baidu.navisdk.module.cpu.C5050a;
import com.baidu.navisdk.module.cpu.C5051b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.apm.cpu.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4333b {

    /* JADX INFO: renamed from: a */
    private List<C5050a> f21266a;

    /* JADX INFO: renamed from: b */
    private List<C5050a> f21267b;

    /* JADX INFO: renamed from: c */
    private long f21268c = -1;

    /* JADX INFO: renamed from: d */
    private long f21269d = -1;

    /* JADX INFO: renamed from: e */
    private boolean f21270e = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.apm.cpu.b$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4333b.this.m19179f();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.apm.cpu.b$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ e f21272a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, e eVar) {
            super(str, str2);
            this.f21272a = eVar;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4333b.this.m19180g();
            C4333b.this.m19175a((List<C5051b>) C4333b.this.m19178e(), this.f21272a);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.apm.cpu.b$c */
    public class c extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ e f21274a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ List f21275b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C4333b c4333b, String str, String str2, e eVar, List list) {
            super(str, str2);
            this.f21274a = eVar;
            this.f21275b = list;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            e eVar = this.f21274a;
            if (eVar == null) {
                return null;
            }
            eVar.mo19187a(this.f21275b);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.apm.cpu.b$d */
    public class d implements Comparator<C5051b> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C5051b c5051b, C5051b c5051b2) {
            if (c5051b.m23273b() > c5051b2.m23273b()) {
                return -1;
            }
            return c5051b.m23273b() == c5051b2.m23273b() ? 0 : 1;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.apm.cpu.b$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo19187a(List<C5051b> list);
    }

    /* JADX INFO: renamed from: a */
    public static List<C5051b> m19172a(long j10, long j11, List<C5050a> list, List<C5050a> list2) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list2 != null) {
            long j12 = j11 - j10;
            for (C5050a c5050a : list) {
                for (C5050a c5050a2 : list2) {
                    if (c5050a != null && c5050a2 != null && c5050a.equals(c5050a2)) {
                        arrayList.add(new C5051b(c5050a.f24446a, c5050a.f24447b, ((c5050a2.f24448c - c5050a.f24448c) * 100) / j12));
                        break;
                    }
                }
            }
            Collections.sort(arrayList, new d());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public List<C5051b> m19178e() {
        List<C5050a> list;
        List<C5050a> list2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f21268c;
        if (j10 != -1) {
            long j11 = this.f21269d;
            if (j11 != -1 && (list = this.f21266a) != null && (list2 = this.f21267b) != null) {
                List<C5051b> listM19172a = m19172a(j10, j11, list, list2);
                EnumC7268i enumC7268i = EnumC7268i.HEAT_MONITOR;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNThreadCPUCollector", "collect() cost time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                return listM19172a;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m19179f() {
        if (this.f21270e) {
            return;
        }
        this.f21266a = C4332a.m19168a();
        this.f21268c = C4332a.m19170c();
        this.f21270e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m19180g() {
        if (this.f21270e) {
            this.f21267b = C4332a.m19168a();
            this.f21269d = C4332a.m19170c();
            this.f21270e = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public List<C5050a> m19185d() {
        return this.f21267b;
    }

    /* JADX INFO: renamed from: b */
    public long m19183b() {
        return this.f21269d;
    }

    /* JADX INFO: renamed from: c */
    public List<C5050a> m19184c() {
        return this.f21266a;
    }

    /* JADX INFO: renamed from: a */
    public void m19182a(int i10, e eVar) {
        C7418c.m39119a().mo39126c(new a("BNThreadCPUCollectorstart", null), new C7420e(202, 0));
        C7418c.m39119a().mo39124a(new b("BNThreadCPUCollectorstart", null, eVar), new C7420e(202, 0), i10 * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19175a(List<C5051b> list, e eVar) {
        C7418c.m39119a().mo18732a((AbstractC7421f) new c(this, "BNThreadCPUCollectorstart", null, eVar, list), new C7420e(202, 0));
    }

    /* JADX INFO: renamed from: a */
    public long m19181a() {
        return this.f21268c;
    }
}
