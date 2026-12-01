package com.baidu.navisdk.pronavi.jmode.asr.view;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.imageloader.target.ImageLoaderGifTarget;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.model.C5483x;
import com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.baidu.location.BaiduLocationProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class RGJVoiceNormalBtn extends RelativeLayout implements InterfaceC5686b {

    /* JADX INFO: renamed from: a */
    private ImageView f27428a;

    /* JADX INFO: renamed from: b */
    private boolean f27429b;

    /* JADX INFO: renamed from: c */
    private long f27430c;

    /* JADX INFO: renamed from: d */
    private boolean f27431d;

    /* JADX INFO: renamed from: e */
    private boolean f27432e;

    public RGJVoiceNormalBtn(Context context) {
        super(context);
        this.f27431d = true;
        this.f27432e = true;
        m27716b();
    }

    /* JADX INFO: renamed from: a */
    private final void m27713a(boolean z10, boolean z11, int i10) {
        if (z10) {
            String strM27717c = m27717c(z11);
            if (TextUtils.isEmpty(strM27717c)) {
                m27712a(true, z11);
                return;
            } else if (i10 > 0) {
                ImageLoader.with(getContext()).load(strM27717c).placeHolder(C4662R.drawable.bnav_ic_j_xd_wakeup).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).error(C4662R.drawable.bnav_ic_j_xd_wakeup).into(new ImageLoaderGifTarget(this.f27428a, i10));
                return;
            } else {
                ImageLoader.with(getContext()).load(strM27717c).asBitmap().placeHolder(C4662R.drawable.bnav_ic_j_xd_wakeup).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).error(C4662R.drawable.bnav_ic_j_xd_wakeup).into(this.f27428a);
                return;
            }
        }
        String strM27715b = m27715b(z11);
        if (TextUtils.isEmpty(strM27715b)) {
            m27712a(false, z11);
        } else if (i10 > 0) {
            ImageLoader.with(getContext()).load(strM27715b).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).placeHolder(C4662R.drawable.bnav_ic_j_xd_unwakeup).error(C4662R.drawable.bnav_ic_j_xd_unwakeup).into(new ImageLoaderGifTarget(this.f27428a, i10));
        } else {
            ImageLoader.with(getContext()).load(strM27715b).asBitmap().diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).placeHolder(C4662R.drawable.bnav_ic_j_xd_unwakeup).error(C4662R.drawable.bnav_ic_j_xd_unwakeup).into(this.f27428a);
        }
    }

    /* JADX INFO: renamed from: b */
    private final String m27715b(boolean z10) {
        String strM23102a = !z10 ? C5032a.m23099b().m23102a("xd_unwakeup_dark_url", (String) null) : null;
        return TextUtils.isEmpty(strM23102a) ? C5032a.m23099b().m23102a("xd_unwakeup_url", (String) null) : strM23102a;
    }

    /* JADX INFO: renamed from: c */
    private final String m27717c(boolean z10) {
        String strM23102a = !z10 ? C5032a.m23099b().m23102a("xd_wakeup_dark_url", (String) null) : null;
        return TextUtils.isEmpty(strM23102a) ? C5032a.m23099b().m23102a("xd_wakeup_url", (String) null) : strM23102a;
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    public View getView() {
        return this;
    }

    public RGJVoiceNormalBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27431d = true;
        this.f27432e = true;
        m27716b();
    }

    public RGJVoiceNormalBtn(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27431d = true;
        this.f27432e = true;
        m27716b();
    }

    /* JADX INFO: renamed from: b */
    private final void m27716b() {
        C7080b.m37782a(getContext(), C4662R.layout.bnav_voice_btn_normal, this);
        this.f27428a = (ImageView) findViewById(C4662R.id.icon);
        this.f27431d = C7080b.m37800b();
    }

    /* JADX INFO: renamed from: c */
    private final boolean m27718c() {
        return this.f27430c > 1 && SystemClock.elapsedRealtime() - this.f27430c > BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS;
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    /* JADX INFO: renamed from: a */
    public void mo27710a(boolean z10) {
        if (this.f27431d != z10) {
            this.f27431d = z10;
            m27714a(this.f27432e, this.f27429b, z10);
        }
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    /* JADX INFO: renamed from: a */
    public void mo27711a(boolean z10, C5483x.a aVar) {
        int iM23101a = C5032a.m23099b().m23101a("xd_anim_count", 5);
        this.f27432e = z10;
        boolean z11 = true;
        if (!this.f27429b && iM23101a >= 1) {
            z11 = false;
        }
        this.f27429b = z11;
        m27714a(z10, z11, this.f27431d);
    }

    /* JADX INFO: renamed from: a */
    private final void m27714a(boolean z10, boolean z11, boolean z12) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("refreshView " + z10 + ' ' + z11 + ' ' + z12);
        }
        if (z11) {
            m27712a(z10, z12);
            return;
        }
        m27713a(z10, z12, m27718c() ? 0 : C5032a.m23099b().m23101a("xd_anim_count", 5));
        if (this.f27430c < 1) {
            this.f27430c = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m27712a(boolean z10, boolean z11) {
        ImageView imageView = this.f27428a;
        if (z10) {
            if (imageView != null) {
                imageView.setImageResource(C4662R.drawable.bnav_ic_j_xd_wakeup);
            }
        } else if (imageView != null) {
            imageView.setImageResource(C4662R.drawable.bnav_ic_j_xd_unwakeup);
        }
    }

    @Override // com.baidu.navisdk.pronavi.jmode.asr.p142i.InterfaceC5686b
    /* JADX INFO: renamed from: a */
    public void mo27709a() {
        this.f27429b = true;
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("disableAnimation");
        }
    }
}
