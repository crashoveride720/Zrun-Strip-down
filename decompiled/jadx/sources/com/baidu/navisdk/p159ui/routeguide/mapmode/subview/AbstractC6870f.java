package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.os.Message;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6870f extends AbstractC6874h {

    /* JADX INFO: renamed from: c */
    protected HandlerC7426a f32806c;

    /* JADX INFO: renamed from: d */
    private boolean f32807d = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.f$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            if (message.what != 1000) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMArriveRemindBaseCard - DestRemind", "receive MSG_TYPE_AUTO_HIDE_CARD");
            }
            AbstractC6870f.this.f32807d = false;
            AbstractC6870f.this.mo35628n();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
        mo35630p();
        HandlerC7426a handlerC7426a = this.f32806c;
        if (handlerC7426a != null) {
            handlerC7426a.removeCallbacksAndMessages(null);
            this.f32806c = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        if (this.f32806c == null) {
            this.f32806c = new a("RGMMArriveRemindBaseCard");
        }
        if (mo35631q() && !this.f32807d) {
            m35629o();
        }
        C4338e.m19198E().m19219a(m35627m());
    }

    /* JADX INFO: renamed from: l */
    public int mo35626l() {
        return 20000;
    }

    /* JADX INFO: renamed from: m */
    public int m35627m() {
        return 1;
    }

    /* JADX INFO: renamed from: n */
    public void mo35628n() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMArriveRemindBaseCard - DestRemind", "onAutoHideCard!");
        }
        C6815k.m34664g().m34669b(this.f32821a);
    }

    /* JADX INFO: renamed from: o */
    public void m35629o() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMArriveRemindBaseCard - DestRemind", "startCounting!");
        }
        HandlerC7426a handlerC7426a = this.f32806c;
        if (handlerC7426a != null) {
            handlerC7426a.removeMessages(1000);
            this.f32806c.sendEmptyMessageDelayed(1000, mo35626l());
            this.f32807d = true;
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo35630p() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMArriveRemindBaseCard - DestRemind", "stopAutoHideTimer!");
        }
        HandlerC7426a handlerC7426a = this.f32806c;
        if (handlerC7426a != null) {
            handlerC7426a.removeMessages(1000);
            this.f32807d = false;
        }
    }

    /* JADX INFO: renamed from: q */
    public abstract boolean mo35631q();
}
