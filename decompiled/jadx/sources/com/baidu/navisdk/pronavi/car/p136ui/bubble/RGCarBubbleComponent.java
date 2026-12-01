package com.baidu.navisdk.pronavi.car.p136ui.bubble;

import android.os.Bundle;
import android.widget.FrameLayout;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.bubble.C6649a;
import com.baidu.navisdk.p159ui.bubble.C6650b;
import com.baidu.navisdk.p159ui.bubble.InterfaceC6653e;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bubble.RGBubbleBaseComponent;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class RGCarBubbleComponent extends RGBubbleBaseComponent<C5978b> {

    /* JADX INFO: renamed from: t */
    private boolean f26490t;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.car.ui.bubble.RGCarBubbleComponent$a */
    public class C5431a implements InterfaceC6653e {
        public C5431a() {
        }

        @Override // com.baidu.navisdk.p159ui.bubble.InterfaceC6653e
        /* JADX INFO: renamed from: a */
        public boolean mo26219a() {
            return true;
        }

        @Override // com.baidu.navisdk.p159ui.bubble.InterfaceC6653e
        /* JADX INFO: renamed from: b */
        public void mo26220b(C6650b c6650b) {
            RGCarBubbleComponent.this.f26490t = true;
            BNCommSettingManager.getInstance().putRGSettingBubbleShowTimes(BNCommSettingManager.getInstance().getRGSettingBubbleShowTimes() + 1);
        }

        @Override // com.baidu.navisdk.p159ui.bubble.InterfaceC6653e
        /* JADX INFO: renamed from: a */
        public void mo26218a(C6650b c6650b) {
        }
    }

    public RGCarBubbleComponent(C5978b c5978b) {
        super(c5978b);
    }

    /* JADX INFO: renamed from: M */
    private C6650b m26214M() {
        C6650b c6650b = new C6650b();
        c6650b.m33456d(2);
        c6650b.m33452b(0);
        c6650b.m33454c(100);
        c6650b.m33450a(JarUtils.getResources().getString(C4662R.string.nsdk_rg_setting_bubble_tips));
        c6650b.m33446a(5000);
        C6650b.a aVar = new C6650b.a(c6650b);
        aVar.m33467b(0);
        c6650b.m33448a(aVar);
        c6650b.m33449a(new C5431a());
        return c6650b;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bubble.RGBubbleBaseComponent, com.baidu.navisdk.pronavi.state.RGUiStateModule
    /* JADX INFO: renamed from: c */
    public void mo26216c(String str, String str2, Bundle bundle) {
        super.mo26216c(str, str2, bundle);
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bubble.RGBubbleBaseComponent
    /* JADX INFO: renamed from: g */
    public void mo26217g(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showBubble: " + i10);
        }
        C6649a c6649a = this.f28213s;
        if (c6649a == null || !c6649a.m33438a(i10)) {
            m29125L();
            C6649a.a aVar = new C6649a.a(((C5978b) this.f22320i).mo20774a(), (FrameLayout) this.f34646k);
            if (i10 == 1) {
                aVar.m33440a(m29124K());
            } else if (i10 != 2) {
                aVar = null;
            } else {
                aVar.m33440a(m26214M());
            }
            if (aVar != null) {
                this.f28213s = aVar.m33442b();
            }
        }
    }
}
