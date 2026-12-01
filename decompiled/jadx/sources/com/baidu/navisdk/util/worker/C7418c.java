package com.baidu.navisdk.util.worker;

import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7418c implements InterfaceC7423h {

    /* JADX INFO: renamed from: b */
    private static C7418c f35593b;

    /* JADX INFO: renamed from: c */
    private static final Object f35594c = new Object();

    /* JADX INFO: renamed from: a */
    private InterfaceC7423h f35595a = null;

    private C7418c() {
    }

    /* JADX INFO: renamed from: a */
    public static void m39120a(InterfaceC7423h interfaceC7423h) {
        if (f35593b == null) {
            synchronized (f35594c) {
                try {
                    if (f35593b == null) {
                        f35593b = new C7418c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (interfaceC7423h != null) {
            f35593b.m39121b(interfaceC7423h);
            EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("use the outer worker cetner.");
                return;
            }
            return;
        }
        f35593b.m39121b(C7416a.m39117a());
        EnumC7268i enumC7268i2 = EnumC7268i.WORKER_CENTER;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38121e("use the inner worker cetner.");
        }
    }

    /* JADX INFO: renamed from: b */
    private void m39121b(InterfaceC7423h interfaceC7423h) {
        if (interfaceC7423h == null) {
            EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "setWorkerCenter() worker center is null");
                return;
            }
            return;
        }
        if (this.f35595a == null) {
            this.f35595a = interfaceC7423h;
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.WORKER_CENTER;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(AbstractCallableC7422g.TAG, "setWorkerCenter() return for cur workder center is not null");
        }
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: c */
    public <K, T> void mo39126c(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e) {
        if (this.f35595a != null) {
            abstractC7421f.isCancelled = false;
            this.f35595a.mo39126c(abstractC7421f, c7420e);
        } else {
            EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
            }
        }
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: c */
    public <K, T> void mo39127c(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e, long j10) {
        if (this.f35595a != null) {
            abstractC7421f.isCancelled = false;
            this.f35595a.mo39127c(abstractC7421f, c7420e, j10);
        } else {
            EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
            }
        }
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: b */
    public <K, T> void mo39125b(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e, long j10) {
        if (this.f35595a != null) {
            abstractC7421f.isCancelled = false;
            this.f35595a.mo39125b(abstractC7421f, c7420e, j10);
        } else {
            EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
            }
        }
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: b */
    public <K, T> void mo18734b(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e) {
        if (this.f35595a != null) {
            abstractC7421f.isCancelled = false;
            this.f35595a.mo18734b(abstractC7421f, c7420e);
        } else {
            EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7423h m39119a() {
        if (f35593b == null) {
            synchronized (f35594c) {
                try {
                    if (f35593b == null) {
                        f35593b = new C7418c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f35593b;
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> Future<?> mo18731a(AbstractCallableC7422g<K, T> abstractCallableC7422g, C7420e c7420e) {
        if (this.f35595a != null) {
            abstractCallableC7422g.isCancelled = false;
            return this.f35595a.mo18731a(abstractCallableC7422g, c7420e);
        }
        EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
        if (!enumC7268i.m38120d()) {
            return null;
        }
        enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
        return null;
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> void mo39123a(AbstractC7417b<K, T> abstractC7417b, C7420e c7420e) {
        if (this.f35595a != null) {
            abstractC7417b.isCancelled = false;
            this.f35595a.mo39123a((AbstractC7417b) abstractC7417b, c7420e);
        } else {
            EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
            }
        }
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> void mo18732a(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e) {
        if (this.f35595a != null) {
            abstractC7421f.isCancelled = false;
            this.f35595a.mo18732a((AbstractC7421f) abstractC7421f, c7420e);
        } else {
            EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
            }
        }
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> void mo39124a(AbstractC7421f<K, T> abstractC7421f, C7420e c7420e, long j10) {
        if (this.f35595a != null) {
            abstractC7421f.isCancelled = false;
            this.f35595a.mo39124a(abstractC7421f, c7420e, j10);
        } else {
            EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
            }
        }
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    @Deprecated
    /* JADX INFO: renamed from: a */
    public <K, T> Future<?> mo39122a(AbstractCallableC7422g<K, T> abstractCallableC7422g) {
        InterfaceC7423h interfaceC7423h = this.f35595a;
        if (interfaceC7423h != null) {
            return interfaceC7423h.mo39122a(abstractCallableC7422g);
        }
        EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
        if (!enumC7268i.m38120d()) {
            return null;
        }
        enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
        return null;
    }

    @Override // com.baidu.navisdk.util.worker.InterfaceC7423h
    /* JADX INFO: renamed from: a */
    public <K, T> boolean mo18733a(AbstractCallableC7422g<K, T> abstractCallableC7422g, boolean z10) {
        InterfaceC7423h interfaceC7423h = this.f35595a;
        if (interfaceC7423h != null) {
            return interfaceC7423h.mo18733a(abstractCallableC7422g, z10);
        }
        EnumC7268i enumC7268i = EnumC7268i.WORKER_CENTER;
        if (!enumC7268i.m38120d()) {
            return false;
        }
        enumC7268i.m38122e(AbstractCallableC7422g.TAG, "worker center is null.");
        return false;
    }
}
