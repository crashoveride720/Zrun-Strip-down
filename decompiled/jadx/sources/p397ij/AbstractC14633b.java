package p397ij;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.scwang.smart.refresh.footer.classics.R$id;
import com.zijun.voicelib.llm.LlmConfig;
import p375hj.AbstractC14377a;
import p397ij.AbstractC14633b;
import p419jj.InterfaceC14920a;
import p419jj.InterfaceC14924e;
import p419jj.InterfaceC14925f;
import p440kj.C15422c;
import p482mj.AbstractC16006b;
import p497nj.InterpolatorC16493b;

/* JADX INFO: renamed from: ij.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14633b<T extends AbstractC14633b<?>> extends AbstractC16006b implements InterfaceC14920a {

    /* JADX INFO: renamed from: q */
    public static final int f80093q = R$id.srl_classics_title;

    /* JADX INFO: renamed from: r */
    public static final int f80094r = R$id.srl_classics_arrow;

    /* JADX INFO: renamed from: s */
    public static final int f80095s = R$id.srl_classics_progress;

    /* JADX INFO: renamed from: d */
    public TextView f80096d;

    /* JADX INFO: renamed from: e */
    public ImageView f80097e;

    /* JADX INFO: renamed from: f */
    public ImageView f80098f;

    /* JADX INFO: renamed from: g */
    public InterfaceC14924e f80099g;

    /* JADX INFO: renamed from: h */
    public AbstractC14377a f80100h;

    /* JADX INFO: renamed from: i */
    public AbstractC14377a f80101i;

    /* JADX INFO: renamed from: j */
    public boolean f80102j;

    /* JADX INFO: renamed from: k */
    public boolean f80103k;

    /* JADX INFO: renamed from: l */
    public int f80104l;

    /* JADX INFO: renamed from: m */
    public int f80105m;

    /* JADX INFO: renamed from: n */
    public int f80106n;

    /* JADX INFO: renamed from: o */
    public int f80107o;

    /* JADX INFO: renamed from: p */
    public int f80108p;

    public AbstractC14633b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f80105m = 500;
        this.f80106n = 20;
        this.f80107o = 20;
        this.f80108p = 0;
        this.f84740b = C15422c.f83219d;
    }

    @Override // p482mj.AbstractC16006b, p419jj.InterfaceC14920a
    /* JADX INFO: renamed from: e */
    public int mo63857e(InterfaceC14925f interfaceC14925f, boolean z10) {
        ImageView imageView = this.f80098f;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(LlmConfig.TEMPERATURE_MIN).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.f80105m;
    }

    @Override // p482mj.AbstractC16006b, p419jj.InterfaceC14920a
    /* JADX INFO: renamed from: f */
    public void mo76175f(InterfaceC14925f interfaceC14925f, int i10, int i11) {
        ImageView imageView = this.f80098f;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Object drawable = this.f80098f.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // p482mj.AbstractC16006b, p419jj.InterfaceC14920a
    /* JADX INFO: renamed from: h */
    public void mo76176h(InterfaceC14925f interfaceC14925f, int i10, int i11) {
        mo76175f(interfaceC14925f, i10, i11);
    }

    @Override // p482mj.AbstractC16006b, p419jj.InterfaceC14920a
    /* JADX INFO: renamed from: i */
    public void mo76177i(InterfaceC14924e interfaceC14924e, int i10, int i11) {
        this.f80099g = interfaceC14924e;
        interfaceC14924e.mo63888d(this, this.f80104l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public T m76178j() {
        return this;
    }

    /* JADX INFO: renamed from: k */
    public T m76179k(int i10) {
        this.f80102j = true;
        this.f80096d.setTextColor(i10);
        AbstractC14377a abstractC14377a = this.f80100h;
        if (abstractC14377a != null) {
            abstractC14377a.m75155a(i10);
            this.f80097e.invalidateDrawable(this.f80100h);
        }
        AbstractC14377a abstractC14377a2 = this.f80101i;
        if (abstractC14377a2 != null) {
            abstractC14377a2.m75155a(i10);
            this.f80098f.invalidateDrawable(this.f80101i);
        }
        return (T) m76178j();
    }

    /* JADX INFO: renamed from: l */
    public T m76180l(int i10) {
        this.f80103k = true;
        this.f80104l = i10;
        InterfaceC14924e interfaceC14924e = this.f80099g;
        if (interfaceC14924e != null) {
            interfaceC14924e.mo63888d(this, i10);
        }
        return (T) m76178j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f80097e;
        ImageView imageView2 = this.f80098f;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Object drawable = this.f80098f.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f80108p == 0) {
            this.f80106n = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f80107o = paddingBottom;
            if (this.f80106n == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int iM82867c = this.f80106n;
                if (iM82867c == 0) {
                    iM82867c = InterpolatorC16493b.m82867c(20.0f);
                }
                this.f80106n = iM82867c;
                int iM82867c2 = this.f80107o;
                if (iM82867c2 == 0) {
                    iM82867c2 = InterpolatorC16493b.m82867c(20.0f);
                }
                this.f80107o = iM82867c2;
                setPadding(paddingLeft, this.f80106n, paddingRight, iM82867c2);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i11) == 1073741824) {
            int size = View.MeasureSpec.getSize(i11);
            int i12 = this.f80108p;
            if (size < i12) {
                int i13 = (size - i12) / 2;
                setPadding(getPaddingLeft(), i13, getPaddingRight(), i13);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f80106n, getPaddingRight(), this.f80107o);
        }
        super.onMeasure(i10, i11);
        if (this.f80108p == 0) {
            for (int i14 = 0; i14 < getChildCount(); i14++) {
                int measuredHeight = getChildAt(i14).getMeasuredHeight();
                if (this.f80108p < measuredHeight) {
                    this.f80108p = measuredHeight;
                }
            }
        }
    }

    @Override // p482mj.AbstractC16006b, p419jj.InterfaceC14920a
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.f80103k) {
                m76180l(iArr[0]);
                this.f80103k = false;
            }
            if (this.f80102j) {
                return;
            }
            if (iArr.length > 1) {
                m76179k(iArr[1]);
            }
            this.f80102j = false;
        }
    }
}
