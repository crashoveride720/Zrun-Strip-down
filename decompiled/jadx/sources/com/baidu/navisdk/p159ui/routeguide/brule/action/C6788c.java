package com.baidu.navisdk.p159ui.routeguide.brule.action;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.asr.sceneguide.C4360a;
import com.baidu.navisdk.behavrules.action.InterfaceC4464b;
import com.baidu.navisdk.behavrules.data.C4483a;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.asr.instructions.C4979a;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6788c implements InterfaceC4464b<C4360a> {

    /* JADX INFO: renamed from: a */
    private String f32154a;

    /* JADX INFO: renamed from: b */
    private boolean f32155b = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.c$b */
    public class b extends AbstractC6919t.f {
        public b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: b */
        public void mo34275b() {
            C6788c.this.f32155b = false;
            C6788c.this.m34273d();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6919t.e
        /* JADX INFO: renamed from: c */
        public void mo34276c() {
            C6788c.this.f32155b = false;
            C6788c.this.m34273d();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.c$c */
    public class c extends C6920u.l {
        public c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C7411b.m39083r().mo21702a("3.c.p.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            C4338e.m19198E().m19241d();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C7411b.m39083r().mo21702a("3.c.p.3", "1");
            C6788c.this.m34269b();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.c$d */
    public class d extends AbstractC7421f<String, String> {
        public d(C6788c c6788c, String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C4338e.m19198E().m19241d();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.c$e */
    public class e implements C7289s0.b {
        public e() {
        }

        @Override // com.baidu.navisdk.util.common.C7289s0.b
        /* JADX INFO: renamed from: a */
        public void mo30773a(int i10, boolean z10, ArrayList<String> arrayList) {
            if (i10 == 2 && z10) {
                C6788c.this.m34271c();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private C6920u m34268b(C4360a c4360a) {
        return C6828x.m34987a().m35285f(133).m36311o(100).m36290e(10000).m36309n(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_92dp)).m36288d(JarUtils.getResources().getDrawable(C4662R.drawable.bnav_xd_wakeup_notification_icon)).m36309n(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_45dp)).m36277a("小度语音无法唤醒，需要打开吗?").m36305l(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp)).m36282b((CharSequence) "打开唤醒后，可说【小度小度】进行对话").m36317r(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_14dp)).m36303k(2).m36287c("授权并打开").m36283b("取消").m36276a(new c()).mo35843a((AbstractC6919t.e) new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m34271c() {
        C4979a.m22790a().m22791a(this.f32154a);
        TTSPlayerControl.playXDTTSText("小度语音唤醒已打开", 1);
        TipTool.toast("小度语音唤醒已打开");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m34273d() {
        C7418c.m39119a().mo18732a((AbstractC7421f) new d(this, "BNBRuleXDWakeUpActionProcessoruiFinish", null), new C7420e(2, 0));
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19393a(C4360a c4360a) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNBRuleXDWakeUpActionProcessor", "handleActin(), data = " + c4360a);
        }
        this.f32154a = c4360a.f21356b;
        C6920u c6920uM34268b = m34268b(c4360a);
        C7411b.m39083r().mo21702a("3.c.p.3", "0");
        c6920uM34268b.mo23955g();
        this.f32155b = true;
        if (!C4342i.m19273b() || C4342i.m19275c()) {
            TTSPlayerControl.playXDTTSText(c4360a.f21358d, 1);
            return;
        }
        c6920uM34268b.mo30386K();
        C4338e.m19198E().m19222a(new C4343a(c4360a.f21358d, new a(c4360a)));
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.c$a */
    public class a extends AbstractC4346d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4360a f32156c;

        public a(C4360a c4360a) {
            this.f32156c = c4360a;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
        /* JADX INFO: renamed from: a */
        public void mo19280a(String str, boolean z10) {
            super.mo19280a(str, z10);
            if (!z10) {
                C4338e.m19198E().m19241d();
                return;
            }
            C4979a.m22790a().m22791a(this.f32156c.f21356b);
            C4338e.m19198E().m19229a("小度语音唤醒已打开");
            TipTool.toast("小度语音唤醒已打开");
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            if (C6788c.this.f32155b) {
                C6823s.m34780f0().m34916f(133);
            }
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return interfaceC4353k.mo19328a("xd_wakeup_confirm");
        }
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo19394a(C4360a c4360a, List list) {
        return a2(c4360a, (List<InterfaceC4485c>) list);
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public List<String> mo19392a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("xd_wakeup_confirm");
        return arrayList;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public C4360a mo19391a(InterfaceC4501c interfaceC4501c) {
        return C4360a.m19386a(interfaceC4501c.mo19835i().m19765b(), interfaceC4501c.mo19835i().m19764a(), interfaceC4501c.mo19839m(), interfaceC4501c.mo19834h());
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public boolean a2(C4360a c4360a, List<InterfaceC4485c> list) {
        if (c4360a == null) {
            return false;
        }
        return c4360a.m19389a(new C4483a(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m34269b() {
        C4338e.m19198E().m19241d();
        if (C4342i.m19273b()) {
            m34271c();
        } else {
            C7289s0.m38274b().m38276a(2, new e());
        }
    }
}
