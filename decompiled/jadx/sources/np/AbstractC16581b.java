package np;

import kotlin.jvm.internal.C15509j;
import p399ip.InterfaceC14674a;
import p399ip.InterfaceC14685l;
import p528op.C17005a0;
import p528op.C17007b0;
import p528op.C17019h0;
import p528op.C17025k0;
import p528op.C17027l0;
import p528op.C17030n;
import p528op.EnumC17035p0;
import p563pp.AbstractC17522c;
import p563pp.C17523d;

/* JADX INFO: renamed from: np.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16581b {

    /* JADX INFO: renamed from: d */
    public static final a f86297d = new a(null);

    /* JADX INFO: renamed from: a */
    public final C16593h f86298a;

    /* JADX INFO: renamed from: b */
    public final AbstractC17522c f86299b;

    /* JADX INFO: renamed from: c */
    public final C17030n f86300c;

    public AbstractC16581b(C16593h c16593h, AbstractC17522c abstractC17522c) {
        this.f86298a = c16593h;
        this.f86299b = abstractC17522c;
        this.f86300c = new C17030n();
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m83163a(InterfaceC14674a<? extends T> interfaceC14674a, String str) {
        interfaceC14674a.getClass();
        str.getClass();
        C17025k0 c17025k0M84599a = C17027l0.m84599a(this, str);
        T t10 = (T) new C17019h0(this, EnumC17035p0.OBJ, c17025k0M84599a, interfaceC14674a.getDescriptor(), null).mo80903p(interfaceC14674a);
        c17025k0M84599a.m84507x();
        return t10;
    }

    /* JADX INFO: renamed from: b */
    public final <T> String m83164b(InterfaceC14685l<? super T> interfaceC14685l, T t10) {
        interfaceC14685l.getClass();
        C17007b0 c17007b0 = new C17007b0();
        try {
            C17005a0.m84509a(this, c17007b0, interfaceC14685l, t10);
            return c17007b0.toString();
        } finally {
            c17007b0.m84518f();
        }
    }

    /* JADX INFO: renamed from: c */
    public final C16593h m83165c() {
        return this.f86298a;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC17522c m83166d() {
        return this.f86299b;
    }

    /* JADX INFO: renamed from: e */
    public final C17030n m83167e() {
        return this.f86300c;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC16597j m83168f(String str) {
        str.getClass();
        return (AbstractC16597j) m83163a(C16608s.f86354a, str);
    }

    public /* synthetic */ AbstractC16581b(C16593h c16593h, AbstractC17522c abstractC17522c, C15509j c15509j) {
        this(c16593h, abstractC17522c);
    }

    /* JADX INFO: renamed from: np.b$a */
    public static final class a extends AbstractC16581b {
        public a() {
            super(new C16593h(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), C17523d.m85543a(), null);
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }
    }
}
