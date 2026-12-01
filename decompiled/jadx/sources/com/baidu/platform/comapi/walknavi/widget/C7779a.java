package com.baidu.platform.comapi.walknavi.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewGroup;
import android.widget.Scroller;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7772b;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7774d;
import com.baidu.platform.comapi.walknavi.segmentbrowse.widget.C7776f;
import com.baidu.platform.comapi.wnplatform.WorkModeConfig;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7779a extends ViewGroup {

    /* JADX INFO: renamed from: a */
    private static final String f37828a = "a";

    /* JADX INFO: renamed from: b */
    public static boolean f37829b = true;

    /* JADX INFO: renamed from: c */
    public static int f37830c = 600;

    /* JADX INFO: renamed from: d */
    private Context f37831d;

    /* JADX INFO: renamed from: e */
    private C7774d f37832e;

    /* JADX INFO: renamed from: f */
    private int f37833f;

    /* JADX INFO: renamed from: g */
    private Scroller f37834g;

    /* JADX INFO: renamed from: h */
    private a f37835h;

    /* JADX INFO: renamed from: i */
    private boolean f37836i;

    /* JADX INFO: renamed from: j */
    private boolean f37837j;

    /* JADX INFO: renamed from: k */
    private int f37838k;

    /* JADX INFO: renamed from: l */
    private boolean f37839l;

    /* JADX INFO: renamed from: m */
    private boolean f37840m;

    /* JADX INFO: renamed from: n */
    private float f37841n;

    /* JADX INFO: renamed from: o */
    private VelocityTracker f37842o;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.widget.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo41605a(String str);
    }

    public C7779a(Context context, int i10) {
        super(context);
        this.f37833f = 0;
        this.f37836i = false;
        this.f37837j = false;
        this.f37838k = 0;
        this.f37839l = false;
        this.f37841n = LlmConfig.TEMPERATURE_MIN;
        this.f37842o = null;
        this.f37831d = context;
        m41794a(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m41794a(int i10) {
        this.f37834g = new Scroller(this.f37831d);
        this.f37833f = C7756c.m41510f();
        C7776f.m41785a().m41786a(this.f37833f);
        this.f37838k = C7772b.m41764a(this.f37831d, 95.0f);
        C7774d c7774d = new C7774d(this.f37831d, C7756c.m41497a(C7756c.m41512g()), this.f37833f);
        this.f37832e = c7774d;
        addView(c7774d);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f37834g.computeScrollOffset()) {
            scrollTo(this.f37834g.getCurrX(), this.f37834g.getCurrY());
            postInvalidate();
            return;
        }
        if (this.f37836i) {
            this.f37836i = false;
            a aVar = this.f37835h;
            if (aVar != null) {
                aVar.mo41605a("next");
            }
        }
        if (this.f37837j) {
            this.f37837j = false;
            a aVar2 = this.f37835h;
            if (aVar2 != null) {
                aVar2.mo41605a("last");
            }
        }
        f37829b = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        this.f37839l = true;
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f37839l = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ((C7774d) getChildAt(0)).layout(0, 0, this.f37833f, this.f37838k);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (WorkModeConfig.m41893b().m41900d()) {
            return false;
        }
        if (this.f37842o == null) {
            this.f37842o = VelocityTracker.obtain();
        }
        this.f37842o.addMovement(motionEvent);
        float x10 = motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            Scroller scroller = this.f37834g;
            if (scroller != null && !scroller.isFinished()) {
                this.f37834g.abortAnimation();
            }
            this.f37841n = x10;
        } else if (action == 1) {
            VelocityTracker velocityTracker = this.f37842o;
            velocityTracker.computeCurrentVelocity(1000);
            f37829b = false;
            int xVelocity = (int) velocityTracker.getXVelocity();
            if (xVelocity > f37830c) {
                this.f37840m = true;
                if (C7756c.m41512g() == C7756c.m41525s()) {
                    this.f37840m = false;
                }
                if (this.f37840m) {
                    this.f37837j = true;
                    this.f37834g.startScroll(getScrollX(), 0, (-C7756c.m41515i()) - getScrollX(), 0, 1000);
                    invalidate();
                }
            } else if (xVelocity < 0) {
                this.f37840m = true;
                if (C7756c.m41512g() == C7756c.m41514h()) {
                    this.f37840m = false;
                }
                if (this.f37840m) {
                    this.f37836i = true;
                    this.f37834g.startScroll(getScrollX(), 0, this.f37833f - getScrollX(), 0, 500);
                    invalidate();
                }
            }
            VelocityTracker velocityTracker2 = this.f37842o;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f37842o = null;
            }
        } else if (action == 2) {
            int i10 = (int) (this.f37841n - x10);
            this.f37840m = true;
            if (C7756c.m41512g() == C7756c.m41525s() && i10 < 0) {
                this.f37840m = false;
            }
            if (C7756c.m41512g() == C7756c.m41514h() && i10 > 0) {
                this.f37840m = false;
            }
            if (this.f37840m) {
                scrollBy(1, 0);
                this.f37841n = x10;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m41795a(a aVar) {
        this.f37835h = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m41797a() {
        return this.f37839l;
    }

    /* JADX INFO: renamed from: a */
    public void m41796a(String str) {
        ((C7774d) getChildAt(0)).m41776a(C7756c.m41497a(C7756c.m41512g()), str);
    }
}
