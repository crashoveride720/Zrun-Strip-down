package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.kl */
/* JADX INFO: loaded from: classes.dex */
public class C3270kl<T> {

    /* JADX INFO: renamed from: Dl */
    private volatile T f15564Dl;

    /* JADX INFO: renamed from: Dm */
    private volatile int f15565Dm = 0;

    /* JADX INFO: renamed from: Dn */
    private String f15566Dn;

    public C3270kl(String str) {
        this.f15566Dn = str;
    }

    /* JADX INFO: renamed from: hh */
    public T m14472hh() {
        if (this.f15564Dl != null) {
            return this.f15564Dl;
        }
        if (isAvailable()) {
            synchronized (this) {
                try {
                    if (this.f15564Dl == null) {
                        this.f15564Dl = (T) C3276kr.m14520cq(this.f15566Dn);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f15564Dl;
    }

    /* JADX INFO: renamed from: hi */
    public T m14473hi() {
        return this.f15564Dl;
    }

    public boolean isAvailable() {
        if (this.f15565Dm == 1) {
            return true;
        }
        boolean z10 = false;
        if (this.f15565Dm == -1) {
            return false;
        }
        try {
            Class.forName(this.f15566Dn);
            z10 = true;
        } catch (ClassNotFoundException unused) {
        }
        synchronized (this) {
            this.f15565Dm = z10 ? 1 : -1;
        }
        return z10;
    }

    public void release() {
        if (this.f15564Dl != null) {
            this.f15564Dl = null;
        }
    }
}
