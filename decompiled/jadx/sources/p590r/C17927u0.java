package p590r;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Size;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1065y;
import androidx.lifecycle.InterfaceC1017b0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p022b0.AbstractC1391m;
import p022b0.C1374h2;
import p022b0.InterfaceC1350c1;
import p022b0.InterfaceC1364f0;
import p038c0.C2069c;
import p615s.C18268b0;
import p615s.C18277g;
import p615s.C18294o0;
import p630t1.C18595i;
import p644u.C18914a;
import p668v.C19151g;
import p715x.C19814h;
import p742y.AbstractC20348v;
import p742y.C20303h1;
import p742y.InterfaceC20320l2;

/* JADX INFO: renamed from: r.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17927u0 implements InterfaceC1364f0 {

    /* JADX INFO: renamed from: a */
    public final String f92078a;

    /* JADX INFO: renamed from: b */
    public final C18268b0 f92079b;

    /* JADX INFO: renamed from: c */
    public final C19814h f92080c;

    /* JADX INFO: renamed from: e */
    public C17932v f92082e;

    /* JADX INFO: renamed from: h */
    public final a<AbstractC20348v> f92085h;

    /* JADX INFO: renamed from: j */
    public final C1374h2 f92087j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC1350c1 f92088k;

    /* JADX INFO: renamed from: l */
    public final C18294o0 f92089l;

    /* JADX INFO: renamed from: d */
    public final Object f92081d = new Object();

    /* JADX INFO: renamed from: f */
    public a<Integer> f92083f = null;

    /* JADX INFO: renamed from: g */
    public a<InterfaceC20320l2> f92084g = null;

    /* JADX INFO: renamed from: i */
    public List<Pair<AbstractC1391m, Executor>> f92086i = null;

    /* JADX INFO: renamed from: r.u0$a */
    public static class a<T> extends C1065y<T> {

        /* JADX INFO: renamed from: d */
        public AbstractC1063x<T> f92090d;

        /* JADX INFO: renamed from: e */
        public final T f92091e;

        public a(T t10) {
            this.f92091e = t10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public void m87484a(AbstractC1063x<T> abstractC1063x) {
            AbstractC1063x<T> abstractC1063x2 = this.f92090d;
            if (abstractC1063x2 != null) {
                super.removeSource(abstractC1063x2);
            }
            this.f92090d = abstractC1063x;
            super.addSource(abstractC1063x, new InterfaceC1017b0() { // from class: r.t0
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    this.f92069a.setValue(obj);
                }
            });
        }

        @Override // androidx.lifecycle.C1065y
        public <S> void addSource(AbstractC1063x<S> abstractC1063x, InterfaceC1017b0<? super S> interfaceC1017b0) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.lifecycle.AbstractC1063x
        public T getValue() {
            AbstractC1063x<T> abstractC1063x = this.f92090d;
            return abstractC1063x == null ? this.f92091e : abstractC1063x.getValue();
        }
    }

    public C17927u0(String str, C18294o0 c18294o0) throws C18277g {
        String str2 = (String) C18595i.m90007g(str);
        this.f92078a = str2;
        this.f92089l = c18294o0;
        C18268b0 c18268b0M88859c = c18294o0.m88859c(str2);
        this.f92079b = c18268b0M88859c;
        this.f92080c = new C19814h(this);
        C1374h2 c1374h2M91906a = C18914a.m91906a(str, c18268b0M88859c);
        this.f92087j = c1374h2M91906a;
        this.f92088k = new C17842g2(str, c1374h2M91906a);
        this.f92085h = new a<>(AbstractC20348v.m95985a(AbstractC20348v.b.CLOSED));
    }

    @Override // p742y.InterfaceC20336r
    /* JADX INFO: renamed from: a */
    public int mo7282a() {
        return mo7286j(0);
    }

    @Override // p022b0.InterfaceC1364f0
    /* JADX INFO: renamed from: b */
    public String mo7276b() {
        return this.f92078a;
    }

    @Override // p022b0.InterfaceC1364f0
    /* JADX INFO: renamed from: c */
    public void mo7277c(AbstractC1391m abstractC1391m) {
        synchronized (this.f92081d) {
            try {
                C17932v c17932v = this.f92082e;
                if (c17932v != null) {
                    c17932v.m87518S(abstractC1391m);
                    return;
                }
                List<Pair<AbstractC1391m, Executor>> list = this.f92086i;
                if (list == null) {
                    return;
                }
                Iterator<Pair<AbstractC1391m, Executor>> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().first == abstractC1391m) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p742y.InterfaceC20336r
    /* JADX INFO: renamed from: d */
    public int mo7283d() {
        Integer num = (Integer) this.f92079b.m88811a(CameraCharacteristics.LENS_FACING);
        C18595i.m90002b(num != null, "Unable to get the lens facing of the camera.");
        return C17930u3.m87487a(num.intValue());
    }

    @Override // p022b0.InterfaceC1364f0
    /* JADX INFO: renamed from: e */
    public List<Size> mo7278e(int i10) {
        Size[] sizeArrM88882a = this.f92079b.m88812b().m88882a(i10);
        return sizeArrM88882a != null ? Arrays.asList(sizeArrM88882a) : Collections.EMPTY_LIST;
    }

    @Override // p742y.InterfaceC20336r
    /* JADX INFO: renamed from: f */
    public boolean mo7284f() {
        C18268b0 c18268b0 = this.f92079b;
        Objects.requireNonNull(c18268b0);
        return C19151g.m92632a(new C17915s0(c18268b0));
    }

    @Override // p022b0.InterfaceC1364f0
    /* JADX INFO: renamed from: g */
    public C1374h2 mo7279g() {
        return this.f92087j;
    }

    @Override // p022b0.InterfaceC1364f0
    /* JADX INFO: renamed from: h */
    public List<Size> mo7280h(int i10) {
        Size[] sizeArrM88884c = this.f92079b.m88812b().m88884c(i10);
        return sizeArrM88884c != null ? Arrays.asList(sizeArrM88884c) : Collections.EMPTY_LIST;
    }

    @Override // p742y.InterfaceC20336r
    /* JADX INFO: renamed from: i */
    public String mo7285i() {
        return m87479o() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // p742y.InterfaceC20336r
    /* JADX INFO: renamed from: j */
    public int mo7286j(int i10) {
        return C2069c.m8846a(C2069c.m8847b(i10), m87478n(), 1 == mo7283d());
    }

    @Override // p022b0.InterfaceC1364f0
    /* JADX INFO: renamed from: k */
    public void mo7281k(Executor executor, AbstractC1391m abstractC1391m) {
        synchronized (this.f92081d) {
            try {
                C17932v c17932v = this.f92082e;
                if (c17932v != null) {
                    c17932v.m87529v(executor, abstractC1391m);
                    return;
                }
                if (this.f92086i == null) {
                    this.f92086i = new ArrayList();
                }
                this.f92086i.add(new Pair<>(abstractC1391m, executor));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public C19814h m87476l() {
        return this.f92080c;
    }

    /* JADX INFO: renamed from: m */
    public C18268b0 m87477m() {
        return this.f92079b;
    }

    /* JADX INFO: renamed from: n */
    public int m87478n() {
        Integer num = (Integer) this.f92079b.m88811a(CameraCharacteristics.SENSOR_ORIENTATION);
        C18595i.m90007g(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: o */
    public int m87479o() {
        Integer num = (Integer) this.f92079b.m88811a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        C18595i.m90007g(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: p */
    public void m87480p(C17932v c17932v) {
        synchronized (this.f92081d) {
            try {
                this.f92082e = c17932v;
                a<InterfaceC20320l2> aVar = this.f92084g;
                if (aVar != null) {
                    aVar.m87484a(c17932v.m87511J().m87117d());
                }
                a<Integer> aVar2 = this.f92083f;
                if (aVar2 != null) {
                    aVar2.m87484a(this.f92082e.m87509H().m87566f());
                }
                List<Pair<AbstractC1391m, Executor>> list = this.f92086i;
                if (list != null) {
                    for (Pair<AbstractC1391m, Executor> pair : list) {
                        this.f92082e.m87529v((Executor) pair.second, (AbstractC1391m) pair.first);
                    }
                    this.f92086i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m87481q();
    }

    /* JADX INFO: renamed from: q */
    public final void m87481q() {
        m87482r();
    }

    /* JADX INFO: renamed from: r */
    public final void m87482r() {
        String str;
        int iM87479o = m87479o();
        if (iM87479o == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iM87479o == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iM87479o == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iM87479o == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iM87479o != 4) {
            str = "Unknown value: " + iM87479o;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        C20303h1.m95788e("Camera2CameraInfo", "Device Level: ".concat(str));
    }

    /* JADX INFO: renamed from: s */
    public void m87483s(AbstractC1063x<AbstractC20348v> abstractC1063x) {
        this.f92085h.m87484a(abstractC1063x);
    }
}
