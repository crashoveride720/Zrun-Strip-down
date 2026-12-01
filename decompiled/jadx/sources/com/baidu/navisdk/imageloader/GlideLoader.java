package com.baidu.navisdk.imageloader;

import android.view.View;
import com.baidu.navisdk.imageloader.config.ContextChecker;
import com.baidu.navisdk.imageloader.config.ImageConfig;
import com.baidu.navisdk.imageloader.config.ImagePriority;
import com.baidu.navisdk.imageloader.interfaces.ILoader;
import com.baidu.navisdk.imageloader.transform.BorderRoundTransformation;
import com.baidu.navisdk.imageloader.transform.CropCircleTransformation;
import com.baidu.navisdk.imageloader.transform.CropCircleWithBorderTransformation;
import com.baidu.navisdk.imageloader.transform.RoundedCornersTransformation;
import com.bumptech.glide.C8208j;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.ComponentCallbacks2C8209k;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.request.target.Target;
import java.util.ArrayList;
import p302e9.C13318i;
import p302e9.InterfaceC13317h;
import p477m8.EnumC15919a;
import p510o8.AbstractC16711j;
import p510o8.C16718q;
import p677v8.AbstractC19251g;
import p677v8.C19252h;
import p677v8.C19255k;
import p677v8.C19256l;
import p677v8.C19263s;
import p724x8.C20102h;

/* JADX INFO: loaded from: classes2.dex */
public class GlideLoader extends ILoader {
    private ImageConfig mImageConfig;

