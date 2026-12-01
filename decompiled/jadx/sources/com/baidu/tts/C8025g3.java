package com.baidu.tts;

import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.tts.g3 */
/* JADX INFO: loaded from: classes3.dex */
public class C8025g3 implements Iterator<C8018f3> {

    /* JADX INFO: renamed from: a */
    public int f38839a;

    /* JADX INFO: renamed from: b */
    public int f38840b;

    /* JADX INFO: renamed from: c */
    public int f38841c;

    /* JADX INFO: renamed from: d */
    public int f38842d;

    /* JADX INFO: renamed from: e */
    public int f38843e;

    /* JADX INFO: renamed from: f */
    public int f38844f;

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C8018f3 next() {
        C8018f3 c8018f3 = new C8018f3();
        int i10 = this.f38841c + this.f38840b;
        int i11 = i10 - 1;
        int i12 = this.f38839a;
        int i13 = i12 - 1;
        int i14 = this.f38842d;
        if (i11 > i13) {
            int i15 = i12 - i14;
            int i16 = this.f38843e;
            c8018f3.f38815a = i16;
            c8018f3.f38816b = i15;
            this.f38842d = i14 + i15;
            this.f38843e = i16 + i15;
            return c8018f3;
        }
        int i17 = (i11 - i14) + 1;
        int i18 = this.f38843e;
        c8018f3.f38815a = i18;
        c8018f3.f38816b = i17;
        this.f38842d = i10;
        this.f38841c = i10;
        this.f38843e = i18 + i17;
        c8018f3.f38818d = i10 / i12;
        c8018f3.f38817c = true;
        return c8018f3;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f38842d < this.f38839a - 1;
    }

    @Override // java.util.Iterator
    public void remove() {
    }
}
