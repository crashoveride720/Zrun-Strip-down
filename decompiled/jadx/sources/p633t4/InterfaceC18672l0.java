package p633t4;

import android.util.SparseArray;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.Collections;
import java.util.List;
import p472m3.InterfaceC15893r;
import p567q2.C17555d0;
import p614rp.C18248r0;
import p631t2.C18615i0;
import p631t2.C18627o0;

/* JADX INFO: renamed from: t4.l0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC18672l0 {

    /* JADX INFO: renamed from: t4.l0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f94754a;

        /* JADX INFO: renamed from: b */
        public final int f94755b;

        /* JADX INFO: renamed from: c */
        public final byte[] f94756c;

        public a(String str, int i10, byte[] bArr) {
            this.f94754a = str;
            this.f94755b = i10;
            this.f94756c = bArr;
        }
    }

    /* JADX INFO: renamed from: t4.l0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f94757a;

        /* JADX INFO: renamed from: b */
        public final String f94758b;

        /* JADX INFO: renamed from: c */
        public final int f94759c;

        /* JADX INFO: renamed from: d */
        public final List<a> f94760d;

        /* JADX INFO: renamed from: e */
        public final byte[] f94761e;

        public b(int i10, String str, int i11, List<a> list, byte[] bArr) {
            this.f94757a = i10;
            this.f94758b = str;
            this.f94759c = i11;
            this.f94760d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f94761e = bArr;
        }

        /* JADX INFO: renamed from: a */
        public int m90611a() {
            int i10 = this.f94759c;
            if (i10 != 2) {
                return i10 != 3 ? 0 : 512;
            }
            return 2048;
        }
    }

    /* JADX INFO: renamed from: t4.l0$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        SparseArray<InterfaceC18672l0> mo90576a();

        /* JADX INFO: renamed from: b */
        InterfaceC18672l0 mo90577b(int i10, b bVar);
    }

    /* JADX INFO: renamed from: a */
    void mo90530a();

    /* JADX INFO: renamed from: b */
    void mo90531b(C18627o0 c18627o0, InterfaceC15893r interfaceC15893r, d dVar);

    /* JADX INFO: renamed from: c */
    void mo90532c(C18615i0 c18615i0, int i10) throws C17555d0;

    /* JADX INFO: renamed from: t4.l0$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f94762a;

        /* JADX INFO: renamed from: b */
        public final int f94763b;

        /* JADX INFO: renamed from: c */
        public final int f94764c;

        /* JADX INFO: renamed from: d */
        public int f94765d;

        /* JADX INFO: renamed from: e */
        public String f94766e;

        public d(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + WatchConstant.FAT_FS_ROOT;
            } else {
                str = "";
            }
            this.f94762a = str;
            this.f94763b = i11;
            this.f94764c = i12;
            this.f94765d = Integer.MIN_VALUE;
            this.f94766e = "";
        }

        /* JADX INFO: renamed from: a */
        public void m90612a() {
            int i10 = this.f94765d;
            this.f94765d = i10 == Integer.MIN_VALUE ? this.f94763b : i10 + this.f94764c;
            this.f94766e = this.f94762a + this.f94765d;
        }

        /* JADX INFO: renamed from: b */
        public String m90613b() {
            m90615d();
            return this.f94766e;
        }

        /* JADX INFO: renamed from: c */
        public int m90614c() {
            m90615d();
            return this.f94765d;
        }

        /* JADX INFO: renamed from: d */
        public final void m90615d() {
            if (this.f94765d != Integer.MIN_VALUE) {
                return;
            }
            C18248r0.m88772a("generateNewId() must be called before retrieving ids.");
        }

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }
    }
}
