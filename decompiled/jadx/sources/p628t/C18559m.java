package p628t;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
import p630t1.C18595i;

/* JADX INFO: renamed from: t.m */
/* JADX INFO: loaded from: classes.dex */
public class C18559m extends C18558l {

    /* JADX INFO: renamed from: t.m$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final OutputConfiguration f94354a;

        /* JADX INFO: renamed from: b */
        public String f94355b;

        /* JADX INFO: renamed from: c */
        public long f94356c = 1;

        public a(OutputConfiguration outputConfiguration) {
            this.f94354a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f94354a, aVar.f94354a) && this.f94356c == aVar.f94356c && Objects.equals(this.f94355b, aVar.f94355b);
        }

        public int hashCode() {
            int iHashCode = this.f94354a.hashCode() ^ 31;
            int i10 = (iHashCode << 5) - iHashCode;
            String str = this.f94355b;
            int iHashCode2 = (str == null ? 0 : str.hashCode()) ^ i10;
            return Long.hashCode(this.f94356c) ^ ((iHashCode2 << 5) - iHashCode2);
        }
    }

    public C18559m(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    /* JADX INFO: renamed from: i */
    public static C18559m m89962i(OutputConfiguration outputConfiguration) {
        return new C18559m(new a(outputConfiguration));
    }

    @Override // p628t.C18557k.a
    /* JADX INFO: renamed from: b */
    public void mo89955b(Surface surface) {
        ((OutputConfiguration) mo89961h()).addSurface(surface);
    }

    @Override // p628t.C18557k.a
    /* JADX INFO: renamed from: c */
    public void mo89956c(long j10) {
        ((a) this.f94359a).f94356c = j10;
    }

    @Override // p628t.C18557k.a
    /* JADX INFO: renamed from: d */
    public void mo89957d(String str) {
        ((a) this.f94359a).f94355b = str;
    }

    @Override // p628t.C18557k.a
    /* JADX INFO: renamed from: e */
    public String mo89958e() {
        return ((a) this.f94359a).f94355b;
    }

    @Override // p628t.C18557k.a
    /* JADX INFO: renamed from: f */
    public void mo89959f() {
        ((OutputConfiguration) mo89961h()).enableSurfaceSharing();
    }

    @Override // p628t.C18558l, p628t.C18557k.a
    /* JADX INFO: renamed from: h */
    public Object mo89961h() {
        C18595i.m90001a(this.f94359a instanceof a);
        return ((a) this.f94359a).f94354a;
    }

    public C18559m(Object obj) {
        super(obj);
    }
}
