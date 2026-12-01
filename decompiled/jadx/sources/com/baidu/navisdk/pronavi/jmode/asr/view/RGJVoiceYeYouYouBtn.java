package com.baidu.navisdk.pronavi.jmode.asr.view;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.baidu.navisdk.comapi.tts.C4623e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.target.ImageLoaderGifTarget;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5483x;
import com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.baidu.location.BaiduLocationProvider;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGJVoiceYeYouYouBtn extends RelativeLayout implements InterfaceC5686b {

    /* JADX INFO: renamed from: a */
    private ImageView f27433a;

    /* JADX INFO: renamed from: b */
    private boolean f27434b;

    /* JADX INFO: renamed from: c */
    private long f27435c;

    /* JADX INFO: renamed from: d */
    private boolean f27436d;

    /* JADX INFO: renamed from: e */
    private boolean f27437e;

    static {
        new C5687a(null);
    }

    public RGJVoiceYeYouYouBtn(Context context) {
        super(context);
        this.f27436d = true;
        this.f27437e = true;
        m27722b();
    }

    /* JADX INFO: renamed from: a */
    private final void m27720a(boolean z10, boolean z11, int i10) {
        String strM20748a;
        if (z10) {
            strM20748a = z11 ? null : C4623e.f22099f.m20753a().m20748a("gif_wakeup_dark");
            if (TextUtils.isEmpty(strM20748a)) {
                strM20748a = C4623e.f22099f.m20753a().m20748a("gif_wakeup");
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGJVoiceYeYouYouBtn", "loadGif true:" + strM20748a);
            }
            if (TextUtils.isEmpty(strM20748a)) {
                m27719a(true, z11);
                return;
            } else if (i10 > 0) {
                ImageLoader.with(getContext()).load(strM20748a).error(C4662R.drawable.bnav_ic_j_xd_wakeup).into(new ImageLoaderGifTarget(this.f27433a, i10));
                return;
            } else {
                ImageLoader.with(getContext()).load(strM20748a).asBitmap().error(C4662R.drawable.bnav_ic_j_xd_wakeup).into(this.f27433a);
                return;
            }
        }
        strM20748a = z11 ? null : C4623e.f22099f.m20753a().m20748a("gif_unwakeup_dark");
        if (TextUtils.isEmpty(strM20748a)) {
            strM20748a = C4623e.f22099f.m20753a().m20748a("gif_unwakeup");
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGJVoiceYeYouYouBtn", "loadGif false:" + strM20748a);
        }
        if (TextUtils.isEmpty(strM20748a)) {
            m27719a(false, z11);
        } else if (i10 > 0) {
            ImageLoader.with(getContext()).load(strM20748a).error(C4662R.drawable.bnav_ic_j_xd_unwakeup).into(new ImageLoaderGifTarget(this.f27433a, i10));
        } else {
            ImageLoader.with(getContext()).load(strM20748a).asBitmap().error(C4662R.drawable.bnav_ic_j_xd_unwakeup).into(this.f27433a);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m27722b() {
        C7080b.m37782a(getContext(), C4662R.layout.bnav_voice_btn_yeyouyou, this);
        this.f27433a = (ImageView) findViewById(C4662R.id.icon);
        this.f27436d = C7080b.m37800b();
    }

    /* JADX INFO: renamed from: c */
    private final boolean m27723c() {
        return this.f27435c > 1 && SystemClock.elapsedRealtime() - this.f27435c > BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS;
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    public View getView() {
        return this;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.asr.view.RGJVoiceYeYouYouBtn$a */
    public static final class C5687a {
        public /* synthetic */ C5687a(C15509j c15509j) {
            this();
        }

        private C5687a() {
        }
    }

    public RGJVoiceYeYouYouBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27436d = true;
        this.f27437e = true;
        m27722b();
    }

    public RGJVoiceYeYouYouBtn(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27436d = true;
        this.f27437e = true;
        m27722b();
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    /* JADX INFO: renamed from: a */
    public void mo27710a(boolean z10) {
        if (this.f27436d != z10) {
            this.f27436d = z10;
            m27721a(this.f27437e, this.f27434b, z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    /* JADX INFO: renamed from: a */
    public void mo27711a(boolean z10, C5483x.a aVar) {
        int iM23101a = C5032a.m23099b().m23101a("xd_anim_count", 5);
        this.f27437e = z10;
        boolean z11 = true;
        if (!this.f27434b && iM23101a >= 1) {
            z11 = false;
        }
        this.f27434b = z11;
        m27721a(z10, z11, this.f27436d);
    }

    /* JADX INFO: renamed from: a */
    private final void m27721a(boolean z10, boolean z11, boolean z12) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGJVoiceYeYouYouBtn", "refreshView: " + z10 + ", " + z11);
        }
        if (z11) {
            m27719a(z10, z12);
            return;
        }
        m27720a(z10, z12, m27723c() ? 0 : C5032a.m23099b().m23101a("xd_anim_count", 5));
        if (this.f27435c < 1) {
            this.f27435c = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m27719a(boolean z10, boolean z11) {
        String strM20748a;
        if (z10) {
            strM20748a = z11 ? null : C4623e.f22099f.m20753a().m20748a("png_wakeup_dark");
            if (TextUtils.isEmpty(strM20748a)) {
                strM20748a = C4623e.f22099f.m20753a().m20748a("png_wakeup");
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGJVoiceYeYouYouBtn", "loadPng true:" + strM20748a);
            }
            ImageLoader.with(getContext()).load(strM20748a).error(C4662R.drawable.bnav_ic_j_xd_wakeup).into(this.f27433a);
            return;
        }
        strM20748a = z11 ? null : C4623e.f22099f.m20753a().m20748a("png_unwakeup_dark");
        if (TextUtils.isEmpty(strM20748a)) {
            strM20748a = C4623e.f22099f.m20753a().m20748a("png_unwakeup");
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGJVoiceYeYouYouBtn", "loadPng false:" + strM20748a);
        }
        ImageLoader.with(getContext()).load(strM20748a).error(C4662R.drawable.bnav_ic_j_xd_unwakeup).into(this.f27433a);
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    /* JADX INFO: renamed from: a */
    public void mo27709a() {
        this.f27434b = true;
    }
}
