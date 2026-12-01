package com.baidu.p055ar;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;

/* JADX INFO: renamed from: com.baidu.ar.qb */
/* JADX INFO: loaded from: classes.dex */
public class C3456qb implements InterfaceC3444pq {

    /* JADX INFO: renamed from: Kb */
    private Queue<C3450pw> f15996Kb;

    /* JADX INFO: renamed from: Ks */
    private volatile InterfaceC3444pq f15997Ks;

    /* JADX INFO: renamed from: Kt */
    private Boolean f15998Kt;

    /* JADX INFO: renamed from: Ku */
    private Method f15999Ku;

    /* JADX INFO: renamed from: Kv */
    private C3447pt f16000Kv;

    /* JADX INFO: renamed from: Kw */
    private final boolean f16001Kw;
    private final String name;

    public C3456qb(String str, Queue<C3450pw> queue, boolean z10) {
        this.name = str;
        this.f15996Kb = queue;
        this.f16001Kw = z10;
    }

    /* JADX INFO: renamed from: kd */
    private InterfaceC3444pq m15061kd() {
        if (this.f16000Kv == null) {
            this.f16000Kv = new C3447pt(this, this.f15996Kb);
        }
        return this.f16000Kv;
    }

    /* JADX INFO: renamed from: a */
    public void m15063a(InterfaceC3449pv interfaceC3449pv) {
        if (m15065ke()) {
            try {
                this.f15999Ku.invoke(this.f15997Ks, interfaceC3449pv);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: b */
    public void mo15024b(String str, Object obj) {
        m15064kc().mo15024b(str, obj);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: cP */
    public void mo15026cP(String str) {
        m15064kc().mo15026cP(str);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: cQ */
    public void mo15027cQ(String str) {
        m15064kc().mo15027cQ(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.name.equals(((C3456qb) obj).name);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    public boolean isTraceEnabled() {
        return m15064kc().isTraceEnabled();
    }

    /* JADX INFO: renamed from: kc */
    public InterfaceC3444pq m15064kc() {
        if (this.f15997Ks != null) {
            return this.f15997Ks;
        }
        return this.f16001Kw ? C3452py.f15994Kr : m15061kd();
    }

    /* JADX INFO: renamed from: ke */
    public boolean m15065ke() {
        Boolean bool = this.f15998Kt;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f15999Ku = this.f15997Ks.getClass().getMethod("log", InterfaceC3449pv.class);
            this.f15998Kt = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f15998Kt = Boolean.FALSE;
        }
        return this.f15998Kt.booleanValue();
    }

    /* JADX INFO: renamed from: kf */
    public boolean m15066kf() {
        return this.f15997Ks == null;
    }

    /* JADX INFO: renamed from: kg */
    public boolean m15067kg() {
        return this.f15997Ks instanceof C3452py;
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: b */
    public void mo15025b(String str, Throwable th2) {
        m15064kc().mo15025b(str, th2);
    }

    /* JADX INFO: renamed from: a */
    public void m15062a(InterfaceC3444pq interfaceC3444pq) {
        this.f15997Ks = interfaceC3444pq;
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: a */
    public void mo15022a(String str, Object obj, Object obj2) {
        m15064kc().mo15022a(str, obj, obj2);
    }

    @Override // com.baidu.p055ar.InterfaceC3444pq
    /* JADX INFO: renamed from: a */
    public void mo15023a(String str, Throwable th2) {
        m15064kc().mo15023a(str, th2);
    }
}
