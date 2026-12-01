package ro;

import java.util.Random;

/* JADX INFO: renamed from: ro.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC18200a extends AbstractC18202c {
    @Override // ro.AbstractC18202c
    /* JADX INFO: renamed from: b */
    public int mo88496b(int i10) {
        return C18204e.m88509d(mo88501h().nextInt(), i10);
    }

    @Override // ro.AbstractC18202c
    /* JADX INFO: renamed from: c */
    public float mo88497c() {
        return mo88501h().nextFloat();
    }

    @Override // ro.AbstractC18202c
    /* JADX INFO: renamed from: d */
    public int mo88498d() {
        return mo88501h().nextInt();
    }

    @Override // ro.AbstractC18202c
    /* JADX INFO: renamed from: e */
    public int mo88499e(int i10) {
        return mo88501h().nextInt(i10);
    }

    @Override // ro.AbstractC18202c
    /* JADX INFO: renamed from: g */
    public long mo88500g() {
        return mo88501h().nextLong();
    }

    /* JADX INFO: renamed from: h */
    public abstract Random mo88501h();
}
