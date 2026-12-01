package com.baidu.mapauto.auth.org.spongycastle.util;

import com.baidu.mapauto.auth.C3930a;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.util.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4020a {

    /* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.util.a$a */
    public static class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public final T[] f20062a;

        /* JADX INFO: renamed from: b */
        public int f20063b = 0;

        public a(T[] tArr) {
            this.f20062a = tArr;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f20063b < this.f20062a.length;
        }

        @Override // java.util.Iterator
        public final T next() {
            int i10 = this.f20063b;
            T[] tArr = this.f20062a;
            if (i10 != tArr.length) {
                this.f20063b = i10 + 1;
                return tArr[i10];
            }
            StringBuilder sbM17285a = C3930a.m17285a("Out of elements: ");
            sbM17285a.append(this.f20063b);
            throw new NoSuchElementException(sbM17285a.toString());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Cannot remove element from an Array.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17367a(byte[] bArr, byte[] bArr2) {
        if (bArr == bArr2) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 != bArr.length; i10++) {
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m17369b(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED) ^ bArr[length];
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m17368a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
