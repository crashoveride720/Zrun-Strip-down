package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.oa */
/* JADX INFO: loaded from: classes4.dex */
public final class C9296oa implements InterfaceC8920e7 {

    /* JADX INFO: renamed from: a */
    public final C9328p5 f53744a;

    /* JADX INFO: renamed from: b */
    public final SparseArray f53745b;

    /* JADX INFO: renamed from: c */
    public final long f53746c;

    /* JADX INFO: renamed from: d */
    public final int f53747d;

    public C9296oa(SparseArray sparseArray, long j10, int i10, long j11, long j12) {
        int i11;
        this.f53745b = sparseArray;
        this.f53746c = j10;
        this.f53747d = i10;
        List list = (List) sparseArray.get(i10);
        C9328p5 c9328p5 = null;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            int[] iArrCopyOf = new int[size];
            long[] jArrCopyOf = new long[size];
            long[] jArrCopyOf2 = new long[size];
            long[] jArrCopyOf3 = new long[size];
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                C9259na c9259na = (C9259na) list.get(i13);
                jArrCopyOf3[i13] = c9259na.m53323a();
                jArrCopyOf[i13] = c9259na.m53324b();
            }
            while (true) {
                i11 = size - 1;
                if (i12 >= i11) {
                    break;
                }
                int i14 = i12 + 1;
                iArrCopyOf[i12] = (int) (jArrCopyOf[i14] - jArrCopyOf[i12]);
                jArrCopyOf2[i12] = jArrCopyOf3[i14] - jArrCopyOf3[i12];
                i12 = i14;
            }
            int i15 = i11;
            while (i15 > 0 && jArrCopyOf3[i15] >= j10) {
                i15--;
            }
            iArrCopyOf[i15] = (int) ((j11 + j12) - jArrCopyOf[i15]);
            jArrCopyOf2[i15] = j10 - jArrCopyOf3[i15];
            if (i15 < i11) {
                t82.m56035c("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i16 = i15 + 1;
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i16);
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i16);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i16);
                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i16);
            }
            c9328p5 = new C9328p5(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
        }
        this.f53744a = c9328p5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        C9328p5 c9328p5 = this.f53744a;
        if (c9328p5 != null) {
            return c9328p5.mo46908a(j10);
        }
        C8958f7 c8958f7 = C8958f7.f47379c;
        return new C8846c7(c8958f7, c8958f7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f53746c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        List list = (List) this.f53745b.get(this.f53747d);
        return (list == null || list.isEmpty()) ? false : true;
    }
}
