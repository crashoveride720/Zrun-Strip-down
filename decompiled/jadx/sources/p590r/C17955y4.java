package p590r;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import java.util.Objects;
import java.util.concurrent.Executor;
import p002a1.C0064c;
import p038c0.C2082p;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;
import p615s.C18268b0;
import p668v.C19151g;
import p742y.C20303h1;
import p742y.InterfaceC20321m;

/* JADX INFO: renamed from: r.y4 */
/* JADX INFO: loaded from: classes.dex */
public final class C17955y4 {

    /* JADX INFO: renamed from: a */
    public final C17932v f92167a;

    /* JADX INFO: renamed from: b */
    public final C1014a0<Integer> f92168b;

    /* JADX INFO: renamed from: c */
    public final boolean f92169c;

    /* JADX INFO: renamed from: d */
    public final Executor f92170d;

    /* JADX INFO: renamed from: e */
    public boolean f92171e;

    /* JADX INFO: renamed from: f */
    public C0064c.a<Void> f92172f;

    /* JADX INFO: renamed from: g */
    public boolean f92173g;

    public C17955y4(C17932v c17932v, C18268b0 c18268b0, Executor executor) {
        this.f92167a = c17932v;
        this.f92170d = executor;
        Objects.requireNonNull(c18268b0);
        this.f92169c = C19151g.m92632a(new C17915s0(c18268b0));
        this.f92168b = new C1014a0<>(0);
        c17932v.m87528u(new C17932v.c() { // from class: r.w4
            @Override // p590r.C17932v.c
            /* JADX INFO: renamed from: a */
            public final boolean mo87055a(TotalCaptureResult totalCaptureResult) {
                return C17955y4.m87562b(this.f92133a, totalCaptureResult);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m87561a(final C17955y4 c17955y4, final boolean z10, final C0064c.a aVar) {
        c17955y4.f92170d.execute(new Runnable() { // from class: r.x4
            @Override // java.lang.Runnable
            public final void run() {
                this.f92158a.m87565e(aVar, z10);
            }
        });
        return "enableTorch: " + z10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m87562b(C17955y4 c17955y4, TotalCaptureResult totalCaptureResult) {
        if (c17955y4.f92172f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == c17955y4.f92173g) {
                c17955y4.f92172f.m264c(null);
                c17955y4.f92172f = null;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceFutureC16850n<Void> m87564d(final boolean z10) {
        if (this.f92169c) {
            m87568h(this.f92168b, Integer.valueOf(z10 ? 1 : 0));
            return C0064c.m261a(new C0064c.c() { // from class: r.v4
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C17955y4.m87561a(this.f92127a, z10, aVar);
                }
            });
        }
        C20303h1.m95784a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
        return C13238n.m71007n(new IllegalStateException("No flash unit"));
    }

    /* JADX INFO: renamed from: e */
    public void m87565e(C0064c.a<Void> aVar, boolean z10) {
        if (!this.f92169c) {
            if (aVar != null) {
                aVar.m267f(new IllegalStateException("No flash unit"));
            }
        } else {
            if (!this.f92171e) {
                m87568h(this.f92168b, 0);
                if (aVar != null) {
                    aVar.m267f(new InterfaceC20321m.a("Camera is not active."));
                    return;
                }
                return;
            }
            this.f92173g = z10;
            this.f92167a.m87531x(z10);
            m87568h(this.f92168b, Integer.valueOf(z10 ? 1 : 0));
            C0064c.a<Void> aVar2 = this.f92172f;
            if (aVar2 != null) {
                aVar2.m267f(new InterfaceC20321m.a("There is a new enableTorch being set"));
            }
            this.f92172f = aVar;
        }
    }

    /* JADX INFO: renamed from: f */
    public AbstractC1063x<Integer> m87566f() {
        return this.f92168b;
    }

    /* JADX INFO: renamed from: g */
    public void m87567g(boolean z10) {
        if (this.f92171e == z10) {
            return;
        }
        this.f92171e = z10;
        if (z10) {
            return;
        }
        if (this.f92173g) {
            this.f92173g = false;
            this.f92167a.m87531x(false);
            m87568h(this.f92168b, 0);
        }
        C0064c.a<Void> aVar = this.f92172f;
        if (aVar != null) {
            aVar.m267f(new InterfaceC20321m.a("Camera is not active."));
            this.f92172f = null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final <T> void m87568h(C1014a0<T> c1014a0, T t10) {
        if (C2082p.m8935c()) {
            c1014a0.setValue(t10);
        } else {
            c1014a0.postValue(t10);
        }
    }
}
