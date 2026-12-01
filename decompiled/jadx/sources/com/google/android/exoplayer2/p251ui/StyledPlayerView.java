package com.google.android.exoplayer2.p251ui;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.p055ar.C3119f0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import kg.AbstractC15407z;
import md.C15960i;
import md.C15977z;
import p402j1.C14715a;
import p414jd.C14839a;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.InterfaceC15698k;
import p495nd.C16461l;
import p640tb.AbstractC18809l3;
import p640tb.C18758b2;
import p640tb.C18818n2;
import p640tb.C18834q3;
import p640tb.InterfaceC18838r2;
import p755yc.C20609b;

/* JADX INFO: loaded from: classes3.dex */
public class StyledPlayerView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final ViewOnLayoutChangeListenerC8589a f41935a;

    /* JADX INFO: renamed from: b */
    public final AspectRatioFrameLayout f41936b;

    /* JADX INFO: renamed from: c */
    public final View f41937c;

    /* JADX INFO: renamed from: d */
    public final View f41938d;

    /* JADX INFO: renamed from: e */
    public final boolean f41939e;

    /* JADX INFO: renamed from: f */
    public final ImageView f41940f;

    /* JADX INFO: renamed from: g */
    public final SubtitleView f41941g;

    /* JADX INFO: renamed from: h */
    public final View f41942h;

    /* JADX INFO: renamed from: i */
    public final TextView f41943i;

    /* JADX INFO: renamed from: j */
    public final C8597d f41944j;

    /* JADX INFO: renamed from: k */
    public final FrameLayout f41945k;

    /* JADX INFO: renamed from: l */
    public final FrameLayout f41946l;

    /* JADX INFO: renamed from: m */
    public InterfaceC18838r2 f41947m;

    /* JADX INFO: renamed from: n */
    public boolean f41948n;

    /* JADX INFO: renamed from: o */
    public C8597d.m f41949o;

    /* JADX INFO: renamed from: p */
    public boolean f41950p;

    /* JADX INFO: renamed from: q */
    public Drawable f41951q;

    /* JADX INFO: renamed from: r */
    public int f41952r;

    /* JADX INFO: renamed from: s */
    public boolean f41953s;

    /* JADX INFO: renamed from: t */
    public CharSequence f41954t;

    /* JADX INFO: renamed from: u */
    public int f41955u;

    /* JADX INFO: renamed from: v */
    public boolean f41956v;

    /* JADX INFO: renamed from: w */
    public boolean f41957w;

    /* JADX INFO: renamed from: x */
    public boolean f41958x;

    /* JADX INFO: renamed from: y */
    public int f41959y;

    /* JADX INFO: renamed from: z */
    public boolean f41960z;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerView$a */
    public final class ViewOnLayoutChangeListenerC8589a implements InterfaceC18838r2.d, View.OnLayoutChangeListener, View.OnClickListener, C8597d.m {

        /* JADX INFO: renamed from: a */
        public final AbstractC18809l3.b f41961a = new AbstractC18809l3.b();

        /* JADX INFO: renamed from: b */
        public Object f41962b;

        public ViewOnLayoutChangeListenerC8589a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StyledPlayerView.this.m45342F();
        }

        @Override // p640tb.InterfaceC18838r2.d
        public void onCues(List<C20609b> list) {
            if (StyledPlayerView.this.f41941g != null) {
                StyledPlayerView.this.f41941g.setCues(list);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            StyledPlayerView.m45335o((TextureView) view, StyledPlayerView.this.f41959y);
        }

        @Override // p640tb.InterfaceC18838r2.d
        public void onPlayWhenReadyChanged(boolean z10, int i10) {
            StyledPlayerView.this.m45344H();
            StyledPlayerView.this.m45346J();
        }

        @Override // p640tb.InterfaceC18838r2.d
        public void onPlaybackStateChanged(int i10) {
            StyledPlayerView.this.m45344H();
            StyledPlayerView.this.m45347K();
            StyledPlayerView.this.m45346J();
        }

        @Override // p640tb.InterfaceC18838r2.d
        public void onPositionDiscontinuity(InterfaceC18838r2.e eVar, InterfaceC18838r2.e eVar2, int i10) {
            if (StyledPlayerView.this.m45356w() && StyledPlayerView.this.f41957w) {
                StyledPlayerView.this.m45354u();
            }
        }

        @Override // p640tb.InterfaceC18838r2.d
        public void onRenderedFirstFrame() {
            if (StyledPlayerView.this.f41937c != null) {
                StyledPlayerView.this.f41937c.setVisibility(4);
            }
        }

        @Override // p640tb.InterfaceC18838r2.d
        public void onTracksInfoChanged(C18834q3 c18834q3) {
            InterfaceC18838r2 interfaceC18838r2 = (InterfaceC18838r2) C15678a.m80393e(StyledPlayerView.this.f41947m);
            AbstractC18809l3 abstractC18809l3Mo91547m = interfaceC18838r2.mo91547m();
            if (abstractC18809l3Mo91547m.m91354u()) {
                this.f41962b = null;
            } else if (interfaceC18838r2.mo91520C().m91502b().isEmpty()) {
                Object obj = this.f41962b;
                if (obj != null) {
                    int iMo88169f = abstractC18809l3Mo91547m.mo88169f(obj);
                    if (iMo88169f != -1) {
                        if (interfaceC18838r2.mo91552t() == abstractC18809l3Mo91547m.m91350j(iMo88169f, this.f41961a).f95541c) {
                            return;
                        }
                    }
                    this.f41962b = null;
                }
            } else {
                this.f41962b = abstractC18809l3Mo91547m.mo88086k(interfaceC18838r2.mo91549o(), this.f41961a, true).f95540b;
            }
            StyledPlayerView.this.m45348L(false);
        }

        @Override // p640tb.InterfaceC18838r2.d
        public void onVideoSizeChanged(C15977z c15977z) {
            StyledPlayerView.this.m45343G();
        }

        @Override // com.google.android.exoplayer2.p251ui.C8597d.m
        /* JADX INFO: renamed from: p */
        public void mo45360p(int i10) {
            StyledPlayerView.this.m45345I();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StyledPlayerView(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        int integer;
        int i13;
        boolean z14;
        int i14;
        int i15;
        boolean z15;
        boolean z16;
        int i16;
        boolean z17;
        super(context, attributeSet, i10);
        ViewOnLayoutChangeListenerC8589a viewOnLayoutChangeListenerC8589a = new ViewOnLayoutChangeListenerC8589a();
        this.f41935a = viewOnLayoutChangeListenerC8589a;
        if (isInEditMode()) {
            this.f41936b = null;
            this.f41937c = null;
            this.f41938d = null;
            this.f41939e = false;
            this.f41940f = null;
            this.f41941g = null;
            this.f41942h = null;
            this.f41943i = null;
            this.f41944j = null;
            this.f41945k = null;
            this.f41946l = null;
            ImageView imageView = new ImageView(context);
            if (C15703m0.f83822a >= 23) {
                m45337r(getResources(), imageView);
            } else {
                m45336q(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i17 = R$layout.exo_styled_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.StyledPlayerView, i10, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R$styleable.StyledPlayerView_shutter_background_color);
                int color = typedArrayObtainStyledAttributes.getColor(R$styleable.StyledPlayerView_shutter_background_color, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.StyledPlayerView_player_layout_id, i17);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerView_use_artwork, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.StyledPlayerView_default_artwork, 0);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerView_use_controller, true);
                int i18 = typedArrayObtainStyledAttributes.getInt(R$styleable.StyledPlayerView_surface_type, 1);
                int i19 = typedArrayObtainStyledAttributes.getInt(R$styleable.StyledPlayerView_resize_mode, 0);
                int i20 = typedArrayObtainStyledAttributes.getInt(R$styleable.StyledPlayerView_show_timeout, 5000);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerView_hide_on_touch, true);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerView_auto_show, true);
                integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.StyledPlayerView_show_buffering, 0);
                this.f41953s = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerView_keep_content_on_player_reset, this.f41953s);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.StyledPlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                i17 = resourceId;
                i12 = i20;
                z15 = z22;
                z13 = z19;
                i11 = i18;
                i13 = i19;
                z12 = z18;
                i15 = resourceId2;
                z14 = zHasValue;
                i14 = color;
                z11 = z20;
                z10 = z21;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            i11 = 1;
            z10 = true;
            z11 = true;
            z12 = true;
            z13 = true;
            i12 = 5000;
            integer = 0;
            i13 = 0;
            z14 = false;
            i14 = 0;
            i15 = 0;
            z15 = true;
        }
        LayoutInflater.from(context).inflate(i17, this);
        setDescendantFocusability(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R$id.exo_content_frame);
        this.f41936b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m45320B(aspectRatioFrameLayout, i13);
        }
        View viewFindViewById = findViewById(R$id.exo_shutter);
        this.f41937c = viewFindViewById;
        if (viewFindViewById != null && z14) {
            viewFindViewById.setBackgroundColor(i14);
        }
        if (aspectRatioFrameLayout == null || i11 == 0) {
            this.f41938d = null;
            z16 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i11 != 2) {
                if (i11 == 3) {
                    try {
                        int i21 = C16461l.f85911m;
                        this.f41938d = (View) C16461l.class.getConstructor(Context.class).newInstance(context);
                        z17 = true;
                    } catch (Exception e10) {
                        C3119f0.m13693a("spherical_gl_surface_view requires an ExoPlayer dependency", e10);
                        throw r5;
                    }
                } else if (i11 != 4) {
                    this.f41938d = new SurfaceView(context);
                } else {
                    try {
                        int i22 = C15960i.f84567b;
                        this.f41938d = (View) C15960i.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e11) {
                        C3119f0.m13693a("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                        throw r5;
                    }
                }
                this.f41938d.setLayoutParams(layoutParams);
                this.f41938d.setOnClickListener(viewOnLayoutChangeListenerC8589a);
                this.f41938d.setClickable(false);
                aspectRatioFrameLayout.addView(this.f41938d, 0);
                z16 = z17;
            } else {
                this.f41938d = new TextureView(context);
            }
            z17 = false;
            this.f41938d.setLayoutParams(layoutParams);
            this.f41938d.setOnClickListener(viewOnLayoutChangeListenerC8589a);
            this.f41938d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f41938d, 0);
            z16 = z17;
        }
        this.f41939e = z16;
        this.f41945k = (FrameLayout) findViewById(R$id.exo_ad_overlay);
        this.f41946l = (FrameLayout) findViewById(R$id.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(R$id.exo_artwork);
        this.f41940f = imageView2;
        this.f41950p = z12 && imageView2 != null;
        if (i15 != 0) {
            this.f41951q = C14715a.m76423d(getContext(), i15);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R$id.exo_subtitles);
        this.f41941g = subtitleView;
        if (subtitleView != null) {
            subtitleView.m45364s();
            subtitleView.m45365w();
        }
        View viewFindViewById2 = findViewById(R$id.exo_buffering);
        this.f41942h = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f41952r = integer;
        TextView textView = (TextView) findViewById(R$id.exo_error_message);
        this.f41943i = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C8597d c8597d = (C8597d) findViewById(R$id.exo_controller);
        View viewFindViewById3 = findViewById(R$id.exo_controller_placeholder);
        if (c8597d != null) {
            this.f41944j = c8597d;
            i16 = 0;
        } else if (viewFindViewById3 != null) {
            i16 = 0;
            C8597d c8597d2 = new C8597d(context, null, 0, attributeSet);
            this.f41944j = c8597d2;
            c8597d2.setId(R$id.exo_controller);
            c8597d2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(c8597d2, iIndexOfChild);
        } else {
            i16 = 0;
            this.f41944j = null;
        }
        C8597d c8597d3 = this.f41944j;
        this.f41955u = c8597d3 != null ? i12 : i16;
        this.f41958x = z11;
        this.f41956v = z10;
        this.f41957w = z15;
        this.f41948n = (!z13 || c8597d3 == null) ? i16 : 1;
        if (c8597d3 != null) {
            c8597d3.m45481c0();
            this.f41944j.m45473S(viewOnLayoutChangeListenerC8589a);
        }
        m45345I();
    }

    /* JADX INFO: renamed from: B */
    public static void m45320B(AspectRatioFrameLayout aspectRatioFrameLayout, int i10) {
        aspectRatioFrameLayout.setResizeMode(i10);
    }

    /* JADX INFO: renamed from: o */
    public static void m45335o(TextureView textureView, int i10) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != LlmConfig.TEMPERATURE_MIN && height != LlmConfig.TEMPERATURE_MIN && i10 != 0) {
            float f10 = width / 2.0f;
            float f11 = height / 2.0f;
            matrix.postRotate(i10, f10, f11);
            RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f10, f11);
        }
        textureView.setTransform(matrix);
    }

    /* JADX INFO: renamed from: q */
    public static void m45336q(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color));
    }

    /* JADX INFO: renamed from: r */
    public static void m45337r(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color, null));
    }

    /* JADX INFO: renamed from: A */
    public final boolean m45338A(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m45358y(this.f41936b, intrinsicWidth / intrinsicHeight);
                this.f41940f.setImageDrawable(drawable);
                this.f41940f.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m45339C() {
        InterfaceC18838r2 interfaceC18838r2 = this.f41947m;
        if (interfaceC18838r2 == null) {
            return true;
        }
        int playbackState = interfaceC18838r2.getPlaybackState();
        if (!this.f41956v || this.f41947m.mo91547m().m91354u()) {
            return false;
        }
        return playbackState == 1 || playbackState == 4 || !((InterfaceC18838r2) C15678a.m80393e(this.f41947m)).mo91548n();
    }

    /* JADX INFO: renamed from: D */
    public void m45340D() {
        m45341E(m45339C());
    }

    /* JADX INFO: renamed from: E */
    public final void m45341E(boolean z10) {
        if (m45350N()) {
            this.f41944j.setShowTimeoutMs(z10 ? 0 : this.f41955u);
            this.f41944j.m45494r0();
        }
    }

    /* JADX INFO: renamed from: F */
    public final boolean m45342F() {
        if (m45350N() && this.f41947m != null) {
            if (!this.f41944j.m45483f0()) {
                m45357x(true);
                return true;
            }
            if (this.f41958x) {
                this.f41944j.m45480b0();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public final void m45343G() {
        InterfaceC18838r2 interfaceC18838r2 = this.f41947m;
        C15977z c15977zMo91529N = interfaceC18838r2 != null ? interfaceC18838r2.mo91529N() : C15977z.f84639e;
        int i10 = c15977zMo91529N.f84641a;
        int i11 = c15977zMo91529N.f84642b;
        int i12 = c15977zMo91529N.f84643c;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        float f11 = (i11 == 0 || i10 == 0) ? 0.0f : (i10 * c15977zMo91529N.f84644d) / i11;
        View view = this.f41938d;
        if (view instanceof TextureView) {
            if (f11 > LlmConfig.TEMPERATURE_MIN && (i12 == 90 || i12 == 270)) {
                f11 = 1.0f / f11;
            }
            if (this.f41959y != 0) {
                view.removeOnLayoutChangeListener(this.f41935a);
            }
            this.f41959y = i12;
            if (i12 != 0) {
                this.f41938d.addOnLayoutChangeListener(this.f41935a);
            }
            m45335o((TextureView) this.f41938d, this.f41959y);
        }
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f41936b;
        if (!this.f41939e) {
            f10 = f11;
        }
        m45358y(aspectRatioFrameLayout, f10);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    /* JADX INFO: renamed from: H */
    public final void m45344H() {
        boolean z10;
        if (this.f41942h != null) {
            InterfaceC18838r2 interfaceC18838r2 = this.f41947m;
            if (interfaceC18838r2 == null || interfaceC18838r2.getPlaybackState() != 2) {
                z10 = false;
            } else {
                int i10 = this.f41952r;
                z10 = true;
                if (i10 != 2 && (i10 != 1 || !this.f41947m.mo91548n())) {
                    z10 = false;
                }
            }
            this.f41942h.setVisibility(z10 ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m45345I() {
        C8597d c8597d = this.f41944j;
        if (c8597d == null || !this.f41948n) {
            setContentDescription(null);
        } else if (c8597d.m45483f0()) {
            setContentDescription(this.f41958x ? getResources().getString(R$string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R$string.exo_controls_show));
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m45346J() {
        if (m45356w() && this.f41957w) {
            m45354u();
        } else {
            m45357x(false);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m45347K() {
        TextView textView = this.f41943i;
        if (textView != null) {
            CharSequence charSequence = this.f41954t;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f41943i.setVisibility(0);
            } else {
                InterfaceC18838r2 interfaceC18838r2 = this.f41947m;
                if (interfaceC18838r2 != null) {
                    interfaceC18838r2.mo91541d();
                }
                this.f41943i.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m45348L(boolean z10) {
        InterfaceC18838r2 interfaceC18838r2 = this.f41947m;
        if (interfaceC18838r2 == null || interfaceC18838r2.mo91520C().m91502b().isEmpty()) {
            if (this.f41953s) {
                return;
            }
            m45353t();
            m45351p();
            return;
        }
        if (z10 && !this.f41953s) {
            m45351p();
        }
        if (interfaceC18838r2.mo91520C().m91503c(2)) {
            m45353t();
            return;
        }
        m45351p();
        if (m45349M() && (m45359z(interfaceC18838r2.mo91536W()) || m45338A(this.f41951q))) {
            return;
        }
        m45353t();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m45349M() {
        if (!this.f41950p) {
            return false;
        }
        C15678a.m80396h(this.f41940f);
        return true;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m45350N() {
        if (!this.f41948n) {
            return false;
        }
        C15678a.m80396h(this.f41944j);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        InterfaceC18838r2 interfaceC18838r2 = this.f41947m;
        if (interfaceC18838r2 != null && interfaceC18838r2.mo91539b()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zM45355v = m45355v(keyEvent.getKeyCode());
        if (zM45355v && m45350N() && !this.f41944j.m45483f0()) {
            m45357x(true);
            return true;
        }
        if (m45352s(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            m45357x(true);
            return true;
        }
        if (zM45355v && m45350N()) {
            m45357x(true);
        }
        return false;
    }

    public List<C14839a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f41946l;
        if (frameLayout != null) {
            arrayList.add(new C14839a(frameLayout, 4, "Transparent overlay does not impact viewability"));
        }
        C8597d c8597d = this.f41944j;
        if (c8597d != null) {
            arrayList.add(new C14839a(c8597d, 1));
        }
        return AbstractC15407z.m79735w(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C15678a.m80397i(this.f41945k, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f41956v;
    }

    public boolean getControllerHideOnTouch() {
        return this.f41958x;
    }

    public int getControllerShowTimeoutMs() {
        return this.f41955u;
    }

    public Drawable getDefaultArtwork() {
        return this.f41951q;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f41946l;
    }

    public InterfaceC18838r2 getPlayer() {
        return this.f41947m;
    }

    public int getResizeMode() {
        C15678a.m80396h(this.f41936b);
        return this.f41936b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f41941g;
    }

    public boolean getUseArtwork() {
        return this.f41950p;
    }

    public boolean getUseController() {
        return this.f41948n;
    }

    public View getVideoSurfaceView() {
        return this.f41938d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m45350N() || this.f41947m == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f41960z = true;
            return true;
        }
        if (action != 1 || !this.f41960z) {
            return false;
        }
        this.f41960z = false;
        return performClick();
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m45350N() || this.f41947m == null) {
            return false;
        }
        m45357x(true);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m45351p() {
        View view = this.f41937c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m45342F();
    }

    /* JADX INFO: renamed from: s */
    public boolean m45352s(KeyEvent keyEvent) {
        return m45350N() && this.f41944j.m45474U(keyEvent);
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.InterfaceC8587b interfaceC8587b) {
        C15678a.m80396h(this.f41936b);
        this.f41936b.setAspectRatioListener(interfaceC8587b);
    }

    public void setControllerAutoShow(boolean z10) {
        this.f41956v = z10;
    }

    public void setControllerHideDuringAds(boolean z10) {
        this.f41957w = z10;
    }

    public void setControllerHideOnTouch(boolean z10) {
        C15678a.m80396h(this.f41944j);
        this.f41958x = z10;
        m45345I();
    }

    public void setControllerOnFullScreenModeChangedListener(C8597d.d dVar) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setOnFullScreenModeChangedListener(dVar);
    }

    public void setControllerShowTimeoutMs(int i10) {
        C15678a.m80396h(this.f41944j);
        this.f41955u = i10;
        if (this.f41944j.m45483f0()) {
            m45340D();
        }
    }

    public void setControllerVisibilityListener(C8597d.m mVar) {
        C15678a.m80396h(this.f41944j);
        C8597d.m mVar2 = this.f41949o;
        if (mVar2 == mVar) {
            return;
        }
        if (mVar2 != null) {
            this.f41944j.m45489m0(mVar2);
        }
        this.f41949o = mVar;
        if (mVar != null) {
            this.f41944j.m45473S(mVar);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C15678a.m80394f(this.f41943i != null);
        this.f41954t = charSequence;
        m45347K();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f41951q != drawable) {
            this.f41951q = drawable;
            m45348L(false);
        }
    }

    public void setErrorMessageProvider(InterfaceC15698k<? super C18818n2> interfaceC15698k) {
        if (interfaceC15698k != null) {
            m45347K();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z10) {
        if (this.f41953s != z10) {
            this.f41953s = z10;
            m45348L(false);
        }
    }

    public void setPlayer(InterfaceC18838r2 interfaceC18838r2) {
        C15678a.m80394f(Looper.myLooper() == Looper.getMainLooper());
        C15678a.m80389a(interfaceC18838r2 == null || interfaceC18838r2.mo91521D() == Looper.getMainLooper());
        InterfaceC18838r2 interfaceC18838r3 = this.f41947m;
        if (interfaceC18838r3 == interfaceC18838r2) {
            return;
        }
        if (interfaceC18838r3 != null) {
            interfaceC18838r3.mo91532Q(this.f41935a);
            View view = this.f41938d;
            if (view instanceof TextureView) {
                interfaceC18838r3.mo91528M((TextureView) view);
            } else if (view instanceof SurfaceView) {
                interfaceC18838r3.mo91534S((SurfaceView) view);
            }
        }
        SubtitleView subtitleView = this.f41941g;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f41947m = interfaceC18838r2;
        if (m45350N()) {
            this.f41944j.setPlayer(interfaceC18838r2);
        }
        m45344H();
        m45347K();
        m45348L(true);
        if (interfaceC18838r2 == null) {
            m45354u();
            return;
        }
        if (interfaceC18838r2.mo91057B(27)) {
            View view2 = this.f41938d;
            if (view2 instanceof TextureView) {
                interfaceC18838r2.mo91523G((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                interfaceC18838r2.mo91556y((SurfaceView) view2);
            }
            m45343G();
        }
        if (this.f41941g != null && interfaceC18838r2.mo91057B(28)) {
            this.f41941g.setCues(interfaceC18838r2.mo91519A());
        }
        interfaceC18838r2.mo91530O(this.f41935a);
        m45357x(false);
    }

    public void setRepeatToggleModes(int i10) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setRepeatToggleModes(i10);
    }

    public void setResizeMode(int i10) {
        C15678a.m80396h(this.f41936b);
        this.f41936b.setResizeMode(i10);
    }

    public void setShowBuffering(int i10) {
        if (this.f41952r != i10) {
            this.f41952r = i10;
            m45344H();
        }
    }

    public void setShowFastForwardButton(boolean z10) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setShowFastForwardButton(z10);
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setShowMultiWindowTimeBar(z10);
    }

    public void setShowNextButton(boolean z10) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setShowNextButton(z10);
    }

    public void setShowPreviousButton(boolean z10) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setShowPreviousButton(z10);
    }

    public void setShowRewindButton(boolean z10) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setShowRewindButton(z10);
    }

    public void setShowShuffleButton(boolean z10) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setShowShuffleButton(z10);
    }

    public void setShowSubtitleButton(boolean z10) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setShowSubtitleButton(z10);
    }

    public void setShowVrButton(boolean z10) {
        C15678a.m80396h(this.f41944j);
        this.f41944j.setShowVrButton(z10);
    }

    public void setShutterBackgroundColor(int i10) {
        View view = this.f41937c;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public void setUseArtwork(boolean z10) {
        C15678a.m80394f((z10 && this.f41940f == null) ? false : true);
        if (this.f41950p != z10) {
            this.f41950p = z10;
            m45348L(false);
        }
    }

    public void setUseController(boolean z10) {
        C15678a.m80394f((z10 && this.f41944j == null) ? false : true);
        if (this.f41948n == z10) {
            return;
        }
        this.f41948n = z10;
        boolean zM45350N = m45350N();
        C8597d c8597d = this.f41944j;
        if (zM45350N) {
            c8597d.setPlayer(this.f41947m);
        } else if (c8597d != null) {
            c8597d.m45480b0();
            this.f41944j.setPlayer(null);
        }
        m45345I();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.f41938d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m45353t() {
        ImageView imageView = this.f41940f;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f41940f.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m45354u() {
        C8597d c8597d = this.f41944j;
        if (c8597d != null) {
            c8597d.m45480b0();
        }
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: v */
    public final boolean m45355v(int i10) {
        return i10 == 19 || i10 == 270 || i10 == 22 || i10 == 271 || i10 == 20 || i10 == 269 || i10 == 21 || i10 == 268 || i10 == 23;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m45356w() {
        InterfaceC18838r2 interfaceC18838r2 = this.f41947m;
        return interfaceC18838r2 != null && interfaceC18838r2.mo91539b() && this.f41947m.mo91548n();
    }

    /* JADX INFO: renamed from: x */
    public final void m45357x(boolean z10) {
        if (!(m45356w() && this.f41957w) && m45350N()) {
            boolean z11 = this.f41944j.m45483f0() && this.f41944j.getShowTimeoutMs() <= 0;
            boolean zM45339C = m45339C();
            if (z10 || z11 || zM45339C) {
                m45341E(zM45339C);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m45358y(AspectRatioFrameLayout aspectRatioFrameLayout, float f10) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f10);
        }
    }

    /* JADX INFO: renamed from: z */
    public final boolean m45359z(C18758b2 c18758b2) {
        byte[] bArr = c18758b2.f95231k;
        if (bArr == null) {
            return false;
        }
        return m45338A(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    public StyledPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
