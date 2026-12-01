package com.umeng.analytics.pro;

import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import p614rp.C18229i;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ci */
/* JADX INFO: loaded from: classes3.dex */
public final class C11824ci {

    /* JADX INFO: renamed from: a */
    private static final Comparator f67238a = new a();

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ci$a */
    public static class a implements Comparator {
        private a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            if (obj instanceof List) {
                return C11824ci.m64873a((List) obj, (List) obj2);
            }
            if (obj instanceof Set) {
                return C11824ci.m64875a((Set) obj, (Set) obj2);
            }
            if (obj instanceof Map) {
                return C11824ci.m64874a((Map) obj, (Map) obj2);
            }
            return obj instanceof byte[] ? C11824ci.m64878a((byte[]) obj, (byte[]) obj2) : C11824ci.m64869a((Comparable) obj, (Comparable) obj2);
        }
    }

    private C11824ci() {
    }

    /* JADX INFO: renamed from: a */
    public static int m64874a(Map map, Map map2) {
        int iM64867a = m64867a(map.size(), map2.size());
        if (iM64867a != 0) {
            return iM64867a;
        }
        Comparator comparator = f67238a;
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        Iterator it = treeMap.entrySet().iterator();
        TreeMap treeMap2 = new TreeMap(comparator);
        treeMap2.putAll(map2);
        Iterator it2 = treeMap2.entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            Comparator comparator2 = f67238a;
            int iCompare = comparator2.compare(entry.getKey(), entry2.getKey());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = comparator2.compare(entry.getValue(), entry2.getValue());
            if (iCompare2 != 0) {
                return iCompare2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m64883b(ByteBuffer byteBuffer) {
        return byteBuffer.hasArray() && byteBuffer.position() == 0 && byteBuffer.arrayOffset() == 0 && byteBuffer.remaining() == byteBuffer.capacity();
    }

    /* JADX INFO: renamed from: c */
    public static ByteBuffer m64884c(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        return m64883b(byteBuffer) ? byteBuffer : ByteBuffer.wrap(m64881a(byteBuffer));
    }

    /* JADX INFO: renamed from: d */
    public static ByteBuffer m64885d(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[byteBuffer.remaining()]);
        if (byteBuffer.hasArray()) {
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBufferWrap.array(), 0, byteBuffer.remaining());
            return byteBufferWrap;
        }
        byteBuffer.slice().get(byteBufferWrap.array());
        return byteBufferWrap;
    }

    /* JADX INFO: renamed from: a */
    public static int m64866a(double d10, double d11) {
        if (d10 < d11) {
            return -1;
        }
        return d11 < d10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m64867a(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i11 < i10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m64868a(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j11 < j10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m64876a(short s10, short s11) {
        if (s10 < s11) {
            return -1;
        }
        return s11 < s10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m64870a(Object obj, Object obj2) {
        if (obj instanceof Comparable) {
            return m64869a((Comparable) obj, (Comparable) obj2);
        }
        if (obj instanceof List) {
            return m64873a((List) obj, (List) obj2);
        }
        if (obj instanceof Set) {
            return m64875a((Set) obj, (Set) obj2);
        }
        if (obj instanceof Map) {
            return m64874a((Map) obj, (Map) obj2);
        }
        if (obj instanceof byte[]) {
            return m64878a((byte[]) obj, (byte[]) obj2);
        }
        C18229i.m88596a("Cannot compare objects of type ", obj.getClass());
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m64877a(boolean z10, boolean z11) {
        return Boolean.valueOf(z10).compareTo(Boolean.valueOf(z11));
    }

    /* JADX INFO: renamed from: a */
    public static int m64871a(String str, String str2) {
        return str.compareTo(str2);
    }

    /* JADX INFO: renamed from: a */
    public static int m64878a(byte[] bArr, byte[] bArr2) {
        int iM64867a = m64867a(bArr.length, bArr2.length);
        if (iM64867a != 0) {
            return iM64867a;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int iM64865a = m64865a(bArr[i10], bArr2[i10]);
            if (iM64865a != 0) {
                return iM64865a;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m64869a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: a */
    public static int m64873a(List list, List list2) {
        int iM64867a = m64867a(list.size(), list2.size());
        if (iM64867a != 0) {
            return iM64867a;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            int iCompare = f67238a.compare(list.get(i10), list2.get(i10));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m64875a(Set set, Set set2) {
        int iM64867a = m64867a(set.size(), set2.size());
        if (iM64867a != 0) {
            return iM64867a;
        }
        Comparator comparator = f67238a;
        TreeSet treeSet = new TreeSet(comparator);
        treeSet.addAll(set);
        TreeSet treeSet2 = new TreeSet(comparator);
        treeSet2.addAll(set2);
        Iterator it = treeSet.iterator();
        Iterator it2 = treeSet2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int iCompare = f67238a.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m64865a(byte b10, byte b11) {
        if (b10 < b11) {
            return -1;
        }
        return b11 < b10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public static void m64880a(ByteBuffer byteBuffer, StringBuilder sb2) {
        byte[] bArrArray = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset();
        int iPosition = byteBuffer.position() + iArrayOffset;
        int iLimit = iArrayOffset + byteBuffer.limit();
        int i10 = iLimit - iPosition > 128 ? iPosition + 128 : iLimit;
        for (int i11 = iPosition; i11 < i10; i11++) {
            if (i11 > iPosition) {
                sb2.append(" ");
            }
            sb2.append(m64879a(bArrArray[i11]));
        }
        if (iLimit != i10) {
            sb2.append("...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m64879a(byte b10) {
        return Integer.toHexString((b10 | 256) & 511).toUpperCase().substring(1);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m64881a(ByteBuffer byteBuffer) {
        if (m64883b(byteBuffer)) {
            return byteBuffer.array();
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        m64872a(byteBuffer, bArr, 0);
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static int m64872a(ByteBuffer byteBuffer, byte[] bArr, int i10) {
        int iRemaining = byteBuffer.remaining();
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), bArr, i10, iRemaining);
        return iRemaining;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m64882a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
