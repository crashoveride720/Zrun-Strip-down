package p782ze;

import java.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: renamed from: ze.b */
/* JADX INFO: loaded from: classes4.dex */
public class C21225b extends C21226c {

    /* JADX INFO: renamed from: a */
    public Object[] f102957a = new Object[4];

    /* JADX INFO: renamed from: b */
    public int f102958b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f102959c;

    public C21225b(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final C21225b m99033a(Object obj) {
        int i10;
        obj.getClass();
        int length = this.f102957a.length;
        int i11 = this.f102958b;
        int i12 = i11 + 1;
        if (i12 < 0) {
            C16412h0.m82600a("cannot store more than Integer.MAX_VALUE elements");
            return null;
        }
        if (i12 <= length) {
            i10 = length;
        } else {
            i10 = (length >> 1) + length + 1;
            if (i10 < i12) {
                int iHighestOneBit = Integer.highestOneBit(i11);
                i10 = iHighestOneBit + iHighestOneBit;
            }
            if (i10 < 0) {
                i10 = Integer.MAX_VALUE;
            }
        }
        if (i10 > length || this.f102959c) {
            this.f102957a = Arrays.copyOf(this.f102957a, i10);
            this.f102959c = false;
        }
        Object[] objArr = this.f102957a;
        int i13 = this.f102958b;
        this.f102958b = i13 + 1;
        objArr[i13] = obj;
        return this;
    }
}
