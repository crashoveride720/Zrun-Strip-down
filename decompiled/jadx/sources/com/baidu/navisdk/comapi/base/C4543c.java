package com.baidu.navisdk.comapi.base;

import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.base.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4543c {
    private static final String TAG = "Common";
    protected InterfaceC4542b mObserver;
    protected final ArrayList<InterfaceC4542b> mObservers = new ArrayList<>();

    public void addObserver(InterfaceC4542b interfaceC4542b) {
        if (interfaceC4542b == null) {
            EnumC7268i enumC7268i = EnumC7268i.F_BASE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSubject", "The BNObserver is null when addObserver");
                return;
            }
            return;
        }
        synchronized (this.mObservers) {
            try {
                if (this.mObservers.contains(interfaceC4542b)) {
                    EnumC7268i enumC7268i2 = EnumC7268i.F_BASE;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e("BNSubject", interfaceC4542b + " is already added.");
                    }
                    return;
                }
                this.mObservers.add(interfaceC4542b);
                EnumC7268i enumC7268i3 = EnumC7268i.F_BASE;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("BNSubject", "add " + this.mObservers.size() + " " + interfaceC4542b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void deleteAllObserver() {
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSubject", "delete all");
        }
        synchronized (this.mObservers) {
            this.mObservers.clear();
        }
    }

    public void deleteObserver(InterfaceC4542b interfaceC4542b) {
        if (interfaceC4542b == null) {
            EnumC7268i enumC7268i = EnumC7268i.F_BASE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("The BNObserver is null.");
                return;
            }
            return;
        }
        synchronized (this.mObservers) {
            try {
                int iIndexOf = this.mObservers.indexOf(interfaceC4542b);
                if (iIndexOf == -1) {
                    EnumC7268i enumC7268i2 = EnumC7268i.F_BASE;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e("BNSubject", interfaceC4542b + " was not added.");
                    }
                    return;
                }
                EnumC7268i enumC7268i3 = EnumC7268i.F_BASE;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e("BNSubject", "delete " + this.mObservers.size() + " " + interfaceC4542b);
                }
                try {
                    this.mObservers.remove(iIndexOf);
                } catch (Exception e10) {
                    EnumC7268i enumC7268i4 = EnumC7268i.F_BASE;
                    if (enumC7268i4.m38117c()) {
                        enumC7268i4.m38116c("BNSubject", "notifyObservers e: " + e10.getMessage());
                    }
                }
                InterfaceC4542b interfaceC4542b2 = this.mObserver;
                if (interfaceC4542b2 == null || !interfaceC4542b2.equals(interfaceC4542b)) {
                    return;
                }
                EnumC7268i enumC7268i5 = EnumC7268i.F_BASE;
                if (enumC7268i5.m38120d()) {
                    enumC7268i5.m38122e("BNSubject", "remove " + interfaceC4542b);
                }
                this.mObserver = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void notifyObservers(int i10, int i11, Object obj) {
        synchronized (this.mObservers) {
            try {
                for (int size = this.mObservers.size() - 1; size >= 0 && this.mObservers.get(size) != null; size--) {
                    this.mObservers.get(size).update(this, i10, i11, obj);
                }
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.F_BASE;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("BNSubject", "notifyObservers e: " + e10.getMessage());
                }
            }
            InterfaceC4542b interfaceC4542b = this.mObserver;
            if (interfaceC4542b != null) {
                interfaceC4542b.update(this, i10, i11, obj);
            }
        }
    }

    public void setObserver(InterfaceC4542b interfaceC4542b) {
        this.mObserver = interfaceC4542b;
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSubject", "set " + interfaceC4542b);
        }
    }
}
