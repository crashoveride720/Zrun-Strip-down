package com.baidu.navisdk.module.carlogo.views;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageConfig;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.imageloader.target.ImageLoaderCustomTarget;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.p159ui.widget.BNRoundProgress;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.Locale;
import p777z8.C21105c;

/* JADX INFO: loaded from: classes2.dex */
public final class BN3DCarLogoPageItem extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private ImageView f24014a;

    /* JADX INFO: renamed from: b */
    private BNRoundProgress f24015b;

    /* JADX INFO: renamed from: c */
    private String f24016c;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.BN3DCarLogoPageItem$a */
    public class C5028a extends ImageLoaderCustomTarget<Drawable> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f24017a;

        public C5028a(boolean z10) {
            this.f24017a = z10;
        }

        @Override // com.baidu.navisdk.imageloader.target.ImageLoaderCustomTarget
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onImageLoaderResourceReady(Drawable drawable) {
            if (BN3DCarLogoPageItem.this.f24014a == null) {
                return;
            }
            String str = (String) BN3DCarLogoPageItem.this.f24014a.getTag(C4662R.id.view_tag_first);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoPageItem", "onResourceReady url: " + str + ", mGifUrl:" + BN3DCarLogoPageItem.this.f24016c);
            }
            if (BN3DCarLogoPageItem.this.f24016c.equals(str)) {
                if (!(drawable instanceof C21105c)) {
                    BN3DCarLogoPageItem.this.f24014a.setImageDrawable(drawable);
                    return;
                }
                boolean z10 = this.f24017a;
                BN3DCarLogoPageItem bN3DCarLogoPageItem = BN3DCarLogoPageItem.this;
                if (!z10) {
                    bN3DCarLogoPageItem.f24014a.setImageBitmap(((C21105c) drawable).m98588e());
                    return;
                }
                bN3DCarLogoPageItem.f24014a.setImageDrawable(drawable);
                C21105c c21105c = (C21105c) drawable;
                c21105c.m98598o(1);
                c21105c.start();
            }
        }
    }

    public BN3DCarLogoPageItem(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    private void m23071a(String str, boolean z10, boolean z11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPageItem", "setGif: " + str + ",isNeedPlaceHolder: " + z10 + ", isAutoPlay:" + z11);
        }
        this.f24016c = str;
        if (this.f24014a != null) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            ImageView imageView = this.f24014a;
            if (zIsEmpty) {
                C7089k.m37849b(imageView);
                return;
            }
            imageView.setTag(C4662R.id.view_tag_first, str);
            ImageConfig.ConfigBuilder configBuilderDiskCacheStrategy = ImageLoader.with(getContext()).load(str).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE);
            if (z10) {
                this.f24014a.setImageResource(C4662R.drawable.nsdk_icon_default_pic);
            }
            configBuilderDiskCacheStrategy.setMemoryCache(false).into(new C5028a(z11));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23077b() {
        BNRoundProgress bNRoundProgress = this.f24015b;
        if (bNRoundProgress != null) {
            bNRoundProgress.onDestroy();
            this.f24015b = null;
        }
        ImageView imageView = this.f24014a;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof C21105c) {
                ((C21105c) drawable).m98594k();
            }
            C7089k.m37846a(this.f24014a);
            this.f24014a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m23078c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPageItem", "startPlayGif: ");
        }
        ImageView imageView = this.f24014a;
        Object drawable = imageView != null ? imageView.getDrawable() : null;
        if (!(drawable instanceof Animatable)) {
            m23071a(this.f24016c, false, true);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPageItem", "startPlayGif: drawable is glidedrawable");
        }
        Animatable animatable = (Animatable) drawable;
        if (animatable.isRunning()) {
            return;
        }
        animatable.start();
    }

    /* JADX INFO: renamed from: d */
    public void m23079d() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPageItem", "stopPlayGif: ");
        }
        ImageView imageView = this.f24014a;
        Drawable drawable = imageView != null ? imageView.getDrawable() : null;
        if (drawable instanceof C21105c) {
            C21105c c21105c = (C21105c) drawable;
            if (c21105c.isRunning()) {
                c21105c.stop();
                ImageView imageView2 = this.f24014a;
                if (imageView2 != null) {
                    imageView2.setImageBitmap(c21105c.m98588e());
                }
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f24014a = (ImageView) findViewById(C4662R.id.three_d_car_logo_item_img);
        this.f24015b = (BNRoundProgress) findViewById(C4662R.id.three_d_car_logo_item_progress);
    }

    public BN3DCarLogoPageItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BN3DCarLogoPageItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m23076a(String str, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPageItem", "init gifName: " + str);
        }
        m23071a(str, true, z10);
    }

    /* JADX INFO: renamed from: a */
    public void m23075a(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPageItem", "changeGif: " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m23071a(str, false, false);
    }

    /* JADX INFO: renamed from: a */
    public void m23074a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPageItem", "updateProgress: " + i10);
        }
        BNRoundProgress bNRoundProgress = this.f24015b;
        if (bNRoundProgress != null) {
            bNRoundProgress.setProgressAndText(i10, String.format(Locale.getDefault(), "%d%%", Integer.valueOf(i10)));
            if (this.f24015b.getVisibility() != 0) {
                this.f24015b.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23073a() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoPageItem", "hideProgress: ");
        }
        BNRoundProgress bNRoundProgress = this.f24015b;
        if (bNRoundProgress != null) {
            bNRoundProgress.setVisibility(8);
        }
    }
}
