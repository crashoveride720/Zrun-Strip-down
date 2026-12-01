package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wk */
/* JADX INFO: loaded from: classes4.dex */
public final class C9605wk {

    /* JADX INFO: renamed from: d */
    public static final Comparator f59139d = new C9567vk();

    /* JADX INFO: renamed from: a */
    public final List f59140a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List f59141b = new ArrayList(64);

    /* JADX INFO: renamed from: c */
    public int f59142c = 0;

    public C9605wk(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized byte[] m57442a(int i10) {
        int i11 = 0;
        while (true) {
            List list = this.f59141b;
            if (i11 >= list.size()) {
                return new byte[i10];
            }
            byte[] bArr = (byte[]) list.get(i11);
            int length = bArr.length;
            if (length >= i10) {
                this.f59142c -= length;
                list.remove(i11);
                this.f59140a.remove(bArr);
                return bArr;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m57443b(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= 4096) {
                this.f59140a.add(bArr);
                List list = this.f59141b;
                int iBinarySearch = Collections.binarySearch(list, bArr, f59139d);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                list.add(iBinarySearch, bArr);
                this.f59142c += length;
                m57444c();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m57444c() {
        while (this.f59142c > 4096) {
            byte[] bArr = (byte[]) this.f59140a.remove(0);
            this.f59141b.remove(bArr);
            this.f59142c -= bArr.length;
        }
    }
}
