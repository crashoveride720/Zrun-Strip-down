package com.journeyapps.barcodescanner;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.zxing.client.android.R$id;
import com.google.zxing.client.android.R$styleable;
import com.journeyapps.barcodescanner.C11399a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p287di.C13111s;
import p287di.C13112t;
import p287di.C13114v;
import p287di.InterfaceC13110r;
import p308ei.AbstractC13386q;
import p308ei.C13376g;
import p308ei.C13378i;
import p308ei.C13379j;
import p308ei.C13381l;
import p308ei.C13382m;
import p308ei.C13383n;
import p308ei.C13384o;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.journeyapps.barcodescanner.a */
/* JADX INFO: loaded from: classes4.dex */
public class C11399a extends ViewGroup {

    /* JADX INFO: renamed from: A */
    public static final String f65834A = "a";

    /* JADX INFO: renamed from: a */
    public C13376g f65835a;

    /* JADX INFO: renamed from: b */
    public WindowManager f65836b;

    /* JADX INFO: renamed from: c */
    public Handler f65837c;

    /* JADX INFO: renamed from: d */
    public boolean f65838d;

    /* JADX INFO: renamed from: e */
    public SurfaceView f65839e;

    /* JADX INFO: renamed from: f */
    public TextureView f65840f;

    /* JADX INFO: renamed from: g */
    public boolean f65841g;

    /* JADX INFO: renamed from: h */
    public C13111s f65842h;

    /* JADX INFO: renamed from: i */
    public int f65843i;

    /* JADX INFO: renamed from: j */
    public List<f> f65844j;

    /* JADX INFO: renamed from: k */
    public C13382m f65845k;

    /* JADX INFO: renamed from: l */
    public C13378i f65846l;

    /* JADX INFO: renamed from: m */
    public C13112t f65847m;

    /* JADX INFO: renamed from: n */
    public C13112t f65848n;

    /* JADX INFO: renamed from: o */
    public Rect f65849o;

    /* JADX INFO: renamed from: p */
    public C13112t f65850p;

    /* JADX INFO: renamed from: q */
    public Rect f65851q;

    /* JADX INFO: renamed from: r */
    public Rect f65852r;

    /* JADX INFO: renamed from: s */
    public C13112t f65853s;

    /* JADX INFO: renamed from: t */
    public double f65854t;

    /* JADX INFO: renamed from: u */
    public AbstractC13386q f65855u;

    /* JADX INFO: renamed from: v */
    public boolean f65856v;

    /* JADX INFO: renamed from: w */
    public final SurfaceHolder.Callback f65857w;

    /* JADX INFO: renamed from: x */
    public final Handler.Callback f65858x;

    /* JADX INFO: renamed from: y */
    public InterfaceC13110r f65859y;

