package p677v8;

import p477m8.C15926h;

/* JADX INFO: renamed from: v8.n */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC19258n {

    /* JADX INFO: renamed from: a */
    public static final AbstractC19258n f97258a = new a();

    /* JADX INFO: renamed from: b */
    public static final AbstractC19258n f97259b = new b();

    /* JADX INFO: renamed from: c */
    public static final AbstractC19258n f97260c = new e();

    /* JADX INFO: renamed from: d */
    public static final AbstractC19258n f97261d = new c();

    /* JADX INFO: renamed from: e */
    public static final AbstractC19258n f97262e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC19258n f97263f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC19258n f97264g;

    /* JADX INFO: renamed from: h */
    public static final C15926h<AbstractC19258n> f97265h;

    /* JADX INFO: renamed from: i */
    public static final boolean f97266i;

    /* JADX INFO: renamed from: v8.n$a */
    public static class a extends AbstractC19258n {
        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: a */
        public g mo92965a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: b */
        public float mo92966b(int i10, int i11, int i12, int i13) {
            int iMin = Math.min(i11 / i13, i10 / i12);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    /* JADX INFO: renamed from: v8.n$b */
    public static class b extends AbstractC19258n {
        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: a */
        public g mo92965a(int i10, int i11, int i12, int i13) {
            return g.MEMORY;
        }

        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: b */
        public float mo92966b(int i10, int i11, int i12, int i13) {
            int iCeil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    /* JADX INFO: renamed from: v8.n$c */
    public static class c extends AbstractC19258n {
        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: a */
        public g mo92965a(int i10, int i11, int i12, int i13) {
            return mo92966b(i10, i11, i12, i13) == 1.0f ? g.QUALITY : AbstractC19258n.f97260c.mo92965a(i10, i11, i12, i13);
        }

        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: b */
        public float mo92966b(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, AbstractC19258n.f97260c.mo92966b(i10, i11, i12, i13));
        }
    }

    /* JADX INFO: renamed from: v8.n$d */
    public static class d extends AbstractC19258n {
        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: a */
        public g mo92965a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: b */
        public float mo92966b(int i10, int i11, int i12, int i13) {
            return Math.max(i12 / i10, i13 / i11);
        }
    }

    /* JADX INFO: renamed from: v8.n$e */
    public static class e extends AbstractC19258n {
        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: a */
        public g mo92965a(int i10, int i11, int i12, int i13) {
            return AbstractC19258n.f97266i ? g.QUALITY : g.MEMORY;
        }

        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: b */
        public float mo92966b(int i10, int i11, int i12, int i13) {
            if (AbstractC19258n.f97266i) {
                return Math.min(i12 / i10, i13 / i11);
            }
            int iMax = Math.max(i11 / i13, i10 / i12);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    /* JADX INFO: renamed from: v8.n$f */
    public static class f extends AbstractC19258n {
        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: a */
        public g mo92965a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // p677v8.AbstractC19258n
        /* JADX INFO: renamed from: b */
        public float mo92966b(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }
    }

    /* JADX INFO: renamed from: v8.n$g */
    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f97262e = dVar;
        f97263f = new f();
        f97264g = dVar;
        f97265h = C15926h.m81368f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f97266i = true;
    }

    /* JADX INFO: renamed from: a */
    public abstract g mo92965a(int i10, int i11, int i12, int i13);

    /* JADX INFO: renamed from: b */
    public abstract float mo92966b(int i10, int i11, int i12, int i13);
}
