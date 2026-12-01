package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.y */
/* JADX INFO: loaded from: classes4.dex */
public final class C9658y extends l50 {

    /* JADX INFO: renamed from: a0 */
    public static final C9658y f60004a0 = new C9658y(new C9621x());

    /* JADX INFO: renamed from: J */
    public final boolean f60005J;

    /* JADX INFO: renamed from: K */
    public final boolean f60006K;

    /* JADX INFO: renamed from: L */
    public final boolean f60007L;

    /* JADX INFO: renamed from: M */
    public final boolean f60008M;

    /* JADX INFO: renamed from: N */
    public final boolean f60009N;

    /* JADX INFO: renamed from: O */
    public final boolean f60010O;

    /* JADX INFO: renamed from: P */
    public final boolean f60011P;

    /* JADX INFO: renamed from: Q */
    public final boolean f60012Q;

    /* JADX INFO: renamed from: R */
    public final boolean f60013R;

    /* JADX INFO: renamed from: S */
    public final boolean f60014S;

    /* JADX INFO: renamed from: T */
    public final boolean f60015T;

    /* JADX INFO: renamed from: U */
    public final boolean f60016U;

    /* JADX INFO: renamed from: V */
    public final boolean f60017V;

    /* JADX INFO: renamed from: W */
    public final boolean f60018W;

    /* JADX INFO: renamed from: X */
    public final boolean f60019X;

    /* JADX INFO: renamed from: Y */
    public final SparseArray f60020Y;

    /* JADX INFO: renamed from: Z */
    public final SparseBooleanArray f60021Z;

    static {
        String str = m93.f52494a;
        Integer.toString(1000, 36);
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
        Integer.toString(1007, 36);
        Integer.toString(1008, 36);
        Integer.toString(1009, 36);
        Integer.toString(1010, 36);
        Integer.toString(1011, 36);
        Integer.toString(ARPMessageType.MSG_TYPE_MUSIC_RESET, 36);
        Integer.toString(ARPMessageType.MSG_TYPE_MUSIC_RESET_RES, 36);
        Integer.toString(1014, 36);
        Integer.toString(1015, 36);
        Integer.toString(1016, 36);
        Integer.toString(1017, 36);
        Integer.toString(1018, 36);
    }

    public C9658y(C9621x c9621x) {
        super(c9621x);
        this.f60005J = c9621x.m57665I();
        this.f60006K = false;
        this.f60007L = c9621x.m57666y();
        this.f60008M = false;
        this.f60009N = c9621x.m57667z();
        this.f60010O = false;
        this.f60011P = false;
        this.f60012Q = false;
        this.f60013R = false;
        this.f60014S = c9621x.m57657A();
        this.f60015T = c9621x.m57658B();
        this.f60016U = c9621x.m57659C();
        this.f60017V = false;
        this.f60018W = c9621x.m57660D();
        this.f60019X = false;
        this.f60020Y = c9621x.m57661E();
        this.f60021Z = c9621x.m57662F();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m58043a(int i10) {
        return this.f60021Z.get(i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public final boolean m58044b(int i10, n06 n06Var) {
        Map map = (Map) this.f60020Y.get(i10);
        return map != null && map.containsKey(n06Var);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public final C9695z m58045c(int i10, n06 n06Var) {
        Map map = (Map) this.f60020Y.get(i10);
        if (map != null) {
            return (C9695z) map.get(n06Var);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final C9621x m58046d() {
        return new C9621x(this, null);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SparseArray m58047e() {
        return this.f60020Y;
    }

    @Override // com.google.android.gms.internal.ads.l50
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9658y.class == obj.getClass()) {
            C9658y c9658y = (C9658y) obj;
            if (super.equals(c9658y) && this.f60005J == c9658y.f60005J && this.f60007L == c9658y.f60007L && this.f60009N == c9658y.f60009N && this.f60014S == c9658y.f60014S && this.f60015T == c9658y.f60015T && this.f60016U == c9658y.f60016U && this.f60018W == c9658y.f60018W) {
                SparseBooleanArray sparseBooleanArray = this.f60021Z;
                SparseBooleanArray sparseBooleanArray2 = c9658y.f60021Z;
                int size = sparseBooleanArray.size();
                if (sparseBooleanArray2.size() == size) {
                    for (int i10 = 0; i10 < size; i10++) {
                        if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = this.f60020Y;
                    SparseArray sparseArray2 = c9658y.f60020Y;
                    int size2 = sparseArray.size();
                    if (sparseArray2.size() == size2) {
                        for (int i11 = 0; i11 < size2; i11++) {
                            int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i11));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray.valueAt(i11);
                                Map map2 = (Map) sparseArray2.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        n06 n06Var = (n06) entry.getKey();
                                        if (!map2.containsKey(n06Var) || !Objects.equals(entry.getValue(), map2.get(n06Var))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SparseBooleanArray m58048f() {
        return this.f60021Z;
    }

    @Override // com.google.android.gms.internal.ads.l50
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f60005J ? 1 : 0)) * 961) + (this.f60007L ? 1 : 0)) * 961) + (this.f60009N ? 1 : 0)) * 28629151) + (this.f60014S ? 1 : 0)) * 31) + (this.f60015T ? 1 : 0)) * 31) + (this.f60016U ? 1 : 0)) * 961) + (this.f60018W ? 1 : 0)) * 31;
    }

    public /* synthetic */ C9658y(C9621x c9621x, byte[] bArr) {
        this(c9621x);
    }
}