    /* JADX INFO: renamed from: z */
    public final f f65860z;

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$a */
    public class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            onSurfaceTextureSizeChanged(surfaceTexture, i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            C11399a.this.f65850p = new C13112t(i10, i11);
            C11399a.this.m63221C();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$b */
    public class b implements SurfaceHolder.Callback {
        public b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            if (surfaceHolder == null) {
                Log.e(C11399a.f65834A, "*** WARNING *** surfaceChanged() gave us a null surface!");
                return;
            }
            C11399a.this.f65850p = new C13112t(i11, i12);
            C11399a.this.m63221C();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C11399a.this.f65850p = null;
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$c */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == R$id.zxing_prewiew_size_ready) {
                C11399a.this.m63236w((C13112t) message.obj);
                return true;
            }
            if (i10 != R$id.zxing_camera_error) {
                if (i10 != R$id.zxing_camera_closed) {
                    return false;
                }
                C11399a.this.f65860z.mo63207b();
                return false;
            }
            Exception exc = (Exception) message.obj;
            if (!C11399a.this.m63232r()) {
                return false;
            }
            C11399a.this.mo63189u();
            C11399a.this.f65860z.mo63208c(exc);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$d */
    public class d implements InterfaceC13110r {
        public d() {
        }

        @Override // p287di.InterfaceC13110r
        /* JADX INFO: renamed from: a */
        public void mo63240a(int i10) {
            C11399a.this.f65837c.postDelayed(new Runnable() { // from class: di.d
                @Override // java.lang.Runnable
                public final void run() {
                    C11399a.this.m63238z();
                }
            }, 250L);
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$e */
    public class e implements f {
        public e() {
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: a */
        public void mo63206a() {
            Iterator it = C11399a.this.f65844j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo63206a();
            }
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: b */
        public void mo63207b() {
            Iterator it = C11399a.this.f65844j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo63207b();
            }
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: c */
        public void mo63208c(Exception exc) {
            Iterator it = C11399a.this.f65844j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo63208c(exc);
            }
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: d */
        public void mo63209d() {
            Iterator it = C11399a.this.f65844j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo63209d();
            }
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: e */
        public void mo63210e() {
            Iterator it = C11399a.this.f65844j.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo63210e();
            }
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo63206a();

        /* JADX INFO: renamed from: b */
        void mo63207b();

        /* JADX INFO: renamed from: c */
        void mo63208c(Exception exc);

        /* JADX INFO: renamed from: d */
        void mo63209d();

        /* JADX INFO: renamed from: e */
        void mo63210e();
    }

    public C11399a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f65838d = false;
        this.f65841g = false;
        this.f65843i = -1;
        this.f65844j = new ArrayList();
        this.f65846l = new C13378i();
        this.f65851q = null;
        this.f65852r = null;
        this.f65853s = null;
        this.f65854t = 0.1d;
        this.f65855u = null;
        this.f65856v = false;
        this.f65857w = new b();
        this.f65858x = new c();
        this.f65859y = new d();
        this.f65860z = new e();
        m63230p(context, attributeSet, 0, 0);
    }

    private int getDisplayRotation() {
        return this.f65836b.getDefaultDisplay().getRotation();
    }

    /* JADX INFO: renamed from: A */
    public final void m63219A() {
        if (this.f65838d) {
            TextureView textureView = new TextureView(getContext());
            this.f65840f = textureView;
            textureView.setSurfaceTextureListener(m63222D());
            addView(this.f65840f);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.f65839e = surfaceView;
        surfaceView.getHolder().addCallback(this.f65857w);
        addView(this.f65839e);
    }

    /* JADX INFO: renamed from: B */
    public final void m63220B(C13379j c13379j) {
        if (this.f65841g || this.f65835a == null) {
            return;
        }
        Log.i(f65834A, "Starting preview");
        this.f65835a.m71850w(c13379j);
        this.f65835a.m71852y();
        this.f65841g = true;
        mo63190x();
        this.f65860z.mo63210e();
    }

    /* JADX INFO: renamed from: C */
    public final void m63221C() {
        Rect rect;
        C13112t c13112t = this.f65850p;
        if (c13112t == null || this.f65848n == null || (rect = this.f65849o) == null) {
            return;
        }
        if (this.f65839e != null && c13112t.equals(new C13112t(rect.width(), this.f65849o.height()))) {
            m63220B(new C13379j(this.f65839e.getHolder()));
            return;
        }
        TextureView textureView = this.f65840f;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.f65848n != null) {
            this.f65840f.setTransform(m63226l(new C13112t(this.f65840f.getWidth(), this.f65840f.getHeight()), this.f65848n));
        }
        m63220B(new C13379j(this.f65840f.getSurfaceTexture()));
    }

    @TargetApi(14)
    /* JADX INFO: renamed from: D */
    public final TextureView.SurfaceTextureListener m63222D() {
        return new a();
    }

    public C13376g getCameraInstance() {
        return this.f65835a;
    }

    public C13378i getCameraSettings() {
        return this.f65846l;
    }

    public Rect getFramingRect() {
        return this.f65851q;
    }

    public C13112t getFramingRectSize() {
        return this.f65853s;
    }

    public double getMarginFraction() {
        return this.f65854t;
    }

    public Rect getPreviewFramingRect() {
        return this.f65852r;
    }

    public AbstractC13386q getPreviewScalingStrategy() {
        AbstractC13386q abstractC13386q = this.f65855u;
        if (abstractC13386q != null) {
            return abstractC13386q;
        }
        return this.f65840f != null ? new C13381l() : new C13383n();
    }

    public C13112t getPreviewSize() {
        return this.f65848n;
    }

    /* JADX INFO: renamed from: i */
    public void m63223i(f fVar) {
        this.f65844j.add(fVar);
    }

    /* JADX INFO: renamed from: j */
    public final void m63224j() {
        C13112t c13112t;
        C13382m c13382m;
        C13112t c13112t2 = this.f65847m;
        if (c13112t2 == null || (c13112t = this.f65848n) == null || (c13382m = this.f65845k) == null) {
            this.f65852r = null;
            this.f65851q = null;
            this.f65849o = null;
            C18248r0.m88772a("containerSize or previewSize is not set yet");
            return;
        }
        int i10 = c13112t.f73804a;
        int i11 = c13112t.f73805b;
        int i12 = c13112t2.f73804a;
        int i13 = c13112t2.f73805b;
        Rect rectM71900d = c13382m.m71900d(c13112t);
        if (rectM71900d.width() <= 0 || rectM71900d.height() <= 0) {
            return;
        }
        this.f65849o = rectM71900d;
        this.f65851q = m63225k(new Rect(0, 0, i12, i13), this.f65849o);
        Rect rect = new Rect(this.f65851q);
        Rect rect2 = this.f65849o;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i10) / this.f65849o.width(), (rect.top * i11) / this.f65849o.height(), (rect.right * i10) / this.f65849o.width(), (rect.bottom * i11) / this.f65849o.height());
        this.f65852r = rect3;
        if (rect3.width() > 0 && this.f65852r.height() > 0) {
            this.f65860z.mo63206a();
            return;
        }
        this.f65852r = null;
        this.f65851q = null;
        Log.w(f65834A, "Preview frame is too small");
    }

    /* JADX INFO: renamed from: k */
    public Rect m63225k(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.f65853s != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.f65853s.f73804a) / 2), Math.max(0, (rect3.height() - this.f65853s.f73805b) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.f65854t, ((double) rect3.height()) * this.f65854t);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    /* JADX INFO: renamed from: l */
    public Matrix m63226l(C13112t c13112t, C13112t c13112t2) {
        float f10;
        float f11 = c13112t.f73804a / c13112t.f73805b;
        float f12 = c13112t2.f73804a / c13112t2.f73805b;
        float f13 = 1.0f;
        if (f11 < f12) {
            float f14 = f12 / f11;
            f10 = 1.0f;
            f13 = f14;
        } else {
            f10 = f11 / f12;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f13, f10);
        int i10 = c13112t.f73804a;
        int i11 = c13112t.f73805b;
        matrix.postTranslate((i10 - (i10 * f13)) / 2.0f, (i11 - (i11 * f10)) / 2.0f);
        return matrix;
    }

