package com.google.android.gms.internal.ads;

import android.graphics.Color;
import com.baidu.p055ar.face.algo.FAUEnum;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b70 extends k70 {

    /* JADX INFO: renamed from: i */
    public static final int f44328i;

    /* JADX INFO: renamed from: j */
    public static final int f44329j;

    /* JADX INFO: renamed from: k */
    public static final int f44330k;

    /* JADX INFO: renamed from: a */
    public final String f44331a;

    /* JADX INFO: renamed from: b */
    public final List f44332b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List f44333c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final int f44334d;

    /* JADX INFO: renamed from: e */
    public final int f44335e;

    /* JADX INFO: renamed from: f */
    public final int f44336f;

    /* JADX INFO: renamed from: g */
    public final int f44337g;

    /* JADX INFO: renamed from: h */
    public final int f44338h;

    static {
        int iRgb = Color.rgb(12, 174, FAUEnum.PR_TRACK_ERROR);
        f44328i = iRgb;
        f44329j = Color.rgb(204, 204, 204);
        f44330k = iRgb;
    }

    public b70(String str, List list, Integer num, Integer num2, Integer num3, int i10, int i11, boolean z10) {
        this.f44331a = str;
        for (int i12 = 0; i12 < list.size(); i12++) {
            e70 e70Var = (e70) list.get(i12);
            this.f44332b.add(e70Var);
            this.f44333c.add(e70Var);
        }
        this.f44334d = num != null ? num.intValue() : f44329j;
        this.f44335e = num2 != null ? num2.intValue() : f44330k;
        this.f44336f = num3 != null ? num3.intValue() : 12;
        this.f44337g = i10;
        this.f44338h = i11;
    }

    /* JADX INFO: renamed from: G0 */
    public final int m46849G0() {
        return this.f44336f;
    }

    /* JADX INFO: renamed from: b6 */
    public final int m46850b6() {
        return this.f44337g;
    }

    /* JADX INFO: renamed from: c6 */
    public final int m46851c6() {
        return this.f44338h;
    }

    /* JADX INFO: renamed from: i */
    public final int m46852i() {
        return this.f44335e;
    }

    /* JADX INFO: renamed from: j */
    public final int m46853j() {
        return this.f44334d;
    }

    @Override // com.google.android.gms.internal.ads.l70
    /* JADX INFO: renamed from: k */
    public final String mo46854k() {
        return this.f44331a;
    }

    @Override // com.google.android.gms.internal.ads.l70
    /* JADX INFO: renamed from: p */
    public final List mo46855p() {
        return this.f44333c;
    }

    public final List zzc() {
        return this.f44332b;
    }
}
