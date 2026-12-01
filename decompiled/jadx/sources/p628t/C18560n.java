package p628t;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
import p630t1.C18595i;

/* JADX INFO: renamed from: t.n */
/* JADX INFO: loaded from: classes.dex */
public class C18560n extends C18559m {

    /* JADX INFO: renamed from: t.n$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final OutputConfiguration f94357a;

        /* JADX INFO: renamed from: b */
        public long f94358b = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f94357a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f94357a, aVar.f94357a) && this.f94358b == aVar.f94358b;
        }

        public int hashCode() {
            int iHashCode = this.f94357a.hashCode() ^ 31;
            return Long.hashCode(this.f94358b) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    public C18560n(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: renamed from: j */
    public static C18560n m89963j(OutputConfiguration outputConfiguration) {
        return new C18560n(new a(outputConfiguration));
    }

    @Override // p628t.C18559m, p628t.C18557k.a
    /* JADX INFO: renamed from: c */
    public void mo89956c(long j10) {
        ((a) this.f94359a).f94358b = j10;
    }

    @Override // p628t.C18559m, p628t.C18557k.a
    /* JADX INFO: renamed from: d */
    public void mo89957d(String str) {
        ((OutputConfiguration) mo89961h()).setPhysicalCameraId(str);
    }

    @Override // p628t.C18559m, p628t.C18557k.a
    /* JADX INFO: renamed from: e */
    public String mo89958e() {
        return null;
    }

    @Override // p628t.C18559m, p628t.C18558l, p628t.C18557k.a
    /* JADX INFO: renamed from: h */
    public Object mo89961h() {
        C18595i.m90001a(this.f94359a instanceof a);
        return ((a) this.f94359a).f94357a;
    }

    public C18560n(Object obj) {
        super(obj);
    }
}