    /* JADX INFO: renamed from: m */
    public final void m63227m(C13112t c13112t) {
        this.f65847m = c13112t;
        C13376g c13376g = this.f65835a;
        if (c13376g == null || c13376g.m71841n() != null) {
            return;
        }
        C13382m c13382m = new C13382m(getDisplayRotation(), c13112t);
        this.f65845k = c13382m;
        c13382m.m71901e(getPreviewScalingStrategy());
        this.f65835a.m71848u(this.f65845k);
        this.f65835a.m71840m();
        boolean z10 = this.f65856v;
        if (z10) {
            this.f65835a.m71851x(z10);
        }
    }

    /* JADX INFO: renamed from: n */
    public C13376g m63228n() {
        C13376g c13376g = new C13376g(getContext());
        c13376g.m71847t(this.f65846l);
        return c13376g;
    }

    /* JADX INFO: renamed from: o */
    public final void m63229o() {
        if (this.f65835a != null) {
            Log.w(f65834A, "initCamera called twice");
            return;
        }
        C13376g c13376gM63228n = m63228n();
        this.f65835a = c13376gM63228n;
        c13376gM63228n.m71849v(this.f65837c);
        this.f65835a.m71845r();
        this.f65843i = getDisplayRotation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m63219A();
    }

    @Override // android.view.ViewGroup, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        m63227m(new C13112t(i12 - i10, i13 - i11));
        SurfaceView surfaceView = this.f65839e;
        if (surfaceView == null) {
            TextureView textureView = this.f65840f;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.f65849o;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.f65856v);
        return bundle;
    }

    /* JADX INFO: renamed from: p */
    public final void m63230p(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        m63231q(attributeSet);
        this.f65836b = (WindowManager) context.getSystemService("window");
        this.f65837c = new Handler(this.f65858x);
        this.f65842h = new C13111s();
    }

    /* JADX INFO: renamed from: q */
    public void m63231q(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.zxing_camera_preview);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.zxing_camera_preview_zxing_framing_rect_width, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.zxing_camera_preview_zxing_framing_rect_height, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.f65853s = new C13112t(dimension, dimension2);
        }
        this.f65838d = typedArrayObtainStyledAttributes.getBoolean(R$styleable.zxing_camera_preview_zxing_use_texture_view, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(R$styleable.zxing_camera_preview_zxing_preview_scaling_strategy, -1);
        if (integer == 1) {
            this.f65855u = new C13381l();
        } else if (integer == 2) {
            this.f65855u = new C13383n();
        } else if (integer == 3) {
            this.f65855u = new C13384o();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: r */
    public boolean m63232r() {
        return this.f65835a != null;
    }

    /* JADX INFO: renamed from: s */
    public boolean m63233s() {
        C13376g c13376g = this.f65835a;
        return c13376g == null || c13376g.m71843p();
    }

    public void setCameraSettings(C13378i c13378i) {
        this.f65846l = c13378i;
    }

    public void setFramingRectSize(C13112t c13112t) {
        this.f65853s = c13112t;
    }

    public void setMarginFraction(double d10) {
        if (d10 < 0.5d) {
            this.f65854t = d10;
        } else {
            C16412h0.m82600a("The margin fraction must be less than 0.5");
        }
    }

    public void setPreviewScalingStrategy(AbstractC13386q abstractC13386q) {
        this.f65855u = abstractC13386q;
    }

    public void setTorch(boolean z10) {
        this.f65856v = z10;
        C13376g c13376g = this.f65835a;
        if (c13376g != null) {
            c13376g.m71851x(z10);
        }
    }

    public void setUseTextureView(boolean z10) {
        this.f65838d = z10;
    }

    /* JADX INFO: renamed from: t */
    public boolean m63234t() {
        return this.f65841g;
    }

    /* JADX INFO: renamed from: u */
    public void mo63189u() {
        TextureView textureView;
        SurfaceView surfaceView;
        C13114v.m70484a();
        Log.d(f65834A, "pause()");
        this.f65843i = -1;
        C13376g c13376g = this.f65835a;
        if (c13376g != null) {
            c13376g.m71839l();
            this.f65835a = null;
            this.f65841g = false;
        } else {
            this.f65837c.sendEmptyMessage(R$id.zxing_camera_closed);
        }
        if (this.f65850p == null && (surfaceView = this.f65839e) != null) {
            surfaceView.getHolder().removeCallback(this.f65857w);
        }
        if (this.f65850p == null && (textureView = this.f65840f) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.f65847m = null;
        this.f65848n = null;
        this.f65852r = null;
        this.f65842h.m70473f();
        this.f65860z.mo63209d();
    }

    /* JADX INFO: renamed from: v */
    public void m63235v() {
        C13376g cameraInstance = getCameraInstance();
        mo63189u();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.m71843p() && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m63236w(C13112t c13112t) {
        this.f65848n = c13112t;
        if (this.f65847m != null) {
            m63224j();
            requestLayout();
            m63221C();
        }
    }

    /* JADX INFO: renamed from: x */
    public void mo63190x() {
    }

    /* JADX INFO: renamed from: y */
    public void m63237y() {
        C13114v.m70484a();
        Log.d(f65834A, "resume()");
        m63229o();
        if (this.f65850p != null) {
            m63221C();
        } else {
            SurfaceView surfaceView = this.f65839e;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.f65857w);
            } else {
                TextureView textureView = this.f65840f;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        m63222D().onSurfaceTextureAvailable(this.f65840f.getSurfaceTexture(), this.f65840f.getWidth(), this.f65840f.getHeight());
                    } else {
                        this.f65840f.setSurfaceTextureListener(m63222D());
                    }
                }
            }
        }
        requestLayout();
        this.f65842h.m70472e(getContext(), this.f65859y);
    }

    /* JADX INFO: renamed from: z */
    public final void m63238z() {
        if (!m63232r() || getDisplayRotation() == this.f65843i) {
            return;
        }
        mo63189u();
        m63237y();
    }
}
