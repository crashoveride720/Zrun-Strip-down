package com.baidu.p055ar;

import java.util.Queue;

/* JADX INFO: renamed from: com.baidu.ar.pt */
/* JADX INFO: loaded from: classes.dex */
public class C3447pt implements InterfaceC3444pq {

    /* JADX INFO: renamed from: Ka */
    C3456qb f15975Ka;

    /* JADX INFO: renamed from: Kb */
    Queue<C3450pw> f15976Kb;
    String name;

    public C3447pt(C3456qb c3456qb, Queue<C3450pw> queue) {
        this.f15975Ka = c3456qb;
        this.name = c3456qb.getName();
        this.f15976Kb = queue;
    }

    /* JADX INFO: renamed from: a */
    private void m15048a(EnumC3448pu enumC3448pu, InterfaceC3446ps interfaceC3446ps, String str, Object[] objArr, Throwable th2) {
        C3450pw c3450pw = new C3450pw();
        c3450pw.m15057p(System.currentTimeMillis());
        c3450pw.m15051a(enumC3448pu);
        c3450pw.m15052a(this.f15975Ka);
        c3450pw.setLoggerName(this.name);
        c3450pw.m15050a(interfaceC3446ps);
        c3450pw.setMessage(str);
        c3450pw.m15053a(objArr);
        c3450pw.m15054b(th2);
        c3450pw.m15055cS(Thread.currentThread().getName());
        this.f15976Kb.add(c3450pw);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: b */
    public void mo15024b(String str, Object obj) {
        m15049a(EnumC3448pu.TRACE, str, new Object[]{obj}, null);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: cP */
    public void mo15026cP(String str) {
        m15049a(EnumC3448pu.TRACE, str, null, null);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: cQ */
    public void mo15027cQ(String str) {
        m15049a(EnumC3448pu.ERROR, str, null, null);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    public String getName() {
        return this.name;
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    public boolean isTraceEnabled() {
        return true;
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: b */
    public void mo15025b(String str, Throwable th2) {
        m15049a(EnumC3448pu.ERROR, str, null, th2);
    }

    /* JADX INFO: renamed from: a */
    private void m15049a(EnumC3448pu enumC3448pu, String str, Object[] objArr, Throwable th2) {
        m15048a(enumC3448pu, null, str, objArr, th2);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: a */
    public void mo15022a(String str, Object obj, Object obj2) {
        m15049a(EnumC3448pu.TRACE, str, new Object[]{obj, obj2}, null);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: a */
    public void mo15023a(String str, Throwable th2) {
        m15049a(EnumC3448pu.TRACE, str, null, th2);
    }
}
