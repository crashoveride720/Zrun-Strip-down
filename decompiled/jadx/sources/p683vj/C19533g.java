package p683vj;

import com.therouter.router.RouteItem;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p739xn.C20221e0;
import p787zj.AbstractC21257c;
import p787zj.AbstractC21258d;
import p787zj.AbstractC21259e;
import p787zj.C21256b;

/* JADX INFO: renamed from: vj.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C19533g {

    /* JADX INFO: renamed from: a */
    public static final LinkedList<C19534h> f98016a = new LinkedList<>();

    /* JADX INFO: renamed from: b */
    public static final HashMap<String, SoftReference<Object>> f98017b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public static final List<AbstractC21257c> f98018c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public static final List<AbstractC21258d> f98019d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public static final List<AbstractC21259e> f98020e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public static C21256b f98021f = new C21256b();

    /* JADX INFO: renamed from: g */
    public static InterfaceC16571p<? super RouteItem, ? super InterfaceC16567l<? super RouteItem, C20221e0>, C20221e0> f98022g = a.f98023f;

    /* JADX INFO: renamed from: vj.g$a */
    public static final class a extends AbstractC15528u implements InterfaceC16571p<RouteItem, InterfaceC16567l<? super RouteItem, ? extends C20221e0>, C20221e0> {

        /* JADX INFO: renamed from: f */
        public static final a f98023f = new a();

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: b */
        public final void m93753b(RouteItem routeItem, InterfaceC16567l<? super RouteItem, C20221e0> interfaceC16567l) {
            routeItem.getClass();
            interfaceC16567l.getClass();
            interfaceC16567l.invoke(routeItem);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ C20221e0 invoke(RouteItem routeItem, InterfaceC16567l<? super RouteItem, ? extends C20221e0> interfaceC16567l) {
            m93753b(routeItem, interfaceC16567l);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m93750g(C21256b c21256b) {
        if (c21256b != null) {
            f98021f = c21256b;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final HashMap<String, SoftReference<Object>> m93751h() {
        return f98017b;
    }

    /* JADX INFO: renamed from: i */
    public static final void m93752i() {
        Iterator<T> it = f98016a.iterator();
        while (it.hasNext()) {
            ((C19534h) it.next()).m93754a().invoke();
        }
        f98016a.clear();
    }
}
