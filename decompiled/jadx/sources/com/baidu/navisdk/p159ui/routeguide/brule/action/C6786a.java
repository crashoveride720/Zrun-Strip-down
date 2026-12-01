package com.baidu.navisdk.p159ui.routeguide.brule.action;

import android.text.TextUtils;
import com.baidu.navisdk.asr.C4342i;
import com.baidu.navisdk.asr.sceneguide.C4360a;
import com.baidu.navisdk.behavrules.action.InterfaceC4464b;
import com.baidu.navisdk.behavrules.data.C4483a;
import com.baidu.navisdk.behavrules.data.C4484b;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.model.asr.C4867c;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p765yn.C20802q;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6786a implements InterfaceC4464b<C4360a> {
    static {
        new a(null);
    }

    public C6786a() {
        new b();
    }

    /* JADX INFO: renamed from: b */
    private final void m34260b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m34261c() {
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public boolean a2(C4360a c4360a, List<InterfaceC4485c> list) {
        if (c4360a == null) {
            return false;
        }
        try {
            return c4360a.m19389a(new C4483a(list));
        } catch (C4484b e10) {
            EnumC7268i enumC7268i = EnumC7268i.BRULE;
            if (!enumC7268i.m38120d()) {
                return false;
            }
            enumC7268i.m38122e("behavRulesBNAsrSceneAction", "parseData(), e = " + e10);
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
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
        return C20802q.m97718e("play_tts");
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19393a(C4360a c4360a) {
        C4867c c4867c;
        String str = null;
        C4866b c4866bM19388a = c4360a != null ? c4360a.m19388a() : null;
        if (c4866bM19388a != null && (c4867c = c4866bM19388a.f22941C0) != null) {
            str = c4867c.f23032a;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean zM34259a = m34259a(str);
        m34260b();
        TTSPlayerControl.playXDTTSTextForResult(str, 1, zM34259a ? "ASRDisable-" : "");
    }

    /* JADX INFO: renamed from: a */
    private final boolean m34259a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.getClass();
        String string = JarUtils.getResources().getString(C4662R.string.nav_voice_disable_keyword);
        string.getClass();
        return C19614g0.m93895a0(str, string, false, 2, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public C4360a mo19391a(InterfaceC4501c interfaceC4501c) {
        interfaceC4501c.getClass();
        C4360a c4360aM19386a = C4360a.m19386a(interfaceC4501c.mo19835i().m19765b(), interfaceC4501c.mo19835i().m19764a(), interfaceC4501c.mo19839m(), interfaceC4501c.mo19834h());
        c4360aM19386a.getClass();
        return c4360aM19386a;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.a$b */
    public static final class b extends TTSPlayerControl.C4618g {

        /* JADX INFO: renamed from: a */
        private boolean f32151a;

        /* JADX INFO: renamed from: b */
        private int f32152b;

        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m34262a(b bVar, String str, C6786a c6786a) {
            bVar.getClass();
            str.getClass();
            c6786a.getClass();
            EnumC7268i.ASR.m38122e("behavRulesBNBRuleTTSAction", "onPlayEnd() isDisableByTTS = " + bVar.f32151a + " speechid =" + str);
            if (bVar.f32151a) {
                bVar.f32151a = false;
                c6786a.m34261c();
                C6741d.m33915k().m33923b(4, true);
            }
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(final String str) {
            str.getClass();
            if (this.f32152b > 2) {
                C6786a.this.m34261c();
            }
            final C6786a c6786a = C6786a.this;
            C4342i.m19271a(new Runnable() { // from class: com.baidu.navisdk.ui.routeguide.brule.action.d
                @Override // java.lang.Runnable
                public final void run() {
                    C6786a.b.m34262a(this.f32161a, str, c6786a);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m34263a(String str, b bVar) {
            str.getClass();
            bVar.getClass();
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("behavRulesBNBRuleTTSAction", "onPlayStart() speechId = " + str);
            }
            if (C19606c0.m93828U(str, "ASRDisable-", false, 2, null)) {
                bVar.f32151a = true;
                C6741d.m33915k().m33923b(4, false);
            }
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(final String str) {
            str.getClass();
            this.f32152b++;
            C4342i.m19271a(new Runnable() { // from class: com.baidu.navisdk.ui.routeguide.brule.action.e
                @Override // java.lang.Runnable
                public final void run() {
                    C6786a.b.m34263a(str, this);
                }
            });
        }
    }
}
