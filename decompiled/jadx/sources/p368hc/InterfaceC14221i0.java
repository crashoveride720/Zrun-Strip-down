package p368hc;

import android.util.SparseArray;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.Collections;
import java.util.List;
import p456ld.C15681b0;
import p456ld.C15697j0;
import p614rp.C18248r0;
import p640tb.C18798j2;
import p754yb.InterfaceC20591j;

/* JADX INFO: renamed from: hc.i0 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC14221i0 {

    /* JADX INFO: renamed from: hc.i0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f78478a;

        /* JADX INFO: renamed from: b */
        public final int f78479b;

        /* JADX INFO: renamed from: c */
        public final byte[] f78480c;

        public a(String str, int i10, byte[] bArr) {
            this.f78478a = str;
            this.f78479b = i10;
            this.f78480c = bArr;
        }
    }

    /* JADX INFO: renamed from: hc.i0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f78481a;

        /* JADX INFO: renamed from: b */
        public final String f78482b;

        /* JADX INFO: renamed from: c */
        public final List<a> f78483c;

        /* JADX INFO: renamed from: d */
        public final byte[] f78484d;

        public b(int i10, String str, List<a> list, byte[] bArr) {
            this.f78481a = i10;
            this.f78482b = str;
            this.f78483c = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f78484d = bArr;
        }
    }

    /* JADX INFO: renamed from: hc.i0$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        SparseArray<InterfaceC14221i0> mo74781a();

        /* JADX INFO: renamed from: b */
        InterfaceC14221i0 mo74782b(int i10, b bVar);
    }

    /* JADX INFO: renamed from: a */
    void mo74715a();

    /* JADX INFO: renamed from: b */
    void mo74716b(C15697j0 c15697j0, InterfaceC20591j interfaceC20591j, d dVar);

    /* JADX INFO: renamed from: c */
    void mo74717c(C15681b0 c15681b0, int i10) throws C18798j2;

    /* JADX INFO: renamed from: hc.i0$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f78485a;

        /* JADX INFO: renamed from: b */
        public final int f78486b;

        /* JADX INFO: renamed from: c */
        public final int f78487c;

        /* JADX INFO: renamed from: d */
        public int f78488d;

        /* JADX INFO: renamed from: e */
        public String f78489e;

        public d(int i10, int i11, int i12) {
            String string;
            if (i10 != Integer.MIN_VALUE) {
                StringBuilder sb2 = new StringBuilder(12);
                sb2.append(i10);
                sb2.append(WatchConstant.FAT_FS_ROOT);
                string = sb2.toString();
            } else {
                string = "";
            }
            this.f78485a = string;
            this.f78486b = i11;
            this.f78487c = i12;
            this.f78488d = Integer.MIN_VALUE;
            this.f78489e = "";
        }

        /* JADX INFO: renamed from: a */
        public void m74783a() {
            int i10 = this.f78488d;
            int i11 = i10 == Integer.MIN_VALUE ? this.f78486b : i10 + this.f78487c;
            this.f78488d = i11;
            String str = this.f78485a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 11);
            sb2.append(str);
            sb2.append(i11);
            this.f78489e = sb2.toString();
        }

        /* JADX INFO: renamed from: b */
        public String m74784b() {
            m74786d();
            return this.f78489e;
        }

        /* JADX INFO: renamed from: c */
        public int m74785c() {
            m74786d();
            return this.f78488d;
        }

        /* JADX INFO: renamed from: d */
        public final void m74786d() {
            if (this.f78488d != Integer.MIN_VALUE) {
                return;
            }
            C18248r0.m88772a("generateNewId() must be called before retrieving ids.");
        }

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }
    }
}
