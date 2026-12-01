package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.baidu.p055ar.C3119f0;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import p355h.C14083a;
import p490n6.C16412h0;
import p509o7.C16697e;
import p676v7.C19220e;
import p676v7.C19239x;
import p697w7.C19679c;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* JADX INFO: renamed from: p */
    public static final String f11890p = "LottieAnimationView";

    /* JADX INFO: renamed from: q */
    public static final InterfaceC2554m0<Throwable> f11891q = new InterfaceC2554m0() { // from class: com.airbnb.lottie.g
        @Override // com.airbnb.lottie.InterfaceC2554m0
        public final void onResult(Object obj) {
            LottieAnimationView.m10691d((Throwable) obj);
        }
    };

    /* JADX INFO: renamed from: c */
    public final InterfaceC2554m0<C2547j> f11892c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2554m0<Throwable> f11893d;

    /* JADX INFO: renamed from: e */
    public InterfaceC2554m0<Throwable> f11894e;

    /* JADX INFO: renamed from: f */
    public int f11895f;

    /* JADX INFO: renamed from: g */
    public final C2546i0 f11896g;

    /* JADX INFO: renamed from: h */
    public String f11897h;

    /* JADX INFO: renamed from: i */
    public int f11898i;

    /* JADX INFO: renamed from: j */
    public boolean f11899j;

    /* JADX INFO: renamed from: k */
    public boolean f11900k;

    /* JADX INFO: renamed from: l */
    public boolean f11901l;

    /* JADX INFO: renamed from: m */
    public final Set<EnumC2526a> f11902m;

    /* JADX INFO: renamed from: n */
    public final Set<InterfaceC2558o0> f11903n;

    /* JADX INFO: renamed from: o */
    public C2566s0<C2547j> f11904o;

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$a */
    public enum EnumC2526a {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$b */
    public static class C2527b implements InterfaceC2554m0<Throwable> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<LottieAnimationView> f11919a;

        public C2527b(LottieAnimationView lottieAnimationView) {
            this.f11919a = new WeakReference<>(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.InterfaceC2554m0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th2) {
            LottieAnimationView lottieAnimationView = this.f11919a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.f11895f != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.f11895f);
            }
            (lottieAnimationView.f11894e == null ? LottieAnimationView.f11891q : lottieAnimationView.f11894e).onResult(th2);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$c */
    public static class C2528c implements InterfaceC2554m0<C2547j> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<LottieAnimationView> f11920a;

        public C2528c(LottieAnimationView lottieAnimationView) {
            this.f11920a = new WeakReference<>(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.InterfaceC2554m0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(C2547j c2547j) {
            LottieAnimationView lottieAnimationView = this.f11920a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(c2547j);
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11892c = new C2528c(this);
        this.f11893d = new C2527b(this);
        this.f11895f = 0;
        this.f11896g = new C2546i0();
        this.f11899j = false;
        this.f11900k = false;
        this.f11901l = true;
        this.f11902m = new HashSet();
        this.f11903n = new HashSet();
        m10704q(attributeSet, R$attr.lottieAnimationViewStyle);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2562q0 m10690a(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f11901l ? C2563r.m10897n(lottieAnimationView.getContext(), str) : C2563r.m10898o(lottieAnimationView.getContext(), str, null);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m10691d(Throwable th2) {
        if (C19239x.m92877k(th2)) {
            C19220e.m92799d("Unable to load composition.", th2);
        } else {
            C3119f0.m13693a("Unable to parse composition", th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ C2562q0 m10692e(LottieAnimationView lottieAnimationView, int i10) {
        return lottieAnimationView.f11901l ? C2563r.m10909z(lottieAnimationView.getContext(), i10) : C2563r.m10872A(lottieAnimationView.getContext(), i10, null);
    }

    private void setCompositionTask(C2566s0<C2547j> c2566s0) {
        C2562q0<C2547j> c2562q0M10914e = c2566s0.m10914e();
        C2546i0 c2546i0 = this.f11896g;
        if (c2562q0M10914e != null && c2546i0 == getDrawable() && c2546i0.m10765J() == c2562q0M10914e.m10871b()) {
            return;
        }
        this.f11902m.add(EnumC2526a.SET_ANIMATION);
        m10700m();
        m10699l();
        this.f11904o = c2566s0.m10913d(this.f11892c).m10912c(this.f11893d);
    }

    public EnumC2529a getAsyncUpdates() {
        return this.f11896g.m10755E();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f11896g.m10757F();
    }

    public boolean getClipTextToBoundingBox() {
        return this.f11896g.m10761H();
    }

    public boolean getClipToCompositionBounds() {
        return this.f11896g.m10763I();
    }

    public C2547j getComposition() {
        Drawable drawable = getDrawable();
        C2546i0 c2546i0 = this.f11896g;
        if (drawable == c2546i0) {
            return c2546i0.m10765J();
        }
        return null;
    }

    public long getDuration() {
        C2547j composition = getComposition();
        if (composition != null) {
            return (long) composition.m10836d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f11896g.m10771M();
    }

    public String getImageAssetsFolder() {
        return this.f11896g.m10775O();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f11896g.m10779Q();
    }

    public float getMaxFrame() {
        return this.f11896g.m10783S();
    }

    public float getMinFrame() {
        return this.f11896g.m10785T();
    }

    public C2570u0 getPerformanceTracker() {
        return this.f11896g.m10787U();
    }

    public float getProgress() {
        return this.f11896g.m10789V();
    }

    public EnumC2572v0 getRenderMode() {
        return this.f11896g.m10791W();
    }

    public int getRepeatCount() {
        return this.f11896g.m10793X();
    }

    public int getRepeatMode() {
        return this.f11896g.m10794Y();
    }

    public float getSpeed() {
        return this.f11896g.m10795Z();
    }

    /* JADX INFO: renamed from: i */
    public void m10696i(Animator.AnimatorListener animatorListener) {
        this.f11896g.m10812q(animatorListener);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof C2546i0) && ((C2546i0) drawable).m10791W() == EnumC2572v0.SOFTWARE) {
            this.f11896g.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C2546i0 c2546i0 = this.f11896g;
        if (drawable2 == c2546i0) {
            super.invalidateDrawable(c2546i0);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: j */
    public <T> void m10697j(C16697e c16697e, T t10, C19679c<T> c19679c) {
        this.f11896g.m10814r(c16697e, t10, c19679c);
    }

    /* JADX INFO: renamed from: k */
    public void m10698k() {
        this.f11900k = false;
        this.f11902m.add(EnumC2526a.PLAY_OPTION);
        this.f11896g.m10820u();
    }

    /* JADX INFO: renamed from: l */
    public final void m10699l() {
        C2566s0<C2547j> c2566s0 = this.f11904o;
        if (c2566s0 != null) {
            c2566s0.m10920k(this.f11892c);
            this.f11904o.m10919j(this.f11893d);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m10700m() {
        this.f11896g.m10822v();
    }

    /* JADX INFO: renamed from: n */
    public void m10701n(boolean z10) {
        this.f11896g.m10747A(EnumC2548j0.MergePathsApi19, z10);
    }

    /* JADX INFO: renamed from: o */
    public final C2566s0<C2547j> m10702o(final String str) {
        if (isInEditMode()) {
            return new C2566s0<>(new Callable() { // from class: com.airbnb.lottie.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.m10690a(this.f11944a, str);
                }
            }, true);
        }
        return this.f11901l ? C2563r.m10895l(getContext(), str) : C2563r.m10896m(getContext(), str, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f11900k) {
            return;
        }
        this.f11896g.m10805j0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f11897h = savedState.f11905a;
        Set<EnumC2526a> set = this.f11902m;
        EnumC2526a enumC2526a = EnumC2526a.SET_ANIMATION;
        if (!set.contains(enumC2526a) && !TextUtils.isEmpty(this.f11897h)) {
            setAnimation(this.f11897h);
        }
        this.f11898i = savedState.f11906b;
        if (!this.f11902m.contains(enumC2526a) && (i10 = this.f11898i) != 0) {
            setAnimation(i10);
        }
        if (!this.f11902m.contains(EnumC2526a.SET_PROGRESS)) {
            m10712y(savedState.f11907c, false);
        }
        if (!this.f11902m.contains(EnumC2526a.PLAY_OPTION) && savedState.f11908d) {
            m10707t();
        }
        if (!this.f11902m.contains(EnumC2526a.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f11909e);
        }
        if (!this.f11902m.contains(EnumC2526a.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f11910f);
        }
        if (this.f11902m.contains(EnumC2526a.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f11911g);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f11905a = this.f11897h;
        savedState.f11906b = this.f11898i;
        savedState.f11907c = this.f11896g.m10789V();
        savedState.f11908d = this.f11896g.m10800e0();
        savedState.f11909e = this.f11896g.m10775O();
        savedState.f11910f = this.f11896g.m10794Y();
        savedState.f11911g = this.f11896g.m10793X();
        return savedState;
    }

    /* JADX INFO: renamed from: p */
    public final C2566s0<C2547j> m10703p(final int i10) {
        if (isInEditMode()) {
            return new C2566s0<>(new Callable() { // from class: com.airbnb.lottie.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.m10692e(this.f11950a, i10);
                }
            }, true);
        }
        return this.f11901l ? C2563r.m10907x(getContext(), i10) : C2563r.m10908y(getContext(), i10, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m10704q(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.LottieAnimationView, i10, 0);
        this.f11901l = typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            C16412h0.m82600a("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            return;
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f11900k = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_loop, false)) {
            this.f11896g.m10778P0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(R$styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_clipTextToBoundingBox, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_defaultFontFileExtension));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(R$styleable.LottieAnimationView_lottie_imageAssetsFolder));
        m10712y(typedArrayObtainStyledAttributes.getFloat(R$styleable.LottieAnimationView_lottie_progress, LlmConfig.TEMPERATURE_MIN), typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_progress));
        m10701n(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        setApplyingOpacityToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_applyOpacityToLayers, false));
        setApplyingShadowToLayersEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_applyShadowToLayers, true));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_colorFilter)) {
            m10697j(new C16697e("**"), InterfaceC2560p0.f12057K, new C19679c(new C2574w0(C14083a.m74068a(getContext(), typedArrayObtainStyledAttributes.getResourceId(R$styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_renderMode)) {
            int i11 = R$styleable.LottieAnimationView_lottie_renderMode;
            EnumC2572v0 enumC2572v0 = EnumC2572v0.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i11, enumC2572v0.ordinal());
            if (iOrdinal >= EnumC2572v0.values().length) {
                iOrdinal = enumC2572v0.ordinal();
            }
            setRenderMode(EnumC2572v0.values()[iOrdinal]);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_asyncUpdates)) {
            int i12 = R$styleable.LottieAnimationView_lottie_asyncUpdates;
            EnumC2529a enumC2529a = EnumC2529a.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i12, enumC2529a.ordinal());
            if (iOrdinal2 >= EnumC2572v0.values().length) {
                iOrdinal2 = enumC2529a.ordinal();
            }
            setAsyncUpdates(EnumC2529a.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(R$styleable.LottieAnimationView_lottie_useCompositionFrameRate, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: r */
    public boolean m10705r() {
        return this.f11896g.m10799d0();
    }

    /* JADX INFO: renamed from: s */
    public void m10706s() {
        this.f11900k = false;
        this.f11896g.m10804i0();
    }

    public void setAnimation(int i10) {
        this.f11898i = i10;
        this.f11897h = null;
        setCompositionTask(m10703p(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m10710w(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f11901l ? C2563r.m10873B(getContext(), str) : C2563r.m10874C(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f11896g.m10811p0(z10);
    }

    public void setApplyingShadowToLayersEnabled(boolean z10) {
        this.f11896g.m10813q0(z10);
    }

    public void setAsyncUpdates(EnumC2529a enumC2529a) {
        this.f11896g.m10815r0(enumC2529a);
    }

    public void setCacheComposition(boolean z10) {
        this.f11901l = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        this.f11896g.m10817s0(z10);
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.f11896g.m10819t0(z10);
    }

    public void setComposition(C2547j c2547j) {
        if (C2537e.f11932a) {
            Log.v(f11890p, "Set Composition \n" + c2547j);
        }
        this.f11896g.setCallback(this);
        this.f11899j = true;
        boolean zM10821u0 = this.f11896g.m10821u0(c2547j);
        if (this.f11900k) {
            this.f11896g.m10805j0();
        }
        this.f11899j = false;
        if (getDrawable() != this.f11896g || zM10821u0) {
            if (!zM10821u0) {
                m10711x();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<InterfaceC2558o0> it = this.f11903n.iterator();
            while (it.hasNext()) {
                it.next().m10869a(c2547j);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f11896g.m10823v0(str);
    }

    public void setFailureListener(InterfaceC2554m0<Throwable> interfaceC2554m0) {
        this.f11894e = interfaceC2554m0;
    }

    public void setFallbackResource(int i10) {
        this.f11895f = i10;
    }

    public void setFontAssetDelegate(C2531b c2531b) {
        this.f11896g.m10825w0(c2531b);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f11896g.m10827x0(map);
    }

    public void setFrame(int i10) {
        this.f11896g.m10829y0(i10);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f11896g.m10831z0(z10);
    }

    public void setImageAssetDelegate(InterfaceC2533c interfaceC2533c) {
        this.f11896g.m10748A0(interfaceC2533c);
    }

    public void setImageAssetsFolder(String str) {
        this.f11896g.m10750B0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f11898i = 0;
        this.f11897h = null;
        m10699l();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f11898i = 0;
        this.f11897h = null;
        m10699l();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        this.f11898i = 0;
        this.f11897h = null;
        m10699l();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f11896g.m10752C0(z10);
    }

    public void setMaxFrame(int i10) {
        this.f11896g.m10754D0(i10);
    }

    public void setMaxProgress(float f10) {
        this.f11896g.m10758F0(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f11896g.m10762H0(str);
    }

    public void setMinFrame(int i10) {
        this.f11896g.m10764I0(i10);
    }

    public void setMinProgress(float f10) {
        this.f11896g.m10768K0(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.f11896g.m10770L0(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f11896g.m10772M0(z10);
    }

    public void setProgress(float f10) {
        m10712y(f10, true);
    }

    public void setRenderMode(EnumC2572v0 enumC2572v0) {
        this.f11896g.m10776O0(enumC2572v0);
    }

    public void setRepeatCount(int i10) {
        this.f11902m.add(EnumC2526a.SET_REPEAT_COUNT);
        this.f11896g.m10778P0(i10);
    }

    public void setRepeatMode(int i10) {
        this.f11902m.add(EnumC2526a.SET_REPEAT_MODE);
        this.f11896g.m10780Q0(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f11896g.m10782R0(z10);
    }

    public void setSpeed(float f10) {
        this.f11896g.m10784S0(f10);
    }

    public void setTextDelegate(C2576x0 c2576x0) {
        this.f11896g.m10786T0(c2576x0);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f11896g.m10788U0(z10);
    }

    /* JADX INFO: renamed from: t */
    public void m10707t() {
        this.f11902m.add(EnumC2526a.PLAY_OPTION);
        this.f11896g.m10805j0();
    }

    /* JADX INFO: renamed from: u */
    public void m10708u() {
        this.f11896g.m10806k0();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        C2546i0 c2546i0;
        if (!this.f11899j && drawable == (c2546i0 = this.f11896g) && c2546i0.m10799d0()) {
            m10706s();
        } else if (!this.f11899j && (drawable instanceof C2546i0)) {
            C2546i0 c2546i1 = (C2546i0) drawable;
            if (c2546i1.m10799d0()) {
                c2546i1.m10804i0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* JADX INFO: renamed from: v */
    public void m10709v(InputStream inputStream, String str) {
        setCompositionTask(C2563r.m10900q(inputStream, str));
    }

    /* JADX INFO: renamed from: w */
    public void m10710w(String str, String str2) {
        m10709v(new ByteArrayInputStream(str.getBytes()), str2);
    }

    /* JADX INFO: renamed from: x */
    public final void m10711x() {
        boolean zM10705r = m10705r();
        setImageDrawable(null);
        setImageDrawable(this.f11896g);
        if (zM10705r) {
            this.f11896g.m10809n0();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m10712y(float f10, boolean z10) {
        if (z10) {
            this.f11902m.add(EnumC2526a.SET_PROGRESS);
        }
        this.f11896g.m10774N0(f10);
    }

    public void setMaxFrame(String str) {
        this.f11896g.m10756E0(str);
    }

    public void setMinFrame(String str) {
        this.f11896g.m10766J0(str);
    }

    public void setAnimation(String str) {
        this.f11897h = str;
        this.f11898i = 0;
        setCompositionTask(m10702o(str));
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C2525a();

        /* JADX INFO: renamed from: a */
        public String f11905a;

        /* JADX INFO: renamed from: b */
        public int f11906b;

        /* JADX INFO: renamed from: c */
        public float f11907c;

        /* JADX INFO: renamed from: d */
        public boolean f11908d;

        /* JADX INFO: renamed from: e */
        public String f11909e;

        /* JADX INFO: renamed from: f */
        public int f11910f;

        /* JADX INFO: renamed from: g */
        public int f11911g;

        /* JADX INFO: renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$a */
        public class C2525a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f11905a = parcel.readString();
            this.f11907c = parcel.readFloat();
            this.f11908d = parcel.readInt() == 1;
            this.f11909e = parcel.readString();
            this.f11910f = parcel.readInt();
            this.f11911g = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f11905a);
            parcel.writeFloat(this.f11907c);
            parcel.writeInt(this.f11908d ? 1 : 0);
            parcel.writeString(this.f11909e);
            parcel.writeInt(this.f11910f);
            parcel.writeInt(this.f11911g);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public /* synthetic */ SavedState(Parcel parcel, C2545i c2545i) {
            this(parcel);
        }
    }
}
