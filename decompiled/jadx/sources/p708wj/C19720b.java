package p708wj;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p583qj.C17705d;
import p583qj.C17710i;
import p583qj.C17712k;
import p683vj.C19531e;
import p735xj.AbstractC20201a;
import p739xn.C20221e0;
import tj.C18892a;
import tj.C18897f;

/* JADX INFO: renamed from: wj.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C19720b {

    /* JADX INFO: renamed from: a */
    public static final C19720b f98423a = new C19720b();

    /* JADX INFO: renamed from: b */
    public static final ConcurrentHashMap<String, List<AbstractC20201a>> f98424b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: wj.b$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public static final a f98425f = new a();

        public a() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m94230b() {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            stackTrace.getClass();
            for (StackTraceElement stackTraceElement : stackTrace) {
                C17710i.m86351d("ActionManager", String.valueOf(stackTraceElement), null, 4, null);
            }
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m94230b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m94227a(C19531e c19531e, Context context) {
        Context contextM86331c;
        c19531e.getClass();
        ArrayList<AbstractC20201a> arrayList = new ArrayList();
        List<AbstractC20201a> list = f98424b.get(c19531e.m93726k());
        CopyOnWriteArrayList<AbstractC20201a> copyOnWriteArrayList = list != null ? new CopyOnWriteArrayList(list) : null;
        Bundle bundle = new Bundle();
        if (copyOnWriteArrayList != null) {
            for (AbstractC20201a abstractC20201a : copyOnWriteArrayList) {
                if (abstractC20201a != null) {
                    abstractC20201a.m95526d(bundle);
                    C18897f.m91847c(new C18892a(c19531e.m93727l()));
                    if (context == null) {
                        contextM86331c = C17705d.m86331c();
                        contextM86331c.getClass();
                    } else {
                        contextM86331c = context;
                    }
                    boolean zM95524b = abstractC20201a.m95524b(contextM86331c, c19531e);
                    Bundle bundleM95523a = abstractC20201a.m95523a();
                    arrayList.add(abstractC20201a);
                    if (zM95524b) {
                        bundle = bundleM95523a;
                        break;
                    }
                    bundle = bundleM95523a;
                }
            }
        }
        for (AbstractC20201a abstractC20201a2 : arrayList) {
            abstractC20201a2.m95526d(bundle);
            abstractC20201a2.m95525c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m94228b(final C19531e c19531e, final Context context) {
        c19531e.getClass();
        if (TextUtils.isEmpty(c19531e.m93726k())) {
            return;
        }
        C17710i.m86350c("ActionManager", "handleAction->" + c19531e.m93727l(), a.f98425f);
        C17712k.m86365g(new Runnable() { // from class: wj.a
            @Override // java.lang.Runnable
            public final void run() {
                C19720b.m94227a(c19531e, context);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final boolean m94229c(C19531e c19531e) {
        c19531e.getClass();
        return f98424b.get(c19531e.m93726k()) != null;
    }
}