    /* JADX WARN: Code duplicated, block: B:24:0x0071  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    private AbstractC19251g[] getBitmapTransFormations(ImageConfig imageConfig) {
        RoundedCornersTransformation.CornerType cornerType;
        ArrayList arrayList = new ArrayList();
        int scaleMode = imageConfig.getScaleMode();
        if (scaleMode == 1) {
            arrayList.add(new C19255k());
        } else if (scaleMode == 4) {
            arrayList.add(new C19256l());
        } else if (scaleMode == 5) {
            arrayList.add(new C19263s());
        }
        int shapeMode = imageConfig.getShapeMode();
        if (shapeMode == 1) {
            cornerType = RoundedCornersTransformation.CornerType.ALL;
            if (shapeMode == 3) {
                cornerType = RoundedCornersTransformation.CornerType.TOP;
            }
            if (imageConfig.getBorderWidth() > 0 || imageConfig.getBorderColor() == 0) {
                arrayList.add(new RoundedCornersTransformation(imageConfig.getContext(), imageConfig.getRectRoundRadius(), imageConfig.getBorderWidth(), cornerType));
            } else {
                arrayList.add(new BorderRoundTransformation(imageConfig.getContext(), imageConfig.getRectRoundRadius(), 0, imageConfig.getBorderWidth(), imageConfig.getContext().getResources().getColor(imageConfig.getBorderColor()), 725248));
            }
        } else if (shapeMode != 2) {
            if (shapeMode == 3) {
                cornerType = RoundedCornersTransformation.CornerType.ALL;
                if (shapeMode == 3) {
                    cornerType = RoundedCornersTransformation.CornerType.TOP;
                }
                if (imageConfig.getBorderWidth() > 0) {
                    arrayList.add(new RoundedCornersTransformation(imageConfig.getContext(), imageConfig.getRectRoundRadius(), imageConfig.getBorderWidth(), cornerType));
                } else {
                    arrayList.add(new RoundedCornersTransformation(imageConfig.getContext(), imageConfig.getRectRoundRadius(), imageConfig.getBorderWidth(), cornerType));
                }
            }
        } else if (imageConfig.getBorderWidth() <= 0 || imageConfig.getBorderColor() == 0) {
            arrayList.add(new CropCircleTransformation());
        } else {
            arrayList.add(new CropCircleWithBorderTransformation(imageConfig.getContext(), imageConfig.getBorderWidth(), imageConfig.getContext().getResources().getColor(imageConfig.getBorderColor())));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        AbstractC19251g[] abstractC19251gArr = new AbstractC19251g[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            abstractC19251gArr[i10] = (AbstractC19251g) arrayList.get(i10);
        }
        return abstractC19251gArr;
    }

    private AbstractC16711j getDiskCacheStrategy(ImageConfig imageConfig) {
        if (!imageConfig.getDiskCacheStrategy().cacheSource() && !imageConfig.getDiskCacheStrategy().cacheResult()) {
            return AbstractC16711j.f86784b;
        }
        if (imageConfig.getDiskCacheStrategy().cacheSource() || !imageConfig.getDiskCacheStrategy().cacheResult()) {
            return (!imageConfig.getDiskCacheStrategy().cacheSource() || imageConfig.getDiskCacheStrategy().cacheResult()) ? AbstractC16711j.f86787e : AbstractC16711j.f86786d;
        }
        return AbstractC16711j.f86785c;
    }

    private EnumC8205g getPriority(ImageConfig imageConfig) {
        if (imageConfig.getPriority() == ImagePriority.HIGH) {
            return EnumC8205g.HIGH;
        }
        if (imageConfig.getPriority() == ImagePriority.IMMEDIATE) {
            return EnumC8205g.IMMEDIATE;
        }
        return imageConfig.getPriority() == ImagePriority.LOW ? EnumC8205g.LOW : EnumC8205g.NORMAL;
    }

    private C8208j getRequestBuilder(ImageConfig imageConfig) {
        ComponentCallbacks2C8209k componentCallbacks2C8209kM43549u = ComponentCallbacks2C8200b.m43549u(imageConfig.getContext());
        if (imageConfig.isToBytes()) {
            return componentCallbacks2C8209kM43549u.m43632a(byte[].class).m43611I0(imageConfig.getSource());
        }
        if (imageConfig.isGif()) {
            return componentCallbacks2C8209kM43549u.m43636e().m43611I0(imageConfig.getSource());
        }
        if (imageConfig.isAsBitmap()) {
            return componentCallbacks2C8209kM43549u.m43633b().m43611I0(imageConfig.getSource());
        }
        return imageConfig.asFile() ? componentCallbacks2C8209kM43549u.m43635d().m43611I0(imageConfig.getSource()) : componentCallbacks2C8209kM43549u.m43645n(imageConfig.getSource());
    }

    @Override // com.baidu.navisdk.imageloader.interfaces.ILoader
    public void clearDiskCache() {
        ImageConfig imageConfig = this.mImageConfig;
        if (imageConfig == null || !ContextChecker.check(imageConfig.getContext())) {
            return;
        }
        ComponentCallbacks2C8200b.m43543d(this.mImageConfig.getContext()).m43551b();
    }

    @Override // com.baidu.navisdk.imageloader.interfaces.ILoader
    public void clearMemoryCache() {
        ImageConfig imageConfig = this.mImageConfig;
        if (imageConfig == null || !ContextChecker.check(imageConfig.getContext())) {
            return;
        }
        ComponentCallbacks2C8200b.m43543d(this.mImageConfig.getContext()).m43552c();
    }

    @Override // com.baidu.navisdk.imageloader.interfaces.ILoader
    public Object getObject(ImageConfig imageConfig) {
        C8208j requestBuilder = getRequestBuilder(imageConfig);
        if (requestBuilder == null) {
            return null;
        }
        try {
            AbstractC19251g[] bitmapTransFormations = getBitmapTransFormations(imageConfig);
            C13318i c13318i = new C13318i();
            if (imageConfig.isdontTransform()) {
                c13318i.m71617i();
            } else if (bitmapTransFormations != null && bitmapTransFormations.length > 0) {
                c13318i.m71632p0(bitmapTransFormations);
            }
            return ((imageConfig.getWidth() <= 0 || imageConfig.getHeight() <= 0) && !(imageConfig.getWidth() == Integer.MIN_VALUE && imageConfig.getHeight() == Integer.MIN_VALUE)) ? requestBuilder.mo43621a(c13318i).m43618Q0().get() : requestBuilder.mo43621a(c13318i).m43619R0(imageConfig.getWidth(), imageConfig.getHeight()).get();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // com.baidu.navisdk.imageloader.interfaces.ILoader
    public void onLowMemory() {
        ImageConfig imageConfig = this.mImageConfig;
        if (imageConfig == null || !ContextChecker.check(imageConfig.getContext())) {
            return;
        }
        ComponentCallbacks2C8200b.m43549u(this.mImageConfig.getContext()).onLowMemory();
    }

    @Override // com.baidu.navisdk.imageloader.interfaces.ILoader
    public void pause() {
        ImageConfig imageConfig = this.mImageConfig;
        if (imageConfig == null || !ContextChecker.check(imageConfig.getContext())) {
            return;
        }
        ComponentCallbacks2C8200b.m43549u(this.mImageConfig.getContext()).m43650s();
    }

    @Override // com.baidu.navisdk.imageloader.interfaces.ILoader
    public void requestData(final ImageConfig imageConfig) {
        if (imageConfig == null) {
            return;
        }
        this.mImageConfig = imageConfig;
        C8208j requestBuilder = getRequestBuilder(imageConfig);
        if (requestBuilder == null) {
            return;
        }
        C13318i c13318i = new C13318i();
        if (imageConfig.isdontTransform()) {
            c13318i.m71617i();
        } else {
            AbstractC19251g[] bitmapTransFormations = getBitmapTransFormations(imageConfig);
            if (bitmapTransFormations != null && bitmapTransFormations.length > 0) {
                c13318i.m71632p0(bitmapTransFormations);
            }
        }
        if (imageConfig.isDontAnimate()) {
            c13318i.m71615h();
        }
        if (imageConfig.getPlaceHolderDrawable() != null) {
            c13318i.m71604a0(imageConfig.getPlaceHolderDrawable());
        } else if (imageConfig.getPlaceHolderResId() != 0) {
            c13318i.m71603Z(imageConfig.getPlaceHolderResId());
        }
        if (imageConfig.getSource() instanceof Integer) {
            c13318i.m71603Z(((Integer) imageConfig.getSource()).intValue());
        }
        if (imageConfig.getErrorResId() > 0) {
            c13318i.m71621k(imageConfig.getErrorResId());
        } else if (imageConfig.getErrorDrawable() != null) {
            c13318i.m71623l(imageConfig.getErrorDrawable());
        }
        if (imageConfig.getWidth() > 0 && imageConfig.getHeight() > 0) {
            c13318i.m71602Y(imageConfig.getWidth(), imageConfig.getHeight());
        } else if (imageConfig.getWidth() == Integer.MIN_VALUE && imageConfig.getHeight() == Integer.MIN_VALUE) {
            c13318i.m71602Y(Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
        c13318i.m71620j0(!imageConfig.isMemoryCache());
        c13318i.m71606b0(getPriority(imageConfig));
        if (imageConfig.getDiskCacheStrategy() == null) {
            c13318i.m71613g(AbstractC16711j.f86783a);
        } else {
            c13318i.m71613g(getDiskCacheStrategy(imageConfig));
        }
        requestBuilder.mo43621a(c13318i);
        if (imageConfig.isCrossFade()) {
            if (imageConfig.isAsBitmap()) {
                requestBuilder.m43620S0(new C19252h().m92941f());
            } else {
                requestBuilder.m43620S0(new C20102h().m95310f());
            }
        }
        requestBuilder.m43608F0(new InterfaceC13317h() { // from class: com.baidu.navisdk.imageloader.GlideLoader.1
            @Override // p302e9.InterfaceC13317h
            public boolean onLoadFailed(C16718q c16718q, Object obj, Target target, boolean z10) {
                if (imageConfig.getImageLoaderRequestListener() == null) {
                    return false;
                }
                imageConfig.getImageLoaderRequestListener().onFail(c16718q, imageConfig.getSource());
                return false;
            }

            @Override // p302e9.InterfaceC13317h
            public boolean onResourceReady(Object obj, Object obj2, Target target, EnumC15919a enumC15919a, boolean z10) {
                if (imageConfig.getImageLoaderRequestListener() == null) {
                    return false;
                }
                imageConfig.getImageLoaderRequestListener().onSuccess(obj, imageConfig.getSource());
                return false;
            }
        });
        if (imageConfig.getTargetView() != null) {
            requestBuilder.m43606D0(imageConfig.getTargetView());
            return;
        }
        if (imageConfig.getImageLoaderCustomTarget() != null) {
            requestBuilder.m43603A0(imageConfig.getImageLoaderCustomTarget());
            return;
        }
        if (imageConfig.getImageLoaderViewTarget() != null) {
            requestBuilder.m43603A0(imageConfig.getImageLoaderViewTarget());
            return;
        }
        if (imageConfig.getImageLoaderBitmapTarget() != null) {
            requestBuilder.m43603A0(imageConfig.getImageLoaderBitmapTarget());
            return;
        }
        if (imageConfig.getImageLoaderDrawableTarget() != null) {
            requestBuilder.m43603A0(imageConfig.getImageLoaderDrawableTarget());
        } else if (imageConfig.getImageLoaderGifTarget() != null) {
            requestBuilder.m43603A0(imageConfig.getImageLoaderGifTarget());
        } else if (imageConfig.isPreload()) {
            requestBuilder.m43616O0();
        }
    }

    @Override // com.baidu.navisdk.imageloader.interfaces.ILoader
    public void resume() {
        ImageConfig imageConfig = this.mImageConfig;
        if (imageConfig == null || !ContextChecker.check(imageConfig.getContext())) {
            return;
        }
        ComponentCallbacks2C8200b.m43549u(this.mImageConfig.getContext()).m43652u();
    }

    @Override // com.baidu.navisdk.imageloader.interfaces.ILoader
    public void trimMemory(int i10) {
        ImageConfig imageConfig = this.mImageConfig;
        if (imageConfig == null || !ContextChecker.check(imageConfig.getContext())) {
            return;
        }
        ComponentCallbacks2C8200b.m43549u(this.mImageConfig.getContext()).onTrimMemory(i10);
    }

    @Override // com.baidu.navisdk.imageloader.interfaces.ILoader
    public void clearMemoryCache(View view) {
        ImageConfig imageConfig = this.mImageConfig;
        if (imageConfig == null || !ContextChecker.check(imageConfig.getContext())) {
            return;
        }
        ComponentCallbacks2C8200b.m43549u(this.mImageConfig.getContext()).m43637f(view);
    }
}
