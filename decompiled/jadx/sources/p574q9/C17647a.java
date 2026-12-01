package p574q9;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.control.mndialoglibrary.R$color;
import com.control.mndialoglibrary.R$id;
import com.control.mndialoglibrary.R$layout;
import com.control.mndialoglibrary.R$style;
import com.control.mndialoglibrary.view.MCircularProgressBar;
import com.zijun.voicelib.llm.LlmConfig;
import p625s9.C18443a;

/* JADX INFO: renamed from: q9.a */
/* JADX INFO: loaded from: classes3.dex */
public class C17647a {

    /* JADX INFO: renamed from: a */
    public long f90198a = 300;

    /* JADX INFO: renamed from: b */
    public Context f90199b;

    /* JADX INFO: renamed from: c */
    public Dialog f90200c;

    /* JADX INFO: renamed from: d */
    public c f90201d;

    /* JADX INFO: renamed from: e */
    public LinearLayout f90202e;

    /* JADX INFO: renamed from: f */
    public LinearLayout f90203f;

    /* JADX INFO: renamed from: g */
    public TextView f90204g;

    /* JADX INFO: renamed from: h */
    public ProgressBar f90205h;

    /* JADX INFO: renamed from: i */
    public MCircularProgressBar f90206i;

    /* JADX INFO: renamed from: q9.a$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C17647a.this.f90205h.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: renamed from: q9.a$b */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C17647a.this.f90205h.setSecondaryProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: renamed from: q9.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public Context f90209a;

        /* JADX INFO: renamed from: b */
        public int f90210b;

        /* JADX INFO: renamed from: c */
        public int f90211c;

        /* JADX INFO: renamed from: d */
        public int f90212d;

        /* JADX INFO: renamed from: g */
        public int f90215g;

        /* JADX INFO: renamed from: h */
        public int f90216h;

        /* JADX INFO: renamed from: i */
        public int f90217i;

        /* JADX INFO: renamed from: e */
        public float f90213e = 6.0f;

        /* JADX INFO: renamed from: f */
        public float f90214f = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: j */
        public float f90218j = 2.0f;

        /* JADX INFO: renamed from: k */
        public int f90219k = 0;

        /* JADX INFO: renamed from: l */
        public int f90220l = 3;

        /* JADX INFO: renamed from: m */
        public int f90221m = 1;

        /* JADX INFO: renamed from: n */
        public int f90222n = 4;

        /* JADX INFO: renamed from: o */
        public int f90223o = 0;

        public c(Context context) {
            this.f90209a = context;
            this.f90210b = context.getResources().getColor(R$color.mn_colorDialogWindowBg);
            this.f90211c = this.f90209a.getResources().getColor(R$color.mn_colorDialogViewBg);
            this.f90212d = this.f90209a.getResources().getColor(R$color.mn_colorDialogTrans);
            this.f90215g = this.f90209a.getResources().getColor(R$color.mn_colorDialogTextColor);
            this.f90216h = this.f90209a.getResources().getColor(R$color.mn_colorDialogProgressBarBgColor);
            this.f90217i = this.f90209a.getResources().getColor(R$color.mn_colorDialogProgressBarProgressColor);
        }

