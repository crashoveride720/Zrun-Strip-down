package com.baidu.navisdk.module.pronavi.msg;

import android.os.Message;
import android.util.SparseArray;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.msg.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5257a implements InterfaceC5258b {

    /* JADX INFO: renamed from: a */
    private final SparseArray<Set<InterfaceC5259c>> f25705a;

    /* JADX INFO: renamed from: b */
    private final ReentrantLock f25706b = new ReentrantLock(true);

    public C5257a(int i10) {
        this.f25705a = new SparseArray<>(i10 <= 0 ? 20 : i10);
    }

    @Override // com.baidu.navisdk.module.pronavi.msg.InterfaceC5258b
    /* JADX INFO: renamed from: a */
    public void mo25020a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNMessageDispatcher", "dispatchMessage: " + message);
        }
        if (this.f25705a.size() <= 0) {
            return;
        }
        this.f25706b.lock();
        try {
            Set<InterfaceC5259c> set = this.f25705a.get(message.what);
            if (set != null) {
                for (InterfaceC5259c interfaceC5259c : set) {
                    if (interfaceC5259c != null) {
                        try {
                            interfaceC5259c.mo25025a(message);
                        } catch (Throwable th2) {
                            if (EnumC7268i.PRO_NAV.m38117c()) {
                                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                                enumC7268i2.m38116c("BNMessageDispatcher", "dispatchMessage: " + th2);
                                enumC7268i2.m38108a("BNMessageDispatcher", th2);
                            }
                        }
                    }
                }
            }
            this.f25706b.unlock();
        } catch (Throwable th3) {
            this.f25706b.unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25024b(InterfaceC5259c interfaceC5259c, int[] iArr) {
        if (interfaceC5259c == null || iArr == null || iArr.length <= 0) {
            return;
        }
        this.f25706b.lock();
        try {
            for (int i10 : iArr) {
                Set<InterfaceC5259c> set = this.f25705a.get(i10);
                if (set != null) {
                    set.remove(interfaceC5259c);
                    if (set.isEmpty()) {
                        this.f25705a.remove(i10);
                    } else {
                        continue;
                    }
                }
            }
            this.f25706b.unlock();
        } catch (Throwable th2) {
            this.f25706b.unlock();
            throw th2;
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.msg.InterfaceC5258b
    /* JADX INFO: renamed from: b */
    public void mo25023b(InterfaceC5259c interfaceC5259c) {
        if (interfaceC5259c != null) {
            m25022a(interfaceC5259c, interfaceC5259c.mo25026a());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25022a(InterfaceC5259c interfaceC5259c, int[] iArr) {
        if (interfaceC5259c == null || iArr == null || iArr.length <= 0) {
            return;
        }
        this.f25706b.lock();
        try {
            for (int i10 : iArr) {
                Set<InterfaceC5259c> hashSet = this.f25705a.get(i10);
                if (hashSet == null) {
                    hashSet = new HashSet<>(16, 1.0f);
                    this.f25705a.put(i10, hashSet);
                }
                hashSet.add(interfaceC5259c);
            }
        } finally {
            this.f25706b.unlock();
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.msg.InterfaceC5258b
    /* JADX INFO: renamed from: a */
    public void mo25021a(InterfaceC5259c interfaceC5259c) {
        if (interfaceC5259c != null) {
            m25024b(interfaceC5259c, interfaceC5259c.mo25026a());
        }
    }

    @Override // com.baidu.navisdk.module.pronavi.msg.InterfaceC5258b
    /* JADX INFO: renamed from: a */
    public void mo25019a() {
        this.f25706b.lock();
        try {
            this.f25705a.clear();
        } finally {
            this.f25706b.unlock();
        }
    }
}
