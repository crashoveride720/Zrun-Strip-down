package com.google.android.gms.internal.ads;

import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.w1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9585w1 {

    /* JADX INFO: renamed from: g */
    public static final Comparator f58847g = new Comparator() { // from class: com.google.android.gms.internal.ads.v1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return ((C9473t1) obj).f56727a - ((C9473t1) obj2).f56727a;
        }
    };

    /* JADX INFO: renamed from: h */
    public static final Comparator f58848h = new Comparator() { // from class: com.google.android.gms.internal.ads.u1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            return Float.compare(((C9473t1) obj).f56729c, ((C9473t1) obj2).f56729c);
        }
    };

    /* JADX INFO: renamed from: d */
    public int f58852d;

    /* JADX INFO: renamed from: e */
    public int f58853e;

    /* JADX INFO: renamed from: f */
    public int f58854f;

    /* JADX INFO: renamed from: b */
    public final C9473t1[] f58850b = new C9473t1[5];

    /* JADX INFO: renamed from: a */
    public final ArrayList f58849a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public int f58851c = -1;

    public C9585w1(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final void m57204a() {
        this.f58849a.clear();
        this.f58851c = -1;
        this.f58852d = 0;
        this.f58853e = 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m57205b(int i10, float f10) {
        C9473t1 c9473t1;
        if (this.f58851c != 1) {
            Collections.sort(this.f58849a, f58847g);
            this.f58851c = 1;
        }
        int i11 = this.f58854f;
        if (i11 > 0) {
            C9473t1[] c9473t1Arr = this.f58850b;
            int i12 = i11 - 1;
            this.f58854f = i12;
            c9473t1 = c9473t1Arr[i12];
        } else {
            c9473t1 = new C9473t1(null);
        }
        int i13 = this.f58852d;
        this.f58852d = i13 + 1;
        c9473t1.f56727a = i13;
        c9473t1.f56728b = i10;
        c9473t1.f56729c = f10;
        ArrayList arrayList = this.f58849a;
        arrayList.add(c9473t1);
        this.f58853e += i10;
        while (true) {
            int i14 = this.f58853e;
            if (i14 <= 2000) {
                return;
            }
            int i15 = i14 + ErrorCode.ERR_IO_EXCEPTION;
            C9473t1 c9473t2 = (C9473t1) arrayList.get(0);
            int i16 = c9473t2.f56728b;
            if (i16 <= i15) {
                this.f58853e -= i16;
                arrayList.remove(0);
                int i17 = this.f58854f;
                if (i17 < 5) {
                    C9473t1[] c9473t1Arr2 = this.f58850b;
                    this.f58854f = i17 + 1;
                    c9473t1Arr2[i17] = c9473t2;
                }
            } else {
                c9473t2.f56728b = i16 - i15;
                this.f58853e -= i15;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m57206c(float f10) {
        int i10 = 0;
        if (this.f58851c != 0) {
            Collections.sort(this.f58849a, f58848h);
            this.f58851c = 0;
        }
        float f11 = this.f58853e;
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f58849a;
            if (i10 >= arrayList.size()) {
                if (arrayList.isEmpty()) {
                    return Float.NaN;
                }
                return ((C9473t1) arrayList.get(arrayList.size() - 1)).f56729c;
            }
            float f12 = 0.5f * f11;
            C9473t1 c9473t1 = (C9473t1) arrayList.get(i10);
            i11 += c9473t1.f56728b;
            if (i11 >= f12) {
                return c9473t1.f56729c;
            }
            i10++;
        }
    }
}
