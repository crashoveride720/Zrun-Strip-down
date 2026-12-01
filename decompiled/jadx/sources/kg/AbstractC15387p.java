package kg;

import java.util.Comparator;

/* JADX INFO: renamed from: kg.p */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15387p {

    /* JADX INFO: renamed from: a */
    public static final AbstractC15387p f83081a = new a();

    /* JADX INFO: renamed from: b */
    public static final AbstractC15387p f83082b = new b(-1);

    /* JADX INFO: renamed from: c */
    public static final AbstractC15387p f83083c = new b(1);

    /* JADX INFO: renamed from: kg.p$a */
    public class a extends AbstractC15387p {
        public a() {
            super(null);
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: d */
        public AbstractC15387p mo79656d(int i10, int i11) {
            return m79662k(Integer.compare(i10, i11));
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: e */
        public AbstractC15387p mo79657e(long j10, long j11) {
            return m79662k(Long.compare(j10, j11));
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: f */
        public <T> AbstractC15387p mo79658f(T t10, T t11, Comparator<T> comparator) {
            return m79662k(comparator.compare(t10, t11));
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: g */
        public AbstractC15387p mo79659g(boolean z10, boolean z11) {
            return m79662k(Boolean.compare(z10, z11));
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: h */
        public AbstractC15387p mo79660h(boolean z10, boolean z11) {
            return m79662k(Boolean.compare(z11, z10));
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: i */
        public int mo79661i() {
            return 0;
        }

        /* JADX INFO: renamed from: k */
        public AbstractC15387p m79662k(int i10) {
            if (i10 < 0) {
                return AbstractC15387p.f83082b;
            }
            return i10 > 0 ? AbstractC15387p.f83083c : AbstractC15387p.f83081a;
        }
    }

    /* JADX INFO: renamed from: kg.p$b */
    public static final class b extends AbstractC15387p {

        /* JADX INFO: renamed from: d */
        public final int f83084d;

        public b(int i10) {
            super(null);
            this.f83084d = i10;
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: d */
        public AbstractC15387p mo79656d(int i10, int i11) {
            return this;
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: e */
        public AbstractC15387p mo79657e(long j10, long j11) {
            return this;
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: f */
        public <T> AbstractC15387p mo79658f(T t10, T t11, Comparator<T> comparator) {
            return this;
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: g */
        public AbstractC15387p mo79659g(boolean z10, boolean z11) {
            return this;
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: h */
        public AbstractC15387p mo79660h(boolean z10, boolean z11) {
            return this;
        }

        @Override // kg.AbstractC15387p
        /* JADX INFO: renamed from: i */
        public int mo79661i() {
            return this.f83084d;
        }
    }

    public /* synthetic */ AbstractC15387p(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC15387p m79655j() {
        return f83081a;
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC15387p mo79656d(int i10, int i11);

    /* JADX INFO: renamed from: e */
    public abstract AbstractC15387p mo79657e(long j10, long j11);

    /* JADX INFO: renamed from: f */
    public abstract <T> AbstractC15387p mo79658f(T t10, T t11, Comparator<T> comparator);

    /* JADX INFO: renamed from: g */
    public abstract AbstractC15387p mo79659g(boolean z10, boolean z11);

    /* JADX INFO: renamed from: h */
    public abstract AbstractC15387p mo79660h(boolean z10, boolean z11);

    /* JADX INFO: renamed from: i */
    public abstract int mo79661i();

    public AbstractC15387p() {
    }
}
