package p022b0;

import p742y.C20303h1;
import p742y.InterfaceC20341s1;

/* JADX INFO: renamed from: b0.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1380j0 implements InterfaceC1394m2 {

    /* JADX INFO: renamed from: d */
    public final InterfaceC20341s1 f6373d;

    /* JADX INFO: renamed from: b0.j0$a */
    public class a implements InterfaceC20341s1 {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f6374d;

        public a(long j10) {
            this.f6374d = j10;
        }

        @Override // p742y.InterfaceC20341s1
        /* JADX INFO: renamed from: a */
        public long mo7367a() {
            return this.f6374d;
        }

        @Override // p742y.InterfaceC20341s1
        /* JADX INFO: renamed from: c */
        public InterfaceC20341s1.c mo7369c(InterfaceC20341s1.b bVar) {
            return bVar.getStatus() == 1 ? InterfaceC20341s1.c.f100309d : InterfaceC20341s1.c.f100310e;
        }
    }

    /* JADX INFO: renamed from: b0.j0$b */
    public static final class b implements InterfaceC1394m2 {

        /* JADX INFO: renamed from: d */
        public final InterfaceC20341s1 f6376d;

        public b(long j10) {
            this.f6376d = new C1380j0(j10);
        }

        @Override // p742y.InterfaceC20341s1
        /* JADX INFO: renamed from: a */
        public long mo7367a() {
            return this.f6376d.mo7367a();
        }

        @Override // p022b0.InterfaceC1394m2
        /* JADX INFO: renamed from: b */
        public InterfaceC20341s1 mo7368b(long j10) {
            return new b(j10);
        }

        @Override // p742y.InterfaceC20341s1
        /* JADX INFO: renamed from: c */
        public InterfaceC20341s1.c mo7369c(InterfaceC20341s1.b bVar) {
            if (this.f6376d.mo7369c(bVar).m95977d()) {
                return InterfaceC20341s1.c.f100310e;
            }
            Throwable cause = bVar.getCause();
            if (cause instanceof C1404p0.b) {
                C20303h1.m95786c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((C1404p0.b) cause).m7493a() > 0) {
                    return InterfaceC20341s1.c.f100312g;
                }
            }
            return InterfaceC20341s1.c.f100309d;
        }
    }

    public C1380j0(long j10) {
        this.f6373d = new C1438x2(j10, new a(j10));
    }

    @Override // p742y.InterfaceC20341s1
    /* JADX INFO: renamed from: a */
    public long mo7367a() {
        return this.f6373d.mo7367a();
    }

    @Override // p022b0.InterfaceC1394m2
    /* JADX INFO: renamed from: b */
    public InterfaceC20341s1 mo7368b(long j10) {
        return new C1380j0(j10);
    }

    @Override // p742y.InterfaceC20341s1
    /* JADX INFO: renamed from: c */
    public InterfaceC20341s1.c mo7369c(InterfaceC20341s1.b bVar) {
        return this.f6373d.mo7369c(bVar);
    }
}
