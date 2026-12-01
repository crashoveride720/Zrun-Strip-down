package com.baidu.navisdk.module.asr.busi;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.module.asr.C4977g;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.p159ui.search.EnumC7070c;
import com.baidu.navisdk.p159ui.search.InterfaceC7069b;
import com.baidu.navisdk.p159ui.search.model.C7071a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4968b implements InterfaceC4972f {

    /* JADX INFO: renamed from: a */
    protected C4338e f23817a;

    /* JADX INFO: renamed from: b */
    protected String f23818b;

    /* JADX INFO: renamed from: c */
    protected List<C7071a> f23819c;

    /* JADX INFO: renamed from: d */
    protected boolean f23820d = false;

    /* JADX INFO: renamed from: e */
    protected int f23821e = -1;

    /* JADX INFO: renamed from: f */
    private int f23822f;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4866b f23823a;

        /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.b$a$a, reason: collision with other inner class name */
        public class RunnableC21517a implements Runnable {
            public RunnableC21517a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                AbstractC4968b abstractC4968b = AbstractC4968b.this;
                String str = abstractC4968b.f23818b;
                C4866b c4866b = aVar.f23823a;
                abstractC4968b.m22751a(str, c4866b.f22975a, c4866b.f22979c);
            }
        }

        public a(C4866b c4866b) {
            this.f23823a = c4866b;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4968b.this.f23822f = C4969c.m22764a();
            C4978h.m22788b("XDVoice", new RunnableC21517a());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.b$b */
    public class b implements InterfaceC7069b {
        public b(AbstractC4968b abstractC4968b) {
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo22748a(int i10);

    @Override // com.baidu.navisdk.module.asr.busi.InterfaceC4972f
    /* JADX INFO: renamed from: a */
    public void mo22749a(C4866b c4866b, C4338e c4338e) {
        this.f23820d = true;
        String str = c4866b.f23017v;
        this.f23818b = str;
        if (c4338e == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f23817a = c4338e;
        if (!C4977g.m22784a()) {
            C4978h.m22786a("XDVoice", new a(c4866b));
            return;
        }
        this.f23817a.m19236b(C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_off_line_not_use)));
        mo22761g();
    }

    @Override // com.baidu.navisdk.module.asr.busi.InterfaceC4972f
    /* JADX INFO: renamed from: b */
    public void mo22752b() {
        this.f23820d = false;
        this.f23817a.m19236b(C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nav_voice_eta_query_search_error)));
        mo22762h();
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo22753b(int i10);

    @Override // com.baidu.navisdk.module.asr.busi.InterfaceC4972f
    /* JADX INFO: renamed from: c */
    public void mo22755c() {
        this.f23820d = false;
        C4338e c4338e = this.f23817a;
        if (c4338e == null) {
            return;
        }
        c4338e.m19241d();
        if (TextUtils.isEmpty(this.f23818b)) {
            EnumC7268i.ASR.m38122e("XDVoice", "addSuccessResponse() mKeyWord is null");
            return;
        }
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(4, 2, bundle);
        TTSPlayerControl.playXDTTSText(JarUtils.getResources().getString(C4662R.string.asr_rg_route_search_success, this.f23818b, bundle.getString("usWayRoadName")), 1);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo22756c(int i10);

    /* JADX INFO: renamed from: d */
    public void m22757d(int i10) {
        if (i10 < 0 || i10 > this.f23819c.size()) {
            mo22752b();
        } else {
            this.f23821e = i10;
            mo22753b(i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m22759e() {
        EnumC7268i.ASR.m38122e("XDVoice", "exit()");
        this.f23820d = false;
        mo22760f();
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo22760f();

    /* JADX INFO: renamed from: g */
    public abstract void mo22761g();

    /* JADX INFO: renamed from: h */
    public abstract void mo22762h();

    /* JADX INFO: renamed from: i */
    public void m22763i() {
        int i10 = this.f23821e;
        EnumC7268i.ASR.m38122e("XDVoice", "queryNeedVia() , index is " + i10);
        if (i10 < 0 || i10 >= this.f23819c.size()) {
            return;
        }
        C7071a c7071a = this.f23819c.get(i10);
        Bundle bundle = new Bundle();
        bundle.putDouble("PoiX", ((double) c7071a.f34461l.getLongitudeE6()) / 100000.0d);
        bundle.putDouble("PoiY", ((double) c7071a.f34461l.getLatitudeE6()) / 100000.0d);
        mo22756c(BNRouteGuider.getInstance().calcOtherRoute("", 1, 38, 4, 2, c7071a.f34451b, bundle));
    }

    @Override // com.baidu.navisdk.module.asr.busi.InterfaceC4972f
    /* JADX INFO: renamed from: d */
    public boolean mo22758d() {
        return this.f23820d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.b$c */
    public class c extends AbstractC4346d {
        public c() {
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
        /* JADX INFO: renamed from: a */
        public void mo19280a(String str, boolean z10) {
            super.mo19280a(str, z10);
            AbstractC4968b abstractC4968b = AbstractC4968b.this;
            if (z10) {
                abstractC4968b.mo22748a(abstractC4968b.f23821e);
            } else {
                abstractC4968b.f23817a.m19236b(C4980b.m22799b("将继续当前导航"));
            }
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            AbstractC4968b.this.m22759e();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return interfaceC4353k.mo19328a("eta_query");
        }
    }

    @Override // com.baidu.navisdk.module.asr.busi.InterfaceC4972f
    /* JADX INFO: renamed from: b */
    public void mo22754b(String str) {
        EnumC7268i.ASR.m38122e("XDVoice", "noNeedViaPoint()");
        this.f23817a.m19236b(C4980b.m22799b(str));
        m22759e();
    }

    /* JADX INFO: renamed from: a */
    public void m22751a(String str, String str2, String str3) {
        EnumC7070c.INSTANCE.mo37752a(str, str2, str3, this.f23822f, new b(this));
    }

    @Override // com.baidu.navisdk.module.asr.busi.InterfaceC4972f
    /* JADX INFO: renamed from: a */
    public void mo22750a(String str) {
        EnumC7268i.ASR.m38122e("XDVoice", "needViaPoint() ");
        C4338e.m19198E().m19222a(new C4343a(str, new c()));
    }
}
