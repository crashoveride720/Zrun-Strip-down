package p603rc;

import android.os.Handler;
import com.google.android.exoplayer2.drm.InterfaceC8539e;
import java.io.IOException;
import p438kd.InterfaceC15294b;
import p438kd.InterfaceC15313k0;
import p640tb.AbstractC18809l3;
import p640tb.C18863x1;
import p655ub.C19027o1;

/* JADX INFO: renamed from: rc.r */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC18082r {

    /* JADX INFO: renamed from: rc.r$a */
    public interface a {
    }

    /* JADX INFO: renamed from: rc.r$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo88080a(InterfaceC18082r interfaceC18082r, AbstractC18809l3 abstractC18809l3);
    }

    /* JADX INFO: renamed from: a */
    C18863x1 mo88082a();

    /* JADX INFO: renamed from: b */
    void mo88083b() throws IOException;

    /* JADX INFO: renamed from: c */
    default boolean m88227c() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    default AbstractC18809l3 m88228d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    InterfaceC18078p mo88084e(b bVar, InterfaceC15294b interfaceC15294b, long j10);

    /* JADX INFO: renamed from: f */
    void mo88085f(InterfaceC18078p interfaceC18078p);

    /* JADX INFO: renamed from: g */
    void mo87982g(c cVar);

    /* JADX INFO: renamed from: h */
    void mo87983h(c cVar);

    /* JADX INFO: renamed from: j */
    void mo87984j(Handler handler, InterfaceC8539e interfaceC8539e);

    /* JADX INFO: renamed from: k */
    void mo87985k(c cVar);

    /* JADX INFO: renamed from: l */
    void mo87986l(InterfaceC8539e interfaceC8539e);

    /* JADX INFO: renamed from: m */
    void mo87987m(InterfaceC18089x interfaceC18089x);

    /* JADX INFO: renamed from: n */
    void mo87988n(c cVar, InterfaceC15313k0 interfaceC15313k0, C19027o1 c19027o1);

    /* JADX INFO: renamed from: o */
    void mo87989o(Handler handler, InterfaceC18089x interfaceC18089x);

    /* JADX INFO: renamed from: rc.r$b */
    public static final class b extends C18080q {
        public b(Object obj) {
            super(obj);
        }

        /* JADX INFO: renamed from: c */
        public b m88229c(Object obj) {
            return new b(super.m88220a(obj));
        }

        public b(Object obj, long j10, int i10) {
            super(obj, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            super(obj, i10, i11, j10);
        }

        public b(C18080q c18080q) {
            super(c18080q);
        }
    }
}
