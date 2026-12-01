package ng;

import com.qix.library.sdk.BTConstants;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import p416jg.C14892o;

/* JADX INFO: renamed from: ng.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C16475f extends AbstractC16476g {
    /* JADX INFO: renamed from: c */
    public static List<Integer> m82780c(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new a(iArr);
    }

    /* JADX INFO: renamed from: d */
    public static int m82781d(long j10) {
        int i10 = (int) j10;
        C14892o.m77289g(j10 == ((long) i10), "the total number of elements (%s) in the arrays must fit in an int", j10);
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public static int m82782e(long j10) {
        int i10 = (int) j10;
        C14892o.m77289g(((long) i10) == j10, "Out of range: %s", j10);
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public static int[] m82783f(int[]... iArr) {
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += (long) iArr2.length;
        }
        int[] iArr3 = new int[m82781d(length)];
        int length2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, length2, iArr4.length);
            length2 += iArr4.length;
        }
        return iArr3;
    }

    /* JADX INFO: renamed from: g */
    public static int m82784g(int i10, int i11, int i12) {
        C14892o.m77288f(i11 <= i12, "min (%s) must be less than or equal to max (%s)", i11, i12);
        return Math.min(Math.max(i10, i11), i12);
    }

    /* JADX INFO: renamed from: h */
    public static int m82785h(byte[] bArr) {
        C14892o.m77288f(bArr.length >= 4, "array too small: %s < %s", bArr.length, 4);
        return m82786i(bArr[0], bArr[1], bArr[2], bArr[3]);
    }

    /* JADX INFO: renamed from: i */
    public static int m82786i(byte b10, byte b11, byte b12, byte b13) {
        return (b10 << BTConstants.NOTIFY_TYPE_MEITUAN) | ((b11 & 255) << 16) | ((b12 & 255) << 8) | (b13 & 255);
    }

    /* JADX INFO: renamed from: j */
    public static int m82787j(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: k */
    public static int m82788k(int[] iArr, int i10, int i11, int i12) {
        while (i11 < i12) {
            if (iArr[i11] == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    public static int m82789l(int[] iArr, int i10, int i11, int i12) {
        for (int i13 = i12 - 1; i13 >= i11; i13--) {
            if (iArr[i13] == i10) {
                return i13;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public static int m82790m(long j10) {
        if (j10 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j10;
    }

    /* JADX INFO: renamed from: n */
    public static int[] m82791n(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).m82796h();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = ((Number) C14892o.m77294l(array[i10])).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: o */
    public static Integer m82792o(String str) {
        return m82793p(str, 10);
    }

    /* JADX INFO: renamed from: p */
    public static Integer m82793p(String str, int i10) {
        Long lM82801e = C16477h.m82801e(str, i10);
        if (lM82801e == null || lM82801e.longValue() != lM82801e.intValue()) {
            return null;
        }
        return Integer.valueOf(lM82801e.intValue());
    }

    /* JADX INFO: renamed from: ng.f$a */
    public static class a extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a */
        public final int[] f85949a;

        /* JADX INFO: renamed from: b */
        public final int f85950b;

        /* JADX INFO: renamed from: c */
        public final int f85951c;

        public a(int[] iArr, int i10, int i11) {
            this.f85949a = iArr;
            this.f85950b = i10;
            this.f85951c = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return (obj instanceof Integer) && C16475f.m82788k(this.f85949a, ((Integer) obj).intValue(), this.f85950b, this.f85951c) != -1;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Integer get(int i10) {
            C14892o.m77292j(i10, size());
            return Integer.valueOf(this.f85949a[this.f85950b + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return super.equals(obj);
            }
            a aVar = (a) obj;
            int size = size();
            if (aVar.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f85949a[this.f85950b + i10] != aVar.f85949a[aVar.f85950b + i10]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Integer set(int i10, Integer num) {
            C14892o.m77292j(i10, size());
            int[] iArr = this.f85949a;
            int i11 = this.f85950b;
            int i12 = iArr[i11 + i10];
            iArr[i11 + i10] = ((Integer) C14892o.m77294l(num)).intValue();
            return Integer.valueOf(i12);
        }

        /* JADX INFO: renamed from: h */
        public int[] m82796h() {
            return Arrays.copyOfRange(this.f85949a, this.f85950b, this.f85951c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iM82787j = 1;
            for (int i10 = this.f85950b; i10 < this.f85951c; i10++) {
                iM82787j = (iM82787j * 31) + C16475f.m82787j(this.f85949a[i10]);
            }
            return iM82787j;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            int iM82788k;
            if (!(obj instanceof Integer) || (iM82788k = C16475f.m82788k(this.f85949a, ((Integer) obj).intValue(), this.f85950b, this.f85951c)) < 0) {
                return -1;
            }
            return iM82788k - this.f85950b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            int iM82789l;
            if (!(obj instanceof Integer) || (iM82789l = C16475f.m82789l(this.f85949a, ((Integer) obj).intValue(), this.f85950b, this.f85951c)) < 0) {
                return -1;
            }
            return iM82789l - this.f85950b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f85951c - this.f85950b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int i10, int i11) {
            C14892o.m77298p(i10, i11, size());
            if (i10 == i11) {
                return Collections.EMPTY_LIST;
            }
            int[] iArr = this.f85949a;
            int i12 = this.f85950b;
            return new a(iArr, i10 + i12, i12 + i11);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 5);
            sb2.append('[');
            sb2.append(this.f85949a[this.f85950b]);
            int i10 = this.f85950b;
            while (true) {
                i10++;
                if (i10 >= this.f85951c) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(", ");
                sb2.append(this.f85949a[i10]);
            }
        }

        public a(int[] iArr) {
            this(iArr, 0, iArr.length);
        }
    }
}
