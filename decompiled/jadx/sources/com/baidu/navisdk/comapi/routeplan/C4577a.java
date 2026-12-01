package com.baidu.navisdk.comapi.routeplan;

import android.util.LruCache;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4577a {

    /* JADX INFO: renamed from: b */
    public static final a f21849b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final C4577a f21850c = b.f21852a.m20386a();

    /* JADX INFO: renamed from: a */
    private final LruCache<String, String> f21851a;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f21852a = new b();

        /* JADX INFO: renamed from: b */
        private static final C4577a f21853b = new C4577a(null);

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public final C4577a m20386a() {
            return f21853b;
        }
    }

    private C4577a() {
        this.f21851a = new LruCache<>(20);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m20383a(RoutePlanNode routePlanNode) {
        String str;
        return (routePlanNode == null || (str = routePlanNode.mUID) == null || str.length() == 0 || this.f21851a.get(routePlanNode.mUID) == null) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final void m20384b(RoutePlanNode routePlanNode) {
        String str;
        if (routePlanNode == null || routePlanNode.mIconType <= 0 || (str = routePlanNode.mUID) == null || str.length() == 0) {
            return;
        }
        LruCache<String, String> lruCache = this.f21851a;
        String str2 = routePlanNode.mUID;
        String str3 = routePlanNode.mName;
        if (str3 == null) {
            str3 = "";
        }
        lruCache.put(str2, str3);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4577a m20385a() {
            return C4577a.f21850c;
        }

        private a() {
        }
    }

    public /* synthetic */ C4577a(C15509j c15509j) {
        this();
    }
}
