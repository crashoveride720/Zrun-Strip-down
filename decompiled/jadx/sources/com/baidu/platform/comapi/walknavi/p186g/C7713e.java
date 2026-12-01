package com.baidu.platform.comapi.walknavi.p186g;

import android.os.Handler;
import com.baidu.p055ar.npc.BaiduArView;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7713e {

    /* JADX INFO: renamed from: a */
    private static Handler f37406a = new Handler();

    /* JADX INFO: renamed from: b */
    private static final String f37407b = C7713e.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private C7714f f37408c;

    /* JADX INFO: renamed from: d */
    final Runnable f37409d;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.e$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7713e.this.f37408c.m41243a("\nlocal token = dfk7fghdsf7d33e\nlocal pod_name = \"turnAndGuide\"\n\nfunction run()\nlocal cfg = an.ActionPriorityConfig:new()\ncfg.forward_logic = 1\ncfg.backward_logic = 0\nlocal param = an.GpbAnimationParam:new()\nparam._speed = 1.0\nparam._repeat_count = 1\nparam._name = pod_name\nlocal id_play_pod = pod_node:play_gpb_animation(param, cfg)\nif id_play_pod == -1 then\nlocal mapData = an.MapData:new()\nmapData:put_string(\"action_type\", \"animation_failed\")\nmapData:put_string(\"token\", token)\nlua_handler:send_message_tosdk(mapData)\nreturn\nend\nlocal podFinishedHandlerId = lua_handler:register_handle(\"onTurnAndGuidePlayPodFinished\")\npod_node:set_action_completion_handler(id_play_pod, podFinishedHandlerId)\nend\nrun()\nfunction onTurnAndGuidePlayPodFinished(state, action_id)\n    local mapData = an.MapData:new()\n    mapData:put_string(\"action_id\", action_id)\n    mapData:put_string(\"action_type\", \"animation_end\")\n    mapData:put_string(\"action_name\", \"turnAndGuide\")\n    mapData:put_string(\"token\", token)\n    mapData:put_int(\"state\", state)\n    lua_handler:send_message_tosdk(mapData)\nend\n", "turnAndGuide");
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.e$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        static final C7713e f37411a = new C7713e(null);
    }

    private C7713e() {
        this.f37409d = new a();
        this.f37408c = new C7714f();
    }

    /* JADX INFO: renamed from: a */
    public void m41207a(C7714f.c cVar) {
        C7799a.m42019c(f37407b, "setNpcManagerStatusListener:" + cVar);
        this.f37408c.m41241a(cVar);
    }

    /* JADX INFO: renamed from: b */
    public void m41215b(String str, String str2) {
        Runnable runnable;
        Handler handler = f37406a;
        if (handler != null && (runnable = this.f37409d) != null) {
            handler.removeCallbacks(runnable);
        }
        this.f37408c.m41243a(str, str2);
        f37406a.postDelayed(this.f37409d, 30000L);
    }

    /* JADX INFO: renamed from: c */
    public boolean m41220c(String str) {
        return !m41203d().m41217b(m41203d().m41221d(str));
    }

    /* JADX INFO: renamed from: d */
    public String m41221d(String str) {
        return this.f37408c.m41248b(str);
    }

    /* JADX INFO: renamed from: e */
    public boolean m41223e() {
        return this.f37408c.m41254d();
    }

    /* JADX INFO: renamed from: f */
    public boolean m41224f() {
        return this.f37408c.m41255e();
    }

    /* JADX INFO: renamed from: g */
    public boolean m41225g() {
        return this.f37408c.m41256f();
    }

    /* JADX INFO: renamed from: h */
    public boolean m41226h() {
        return this.f37408c.m41257g();
    }

    /* JADX INFO: renamed from: i */
    public void m41227i() {
        if (this.f37408c.m41255e()) {
            this.f37408c.m41258h();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m41228j() {
        if (this.f37408c.m41255e()) {
            this.f37408c.m41259i();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m41229k() {
        if (this.f37408c.m41255e()) {
            this.f37408c.m41261k();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m41230l() {
        if (this.f37408c.m41255e()) {
            this.f37408c.m41260j();
        }
    }

    /* JADX INFO: renamed from: m */
    public void m41231m() {
        if (this.f37408c.m41255e()) {
            this.f37408c.m41262l();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m41232n() {
        this.f37408c.m41263m();
    }

    /* JADX INFO: renamed from: o */
    public void m41233o() {
        this.f37408c.m41250b(true);
        this.f37408c.m41238a(C7716h.m41272a(-90.0d), 0.0d, 0.0d, "mapNPC");
        this.f37408c.m41250b(false);
    }

    /* JADX INFO: renamed from: d */
    public static C7713e m41203d() {
        return b.f37411a;
    }

    /* JADX INFO: renamed from: e */
    public void m41222e(String str) {
        this.f37408c.m41252c(str);
    }

    public /* synthetic */ C7713e(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: c */
    public String m41218c() {
        return this.f37408c.m41251c();
    }

    /* JADX INFO: renamed from: c */
    public void m41219c(boolean z10) {
        this.f37408c.m41253c(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m41206a(InterfaceC7710b interfaceC7710b) {
        this.f37408c.m41240a(interfaceC7710b);
    }

    /* JADX INFO: renamed from: a */
    public void m41209a(String str, String str2) {
        Runnable runnable;
        Handler handler = f37406a;
        if (handler != null && (runnable = this.f37409d) != null) {
            handler.removeCallbacks(runnable);
        }
        this.f37408c.m41243a(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public void m41214b(String str, InterfaceC7711c interfaceC7711c) {
        this.f37408c.m41242a(str, interfaceC7711c);
    }

    /* JADX INFO: renamed from: b */
    public void m41216b(boolean z10) {
        this.f37408c.m41250b(z10);
    }

    /* JADX INFO: renamed from: b */
    public BaiduArView m41213b() {
        return this.f37408c.m41247b();
    }

    /* JADX INFO: renamed from: a */
    public boolean m41211a(String str) {
        return this.f37408c.m41245a(str);
    }

    /* JADX INFO: renamed from: b */
    public boolean m41217b(String str) {
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41210a(boolean z10) {
        this.f37408c.m41244a(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m41205a(double d10, double d11, double d12) {
        this.f37408c.m41238a(d10, d11, d12, "mapNPC");
    }

    /* JADX INFO: renamed from: a */
    public void m41208a(String str, InterfaceC7711c interfaceC7711c) {
        this.f37408c.m41249b(str, interfaceC7711c);
    }

    /* JADX INFO: renamed from: a */
    public void m41204a() {
        this.f37408c.m41237a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m41212a(String str, boolean z10) {
        return this.f37408c.m41246a(str, z10);
    }
}
