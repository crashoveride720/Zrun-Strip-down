package p743y0;

import com.baidu.p057b.p060c.p061a.C3552j;
import kotlin.jvm.internal.C15509j;
import p765yn.C20792l;
import p769z0.C20935d;

/* JADX INFO: renamed from: y0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C20368f {

    /* JADX INFO: renamed from: a */
    public int[] f100378a;

    /* JADX INFO: renamed from: b */
    public int f100379b;

    /* JADX INFO: renamed from: c */
    public int f100380c;

    /* JADX INFO: renamed from: d */
    public int f100381d;

    public C20368f(int i10) {
        if (!(i10 >= 1)) {
            C20935d.m98114a("capacity must be >= 1");
        }
        if (!(i10 <= 1073741824)) {
            C20935d.m98114a("capacity must be <= 2^30");
        }
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f100381d = i10 - 1;
        this.f100378a = new int[i10];
    }

    /* JADX INFO: renamed from: a */
    public final void m96016a(int i10) {
        int[] iArr = this.f100378a;
        int i11 = this.f100380c;
        iArr[i11] = i10;
        int i12 = this.f100381d & (i11 + 1);
        this.f100380c = i12;
        if (i12 == this.f100379b) {
            m96018c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m96017b() {
        this.f100380c = this.f100379b;
    }

    /* JADX INFO: renamed from: c */
    public final void m96018c() {
        int[] iArr = this.f100378a;
        int length = iArr.length;
        int i10 = this.f100379b;
        int i11 = length - i10;
        int i12 = length << 1;
        if (i12 < 0) {
            C3552j.m15396a("Max array capacity exceeded");
            return;
        }
        int[] iArr2 = new int[i12];
        C20792l.m97618e(iArr, iArr2, 0, i10, length);
        C20792l.m97618e(this.f100378a, iArr2, i11, 0, this.f100379b);
        this.f100378a = iArr2;
        this.f100379b = 0;
        this.f100380c = length;
        this.f100381d = i12 - 1;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m96019d() {
        return this.f100379b == this.f100380c;
    }

    /* JADX INFO: renamed from: e */
    public final int m96020e() {
        int i10 = this.f100379b;
        if (i10 == this.f100380c) {
            C20369g c20369g = C20369g.f100382a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = this.f100378a[i10];
        this.f100379b = (i10 + 1) & this.f100381d;
        return i11;
    }

    public C20368f() {
        this(0, 1, null);
    }

    public /* synthetic */ C20368f(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 8 : i10);
    }
}
