package com.baidu.navisdk.pronavi.p154ui.bucket.config;

import com.baidu.navisdk.p159ui.widget.bucket.BNViewPriorityBucket;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.config.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6002c {

    /* JADX INFO: renamed from: a */
    public int f28258a;

    /* JADX INFO: renamed from: b */
    public int f28259b;

    /* JADX INFO: renamed from: c */
    public int f28260c;

    /* JADX INFO: renamed from: d */
    public int f28261d;

    /* JADX INFO: renamed from: e */
    public int f28262e;

    /* JADX INFO: renamed from: f */
    public BNViewPriorityBucket.ItemLocation f28263f;

    /* JADX INFO: renamed from: g */
    public int f28264g;

    /* JADX INFO: renamed from: h */
    public int f28265h;

    /* JADX INFO: renamed from: i */
    public int f28266i;

    /* JADX INFO: renamed from: j */
    public boolean f28267j;

    /* JADX INFO: renamed from: k */
    public int[] f28268k;

    /* JADX INFO: renamed from: l */
    public int[] f28269l;

    public C6002c(int i10, int i11, int i12, int i13, BNViewPriorityBucket.ItemLocation itemLocation, int i14) {
        this.f28262e = 1;
        BNViewPriorityBucket.ItemLocation itemLocation2 = BNViewPriorityBucket.ItemLocation.START;
        this.f28265h = 0;
        this.f28266i = Integer.MAX_VALUE;
        this.f28267j = true;
        this.f28268k = null;
        this.f28269l = null;
        this.f28258a = i10;
        this.f28259b = i11;
        this.f28260c = i12;
        this.f28262e = i13;
        this.f28261d = i12;
        this.f28263f = itemLocation;
        this.f28264g = i14;
    }

    /* JADX INFO: renamed from: a */
    public C6002c m29242a(int... iArr) {
        if (iArr != null && iArr.length > 0) {
            this.f28269l = iArr;
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C6002c m29243b(int... iArr) {
        if (iArr != null && iArr.length > 0) {
            this.f28268k = iArr;
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C6002c.class == obj.getClass() && this.f28258a == ((C6002c) obj).f28258a;
    }

    public int hashCode() {
        return this.f28258a;
    }

    public String toString() {
        return "RGBucketItemData{id=" + this.f28258a + ", type=" + this.f28259b + ", portraitPriority=" + this.f28260c + ", landPriority=" + this.f28261d + ", location=" + this.f28263f + ", priorityForGone=" + this.f28266i + ", showedOrientation=" + this.f28264g + ", mutex4TopPriorityShowed=" + Arrays.toString(this.f28268k) + ", mutex4LowPriorityShowed=" + Arrays.toString(this.f28269l) + '}';
    }

    public C6002c(int i10, int i11, int i12, BNViewPriorityBucket.ItemLocation itemLocation, int i13) {
        this.f28262e = 1;
        BNViewPriorityBucket.ItemLocation itemLocation2 = BNViewPriorityBucket.ItemLocation.START;
        this.f28265h = 0;
        this.f28266i = Integer.MAX_VALUE;
        this.f28267j = true;
        this.f28268k = null;
        this.f28269l = null;
        this.f28258a = i10;
        this.f28259b = i11;
        this.f28260c = i12;
        this.f28261d = i12;
        this.f28263f = itemLocation;
        this.f28264g = i13;
    }

    public C6002c(int i10, int i11, int i12, BNViewPriorityBucket.ItemLocation itemLocation) {
        this.f28262e = 1;
        BNViewPriorityBucket.ItemLocation itemLocation2 = BNViewPriorityBucket.ItemLocation.START;
        this.f28265h = 0;
        this.f28266i = Integer.MAX_VALUE;
        this.f28267j = true;
        this.f28268k = null;
        this.f28269l = null;
        this.f28258a = i10;
        this.f28259b = i11;
        this.f28260c = i12;
        this.f28261d = i12;
        this.f28263f = itemLocation;
        this.f28264g = 0;
    }
}
