package com.baidu.platform.comapi.walknavi.segmentbrowse.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p197i.C7754a;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;
import com.baidu.platform.comapi.walknavi.p197i.EnumC7755b;
import com.baidu.platform.comapi.walknavi.p199k.C7759b;
import com.baidu.platform.comapi.walknavi.p199k.p200d.C7761a;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p220m.C7831a;
import com.baidu.platform.comapi.wnplatform.p223p.C7854e;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.segmentbrowse.widget.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7777g extends ViewGroup {

    /* JADX INFO: renamed from: a */
    private static String f37806a = "MultiViewGroup";

    /* JADX INFO: renamed from: b */
    public static int f37807b = 20;

    /* JADX INFO: renamed from: c */
    private Context f37808c;

    /* JADX INFO: renamed from: d */
    private int f37809d;

    /* JADX INFO: renamed from: e */
    private Scroller f37810e;

    /* JADX INFO: renamed from: f */
    private ArrayList<View> f37811f;

    /* JADX INFO: renamed from: g */
    private ArrayList<Integer> f37812g;

    /* JADX INFO: renamed from: h */
    private int f37813h;

    /* JADX INFO: renamed from: i */
    private int f37814i;

    /* JADX INFO: renamed from: j */
    private boolean f37815j;

    /* JADX INFO: renamed from: k */
    private int f37816k;

    /* JADX INFO: renamed from: l */
    private C7759b f37817l;

    /* JADX INFO: renamed from: m */
    private a f37818m;

    /* JADX INFO: renamed from: n */
    private int f37819n;

    /* JADX INFO: renamed from: o */
    private int f37820o;

    /* JADX INFO: renamed from: p */
    private float f37821p;

    /* JADX INFO: renamed from: q */
    private float f37822q;

    /* JADX INFO: renamed from: r */
    private VelocityTracker f37823r;

    /* JADX INFO: renamed from: s */
    private int f37824s;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.segmentbrowse.widget.g$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo41606a();
    }

    public C7777g(Context context, C7759b c7759b) {
        super(context);
        this.f37809d = 0;
        this.f37810e = null;
        this.f37811f = new ArrayList<>();
        this.f37812g = new ArrayList<>();
        this.f37813h = 60;
        this.f37814i = 0;
        this.f37815j = true;
        this.f37816k = 0;
        this.f37819n = 0;
        this.f37820o = 0;
        this.f37821p = LlmConfig.TEMPERATURE_MIN;
        this.f37822q = LlmConfig.TEMPERATURE_MIN;
        this.f37823r = null;
        this.f37824s = 0;
        this.f37808c = context;
        this.f37817l = c7759b;
        m41788a();
    }

    /* JADX INFO: renamed from: a */
    public void m41789a(int i10) {
        int scrollX;
        int iM41515i;
        C7761a c7761a;
        int i11 = this.f37809d;
        boolean z10 = i11 != i10;
        boolean z11 = i11 <= i10;
        this.f37809d = i10;
        C7799a.m42019c(MapItem.KEY_CLICK_TAG, "curscreen" + this.f37809d);
        C7756c.m41505c(this.f37809d);
        C7756c.m41509e(this.f37809d);
        m41791b();
        C7754a c7754aM41497a = C7756c.m41497a(C7756c.m41512g());
        if (c7754aM41497a != null && !TextUtils.isEmpty(c7754aM41497a.m41487d()) && !TextUtils.isEmpty(c7754aM41497a.m41475a())) {
            C7799a.m42019c(MapItem.KEY_CLICK_TAG, "xxx floor:" + c7754aM41497a.m41487d());
            C7854e.m42312a(c7754aM41497a.m41487d(), c7754aM41497a.m41475a(), false);
            if ((C7699b.m41013m().m41020G() instanceof C7759b) && (c7761a = ((C7759b) C7699b.m41013m().m41020G()).f37565C) != null) {
                c7761a.m41662a(c7754aM41497a.m41487d());
            }
        }
        if (C7699b.m41013m().m41020G() != null) {
            C7699b.m41013m().m41020G().mo40262b();
        }
        if (z10) {
            int i12 = this.f37809d;
            if (z11) {
                if (i12 == 1) {
                    C7774d c7774d = new C7774d(this.f37808c, C7756c.m41497a(this.f37809d + 1), -1);
                    c7774d.setTag(Integer.valueOf(this.f37809d + 1));
                    C7774d c7774dM41787a = m41787a(c7774d, C7756c.m41521o());
                    addView(c7774dM41787a);
                    this.f37811f.add(c7774dM41787a);
                }
                if (this.f37809d >= 2) {
                    this.f37814i += C7756c.m41518l();
                    removeView(this.f37811f.get(0));
                    this.f37811f.remove(0);
                    C7799a.m42019c("curscreen", "curscreen" + this.f37809d);
                    if (this.f37809d < C7756c.m41514h()) {
                        C7774d c7774d2 = new C7774d(this.f37808c, C7756c.m41497a(this.f37809d + 1), -1);
                        c7774d2.setTag(Integer.valueOf(this.f37809d + 1));
                        C7774d c7774dM41787a2 = m41787a(c7774d2, C7756c.m41521o());
                        addView(c7774dM41787a2);
                        this.f37811f.add(c7774dM41787a2);
                    }
                }
            } else {
                if (i12 >= 1) {
                    this.f37814i -= C7756c.m41515i();
                    if (getChildCount() == 3) {
                        removeView(this.f37811f.get(2));
                        this.f37811f.remove(2);
                        C7774d c7774d3 = new C7774d(this.f37808c, C7756c.m41497a(this.f37809d - 1), -1);
                        c7774d3.setTag(Integer.valueOf(this.f37809d - 1));
                        C7774d c7774dM41787a3 = m41787a(c7774d3, C7756c.m41516j());
                        addView(c7774dM41787a3);
                        this.f37811f.add(0, c7774dM41787a3);
                    } else if (getChildCount() == 2) {
                        C7774d c7774d4 = new C7774d(this.f37808c, C7756c.m41497a(this.f37809d - 1), -1);
                        c7774d4.setTag(Integer.valueOf(this.f37809d - 1));
                        C7774d c7774dM41787a4 = m41787a(c7774d4, C7756c.m41516j());
                        addView(c7774dM41787a4);
                        this.f37811f.add(0, c7774dM41787a4);
                    }
                }
                if (this.f37809d == 0 && getChildCount() == 3) {
                    removeView(this.f37811f.get(2));
                    this.f37811f.remove(2);
                }
            }
        }
        if (z10) {
            if (z11) {
                iM41515i = (this.f37814i + C7756c.m41515i()) - getScrollX();
            } else {
                int i13 = this.f37809d;
                int iM41515i2 = this.f37814i;
                if (i13 == 0) {
                    scrollX = getScrollX();
                } else {
                    iM41515i2 += C7756c.m41515i();
                    scrollX = getScrollX();
                }
                iM41515i = iM41515i2 - scrollX;
            }
            int i14 = iM41515i;
            C7799a.m42019c("aaa", "dx******************" + i14);
            this.f37810e.startScroll(getScrollX(), 0, i14, 0, Math.abs(i14));
            this.f37815j = false;
        }
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    public void m41791b() {
        if (C7699b.m41013m().m41020G() instanceof C7759b) {
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        C7799a.m42019c(f37806a, "computeScroll");
        if (!this.f37810e.computeScrollOffset()) {
            a aVar = this.f37818m;
            if (aVar != null) {
                aVar.mo41606a();
            }
            this.f37815j = true;
            return;
        }
        C7799a.m42019c(f37806a, this.f37810e.getCurrX() + "======" + this.f37810e.getCurrY());
        scrollTo(this.f37810e.getCurrX(), this.f37810e.getCurrY());
        C7799a.m42019c(f37806a, "### getleft is " + getLeft() + " ### getRight is " + getRight());
        postInvalidate();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C7799a.m42019c(f37806a, "onInterceptTouchEvent-slop:" + this.f37820o);
        int action = motionEvent.getAction();
        if (action == 2 && this.f37819n != 0) {
            return true;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (action == 0) {
            C7799a.m42019c(f37806a, "onInterceptTouchEvent down");
            this.f37821p = x10;
            this.f37822q = y10;
            C7799a.m42019c(f37806a, this.f37810e.isFinished() + "");
            this.f37819n = !this.f37810e.isFinished() ? 1 : 0;
        } else if (action == 1) {
            C7799a.m42019c(f37806a, "onInterceptTouchEvent up or cancel");
            this.f37819n = 0;
        } else if (action == 2) {
            C7799a.m42019c(f37806a, "onInterceptTouchEvent move");
            if (((int) Math.abs(this.f37821p - x10)) > this.f37820o) {
                this.f37819n = 1;
            }
        } else if (action == 3) {
            C7799a.m42019c(f37806a, "onInterceptTouchEvent up or cancel");
            this.f37819n = 0;
        }
        C7799a.m42019c(f37806a, this.f37819n + "====0");
        return this.f37819n != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        C7799a.m42019c(f37806a, "--- start onLayout --");
        C7799a.m42019c("view count onlayout", getChildCount() + "child count");
        int childCount = getChildCount();
        C7799a.m42019c(f37806a, "--- onLayout childCount is -->" + childCount);
        if (childCount == 2) {
            int iM41512g = C7756c.m41512g();
            int iM41514h = C7756c.m41514h();
            ArrayList<View> arrayList = this.f37811f;
            if (iM41512g == iM41514h) {
                View view = arrayList.get(0);
                if (view.getVisibility() != 8 && C7756c.m41515i() != -1) {
                    int i14 = this.f37814i;
                    view.layout(i14, 0, C7756c.m41515i() + i14, this.f37816k);
                }
                View view2 = this.f37811f.get(1);
                if (view2.getVisibility() != 8 && C7756c.m41515i() != -1 && C7756c.m41504c() != -1) {
                    view2.layout(this.f37814i + C7756c.m41515i(), 0, this.f37814i + C7756c.m41515i() + C7756c.m41504c(), this.f37816k);
                }
            } else {
                View view3 = arrayList.get(0);
                if (view3.getVisibility() != 8 && C7756c.m41504c() != -1) {
                    int i15 = this.f37814i;
                    view3.layout(i15, 0, C7756c.m41504c() + i15, this.f37816k);
                }
                View view4 = this.f37811f.get(1);
                if (view4.getVisibility() != 8) {
                    view4.layout(this.f37814i + C7756c.m41504c(), 0, this.f37814i + C7756c.m41504c() + C7756c.m41520n(), this.f37816k);
                }
            }
        }
        if (childCount == 3) {
            View view5 = this.f37811f.get(0);
            if (view5.getVisibility() != 8 && C7756c.m41515i() != -1) {
                int i16 = this.f37814i;
                view5.layout(i16, 0, C7756c.m41515i() + i16, this.f37816k);
            }
            C7799a.m42019c("aaa", "0**" + view5.getLeft() + "**" + view5.getRight());
            View view6 = this.f37811f.get(1);
            if (view6.getVisibility() != 8) {
                view6.layout(this.f37814i + C7756c.m41515i(), 0, this.f37814i + C7756c.m41515i() + C7756c.m41504c(), this.f37816k);
            }
            C7799a.m42019c("aaa", "1**" + view6.getLeft() + "**" + view6.getRight());
            View view7 = this.f37811f.get(2);
            if (view7.getVisibility() != 8) {
                view7.layout(this.f37814i + C7756c.m41515i() + C7756c.m41504c(), 0, this.f37814i + C7756c.m41515i() + C7756c.m41504c() + C7756c.m41520n(), this.f37816k);
            }
            C7799a.m42019c("aaa", "2**" + view7.getLeft() + "**" + view7.getRight());
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        C7799a.m42019c(f37806a, "--- start onMeasure --");
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        int childCount = getChildCount();
        C7799a.m42019c(f37806a, "--- onMeasure childCount is -->" + childCount);
        for (int i12 = 0; i12 < childCount; i12++) {
            getChildAt(i12).measure(getWidth(), 200);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C7799a.m42019c(f37806a, "--- onTouchEvent--> ");
        C7799a.m42019c(f37806a, "onTouchEvent start");
        if (this.f37823r == null) {
            C7799a.m42019c(f37806a, "onTouchEvent start-------** VelocityTracker.obtain");
            this.f37823r = VelocityTracker.obtain();
        }
        this.f37823r.addMovement(motionEvent);
        super.onTouchEvent(motionEvent);
        float x10 = motionEvent.getX();
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z10 = true;
            if (action == 1) {
                if (C7756c.m41524r() == EnumC7755b.REFRESH_GUIDANCE || C7756c.m41524r() == EnumC7755b.GUIDING) {
                    C7831a.m42177a().m42180a("FootNaviPG.segment");
                    C7756c.m41501a(EnumC7755b.GUIDING_TO_SEGMENTBROWSE);
                    C7699b.m41013m().m41116r().m41975u();
                    C7699b.m41013m().m41110k().run("强诱导转到分段");
                }
                if (this.f37815j) {
                    VelocityTracker velocityTracker = this.f37823r;
                    velocityTracker.computeCurrentVelocity(1000);
                    int xVelocity = (int) velocityTracker.getXVelocity();
                    C7799a.m42019c(f37806a, "---velocityX---" + xVelocity);
                    int i10 = f37807b;
                    if (xVelocity > i10) {
                        C7799a.m42019c(f37806a, "snap left");
                        if (C7756c.m41512g() == C7756c.m41525s()) {
                            C7799a.m42019c("yang13", "该点是起点，不能左滑");
                        } else {
                            m41789a(this.f37809d - 1);
                        }
                    } else if (xVelocity < (-i10)) {
                        C7799a.m42019c(f37806a, "snap right");
                        if (C7756c.m41512g() == C7756c.m41514h()) {
                            C7799a.m42019c("yang13", "该点是终点，不能右滑");
                        } else {
                            m41789a(this.f37809d + 1);
                        }
                    }
                    VelocityTracker velocityTracker2 = this.f37823r;
                    if (velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.f37823r = null;
                    }
                    this.f37819n = 0;
                }
            } else if (action != 2) {
                if (action == 3) {
                    this.f37819n = 0;
                }
            } else if (this.f37815j) {
                int i11 = (int) (this.f37821p - x10);
                if (C7756c.m41512g() == C7756c.m41525s() && i11 < 0) {
                    z10 = false;
                }
                if (C7756c.m41512g() == C7756c.m41514h() && i11 > 0) {
                    z10 = false;
                }
                if (z10) {
                    C7799a.m42019c(f37806a, "--- MotionEvent.ACTION_MOVE--> detaX is " + i11);
                    this.f37821p = x10;
                }
            }
        } else if (this.f37815j) {
            Scroller scroller = this.f37810e;
            if (scroller != null && !scroller.isFinished()) {
                this.f37810e.abortAnimation();
            }
            this.f37821p = x10;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private C7774d m41787a(C7774d c7774d, C7754a c7754a) {
        return c7774d;
    }

    /* JADX INFO: renamed from: a */
    private void m41788a() {
        C7699b.m41013m().m41020G().mo40262b();
        this.f37810e = new Scroller(this.f37808c);
        this.f37816k = C7772b.m41764a(this.f37808c, 95.0f);
        if (C7756c.m41512g() != 0) {
            C7774d c7774d = new C7774d(this.f37808c, C7756c.m41497a(C7756c.m41512g() - 1), -1);
            c7774d.setTag(Integer.valueOf(C7756c.m41512g() - 1));
            this.f37811f.add(m41787a(c7774d, C7756c.m41516j()));
            this.f37814i = 0 - C7756c.m41515i();
            this.f37809d = C7756c.m41512g();
        }
        C7774d c7774d2 = new C7774d(this.f37808c, C7756c.m41497a(C7756c.m41512g()), -1);
        c7774d2.setTag(Integer.valueOf(C7756c.m41512g()));
        this.f37811f.add(m41787a(c7774d2, C7756c.m41506d()));
        C7756c.m41509e(C7756c.m41512g());
        if (C7756c.m41512g() != C7756c.m41514h()) {
            C7774d c7774d3 = new C7774d(this.f37808c, C7756c.m41497a(C7756c.m41512g() + 1), -1);
            c7774d3.setTag(Integer.valueOf(C7756c.m41512g() + 1));
            this.f37811f.add(m41787a(c7774d3, C7756c.m41521o()));
        }
        for (int i10 = 0; i10 < this.f37811f.size(); i10++) {
            addView(this.f37811f.get(i10));
        }
        this.f37820o = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    /* JADX INFO: renamed from: a */
    public void m41790a(a aVar) {
        this.f37818m = aVar;
    }
}
