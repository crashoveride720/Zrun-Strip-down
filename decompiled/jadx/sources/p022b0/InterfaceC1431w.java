package p022b0;

import android.hardware.camera2.CaptureResult;
import p038c0.C2074h;

/* JADX INFO: renamed from: b0.w */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1431w {

    /* JADX INFO: renamed from: b0.w$a */
    public static final class a implements InterfaceC1431w {
        /* JADX INFO: renamed from: k */
        public static InterfaceC1431w m7612k() {
            return new a();
        }

        @Override // p022b0.InterfaceC1431w
        /* JADX INFO: renamed from: b */
        public C1434w2 mo3166b() {
            return C1434w2.m7618b();
        }

        @Override // p022b0.InterfaceC1431w
        /* JADX INFO: renamed from: c */
        public EnumC1427v mo3167c() {
            return EnumC1427v.UNKNOWN;
        }

        @Override // p022b0.InterfaceC1431w
        /* JADX INFO: renamed from: d */
        public EnumC1419t mo3168d() {
            return EnumC1419t.UNKNOWN;
        }

        @Override // p022b0.InterfaceC1431w
        /* JADX INFO: renamed from: e */
        public CaptureResult mo3169e() {
            return null;
        }

        @Override // p022b0.InterfaceC1431w
        /* JADX INFO: renamed from: f */
        public EnumC1403p mo3170f() {
            return EnumC1403p.UNKNOWN;
        }

        @Override // p022b0.InterfaceC1431w
        /* JADX INFO: renamed from: g */
        public EnumC1415s mo3171g() {
            return EnumC1415s.UNKNOWN;
        }

        @Override // p022b0.InterfaceC1431w
        public long getTimestamp() {
            return -1L;
        }

        @Override // p022b0.InterfaceC1431w
        /* JADX INFO: renamed from: h */
        public EnumC1423u mo3172h() {
            return EnumC1423u.UNKNOWN;
        }

        @Override // p022b0.InterfaceC1431w
        /* JADX INFO: renamed from: i */
        public EnumC1411r mo3173i() {
            return EnumC1411r.UNKNOWN;
        }

        @Override // p022b0.InterfaceC1431w
        /* JADX INFO: renamed from: j */
        public EnumC1407q mo3174j() {
            return EnumC1407q.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: a */
    default void mo3165a(C2074h.b bVar) {
        bVar.m8909g(mo3167c());
    }

    /* JADX INFO: renamed from: b */
    C1434w2 mo3166b();

    /* JADX INFO: renamed from: c */
    EnumC1427v mo3167c();

    /* JADX INFO: renamed from: d */
    EnumC1419t mo3168d();

    /* JADX INFO: renamed from: e */
    default CaptureResult mo3169e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    EnumC1403p mo3170f();

    /* JADX INFO: renamed from: g */
    EnumC1415s mo3171g();

    long getTimestamp();

    /* JADX INFO: renamed from: h */
    EnumC1423u mo3172h();

    /* JADX INFO: renamed from: i */
    EnumC1411r mo3173i();

    /* JADX INFO: renamed from: j */
    EnumC1407q mo3174j();
}
