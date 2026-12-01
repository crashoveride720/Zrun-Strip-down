package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: classes4.dex */
public final class ed4 extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public final int[] f46903a;

    /* JADX INFO: renamed from: b */
    public final int f46904b;

    /* JADX INFO: renamed from: c */
    public final int f46905c;

    public ed4(int[] iArr, int i10, int i11) {
        this.f46903a = iArr;
        this.f46904b = i10;
        this.f46905c = i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return (obj instanceof Integer) && fd4.m49202h(this.f46903a, ((Integer) obj).intValue(), this.f46904b, this.f46905c) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ed4)) {
            return super.equals(obj);
        }
        ed4 ed4Var = (ed4) obj;
        int i10 = this.f46905c;
        int i11 = this.f46904b;
        int i12 = ed4Var.f46905c;
        int i13 = ed4Var.f46904b;
        int i14 = i10 - i11;
        if (i12 - i13 != i14) {
            return false;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            if (this.f46903a[i11 + i15] != ed4Var.f46903a[i13 + i15]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        int i11 = this.f46905c;
        int i12 = this.f46904b;
        g64.m49641l(i10, i11 - i12, "index");
        return Integer.valueOf(this.f46903a[i12 + i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashCode = 1;
        for (int i10 = this.f46904b; i10 < this.f46905c; i10++) {
            iHashCode = (iHashCode * 31) + Integer.hashCode(this.f46903a[i10]);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int[] iArr = this.f46903a;
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f46904b;
        int iM49202h = fd4.m49202h(iArr, iIntValue, i10, this.f46905c);
        if (iM49202h >= 0) {
            return iM49202h - i10;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Integer) {
            int[] iArr = this.f46903a;
            int iIntValue = ((Integer) obj).intValue();
            int i10 = this.f46904b;
            int i11 = this.f46905c - 1;
            while (i11 >= i10) {
                if (iArr[i11] != iIntValue) {
                    i11--;
                } else if (i11 >= 0) {
                    return i11 - i10;
                }
            }
            i11 = -1;
            if (i11 >= 0) {
                return i11 - i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int i11 = this.f46905c;
        int i12 = this.f46904b;
        Integer num = (Integer) obj;
        g64.m49641l(i10, i11 - i12, "index");
        int[] iArr = this.f46903a;
        int i13 = i12 + i10;
        int i14 = iArr[i13];
        num.getClass();
        iArr[i13] = num.intValue();
        return Integer.valueOf(i14);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46905c - this.f46904b;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return Spliterators.spliterator(this.f46903a, this.f46904b, this.f46905c, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i10, int i11) {
        int i12 = this.f46905c;
        int i13 = this.f46904b;
        g64.m49643n(i10, i11, i12 - i13);
        return i10 == i11 ? Collections.EMPTY_LIST : new ed4(this.f46903a, i10 + i13, i13 + i11);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        int i10 = this.f46905c;
        int i11 = this.f46904b;
        StringBuilder sb2 = new StringBuilder((i10 - i11) * 5);
        sb2.append('[');
        int[] iArr = this.f46903a;
        sb2.append(iArr[i11]);
        while (true) {
            i11++;
            if (i11 >= i10) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(iArr[i11]);
        }
    }
}
