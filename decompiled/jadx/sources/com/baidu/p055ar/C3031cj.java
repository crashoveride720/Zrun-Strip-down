package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.cj */
/* JADX INFO: loaded from: classes.dex */
final class C3031cj {

    /* JADX INFO: renamed from: mx */
    final Object f14504mx;

    /* JADX INFO: renamed from: my */
    final C3029ch f14505my;

    /* JADX INFO: renamed from: mz */
    volatile boolean f14506mz;

    public boolean equals(Object obj) {
        if (obj instanceof C3031cj) {
            C3031cj c3031cj = (C3031cj) obj;
            if (this.f14504mx == c3031cj.f14504mx && this.f14505my.equals(c3031cj.f14505my)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f14504mx.hashCode() + this.f14505my.f14497mq.hashCode();
    }
}
