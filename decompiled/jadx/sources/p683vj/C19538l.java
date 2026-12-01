package p683vj;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.therouter.router.RouteItem;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p000a.TheRouterServiceProvideInjecter;
import p583qj.C17703b;
import p583qj.C17705d;
import p583qj.C17709h;
import p583qj.C17710i;
import p583qj.C17712k;
import p609rj.C18151b;
import p662uj.C19088b;
import p687vo.C19606c0;
import p739xn.C20221e0;

/* JADX INFO: renamed from: vj.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C19538l {

    /* JADX INFO: renamed from: b */
    public static volatile boolean f98028b;

    /* JADX INFO: renamed from: a */
    public static final C19535i<RouteItem> f98027a = new C19535i<>();

    /* JADX INFO: renamed from: c */
    public static final Gson f98029c = new Gson();

    /* JADX INFO: renamed from: vj.l$a */
    public static final class a extends TypeToken<List<? extends RouteItem>> {
    }

    /* JADX INFO: renamed from: vj.l$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Exception f98030f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Exception exc) {
            super(0);
            this.f98030f = exc;
        }

        /* JADX INFO: renamed from: b */
        public final void m93774b() {
            this.f98030f.printStackTrace();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m93774b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m93764a() {
        C19533g.m93752i();
    }

    /* JADX INFO: renamed from: b */
    public static void m93765b(Context context) {
        C17710i.m86351d("RouteMap", "will be add route map from： initDefaultRouteMap()", null, 4, null);
        TheRouterServiceProvideInjecter.m6c();
        if (!TheRouterServiceProvideInjecter.asm) {
            C19088b.m92513a(context);
            Iterator<T> it = C19088b.m92515c().iterator();
            while (it.hasNext()) {
                ((InterfaceC19530d) it.next()).init();
            }
        }
        f98028b = true;
        m93771h();
        C17712k.m86365g(new Runnable() { // from class: vj.k
            @Override // java.lang.Runnable
            public final void run() {
                C19538l.m93764a();
            }
        });
        C18151b.f93248a.m88465a();
    }

    /* JADX INFO: renamed from: c */
    public static final void m93766c(RouteItem routeItem) {
        routeItem.getClass();
        if (C15526s.m79938b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            m93767d(routeItem);
            return;
        }
        synchronized (f98027a) {
            m93767d(routeItem);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m93767d(RouteItem routeItem) {
        String path = routeItem.getPath();
        if (C19606c0.m93814G(path, WatchConstant.FAT_FS_ROOT, false, 2, null)) {
            path = path.substring(0, path.length() - 1);
        }
        C17710i.m86353f("addRouteItem", "add " + path, null, 4, null);
        f98027a.put(path, routeItem);
    }

    /* JADX INFO: renamed from: e */
    public static final void m93768e(Collection<RouteItem> collection) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        Iterator<RouteItem> it = collection.iterator();
        while (it.hasNext()) {
            m93766c(it.next());
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m93769f(final Context context) {
        C17712k.m86364f(new Runnable() { // from class: vj.j
            @Override // java.lang.Runnable
            public final void run() {
                C19538l.m93765b(context);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m93770g() {
        return f98028b;
    }

    /* JADX INFO: renamed from: h */
    public static final void m93771h() {
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(C19527a.m93707a(C17705d.m86331c(), C17703b.m86326a()), Charset.forName("UTF-8"));
            try {
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                        sb2.append("\n");
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            C15099c.m78093a(inputStreamReader, th);
                            throw th2;
                        }
                    }
                    String string = sb2.toString();
                    C17710i.m86351d("RouteMap", "will be add route map from assets: " + string, null, 4, null);
                    if (!TextUtils.isEmpty(string)) {
                        Object objFromJson = f98029c.fromJson(string, new a().getType());
                        objFromJson.getClass();
                        m93768e((List) objFromJson);
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    C15099c.m78093a(bufferedReader, null);
                    C15099c.m78093a(inputStreamReader, null);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        C15099c.m78093a(bufferedReader, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        } catch (Exception e10) {
            C17710i.m86350c("RouteMap", "initRouteMap InputStreamReader error", new b(e10));
        }
    }

    /* JADX INFO: renamed from: i */
    public static final RouteItem m93772i(String str) {
        RouteItem routeItemM93773j;
        if (C15526s.m79938b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            return m93773j(str);
        }
        synchronized (f98027a) {
            routeItemM93773j = m93773j(str);
        }
        return routeItemM93773j;
    }

    /* JADX INFO: renamed from: j */
    public static final RouteItem m93773j(String str) {
        if (str == null) {
            str = "";
        }
        String strM93726k = C17709h.m86336c(str).m93726k();
        if (C19606c0.m93814G(strM93726k, WatchConstant.FAT_FS_ROOT, false, 2, null)) {
            strM93726k = strM93726k.substring(0, strM93726k.length() - 1);
        }
        RouteItem routeItem = f98027a.get(strM93726k);
        RouteItem routeItemCopy = routeItem != null ? routeItem.copy() : null;
        if (routeItemCopy == null) {
            return routeItemCopy;
        }
        routeItemCopy.setPath(strM93726k);
        return routeItemCopy;
    }
}
