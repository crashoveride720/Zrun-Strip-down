package androidx.room;

import android.annotation.SuppressLint;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.C15509j;
import p474m5.InterfaceC15909e;
import p474m5.InterfaceC15910f;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p739xn.C20221e0;

/* JADX INFO: renamed from: androidx.room.n0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"WrongConstant"})
public final class C1211n0 implements InterfaceC15910f, InterfaceC15909e {

    /* JADX INFO: renamed from: i */
    public static final a f5611i = new a(null);

    /* JADX INFO: renamed from: j */
    public static final TreeMap<Integer, C1211n0> f5612j = new TreeMap<>();

    /* JADX INFO: renamed from: a */
    public final int f5613a;

    /* JADX INFO: renamed from: b */
    public volatile String f5614b;

    /* JADX INFO: renamed from: c */
    public final long[] f5615c;

    /* JADX INFO: renamed from: d */
    public final double[] f5616d;

    /* JADX INFO: renamed from: e */
    public final String[] f5617e;

    /* JADX INFO: renamed from: f */
    public final byte[][] f5618f;

    /* JADX INFO: renamed from: g */
    public final int[] f5619g;

    /* JADX INFO: renamed from: h */
    public int f5620h;

    public C1211n0(int i10) {
        this.f5613a = i10;
        int i11 = i10 + 1;
        this.f5619g = new int[i11];
        this.f5615c = new long[i11];
        this.f5616d = new double[i11];
        this.f5617e = new String[i11];
        this.f5618f = new byte[i11][];
    }

    /* JADX INFO: renamed from: d */
    public static final C1211n0 m6534d(String str, int i10) {
        return f5611i.m6545a(str, i10);
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: C0 */
    public void mo6535C0(int i10, String str) {
        str.getClass();
        this.f5619g[i10] = 4;
        this.f5617e[i10] = str;
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: S0 */
    public void mo6536S0(int i10, byte[] bArr) {
        bArr.getClass();
        this.f5619g[i10] = 5;
        this.f5618f[i10] = bArr;
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: b */
    public void mo6537b(int i10, double d10) {
        this.f5619g[i10] = 3;
        this.f5616d[i10] = d10;
    }

    @Override // p474m5.InterfaceC15910f
    /* JADX INFO: renamed from: c */
    public void mo6538c(InterfaceC15909e interfaceC15909e) {
        interfaceC15909e.getClass();
        int iM6541j = m6541j();
        if (1 > iM6541j) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.f5619g[i10];
            if (i11 == 1) {
                interfaceC15909e.mo6544s(i10);
            } else if (i11 == 2) {
                interfaceC15909e.mo6540i(i10, this.f5615c[i10]);
            } else if (i11 == 3) {
                interfaceC15909e.mo6537b(i10, this.f5616d[i10]);
            } else if (i11 == 4) {
                String str = this.f5617e[i10];
                if (str == null) {
                    C16412h0.m82600a("Required value was null.");
                    return;
                }
                interfaceC15909e.mo6535C0(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.f5618f[i10];
                if (bArr == null) {
                    C16412h0.m82600a("Required value was null.");
                    return;
                }
                interfaceC15909e.mo6536S0(i10, bArr);
            }
            if (i10 == iM6541j) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p474m5.InterfaceC15910f
    /* JADX INFO: renamed from: g */
    public String mo6539g() {
        String str = this.f5614b;
        if (str != null) {
            return str;
        }
        C18248r0.m88772a("Required value was null.");
        return null;
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: i */
    public void mo6540i(int i10, long j10) {
        this.f5619g[i10] = 2;
        this.f5615c[i10] = j10;
    }

    /* JADX INFO: renamed from: j */
    public int m6541j() {
        return this.f5620h;
    }

    /* JADX INFO: renamed from: k */
    public final void m6542k(String str, int i10) {
        str.getClass();
        this.f5614b = str;
        this.f5620h = i10;
    }

    /* JADX INFO: renamed from: l */
    public final void m6543l() {
        TreeMap<Integer, C1211n0> treeMap = f5612j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f5613a), this);
            f5611i.m6546b();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    @Override // p474m5.InterfaceC15909e
    /* JADX INFO: renamed from: s */
    public void mo6544s(int i10) {
        this.f5619g[i10] = 1;
    }

    /* JADX INFO: renamed from: androidx.room.n0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1211n0 m6545a(String str, int i10) {
            str.getClass();
            TreeMap<Integer, C1211n0> treeMap = C1211n0.f5612j;
            synchronized (treeMap) {
                Map.Entry<Integer, C1211n0> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry != null) {
                    treeMap.remove(entryCeilingEntry.getKey());
                    C1211n0 value = entryCeilingEntry.getValue();
                    value.m6542k(str, i10);
                    return value;
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                C1211n0 c1211n0 = new C1211n0(i10, null);
                c1211n0.m6542k(str, i10);
                return c1211n0;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m6546b() {
            TreeMap<Integer, C1211n0> treeMap = C1211n0.f5612j;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator<Integer> it = treeMap.descendingKeySet().iterator();
            it.getClass();
            while (true) {
                int i10 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i10;
            }
        }

        public a() {
        }
    }

    public /* synthetic */ C1211n0(int i10, C15509j c15509j) {
        this(i10);
    }
}
