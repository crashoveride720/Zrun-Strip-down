package com.baidu.navisdk.pronavi.talos;

import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.talos.playground.container.BMTalosRootContainer;
import com.umeng.analytics.pro.C11791bd;
import java.util.HashMap;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.talos.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5959d implements BMTalosRootContainer.OnEventListener {

    /* JADX INFO: renamed from: a */
    private final HashMap<String, BMTalosRootContainer.OnEventListener> f28168a;

    public C5959d(String str, C5978b c5978b) {
        str.getClass();
        c5978b.getClass();
        this.f28168a = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m29031a() {
        BMTalosRootContainer.OnEventListener onEventListener = this.f28168a.get("map");
        if (onEventListener != null) {
            ((C5961f) onEventListener).m29038a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29032b() {
        BMTalosRootContainer.OnEventListener onEventListener = this.f28168a.get("idss");
        if (onEventListener != null) {
            ((C5965j) onEventListener).m29041a();
        }
        BMTalosRootContainer.OnEventListener onEventListener2 = this.f28168a.get("map");
        if (onEventListener2 != null) {
            ((C5961f) onEventListener2).m29039b();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29033c() {
        BMTalosRootContainer.OnEventListener onEventListener = this.f28168a.get("idss");
        if (onEventListener != null) {
            ((C5965j) onEventListener).m29042b();
        }
        BMTalosRootContainer.OnEventListener onEventListener2 = this.f28168a.get("map");
        if (onEventListener2 != null) {
            ((C5961f) onEventListener2).m29040c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m29030a(String str, BMTalosRootContainer.OnEventListener onEventListener) {
        this.f28168a.put(str, onEventListener);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.talos.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f28169a;

        /* JADX INFO: renamed from: b */
        private C5978b f28170b;

        /* JADX INFO: renamed from: c */
        private InterfaceC5957b f28171c;

        /* JADX INFO: renamed from: a */
        public final C5959d m29037a() {
            String str = this.f28169a;
            C5978b c5978b = null;
            if (str == null) {
                C15526s.m79949m("interfaceName");
                str = null;
            }
            C5978b c5978b2 = this.f28170b;
            if (c5978b2 == null) {
                C15526s.m79949m("uiContext");
                c5978b2 = null;
            }
            C5959d c5959d = new C5959d(str, c5978b2);
            C5978b c5978b3 = this.f28170b;
            if (c5978b3 == null) {
                C15526s.m79949m("uiContext");
                c5978b3 = null;
            }
            c5959d.m29030a("com", new C5958c(c5978b3));
            C5978b c5978b4 = this.f28170b;
            if (c5978b4 == null) {
                C15526s.m79949m("uiContext");
                c5978b4 = null;
            }
            c5959d.m29030a("rgcs", new C5956a(c5978b4));
            C5978b c5978b5 = this.f28170b;
            if (c5978b5 == null) {
                C15526s.m79949m("uiContext");
                c5978b5 = null;
            }
            c5959d.m29030a(C11791bd.f66937j, new C5964i(c5978b5));
            C5978b c5978b6 = this.f28170b;
            if (c5978b6 == null) {
                C15526s.m79949m("uiContext");
                c5978b6 = null;
            }
            C5965j c5965j = new C5965j(c5978b6, this.f28171c);
            c5959d.m29030a("idss", c5965j);
            c5959d.m29030a("yuanfang", c5965j);
            C5978b c5978b7 = this.f28170b;
            if (c5978b7 == null) {
                C15526s.m79949m("uiContext");
                c5978b7 = null;
            }
            c5959d.m29030a("map", new C5960e(c5978b7));
            C5978b c5978b8 = this.f28170b;
            if (c5978b8 == null) {
                C15526s.m79949m("uiContext");
                c5978b8 = null;
            }
            c5959d.m29030a("rgsa", new C5963h(c5978b8));
            C5978b c5978b9 = this.f28170b;
            if (c5978b9 == null) {
                C15526s.m79949m("uiContext");
                c5978b9 = null;
            }
            c5959d.m29030a("rgps", new C5962g(c5978b9));
            C5978b c5978b10 = this.f28170b;
            if (c5978b10 == null) {
                C15526s.m79949m("uiContext");
            } else {
                c5978b = c5978b10;
            }
            c5959d.m29030a("map", new C5961f(c5978b, this.f28171c));
            return c5959d;
        }

        /* JADX INFO: renamed from: a */
        public final a m29035a(C5978b c5978b) {
            c5978b.getClass();
            this.f28170b = c5978b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m29034a(InterfaceC5957b interfaceC5957b) {
            interfaceC5957b.getClass();
            this.f28171c = interfaceC5957b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m29036a(String str) {
            str.getClass();
            this.f28169a = str;
            return this;
        }
    }
}
