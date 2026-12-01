package p745y2;

import java.util.Objects;
import kg.AbstractC15357e0;

/* JADX INFO: renamed from: y2.b4 */
/* JADX INFO: loaded from: classes.dex */
public final class C20391b4 {

    /* JADX INFO: renamed from: i */
    public static final C20391b4 f100485i = new b().m96212h();

    /* JADX INFO: renamed from: a */
    public final AbstractC15357e0<Integer> f100486a;

    /* JADX INFO: renamed from: b */
    public final Double f100487b;

    /* JADX INFO: renamed from: c */
    public final Double f100488c;

    /* JADX INFO: renamed from: d */
    public final boolean f100489d;

    /* JADX INFO: renamed from: e */
    @Deprecated
    public final boolean f100490e;

    /* JADX INFO: renamed from: f */
    public final boolean f100491f;

    /* JADX INFO: renamed from: g */
    public final boolean f100492g;

    /* JADX INFO: renamed from: h */
    public final boolean f100493h;

    /* JADX INFO: renamed from: y2.b4$b */
    public static final class b {

        /* JADX INFO: renamed from: b */
        public Double f100495b;

        /* JADX INFO: renamed from: c */
        public Double f100496c;

        /* JADX INFO: renamed from: a */
        public AbstractC15357e0<Integer> f100494a = AbstractC15357e0.m79442A(1, 5);

        /* JADX INFO: renamed from: d */
        public boolean f100497d = true;

        /* JADX INFO: renamed from: e */
        public boolean f100498e = true;

        /* JADX INFO: renamed from: f */
        public boolean f100499f = true;

        /* JADX INFO: renamed from: g */
        public boolean f100500g = true;

        /* JADX INFO: renamed from: h */
        public C20391b4 m96212h() {
            return new C20391b4(this);
        }
    }

    public C20391b4(b bVar) {
        this.f100486a = bVar.f100494a;
        this.f100487b = bVar.f100495b;
        this.f100488c = bVar.f100496c;
        this.f100489d = bVar.f100497d;
        this.f100490e = !bVar.f100498e;
        this.f100491f = bVar.f100498e;
        this.f100492g = bVar.f100499f;
        this.f100493h = bVar.f100500g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20391b4)) {
            return false;
        }
        C20391b4 c20391b4 = (C20391b4) obj;
        return this.f100486a.equals(c20391b4.f100486a) && this.f100491f == c20391b4.f100491f && Objects.equals(this.f100487b, c20391b4.f100487b) && Objects.equals(this.f100488c, c20391b4.f100488c) && this.f100489d == c20391b4.f100489d && this.f100492g == c20391b4.f100492g && this.f100493h == c20391b4.f100493h;
    }

    public int hashCode() {
        return Objects.hash(this.f100486a, this.f100487b, this.f100488c, Boolean.valueOf(this.f100489d), Boolean.valueOf(this.f100491f), Boolean.valueOf(this.f100492g), Boolean.valueOf(this.f100493h));
    }
}
