package com.yalantis.ucrop;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC0506a;
import androidx.appcompat.app.AbstractC0512g;
import androidx.appcompat.app.ActivityC0509d;
import androidx.appcompat.widget.Toolbar;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import com.zijun.voicelib.llm.LlmConfig;
import fk.C13732a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p310ek.InterfaceC13392a;
import p355h.C14083a;
import p398ik.C14638e;
import p398ik.C14640g;
import p398ik.C14643j;
import p398ik.C14645l;
import p402j1.C14715a;
import p621s5.AbstractC18382j;
import p621s5.C18364a;
import p621s5.C18395r;

/* JADX INFO: loaded from: classes5.dex */
public class UCropActivity extends ActivityC0509d {

    /* JADX INFO: renamed from: M */
    public static final Bitmap.CompressFormat f69212M = Bitmap.CompressFormat.JPEG;

    /* JADX INFO: renamed from: A */
    public TextView f69213A;

    /* JADX INFO: renamed from: B */
    public View f69214B;

    /* JADX INFO: renamed from: C */
    public AbstractC18382j f69215C;

    /* JADX INFO: renamed from: G */
    public boolean f69219G;

    /* JADX INFO: renamed from: H */
    public boolean f69220H;

    /* JADX INFO: renamed from: I */
    public boolean f69221I;

    /* JADX INFO: renamed from: J */
    public boolean f69222J;

    /* JADX INFO: renamed from: a */
    public String f69225a;

    /* JADX INFO: renamed from: b */
    public int f69226b;

    /* JADX INFO: renamed from: c */
    public int f69227c;

    /* JADX INFO: renamed from: d */
    public int f69228d;

    /* JADX INFO: renamed from: e */
    public int f69229e;

    /* JADX INFO: renamed from: f */
    public int f69230f;

    /* JADX INFO: renamed from: g */
    public int f69231g;

    /* JADX INFO: renamed from: h */
    public int f69232h;

    /* JADX INFO: renamed from: i */
    public int f69233i;

    /* JADX INFO: renamed from: j */
    public int f69234j;

    /* JADX INFO: renamed from: k */
    public int f69235k;

    /* JADX INFO: renamed from: l */
    public boolean f69236l;

    /* JADX INFO: renamed from: n */
    public RelativeLayout f69238n;

    /* JADX INFO: renamed from: o */
    public UCropView f69239o;

    /* JADX INFO: renamed from: p */
    public GestureCropImageView f69240p;

    /* JADX INFO: renamed from: q */
    public OverlayView f69241q;

    /* JADX INFO: renamed from: r */
    public ViewGroup f69242r;

    /* JADX INFO: renamed from: s */
    public ViewGroup f69243s;

    /* JADX INFO: renamed from: t */
    public ViewGroup f69244t;

    /* JADX INFO: renamed from: u */
    public ViewGroup f69245u;

    /* JADX INFO: renamed from: v */
    public ViewGroup f69246v;

    /* JADX INFO: renamed from: w */
    public ViewGroup f69247w;

    /* JADX INFO: renamed from: z */
    public TextView f69250z;

    /* JADX INFO: renamed from: m */
    public boolean f69237m = true;

    /* JADX INFO: renamed from: x */
    public List<ViewGroup> f69248x = new ArrayList();

    /* JADX INFO: renamed from: y */
    public List<AspectRatioTextView> f69249y = new ArrayList();

    /* JADX INFO: renamed from: D */
    public Bitmap.CompressFormat f69216D = f69212M;

    /* JADX INFO: renamed from: E */
    public int f69217E = 90;

    /* JADX INFO: renamed from: F */
    public int[] f69218F = {1, 2, 3};

    /* JADX INFO: renamed from: K */
    public TransformImageView.InterfaceC12167b f69223K = new C12149a();

