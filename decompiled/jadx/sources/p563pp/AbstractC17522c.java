package p563pp;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import p399ip.InterfaceC14674a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14685l;
import p614rp.C18237m;
import p765yn.C20803r;

/* JADX INFO: renamed from: pp.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17522c {
    public /* synthetic */ AbstractC17522c(C15509j c15509j) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC14675b m85542c(AbstractC17522c abstractC17522c, InterfaceC15538d interfaceC15538d, List list, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: getContextual");
            return null;
        }
        if ((i10 & 2) != 0) {
            list = C20803r.m97725l();
        }
        return abstractC17522c.mo85538b(interfaceC15538d, list);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo85537a(InterfaceC17525f interfaceC17525f);

    /* JADX INFO: renamed from: b */
    public abstract <T> InterfaceC14675b<T> mo85538b(InterfaceC15538d<T> interfaceC15538d, List<? extends InterfaceC14675b<?>> list);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo85539d();

    /* JADX INFO: renamed from: e */
    public abstract <T> InterfaceC14674a<T> mo85540e(InterfaceC15538d<? super T> interfaceC15538d, String str);

    /* JADX INFO: renamed from: f */
    public abstract <T> InterfaceC14685l<T> mo85541f(InterfaceC15538d<? super T> interfaceC15538d, T t10);

    public AbstractC17522c() {
    }
}