        /* JADX INFO: renamed from: a */
        public c m86172a(int i10) {
            this.f90211c = i10;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public c m86173b(int i10) {
            this.f90217i = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public c m86174c(int i10) {
            this.f90219k = i10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public c m86175d(int i10) {
            this.f90215g = i10;
            return this;
        }
    }

    public C17647a(Context context, c cVar) {
        this.f90199b = context;
        this.f90201d = cVar;
        m86168d();
    }

    /* JADX INFO: renamed from: b */
    public final void m86166b() {
        this.f90202e.setBackgroundColor(this.f90201d.f90210b);
        this.f90204g.setTextColor(this.f90201d.f90215g);
        GradientDrawable gradientDrawable = (GradientDrawable) this.f90203f.getBackground();
        gradientDrawable.setColor(this.f90201d.f90211c);
        gradientDrawable.setStroke(C18443a.m89470a(this.f90199b, this.f90201d.f90214f), this.f90201d.f90212d);
        gradientDrawable.setCornerRadius(C18443a.m89470a(this.f90199b, this.f90201d.f90213e));
        this.f90203f.setBackground(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(this.f90201d.f90216h);
        gradientDrawable2.setCornerRadius(C18443a.m89470a(this.f90199b, this.f90201d.f90218j));
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(this.f90201d.f90216h);
        gradientDrawable3.setCornerRadius(C18443a.m89470a(this.f90199b, this.f90201d.f90218j));
        ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable3, 3, 1);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(this.f90201d.f90217i);
        gradientDrawable4.setCornerRadius(C18443a.m89470a(this.f90199b, this.f90201d.f90218j));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable2, clipDrawable, new ClipDrawable(gradientDrawable4, 3, 1)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        this.f90205h.setProgressDrawable(layerDrawable);
        ViewGroup.LayoutParams layoutParams = this.f90205h.getLayoutParams();
        layoutParams.height = C18443a.m89470a(this.f90199b, this.f90201d.f90222n);
        this.f90205h.setLayoutParams(layoutParams);
        this.f90206i.setBackgroundColor(this.f90201d.f90216h);
        this.f90206i.setColor(this.f90201d.f90217i);
        this.f90206i.setProgressBarWidth(C18443a.m89470a(this.f90199b, this.f90201d.f90220l));
        this.f90206i.setBackgroundProgressBarWidth(C18443a.m89470a(this.f90199b, this.f90201d.f90221m));
    }

    /* JADX INFO: renamed from: c */
    public void m86167c() {
        Dialog dialog = this.f90200c;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f90200c.dismiss();
    }

    /* JADX INFO: renamed from: d */
    public final void m86168d() {
        View viewInflate = LayoutInflater.from(this.f90199b).inflate(R$layout.mn_progress_bar_dialog_layout, (ViewGroup) null);
        Dialog dialog = new Dialog(this.f90199b, R$style.MNCustomDialog);
        this.f90200c = dialog;
        dialog.setCancelable(false);
        this.f90200c.setCanceledOnTouchOutside(false);
        this.f90200c.setContentView(viewInflate);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) this.f90199b).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        WindowManager.LayoutParams attributes = this.f90200c.getWindow().getAttributes();
        attributes.width = i10;
        attributes.height = i11;
        this.f90200c.getWindow().setAttributes(attributes);
        if (this.f90201d.f90223o != 0) {
            this.f90200c.getWindow().setWindowAnimations(this.f90201d.f90223o);
        }
        this.f90202e = (LinearLayout) viewInflate.findViewById(R$id.dialog_window_background);
        this.f90203f = (LinearLayout) viewInflate.findViewById(R$id.dialog_view_bg);
        this.f90204g = (TextView) viewInflate.findViewById(R$id.tvShow);
        this.f90205h = (ProgressBar) viewInflate.findViewById(R$id.horizontalProgressBar);
        this.f90206i = (MCircularProgressBar) viewInflate.findViewById(R$id.circularProgressBar);
        this.f90205h.setVisibility(8);
        this.f90206i.setVisibility(8);
        this.f90205h.setProgress(0);
        this.f90205h.setSecondaryProgress(0);
        this.f90206i.setProgress(LlmConfig.TEMPERATURE_MIN);
        this.f90204g.setText("");
        m86166b();
    }

    /* JADX INFO: renamed from: e */
    public boolean m86169e() {
        Dialog dialog = this.f90200c;
        if (dialog != null) {
            return dialog.isShowing();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m86170f(int i10, int i11, String str, boolean z10) {
        if (this.f90201d.f90219k == 0) {
            if (this.f90205h.getVisibility() == 8) {
                this.f90205h.setVisibility(0);
            }
            ProgressBar progressBar = this.f90205h;
            if (z10) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(progressBar.getProgress(), i10);
                valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfInt.setDuration(this.f90198a);
                valueAnimatorOfInt.addUpdateListener(new a());
                valueAnimatorOfInt.start();
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.f90205h.getSecondaryProgress(), i11);
                valueAnimatorOfInt2.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfInt2.setDuration(this.f90198a);
                valueAnimatorOfInt2.addUpdateListener(new b());
                valueAnimatorOfInt2.start();
            } else {
                progressBar.setProgress(i10);
                this.f90205h.setSecondaryProgress(i11);
            }
        } else {
            if (this.f90206i.getVisibility() == 8) {
                this.f90206i.setVisibility(0);
            }
            this.f90206i.m43750c(i10, z10);
        }
        this.f90204g.setText(str);
        this.f90200c.show();
    }

    /* JADX INFO: renamed from: g */
    public void m86171g(int i10, String str) {
        m86170f(i10, 0, str, true);
    }
}
