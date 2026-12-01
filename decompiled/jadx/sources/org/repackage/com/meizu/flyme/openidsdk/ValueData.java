package org.repackage.com.meizu.flyme.openidsdk;

/* JADX INFO: loaded from: classes6.dex */
class ValueData {

    /* JADX INFO: renamed from: a */
    public String f88623a;

    /* JADX INFO: renamed from: b */
    public int f88624b;

    /* JADX INFO: renamed from: c */
    public long f88625c = System.currentTimeMillis() + 86400000;

    public ValueData(String str, int i10) {
        this.f88623a = str;
        this.f88624b = i10;
    }

    public String toString() {
        return "ValueData{value='" + this.f88623a + "', code=" + this.f88624b + ", expired=" + this.f88625c + '}';
    }
}
