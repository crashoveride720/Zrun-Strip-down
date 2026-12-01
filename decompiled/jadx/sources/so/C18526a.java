package so;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import ro.AbstractC18200a;

/* JADX INFO: renamed from: so.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C18526a extends AbstractC18200a {
    @Override // ro.AbstractC18202c
    /* JADX INFO: renamed from: f */
    public int mo88504f(int i10, int i11) {
        return ThreadLocalRandom.current().nextInt(i10, i11);
    }

    @Override // ro.AbstractC18200a
    /* JADX INFO: renamed from: h */
    public Random mo88501h() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        threadLocalRandomCurrent.getClass();
        return threadLocalRandomCurrent;
    }
}