    /* JADX INFO: renamed from: L */
    public final View.OnClickListener f69224L = new ViewOnClickListenerC12155g();

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$a */
    public class C12149a implements TransformImageView.InterfaceC12167b {
        public C12149a() {
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.InterfaceC12167b
        /* JADX INFO: renamed from: a */
        public void mo66665a() {
            UCropActivity.this.f69239o.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity uCropActivity = UCropActivity.this;
            uCropActivity.f69214B.setClickable(!uCropActivity.m66645R());
            UCropActivity.this.f69237m = false;
            UCropActivity.this.supportInvalidateOptionsMenu();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.InterfaceC12167b
        /* JADX INFO: renamed from: b */
        public void mo66666b(Exception exc) {
            UCropActivity.this.m66655b0(exc);
            UCropActivity.this.m63284t0();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.InterfaceC12167b
        /* JADX INFO: renamed from: c */
        public void mo66667c(float f10) {
            UCropActivity.this.m66656d0(f10);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.InterfaceC12167b
        /* JADX INFO: renamed from: d */
        public void mo66668d(float f10) {
            UCropActivity.this.m66651X(f10);
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$b */
    public class ViewOnClickListenerC12150b implements View.OnClickListener {
        public ViewOnClickListenerC12150b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.f69240p.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).m66750f(view.isSelected()));
            UCropActivity.this.f69240p.m66746x();
            if (view.isSelected()) {
                return;
            }
            for (ViewGroup viewGroup : UCropActivity.this.f69248x) {
                viewGroup.setSelected(viewGroup == view);
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$c */
    public class C12151c implements HorizontalProgressWheelView.InterfaceC12171a {
        public C12151c() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.InterfaceC12171a
        /* JADX INFO: renamed from: a */
        public void mo66669a() {
            UCropActivity.this.f69240p.m66746x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.InterfaceC12171a
        /* JADX INFO: renamed from: b */
        public void mo66670b() {
            UCropActivity.this.f69240p.m66740r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.InterfaceC12171a
        /* JADX INFO: renamed from: c */
        public void mo66671c(float f10, float f11) {
            UCropActivity.this.f69240p.m66744v(f10 / 42.0f);
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$d */
    public class ViewOnClickListenerC12152d implements View.OnClickListener {
        public ViewOnClickListenerC12152d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m66648U();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$e */
    public class ViewOnClickListenerC12153e implements View.OnClickListener {
        public ViewOnClickListenerC12153e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UCropActivity.this.m66649V(90);
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$f */
    public class C12154f implements HorizontalProgressWheelView.InterfaceC12171a {
        public C12154f() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.InterfaceC12171a
        /* JADX INFO: renamed from: a */
        public void mo66669a() {
            UCropActivity.this.f69240p.m66746x();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.InterfaceC12171a
        /* JADX INFO: renamed from: b */
        public void mo66670b() {
            UCropActivity.this.f69240p.m66740r();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.InterfaceC12171a
        /* JADX INFO: renamed from: c */
        public void mo66671c(float f10, float f11) {
            UCropActivity uCropActivity = UCropActivity.this;
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                uCropActivity.f69240p.m66733A(UCropActivity.this.f69240p.getCurrentScale() + (f10 * ((UCropActivity.this.f69240p.getMaxScale() - UCropActivity.this.f69240p.getMinScale()) / 15000.0f)));
            } else {
                uCropActivity.f69240p.m66735C(UCropActivity.this.f69240p.getCurrentScale() + (f10 * ((UCropActivity.this.f69240p.getMaxScale() - UCropActivity.this.f69240p.getMinScale()) / 15000.0f)));
            }
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$g */
    public class ViewOnClickListenerC12155g implements View.OnClickListener {
        public ViewOnClickListenerC12155g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.isSelected()) {
                return;
            }
            UCropActivity.this.m66658f0(view.getId());
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$h */
    public class C12156h implements InterfaceC13392a {
        public C12156h() {
        }

        @Override // p310ek.InterfaceC13392a
        /* JADX INFO: renamed from: a */
        public void mo66672a(Uri uri, int i10, int i11, int i12, int i13) {
            UCropActivity uCropActivity = UCropActivity.this;
            uCropActivity.mo66616c0(uri, uCropActivity.f69240p.getTargetAspectRatio(), i10, i11, i12, i13);
            if (UCropActivity.this.m66641N() instanceof PictureMultiCuttingActivity) {
                return;
            }
            UCropActivity.this.m63284t0();
        }

        @Override // p310ek.InterfaceC13392a
        /* JADX INFO: renamed from: b */
        public void mo66673b(Throwable th2) {
            UCropActivity.this.m66655b0(th2);
            UCropActivity.this.m63284t0();
        }
    }

    static {
        AbstractC0512g.m1962J(true);
    }

    /* JADX INFO: renamed from: H */
    public void m66636H() {
        if (this.f69214B == null) {
            this.f69214B = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, R$id.toolbar);
            this.f69214B.setLayoutParams(layoutParams);
            this.f69214B.setClickable(true);
        }
        ((RelativeLayout) findViewById(R$id.ucrop_photobox)).addView(this.f69214B);
    }

    /* JADX INFO: renamed from: I */
    public final void m66637I(int i10) {
        C18395r.m89304a((ViewGroup) findViewById(R$id.ucrop_photobox), this.f69215C);
        this.f69244t.findViewById(R$id.text_view_scale).setVisibility(i10 == R$id.state_scale ? 0 : 8);
        this.f69242r.findViewById(R$id.text_view_crop).setVisibility(i10 == R$id.state_aspect_ratio ? 0 : 8);
        this.f69243s.findViewById(R$id.text_view_rotate).setVisibility(i10 == R$id.state_rotate ? 0 : 8);
    }

    /* JADX INFO: renamed from: J */
    public void m66638J() {
        finish();
        m66640M();
    }

    /* JADX INFO: renamed from: K */
    public void m66639K() {
        this.f69214B.setClickable(true);
        this.f69237m = true;
        supportInvalidateOptionsMenu();
        this.f69240p.m66741s(this.f69216D, this.f69217E, new C12156h());
    }

    /* JADX INFO: renamed from: M */
    public void m66640M() {
        int intExtra = getIntent().getIntExtra(C12158b.a.EXTRA_WINDOW_EXIT_ANIMATION, 0);
        int i10 = R$anim.ucrop_anim_fade_in;
        if (intExtra == 0) {
            intExtra = R$anim.ucrop_close;
        }
        overridePendingTransition(i10, intExtra);
    }

    /* JADX INFO: renamed from: N */
    public Activity m66641N() {
        return this;
    }

    /* JADX INFO: renamed from: O */
    public final void m66642O(Intent intent) {
        this.f69222J = intent.getBooleanExtra(C12158b.a.EXTRA_UCROP_WIDGET_CROP_OPEN_WHITE_STATUSBAR, false);
        this.f69228d = intent.getIntExtra(C12158b.a.EXTRA_STATUS_BAR_COLOR, C14715a.m76421b(this, R$color.ucrop_color_statusbar));
        int intExtra = intent.getIntExtra(C12158b.a.EXTRA_TOOL_BAR_COLOR, C14715a.m76421b(this, R$color.ucrop_color_toolbar));
        this.f69227c = intExtra;
        if (intExtra == 0) {
            this.f69227c = C14715a.m76421b(this, R$color.ucrop_color_toolbar);
        }
        if (this.f69228d == 0) {
            this.f69228d = C14715a.m76421b(this, R$color.ucrop_color_statusbar);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m66643P() {
        C13732a.m73126a(this, this.f69228d, this.f69227c, this.f69222J);
    }

    /* JADX INFO: renamed from: Q */
    public final void m66644Q() {
        this.f69238n = (RelativeLayout) findViewById(R$id.ucrop_photobox);
        UCropView uCropView = (UCropView) findViewById(R$id.ucrop);
        this.f69239o = uCropView;
        this.f69240p = uCropView.getCropImageView();
        this.f69241q = this.f69239o.getOverlayView();
        this.f69240p.setTransformImageListener(this.f69223K);
        ((ImageView) findViewById(R$id.image_view_logo)).setColorFilter(this.f69235k, PorterDuff.Mode.SRC_ATOP);
        findViewById(R$id.ucrop_frame).setBackgroundColor(this.f69232h);
    }

    /* JADX INFO: renamed from: R */
    public final boolean m66645R() {
        Uri uri = (Uri) getIntent().getParcelableExtra("com.yalantis.ucrop.InputUri");
        if (uri == null) {
            return true;
        }
        return m66646S(uri);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m66646S(Uri uri) {
        boolean zM76225e;
        if (uri == null) {
            return true;
        }
        if (C14640g.m76229i(uri.toString())) {
            zM76225e = C14640g.m76226f(C14640g.m76222b(uri.toString()));
        } else {
            String strM76223c = C14640g.m76223c(this, uri);
            if (strM76223c.endsWith("image/*")) {
                strM76223c = C14640g.m76221a(C14638e.m76200f(this, uri));
            }
            zM76225e = C14640g.m76225e(strM76223c);
        }
        return !zM76225e;
    }

    /* JADX INFO: renamed from: T */
    public final void m66647T(Intent intent) {
        String stringExtra = intent.getStringExtra(C12158b.a.EXTRA_COMPRESSION_FORMAT_NAME);
        Bitmap.CompressFormat compressFormatValueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (compressFormatValueOf == null) {
            compressFormatValueOf = f69212M;
        }
        this.f69216D = compressFormatValueOf;
        this.f69217E = intent.getIntExtra(C12158b.a.EXTRA_COMPRESSION_QUALITY, 90);
        this.f69241q.setDimmedBorderColor(intent.getIntExtra(C12158b.a.EXTRA_DIMMED_LAYER_BORDER_COLOR, getResources().getColor(R$color.ucrop_color_default_crop_frame)));
        this.f69219G = intent.getBooleanExtra(C12158b.a.EXTRA_DRAG_CROP_FRAME, true);
        this.f69241q.setDimmedStrokeWidth(intent.getIntExtra(C12158b.a.EXTRA_CIRCLE_STROKE_WIDTH_LAYER, 1));
        this.f69220H = intent.getBooleanExtra(C12158b.a.EXTRA_SCALE, true);
        this.f69221I = intent.getBooleanExtra(C12158b.a.EXTRA_ROTATE, true);
        int[] intArrayExtra = intent.getIntArrayExtra(C12158b.a.EXTRA_ALLOWED_GESTURES);
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.f69218F = intArrayExtra;
        }
        this.f69240p.setMaxBitmapSize(intent.getIntExtra(C12158b.a.EXTRA_MAX_BITMAP_SIZE, 0));
        this.f69240p.setMaxScaleMultiplier(intent.getFloatExtra(C12158b.a.EXTRA_MAX_SCALE_MULTIPLIER, 10.0f));
        this.f69240p.setImageToWrapCropBoundsAnimDuration(intent.getIntExtra(C12158b.a.EXTRA_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, 500));
        this.f69241q.setFreestyleCropEnabled(intent.getBooleanExtra(C12158b.a.EXTRA_FREE_STYLE_CROP, false));
        this.f69241q.setDragFrame(this.f69219G);
        this.f69241q.setDimmedColor(intent.getIntExtra(C12158b.a.EXTRA_DIMMED_LAYER_COLOR, getResources().getColor(R$color.ucrop_color_default_dimmed)));
        this.f69241q.setCircleDimmedLayer(intent.getBooleanExtra(C12158b.a.EXTRA_CIRCLE_DIMMED_LAYER, false));
        this.f69241q.setShowCropFrame(intent.getBooleanExtra(C12158b.a.EXTRA_SHOW_CROP_FRAME, true));
        this.f69241q.setCropFrameColor(intent.getIntExtra(C12158b.a.EXTRA_CROP_FRAME_COLOR, getResources().getColor(R$color.ucrop_color_default_crop_frame)));
        this.f69241q.setCropFrameStrokeWidth(intent.getIntExtra(C12158b.a.EXTRA_CROP_FRAME_STROKE_WIDTH, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width)));
        this.f69241q.setShowCropGrid(intent.getBooleanExtra(C12158b.a.EXTRA_SHOW_CROP_GRID, true));
        this.f69241q.setCropGridRowCount(intent.getIntExtra(C12158b.a.EXTRA_CROP_GRID_ROW_COUNT, 2));
        this.f69241q.setCropGridColumnCount(intent.getIntExtra(C12158b.a.EXTRA_CROP_GRID_COLUMN_COUNT, 2));
        this.f69241q.setCropGridColor(intent.getIntExtra(C12158b.a.EXTRA_CROP_GRID_COLOR, getResources().getColor(R$color.ucrop_color_default_crop_grid)));
        this.f69241q.setCropGridStrokeWidth(intent.getIntExtra(C12158b.a.EXTRA_CROP_GRID_STROKE_WIDTH, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_grid_stoke_width)));
        float floatExtra = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioX", LlmConfig.TEMPERATURE_MIN);
        float floatExtra2 = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioY", LlmConfig.TEMPERATURE_MIN);
        int intExtra = intent.getIntExtra(C12158b.a.EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT, 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(C12158b.a.EXTRA_ASPECT_RATIO_OPTIONS);
        if (floatExtra > LlmConfig.TEMPERATURE_MIN && floatExtra2 > LlmConfig.TEMPERATURE_MIN) {
            ViewGroup viewGroup = this.f69242r;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.f69240p.setTargetAspectRatio(floatExtra / floatExtra2);
        } else if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
            this.f69240p.setTargetAspectRatio(LlmConfig.TEMPERATURE_MIN);
        } else {
            this.f69240p.setTargetAspectRatio(((AspectRatio) parcelableArrayListExtra.get(intExtra)).getAspectRatioX() / ((AspectRatio) parcelableArrayListExtra.get(intExtra)).getAspectRatioY());
        }
        int intExtra2 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeX", 0);
        int intExtra3 = intent.getIntExtra("com.yalantis.ucrop.MaxSizeY", 0);
        if (intExtra2 <= 0 || intExtra3 <= 0) {
            return;
        }
        this.f69240p.setMaxResultImageSizeX(intExtra2);
        this.f69240p.setMaxResultImageSizeY(intExtra3);
    }

    /* JADX INFO: renamed from: U */
    public final void m66648U() {
        GestureCropImageView gestureCropImageView = this.f69240p;
        gestureCropImageView.m66744v(-gestureCropImageView.getCurrentAngle());
        this.f69240p.m66746x();
    }

    /* JADX INFO: renamed from: V */
    public final void m66649V(int i10) {
        this.f69240p.m66744v(i10);
        this.f69240p.m66746x();
    }

    /* JADX INFO: renamed from: W */
    public final void m66650W(int i10) {
        if (m66645R()) {
            GestureCropImageView gestureCropImageView = this.f69240p;
            boolean z10 = this.f69220H;
            boolean z11 = false;
            if (z10 && this.f69236l) {
                int i11 = this.f69218F[i10];
                z10 = i11 == 3 || i11 == 1;
            }
            gestureCropImageView.setScaleEnabled(z10);
            GestureCropImageView gestureCropImageView2 = this.f69240p;
            boolean z12 = this.f69221I;
            if (z12 && this.f69236l) {
                int i12 = this.f69218F[i10];
                if (i12 == 3 || i12 == 2) {
                    z11 = true;
                }
            } else {
                z11 = z12;
            }
            gestureCropImageView2.setRotateEnabled(z11);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m66651X(float f10) {
        TextView textView = this.f69250z;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(f10)));
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m66652Y(Intent intent) {
        Uri uri = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.InputUri");
        Uri uri2 = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
        m66647T(intent);
        if (uri == null || uri2 == null) {
            m66655b0(new NullPointerException(getString(R$string.ucrop_error_input_data_is_absent)));
            m63284t0();
            return;
        }
        try {
            boolean zM66646S = m66646S(uri);
            this.f69240p.setRotateEnabled(zM66646S ? this.f69221I : zM66646S);
            GestureCropImageView gestureCropImageView = this.f69240p;
            if (zM66646S) {
                zM66646S = this.f69220H;
            }
            gestureCropImageView.setScaleEnabled(zM66646S);
            this.f69240p.m66724l(uri, uri2);
        } catch (Exception e10) {
            m66655b0(e10);
            m63284t0();
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m66653Z() {
        if (!this.f69236l) {
            m66650W(0);
        } else if (this.f69242r.getVisibility() == 0) {
            m66658f0(R$id.state_aspect_ratio);
        } else {
            m66658f0(R$id.state_scale);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m66654a0() {
        int intExtra = getIntent().getIntExtra(C12158b.a.EXTRA_NAV_BAR_COLOR, 0);
        if (intExtra != 0) {
            getWindow().setNavigationBarColor(intExtra);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m66655b0(Throwable th2) {
        setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", th2));
    }

    /* JADX INFO: renamed from: c0 */
    public void mo66616c0(Uri uri, float f10, int i10, int i11, int i12, int i13) {
        setResult(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", f10).putExtra("com.yalantis.ucrop.ImageWidth", i12).putExtra("com.yalantis.ucrop.ImageHeight", i13).putExtra("com.yalantis.ucrop.OffsetX", i10).putExtra("com.yalantis.ucrop.OffsetY", i11));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m66656d0(float f10) {
        TextView textView = this.f69213A;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (f10 * 100.0f))));
        }
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: e0 */
    public final void m66657e0(int i10) {
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i10);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m66658f0(int i10) {
        if (this.f69236l) {
            this.f69242r.setSelected(i10 == R$id.state_aspect_ratio);
            this.f69243s.setSelected(i10 == R$id.state_rotate);
            this.f69244t.setSelected(i10 == R$id.state_scale);
            this.f69245u.setVisibility(i10 == R$id.state_aspect_ratio ? 0 : 8);
            this.f69246v.setVisibility(i10 == R$id.state_rotate ? 0 : 8);
            this.f69247w.setVisibility(i10 == R$id.state_scale ? 0 : 8);
            m66637I(i10);
            if (i10 == R$id.state_scale) {
                m66650W(0);
            } else if (i10 == R$id.state_rotate) {
                m66650W(1);
            } else {
                m66650W(2);
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m66659g0() {
        m66657e0(this.f69228d);
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        toolbar.setBackgroundColor(this.f69227c);
        toolbar.setTitleTextColor(this.f69231g);
        TextView textView = (TextView) toolbar.findViewById(R$id.toolbar_title);
        textView.setTextColor(this.f69231g);
        textView.setText(this.f69225a);
        Drawable drawableMutate = C14083a.m74069b(this, this.f69233i).mutate();
        drawableMutate.setColorFilter(this.f69231g, PorterDuff.Mode.SRC_ATOP);
        toolbar.setNavigationIcon(drawableMutate);
        setSupportActionBar(toolbar);
        AbstractC0506a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo1937t(false);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m66660h0(Intent intent) {
        int intExtra = intent.getIntExtra(C12158b.a.EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT, 0);
        ArrayList<AspectRatio> parcelableArrayListExtra = intent.getParcelableArrayListExtra(C12158b.a.EXTRA_ASPECT_RATIO_OPTIONS);
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new AspectRatio(getString(R$string.ucrop_label_original).toUpperCase(), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 16.0f, 9.0f));
            intExtra = 2;
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.layout_aspect_ratio);
        int i10 = -1;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        if (m66641N() instanceof PictureMultiCuttingActivity) {
            this.f69249y = new ArrayList();
            this.f69248x = new ArrayList();
        }
        for (AspectRatio aspectRatio : parcelableArrayListExtra) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(R$layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.f69230f);
            aspectRatioTextView.setAspectRatio(aspectRatio);
            this.f69249y.add(aspectRatioTextView);
            linearLayout.addView(frameLayout);
            this.f69248x.add(frameLayout);
        }
        this.f69248x.get(intExtra).setSelected(true);
        for (ViewGroup viewGroup : this.f69248x) {
            i10++;
            viewGroup.setTag(Integer.valueOf(i10));
            viewGroup.setOnClickListener(new ViewOnClickListenerC12150b());
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m66661i0() {
        this.f69250z = (TextView) findViewById(R$id.text_view_rotate);
        ((HorizontalProgressWheelView) findViewById(R$id.rotate_scroll_wheel)).setScrollingListener(new C12151c());
        ((HorizontalProgressWheelView) findViewById(R$id.rotate_scroll_wheel)).setMiddleLineColor(this.f69229e);
        findViewById(R$id.wrapper_reset_rotate).setOnClickListener(new ViewOnClickListenerC12152d());
        findViewById(R$id.wrapper_rotate_by_angle).setOnClickListener(new ViewOnClickListenerC12153e());
    }

    @Override // android.app.Activity
    public boolean isImmersive() {
        return true;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m66662j0() {
        this.f69213A = (TextView) findViewById(R$id.text_view_scale);
        ((HorizontalProgressWheelView) findViewById(R$id.scale_scroll_wheel)).setScrollingListener(new C12154f());
        ((HorizontalProgressWheelView) findViewById(R$id.scale_scroll_wheel)).setMiddleLineColor(this.f69229e);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m66663k0() {
        ImageView imageView = (ImageView) findViewById(R$id.image_view_state_scale);
        ImageView imageView2 = (ImageView) findViewById(R$id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) findViewById(R$id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new C14645l(imageView.getDrawable(), this.f69230f));
        imageView2.setImageDrawable(new C14645l(imageView2.getDrawable(), this.f69230f));
        imageView3.setImageDrawable(new C14645l(imageView3.getDrawable(), this.f69230f));
    }

    /* JADX INFO: renamed from: l0 */
    public void m66664l0(Intent intent) {
        this.f69228d = intent.getIntExtra(C12158b.a.EXTRA_STATUS_BAR_COLOR, C14715a.m76421b(this, R$color.ucrop_color_statusbar));
        this.f69227c = intent.getIntExtra(C12158b.a.EXTRA_TOOL_BAR_COLOR, C14715a.m76421b(this, R$color.ucrop_color_toolbar));
        this.f69229e = intent.getIntExtra(C12158b.a.EXTRA_UCROP_COLOR_WIDGET_ACTIVE, C14715a.m76421b(this, R$color.ucrop_color_widget_background));
        this.f69230f = intent.getIntExtra(C12158b.a.EXTRA_UCROP_COLOR_CONTROLS_WIDGET_ACTIVE, C14715a.m76421b(this, R$color.ucrop_color_active_controls_color));
        this.f69231g = intent.getIntExtra(C12158b.a.EXTRA_UCROP_WIDGET_COLOR_TOOLBAR, C14715a.m76421b(this, R$color.ucrop_color_toolbar_widget));
        this.f69233i = intent.getIntExtra(C12158b.a.EXTRA_UCROP_WIDGET_CANCEL_DRAWABLE, R$drawable.ucrop_ic_cross);
        this.f69234j = intent.getIntExtra(C12158b.a.EXTRA_UCROP_WIDGET_CROP_DRAWABLE, R$drawable.ucrop_ic_done);
        String stringExtra = intent.getStringExtra(C12158b.a.EXTRA_UCROP_TITLE_TEXT_TOOLBAR);
        this.f69225a = stringExtra;
        if (stringExtra == null) {
            stringExtra = getResources().getString(R$string.ucrop_label_edit_photo);
        }
        this.f69225a = stringExtra;
        this.f69235k = intent.getIntExtra(C12158b.a.EXTRA_UCROP_LOGO_COLOR, C14715a.m76421b(this, R$color.ucrop_color_default_logo));
        this.f69236l = !intent.getBooleanExtra(C12158b.a.EXTRA_HIDE_BOTTOM_CONTROLS, false);
        this.f69232h = intent.getIntExtra(C12158b.a.EXTRA_UCROP_ROOT_VIEW_BACKGROUND_COLOR, C14715a.m76421b(this, R$color.ucrop_color_crop_background));
        m66659g0();
        m66644Q();
        if (this.f69236l) {
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) findViewById(R$id.ucrop_photobox)).findViewById(R$id.controls_wrapper);
            viewGroup.setVisibility(0);
            viewGroup.setBackgroundColor(this.f69232h);
            LayoutInflater.from(this).inflate(R$layout.ucrop_controls, viewGroup, true);
            C18364a c18364a = new C18364a();
            this.f69215C = c18364a;
            c18364a.mo89252g0(50L);
            ViewGroup viewGroup2 = (ViewGroup) findViewById(R$id.state_aspect_ratio);
            this.f69242r = viewGroup2;
            viewGroup2.setOnClickListener(this.f69224L);
            ViewGroup viewGroup3 = (ViewGroup) findViewById(R$id.state_rotate);
            this.f69243s = viewGroup3;
            viewGroup3.setOnClickListener(this.f69224L);
            ViewGroup viewGroup4 = (ViewGroup) findViewById(R$id.state_scale);
            this.f69244t = viewGroup4;
            viewGroup4.setOnClickListener(this.f69224L);
            this.f69245u = (ViewGroup) findViewById(R$id.layout_aspect_ratio);
            this.f69246v = (ViewGroup) findViewById(R$id.layout_rotate_wheel);
            this.f69247w = (ViewGroup) findViewById(R$id.layout_scale_wheel);
            m66660h0(intent);
            m66661i0();
            m66662j0();
            m66663k0();
        }
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        m66638J();
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        m66642O(intent);
        if (isImmersive()) {
            m66643P();
        }
        setContentView(R$layout.ucrop_activity_photobox);
        this.f69226b = C14643j.m76239b(this);
        m66664l0(intent);
        m66654a0();
        m66652Y(intent);
        m66653Z();
        m66636H();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.ucrop_menu_activity, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_loader);
        Drawable icon = menuItemFindItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.f69231g, PorterDuff.Mode.SRC_ATOP);
                menuItemFindItem.setIcon(icon);
            } catch (IllegalStateException e10) {
                Log.i("UCropActivity", String.format("%s - %s", e10.getMessage(), getString(R$string.ucrop_mutate_exception_hint)));
            }
            ((Animatable) menuItemFindItem.getIcon()).start();
        }
        MenuItem menuItemFindItem2 = menu.findItem(R$id.menu_crop);
        Drawable drawableM76423d = C14715a.m76423d(this, this.f69234j);
        if (drawableM76423d == null) {
            return true;
        }
        drawableM76423d.mutate();
        drawableM76423d.setColorFilter(this.f69231g, PorterDuff.Mode.SRC_ATOP);
        menuItemFindItem2.setIcon(drawableM76423d);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_crop) {
            m66639K();
            return true;
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        m63284t0();
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R$id.menu_crop).setVisible(!this.f69237m);
        menu.findItem(R$id.menu_loader).setVisible(this.f69237m);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        GestureCropImageView gestureCropImageView = this.f69240p;
        if (gestureCropImageView != null) {
            gestureCropImageView.m66740r();
        }
    }
}
