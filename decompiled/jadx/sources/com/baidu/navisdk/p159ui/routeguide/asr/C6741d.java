package com.baidu.navisdk.p159ui.routeguide.asr;

import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4346d;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.instruction.EnumC6746e;
import com.baidu.navisdk.p159ui.routeguide.model.C6954y;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.listener.C7354a;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.d */
/* JADX INFO: loaded from: classes3.dex */
public class C6741d {

    /* JADX INFO: renamed from: f */
    private static C6741d f31919f;

    /* JADX INFO: renamed from: a */
    private C4338e f31920a;

    /* JADX INFO: renamed from: b */
    c f31921b = c.NORMAL;

    /* JADX INFO: renamed from: c */
    private final HandlerC7426a f31922c = new a("behavRules");

    /* JADX INFO: renamed from: d */
    private final SparseArray<Boolean> f31923d = new SparseArray<>();

    /* JADX INFO: renamed from: e */
    private final SparseArray<Boolean> f31924e = new SparseArray<>();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.d$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.arg1;
            if (message.what == 5556) {
                if (i10 == 1 || i10 == 3) {
                    C6741d.this.m33920a(true);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    C6741d.this.m33920a(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.d$c */
    public enum c {
        NORMAL,
        AID
    }

    private C6741d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m33914d(boolean z10) {
        if (!C6954y.m36851z().f33846a) {
            EnumC7268i.ASR.m38122e("XDVoice", "route recommend view has hide");
            return;
        }
        if (z10) {
            C7411b.m39083r().m39087a("3.c.b", "aj", "1", null);
            C6784b.m34169g0().m34201a(3, true);
            return;
        }
        C7411b.m39083r().m39087a("3.c.b", "aj", "0", null);
        m33933i();
        if (C6954y.m36851z().f33846a) {
            C6784b.m34169g0().m34201a(4, true);
        }
    }

    /* JADX INFO: renamed from: k */
    public static C6741d m33915k() {
        if (f31919f == null) {
            synchronized (C6741d.class) {
                try {
                    if (f31919f == null) {
                        f31919f = new C6741d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f31919f;
    }

    /* JADX INFO: renamed from: a */
    public void m33919a(String str, int i10) {
        String str2;
        EnumC7268i.ASR.m38122e("XDVoice", "askRouteRecommend() - tips: " + str);
        if (i10 == 6) {
            str2 = "personalize_route";
        } else if (i10 == 1) {
            str = str + "，需要切换吗？";
            str2 = "avoid_congestion";
        } else if (i10 == 2) {
            str = str + "，需要切换吗？";
            str2 = "route_recommend";
        } else {
            str = str + "，需要切换吗？";
            str2 = "route_recommend_passively";
        }
        boolean zM36886w = C6954y.m36851z().m36886w();
        if (this.f31920a != null) {
            C4338e.m19198E().m19222a(new C4343a(str, new b("1319", str2), zM36886w));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m33923b(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        enumC7268i.m38122e("XDVoice", "setWakeupEnable key: " + i10 + " enable:" + z10);
        C4342i.m19276d();
        if (this.f31924e.get(i10) != null) {
            enumC7268i.m38122e("XDVoice", "setWakeupEnable controllEnable enable" + this.f31924e.get(i10));
            z10 = this.f31924e.get(i10).booleanValue();
        }
        this.f31923d.put(i10, Boolean.valueOf(z10));
        if (z10) {
            for (int i11 = 0; i11 < this.f31923d.size(); i11++) {
                int iKeyAt = this.f31923d.keyAt(i11);
                Boolean bool = this.f31923d.get(iKeyAt);
                EnumC7268i enumC7268i2 = EnumC7268i.ASR;
                enumC7268i2.m38122e("XDVoice", "key:" + iKeyAt + " result:" + bool);
                if (bool == null) {
                    enumC7268i2.m38122e("XDVoice", "setwake error, return");
                    return;
                } else {
                    if (!bool.booleanValue()) {
                        enumC7268i2.m38122e("XDVoice", "has disable result, return");
                        return;
                    }
                }
            }
        }
        EnumC7268i.ASR.m38122e("XDVoice", "setWakeupEnable > " + z10);
        C4338e c4338e = this.f31920a;
        if (c4338e != null) {
            c4338e.m19240c(z10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m33926c(boolean z10) {
        C4338e c4338e = this.f31920a;
        if (c4338e == null || !c4338e.m19259t()) {
            return;
        }
        if (z10 || m33927c()) {
            TTSPlayerControl.stopVoiceTTSOutput();
            this.f31920a.m19241d();
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m33929e() {
        C4338e c4338e = this.f31920a;
        if (c4338e != null) {
            return c4338e.m19258s();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m33930f() {
        C4338e c4338e = this.f31920a;
        if (c4338e != null) {
            return c4338e.m19259t();
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m33931g() {
        this.f31920a = null;
        this.f31923d.clear();
        this.f31924e.clear();
        if (C4820j.m21710e()) {
            C7354a.m38626b(this.f31922c);
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m33932h() {
        if (this.f31920a == null) {
            return false;
        }
        m33923b(3, true);
        return true;
    }

    /* JADX INFO: renamed from: i */
    public void m33933i() {
        m33926c(true);
    }

    /* JADX INFO: renamed from: j */
    public boolean m33934j() {
        C4338e c4338e = this.f31920a;
        if (c4338e != null) {
            return c4338e.m19262w();
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m33927c() {
        return this.f31921b == c.NORMAL;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.d$b */
    public class b extends AbstractC4346d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f31926c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f31927d;

        public b(String str, String str2) {
            this.f31926c = str;
            this.f31927d = str2;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4346d
        /* JADX INFO: renamed from: a */
        public void mo19280a(String str, boolean z10) {
            super.mo19280a(str, z10);
            if (TextUtils.equals(str, "personalize_route")) {
                if (z10) {
                    EnumC6746e.INSTANCE.m33960a(true);
                } else {
                    C7411b.m39083r().m39087a("3.c.j.7.5", EnumC6746e.INSTANCE.m33957a(), "3", null);
                }
            }
            C6741d.this.m33914d(z10);
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19311a(C4675a c4675a) {
            super.mo19311a(c4675a);
            c4675a.f22333l = C4675a.a.m21136a(c4675a.f22333l, this.f31926c);
            c4675a.f22332k = false;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            if (C6954y.m36851z().f33846a) {
                C6784b.m34169g0().m34201a(enumC4341h == EnumC4341h.NEW_ORDER ? 5 : 2, true);
            }
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return interfaceC4353k.mo19328a(this.f31927d);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m33928d() {
        return m33930f() && m33927c();
    }

    /* JADX INFO: renamed from: a */
    public void m33917a(C4338e c4338e) {
        this.f31920a = c4338e;
        this.f31923d.clear();
        this.f31924e.clear();
        if (C4820j.m21710e()) {
            C7354a.m38622a(this.f31922c);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33920a(boolean z10) {
        EnumC7268i.ASR.m38122e("XDVoice", "setPhoneIn > " + z10);
        m33923b(6, z10 ^ true);
    }

    /* JADX INFO: renamed from: a */
    public void m33916a(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.TTS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("XDVoice", "setControllEnable(), key = " + i10 + " enable = " + z10);
        }
        this.f31924e.put(i10, Boolean.valueOf(z10));
        m33923b(i10, z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m33922a(int i10) {
        if (this.f31923d.get(i10) == null) {
            return true;
        }
        return this.f31923d.get(i10).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public boolean m33921a() {
        EnumC7268i.ASR.m38122e("XDVoice", "closeWakeupTemporary mManager is " + this.f31920a);
        if (this.f31920a == null) {
            return false;
        }
        m33923b(3, false);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m33918a(c cVar) {
        this.f31921b = cVar;
    }

    /* JADX INFO: renamed from: b */
    public void m33924b(boolean z10) {
        m33923b(2, z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m33925b() {
        return this.f31921b == c.AID;
    }
}
