package com.google.android.gms.internal.ads;

import com.artillery.ctc.uitls.MemoryConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w94<E> extends h94<E> implements Set<E> {

    /* JADX INFO: renamed from: b */
    public transient m94 f58978b;

    /* JADX INFO: renamed from: D */
    public static v94 m57294D(int i10) {
        g84.m49658b(i10, "expectedSize");
        return new v94(i10, true);
    }

    /* JADX INFO: renamed from: G */
    public static w94 m57297G(int i10, Object... objArr) {
        if (i10 == 0) {
            return pb4.f54366i;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zb4(obj);
        }
        int iM57306x = m57306x(i10);
        Object[] objArr2 = new Object[iM57306x];
        int i11 = iM57306x - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            gb4.m49681b(obj2, i14);
            int iHashCode = obj2.hashCode();
            int iM48638a = e94.m48638a(iHashCode);
            while (true) {
                int i15 = iM48638a & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += iHashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iM48638a++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new zb4(obj4);
        }
        if (m57306x(i13) < iM57306x / 2) {
            return m57297G(i13, objArr);
        }
        if (m57298H(i13, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new pb4(objArr, i12, objArr2, i11, i13);
    }

    /* JADX INFO: renamed from: H */
    public static boolean m57298H(int i10, int i11) {
        return i10 < (i11 >> 1) + (i11 >> 2);
    }

    /* JADX INFO: renamed from: q */
    public static w94 m57299q() {
        return pb4.f54366i;
    }

    /* JADX INFO: renamed from: r */
    public static w94 m57300r(Object obj) {
        return new zb4(obj);
    }

    /* JADX INFO: renamed from: s */
    public static w94 m57301s(Object obj, Object obj2) {
        return m57297G(2, obj, obj2);
    }

    /* JADX INFO: renamed from: t */
    public static w94 m57302t(Object obj, Object obj2, Object obj3) {
        return m57297G(3, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: u */
    public static w94 m57303u(Object obj, Object obj2, Object obj3, Object obj4) {
        return m57297G(4, obj, obj2, obj3, obj4);
    }

    /* JADX INFO: renamed from: v */
    public static w94 m57304v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m57297G(5, obj, obj2, obj3, obj4, obj5);
    }

    @SafeVarargs
    /* JADX INFO: renamed from: w */
    public static w94 m57305w(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        int length = objArr.length;
        int i10 = length + 6;
        Object[] objArr2 = new Object[i10];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, length);
        return m57297G(i10, objArr2);
    }

    /* JADX INFO: renamed from: x */
    public static int m57306x(int i10) {
        int iMax = Math.max(i10, 2);
        if (iMax >= 751619276) {
            g64.m49631b(iMax < 1073741824, "collection too large");
            return MemoryConstants.f12967GB;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: y */
    public static w94 m57307y(Collection collection) {
        if ((collection instanceof w94) && !(collection instanceof SortedSet)) {
            w94 w94Var = (w94) collection;
            if (!w94Var.mo50275m()) {
                return w94Var;
            }
        }
        Object[] array = collection.toArray();
        return m57297G(array.length, array);
    }

    /* JADX INFO: renamed from: z */
    public static w94 m57308z(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m57297G(length, (Object[]) objArr.clone()) : new zb4(objArr[0]);
        }
        return pb4.f54366i;
    }

    /* JADX INFO: renamed from: A */
    public boolean mo54210A() {
        return false;
    }

    /* JADX INFO: renamed from: C */
    public m94 mo51763C() {
        Object[] array = toArray();
        dc4 dc4Var = m94.f52503b;
        return m94.m52733C(array, array.length);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: e */
    public abstract cc4 iterator();

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof w94) && mo54210A() && ((w94) obj).mo54210A() && hashCode() != obj.hashCode()) {
            return false;
        }
        return yb4.m58197d(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return yb4.m58196c(this);
    }

    @Override // com.google.android.gms.internal.ads.h94
    /* JADX INFO: renamed from: j */
    public m94 mo50274j() {
        m94 m94Var = this.f58978b;
        if (m94Var != null) {
            return m94Var;
        }
        m94 m94VarMo51763C = mo51763C();
        this.f58978b = m94VarMo51763C;
        return m94VarMo51763C;
    }
}
