package p288dl;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import no.InterfaceC16556a;

/* JADX INFO: renamed from: dl.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C13163q {

    /* JADX INFO: renamed from: a */
    public final long f74134a;

    /* JADX INFO: renamed from: b */
    public final int f74135b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16556a<Long> f74136c;

    /* JADX INFO: renamed from: d */
    public long f74137d;

    /* JADX INFO: renamed from: e */
    public int f74138e;

    /* JADX INFO: renamed from: dl.q$a */
    public static final /* synthetic */ class a extends C15521p implements InterfaceC16556a<Long> {

        /* JADX INFO: renamed from: b */
        public static final a f74139b = new a();

        public a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ C13163q(long j10, int i10, InterfaceC16556a interfaceC16556a, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 500L : j10, (i11 & 2) != 0 ? 15 : i10, (i11 & 4) != 0 ? a.f74139b : interfaceC16556a);
    }

    /* JADX INFO: renamed from: a */
    public final void m70731a() {
        this.f74137d = 0L;
        this.f74138e = 0;
    }

    public C13163q(long j10, int i10, InterfaceC16556a<Long> interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f74134a = j10;
        this.f74135b = i10;
        this.f74136c = interfaceC16556a;
    }
}
