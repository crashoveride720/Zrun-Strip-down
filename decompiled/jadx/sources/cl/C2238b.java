package cl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.google.android.gms.ads.MobileAds;
import com.tencent.mmkv.MMKV;
import no.InterfaceC16556a;
import p467lq.C15836a;
import p515od.AbstractC16760m;
import p515od.C16746b;
import p515od.C16754g;
import p515od.C16761n;
import p577qd.AbstractC17654a;
import p739xn.C20221e0;
import td.InterfaceC18877b;
import td.InterfaceC18878c;

/* JADX INFO: renamed from: cl.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C2238b {

    /* JADX INFO: renamed from: a */
    public static final C2238b f9989a = new C2238b();

    /* JADX INFO: renamed from: b */
    public static AbstractC17654a f9990b;

    /* JADX INFO: renamed from: c */
    public static boolean f9991c;

    /* JADX INFO: renamed from: d */
    public static boolean f9992d;

    /* JADX INFO: renamed from: cl.b$a */
    public static final class a extends AbstractC17654a.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f9993a;

        public a(InterfaceC16556a<C20221e0> interfaceC16556a) {
            this.f9993a = interfaceC16556a;
        }

        @Override // p515od.AbstractC16752e
        /* JADX INFO: renamed from: a */
        public void mo9348a(C16761n c16761n) {
            c16761n.getClass();
            C15836a.f84054a.m80962q("AppOpenAdMgr").mo80954b("AppOpenAd 加载失败: ${error.message}", new Object[0]);
            C2238b.f9991c = false;
            C2238b.f9990b = null;
            InterfaceC16556a<C20221e0> interfaceC16556a = this.f9993a;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }

        @Override // p515od.AbstractC16752e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo9349b(AbstractC17654a abstractC17654a) {
            abstractC17654a.getClass();
            C15836a.f84054a.m80962q("AppOpenAdMgr").mo80953a("AppOpenAd 加载成功", new Object[0]);
            C2238b.f9990b = abstractC17654a;
            C2238b.f9991c = false;
            InterfaceC16556a<C20221e0> interfaceC16556a = this.f9993a;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: cl.b$b */
    public static final class b extends AbstractC16760m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f9994a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f9995b;

        public b(InterfaceC16556a<C20221e0> interfaceC16556a, boolean z10) {
            this.f9994a = interfaceC16556a;
            this.f9995b = z10;
        }

        @Override // p515od.AbstractC16760m
        /* JADX INFO: renamed from: b */
        public void mo9351b() {
            C15836a.f84054a.m80962q("AppOpenAdMgr").mo80953a("AppOpenAd 关闭", new Object[0]);
            C2238b.f9990b = null;
            C2238b.f9992d = false;
            C2238b.f9989a.m9345m();
            this.f9994a.invoke();
        }

        @Override // p515od.AbstractC16760m
        /* JADX INFO: renamed from: c */
        public void mo9352c(C16746b c16746b) {
            c16746b.getClass();
            C15836a.f84054a.m80962q("AppOpenAdMgr").mo80954b("AppOpenAd 展示失败: ${adError.message}", new Object[0]);
            C2238b.f9990b = null;
            C2238b.f9992d = false;
            this.f9994a.invoke();
        }

        @Override // p515od.AbstractC16760m
        /* JADX INFO: renamed from: e */
        public void mo9353e() {
            C15836a.f84054a.m80962q("AppOpenAdMgr").mo80953a("AppOpenAd 展示", new Object[0]);
            if (this.f9995b) {
                C2238b c2238b = C2238b.f9989a;
                c2238b.m9339g();
                c2238b.m9345m();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m9333a(InterfaceC18877b interfaceC18877b) {
        interfaceC18877b.getClass();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m9339g() {
        try {
            MMKV mmkvM63893j = MMKV.m63893j();
            mmkvM63893j.getClass();
            boolean zM63904c = mmkvM63893j.m63904c("app_open_first_show_pending", false);
            if (zM63904c) {
                mmkvM63893j.m63914q("app_open_first_show_pending", false);
            }
            return zM63904c;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m9340h() {
        try {
            long jM63906e = MMKV.m63893j().m63906e("app_open_last_show_ts", 0L);
            return jM63906e > 0 && System.currentTimeMillis() - jM63906e < 21600000;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9341i(Application application) {
        application.getClass();
        try {
            MobileAds.m45543a(application, new InterfaceC18878c() { // from class: cl.a
                @Override // td.InterfaceC18878c
                /* JADX INFO: renamed from: a */
                public final void mo9332a(InterfaceC18877b interfaceC18877b) {
                    C2238b.m9333a(interfaceC18877b);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m9342j() {
        return f9990b != null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9343k() {
        try {
            return MMKV.m63893j().m63904c("app_open_first_show_pending", false);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m9344l(Context context, String str, InterfaceC16556a<C20221e0> interfaceC16556a) {
        context.getClass();
        str.getClass();
        if (m9340h() && !m9343k()) {
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        } else if (f9991c || f9990b != null) {
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
        } else {
            f9991c = true;
            C16754g c16754gM83885k = new C16754g.a().m83885k();
            c16754gM83885k.getClass();
            AbstractC17654a.m86203b(context, str, c16754gM83885k, new a(interfaceC16556a));
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m9345m() {
        try {
            MMKV.m63893j().m63911n("app_open_last_show_ts", System.currentTimeMillis());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m9346n(boolean z10) {
        try {
            MMKV.m63893j().m63914q("app_open_first_show_pending", z10);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m9347o(Activity activity, InterfaceC16556a<C20221e0> interfaceC16556a) {
        activity.getClass();
        interfaceC16556a.getClass();
        boolean zM9343k = m9343k();
        if (m9340h() && !zM9343k) {
            interfaceC16556a.invoke();
            return;
        }
        if (f9992d) {
            interfaceC16556a.invoke();
            return;
        }
        AbstractC17654a abstractC17654a = f9990b;
        if (abstractC17654a == null) {
            interfaceC16556a.invoke();
            return;
        }
        abstractC17654a.mo50480c(new b(interfaceC16556a, zM9343k));
        f9992d = true;
        try {
            abstractC17654a.mo50481d(activity);
        } catch (Throwable unused) {
            f9992d = false;
            f9990b = null;
            interfaceC16556a.invoke();
        }
    }
}
