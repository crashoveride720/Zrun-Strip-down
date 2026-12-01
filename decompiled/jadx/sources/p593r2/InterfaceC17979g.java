package p593r2;

import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;
import p631t2.C18643w0;

/* JADX INFO: renamed from: r2.g */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC17979g {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f92265a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: a */
    boolean mo383a();

    /* JADX INFO: renamed from: b */
    ByteBuffer mo384b();

    /* JADX INFO: renamed from: c */
    void mo330c(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: d */
    void mo87665d();

    /* JADX INFO: renamed from: e */
    default long mo385e(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: f */
    a mo87666f(a aVar) throws b;

    void flush();

    boolean isActive();

    void reset();

    /* JADX INFO: renamed from: r2.g$a */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final a f92266e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a */
        public final int f92267a;

        /* JADX INFO: renamed from: b */
        public final int f92268b;

        /* JADX INFO: renamed from: c */
        public final int f92269c;

        /* JADX INFO: renamed from: d */
        public final int f92270d;

        public a(int i10, int i11, int i12) {
            this.f92267a = i10;
            this.f92268b = i11;
            this.f92269c = i12;
            this.f92270d = C18643w0.m90457x0(i12) ? C18643w0.m90418f0(i12, i11) : -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f92267a == aVar.f92267a && this.f92268b == aVar.f92268b && this.f92269c == aVar.f92269c;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f92267a), Integer.valueOf(this.f92268b), Integer.valueOf(this.f92269c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f92267a + ", channelCount=" + this.f92268b + ", encoding=" + this.f92269c + ']';
        }

        public a(C1072a c1072a) {
            this(c1072a.f4680H, c1072a.f4679G, c1072a.f4681I);
        }
    }

    /* JADX INFO: renamed from: r2.g$b */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: a */
        public final a f92271a;

        public b(String str, a aVar) {
            super(str + " " + aVar);
            this.f92271a = aVar;
        }

        public b(a aVar) {
            this("Unhandled input format:", aVar);
        }
    }
}
