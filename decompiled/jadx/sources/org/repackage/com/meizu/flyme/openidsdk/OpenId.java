package org.repackage.com.meizu.flyme.openidsdk;

/* JADX INFO: loaded from: classes6.dex */
class OpenId {

    /* JADX INFO: renamed from: a */
    long f88615a;

    /* JADX INFO: renamed from: b */
    String f88616b;

    /* JADX INFO: renamed from: c */
    String f88617c;

    /* JADX INFO: renamed from: d */
    int f88618d;

    public OpenId(String str) {
        this.f88617c = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m84830a() {
        return this.f88615a > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public void m84831b() {
        this.f88615a = 0L;
    }

    /* JADX INFO: renamed from: a */
    public void m84828a(long j10) {
        this.f88615a = j10;
    }

    /* JADX INFO: renamed from: a */
    public void m84829a(String str) {
        this.f88616b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m84827a(int i10) {
        this.f88618d = i10;
    }
}
