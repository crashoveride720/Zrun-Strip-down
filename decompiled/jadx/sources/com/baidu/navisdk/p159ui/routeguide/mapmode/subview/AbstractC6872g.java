package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.os.Message;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.g */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6872g extends AbstractC6874h {

    /* JADX INFO: renamed from: c */
    protected HandlerC7426a f32813c;

    /* JADX INFO: renamed from: d */
    private boolean f32814d = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.g$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message.what == 1000) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGMMBaseAutoHideCardView", "onMessage: receive MSG_TYPE_AUTO_HIDE_CARD");
                }
                AbstractC6872g.this.f32814d = false;
                AbstractC6872g.this.m35642p();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m35642p() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMBaseAutoHideCardView", "onAutoHideCard!");
        }
        C6815k.m34664g().m34669b(this.f32821a);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
        if (this.f32813c != null) {
            m35646o();
            this.f32813c.removeCallbacksAndMessages(null);
            this.f32813c = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        if (this.f32813c == null) {
            this.f32813c = new a("RGMMBaseAutoHideCardView");
        }
        if (this.f32814d) {
            return;
        }
        m35645n();
    }

    /* JADX INFO: renamed from: l */
    public int mo35643l() {
        return 10000;
    }

    /* JADX INFO: renamed from: m */
    public void m35644m() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMBaseAutoHideCardView", "restartAutoHide!");
        }
        m35645n();
    }

    /* JADX INFO: renamed from: n */
    public void m35645n() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMBaseAutoHideCardView", "startAutoHide!");
        }
        HandlerC7426a handlerC7426a = this.f32813c;
        if (handlerC7426a != null) {
            handlerC7426a.removeMessages(1000);
            this.f32814d = true;
            this.f32813c.sendEmptyMessageDelayed(1000, mo35643l());
        }
    }

    /* JADX INFO: renamed from: o */
    public void m35646o() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMBaseAutoHideCardView", "stopAutoHide!");
        }
        HandlerC7426a handlerC7426a = this.f32813c;
        if (handlerC7426a != null) {
            handlerC7426a.removeMessages(1000);
            this.f32814d = false;
        }
    }
}
