package p516oe;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.C8623a.b;
import com.google.android.gms.common.internal.C8690k;
import p306ef.C13351j;

/* JADX INFO: renamed from: oe.n */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC16810n<A extends C8623a.b, ResultT> {

    /* JADX INFO: renamed from: a */
    public final Feature[] f87163a;

    /* JADX INFO: renamed from: b */
    public final boolean f87164b;

    /* JADX INFO: renamed from: c */
    public final int f87165c;

    /* JADX INFO: renamed from: oe.n$a */
    public static class a<A extends C8623a.b, ResultT> {

        /* JADX INFO: renamed from: a */
        public InterfaceC16806l<A, C13351j<ResultT>> f87166a;

        /* JADX INFO: renamed from: c */
        public Feature[] f87168c;

        /* JADX INFO: renamed from: b */
        public boolean f87167b = true;

        /* JADX INFO: renamed from: d */
        public int f87169d = 0;

        public /* synthetic */ a(C16821s0 c16821s0) {
        }

        /* JADX INFO: renamed from: a */
        public AbstractC16810n<A, ResultT> m84107a() {
            C8690k.m45790b(this.f87166a != null, "execute parameter required");
            return new C16819r0(this, this.f87168c, this.f87167b, this.f87169d);
        }

        /* JADX INFO: renamed from: b */
        public a<A, ResultT> m84108b(InterfaceC16806l<A, C13351j<ResultT>> interfaceC16806l) {
            this.f87166a = interfaceC16806l;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a<A, ResultT> m84109c(boolean z10) {
            this.f87167b = z10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a<A, ResultT> m84110d(Feature... featureArr) {
            this.f87168c = featureArr;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a<A, ResultT> m84111e(int i10) {
            this.f87169d = i10;
            return this;
        }
    }

    public AbstractC16810n(Feature[] featureArr, boolean z10, int i10) {
        this.f87163a = featureArr;
        boolean z11 = false;
        if (featureArr != null && z10) {
            z11 = true;
        }
        this.f87164b = z11;
        this.f87165c = i10;
    }

    /* JADX INFO: renamed from: a */
    public static <A extends C8623a.b, ResultT> a<A, ResultT> m84101a() {
        return new a<>(null);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo84102b(A a10, C13351j<ResultT> c13351j) throws RemoteException;

    /* JADX INFO: renamed from: c */
    public boolean m84103c() {
        return this.f87164b;
    }

    /* JADX INFO: renamed from: d */
    public final int m84104d() {
        return this.f87165c;
    }

    /* JADX INFO: renamed from: e */
    public final Feature[] m84105e() {
        return this.f87163a;
    }
}
