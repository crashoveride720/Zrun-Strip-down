package com.baidu.navisdk.p159ui.bubble;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.p159ui.widget.IVisibility;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.c */
/* JADX INFO: loaded from: classes3.dex */
class C6651c {

    /* JADX INFO: renamed from: a */
    private final Context f31442a;

    /* JADX INFO: renamed from: b */
    private final FrameLayout f31443b;

    /* JADX INFO: renamed from: d */
    private ArrayList<C6650b> f31445d;

    /* JADX INFO: renamed from: f */
    private ViewTreeObserver f31447f;

    /* JADX INFO: renamed from: g */
    private ViewTreeObserver.OnGlobalLayoutListener f31448g;

    /* JADX INFO: renamed from: h */
    private C6650b f31449h;

    /* JADX INFO: renamed from: c */
    private final ArrayList<C6650b> f31444c = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private InterfaceC6652d f31446e = new C6649a.b();

    /* JADX INFO: renamed from: i */
    private final AbstractC7421f<String, String> f31450i = new a("BNRRBubbleController-autoHideTask", null);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.c$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C6651c.this.m33492d();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.c$b */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f31452a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6650b f31453b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ TextView f31454c;

        public b(View view, C6650b c6650b, TextView textView) {
            this.f31452a = view;
            this.f31453b = c6650b;
            this.f31454c = textView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.f31452a.getVisibility() != 0 || this.f31452a.getWidth() == 0 || !this.f31452a.isShown()) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BubbleController", "onGlobalLayout: anchorView.getVisibility() != View.VISIBLE || mRootView == null || anchorView.getWidth() == 0 || !anchorView.isShown()");
                }
                C6651c c6651c = C6651c.this;
                c6651c.m33486a(c6651c.f31443b, 8);
                return;
            }
            int[] iArr = new int[2];
            this.f31452a.getLocationInWindow(iArr);
            FrameLayout.LayoutParams layoutParamsM33472a = C6651c.this.m33472a(this.f31453b, this.f31454c);
            if (layoutParamsM33472a == null) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BubbleController", "onGlobalLayout: layoutParams == null");
                    return;
                }
                return;
            }
            C6651c c6651c2 = C6651c.this;
            boolean z10 = false;
            c6651c2.m33486a(c6651c2.f31443b, 0);
            int[] iArrM33465a = this.f31453b.m33457e().m33465a();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BubbleController", "onGlobalLayout --> location = " + Arrays.toString(iArr) + ", lastLocation = " + Arrays.toString(iArrM33465a));
            }
            if (iArrM33465a != null && iArrM33465a.length == 2) {
                z10 = true;
                if (iArrM33465a[0] == iArr[0] && iArrM33465a[1] == iArr[1]) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("BubbleController", "onGlobalLayout --> lastLocation is same with curLocation!!!");
                        return;
                    }
                    return;
                }
            }
            this.f31453b.m33457e().m33464a(iArr);
            ViewParent parent = this.f31454c.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f31454c);
            }
            C6651c.this.f31443b.addView(this.f31454c, layoutParamsM33472a);
            C6651c.this.f31449h = this.f31453b;
            if (z10) {
                return;
            }
            if (this.f31453b.m33458f() != null) {
                this.f31453b.m33458f().mo26220b(this.f31453b);
            }
            C6651c.this.m33482b(this.f31453b.m33451b());
            if (C6651c.this.f31444c != null) {
                C6651c.this.f31444c.clear();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.c$c */
    public class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6650b f31456a;

        public c(C6650b c6650b) {
            this.f31456a = c6650b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6651c.this.m33492d();
            if (this.f31456a.m33458f() != null) {
                this.f31456a.m33458f().mo26218a(this.f31456a);
            }
        }
    }

    public C6651c(Context context, FrameLayout frameLayout) {
        this.f31442a = context;
        this.f31443b = frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public FrameLayout.LayoutParams m33472a(C6650b c6650b, TextView textView) {
        int iM33470e;
        boolean z10;
        int iM33466b;
        int i10;
        int iM33468c;
        int iM33469d;
        int iDip2px;
        View viewM33445a = c6650b.m33445a();
        int[] iArr = new int[2];
        viewM33445a.getLocationInWindow(iArr);
        C6650b.a aVarM33457e = c6650b.m33457e();
        int i11 = 0;
        if (aVarM33457e.m33470e() == 0) {
            int iM33471a = m33471a(textView, c6650b);
            int iDip2px2 = ScreenUtil.getInstance().dip2px(300);
            z10 = iM33471a > iDip2px2;
            iM33470e = Math.min(iM33471a, iDip2px2);
        } else {
            iM33470e = aVarM33457e.m33470e();
            z10 = true;
        }
        if (aVarM33457e.m33466b() == 0) {
            iM33466b = (c6650b.m33455d() == 1 || c6650b.m33455d() == 3) ? ScreenUtil.getInstance().dip2px(38) : ScreenUtil.getInstance().dip2px(38) + 14;
        } else {
            iM33466b = aVarM33457e.m33466b();
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(z10 ? iM33470e : -2, iM33466b);
        boolean z11 = aVarM33457e.m33468c() == Integer.MIN_VALUE;
        boolean z12 = aVarM33457e.m33469d() == Integer.MIN_VALUE;
        int iM33455d = c6650b.m33455d();
        if (iM33455d != 0) {
            if (iM33455d == 1) {
                iDip2px = -ScreenUtil.getInstance().dip2px(5);
                iM33468c = z11 ? iDip2px : aVarM33457e.m33468c();
                iM33469d = z12 ? 0 : aVarM33457e.m33469d();
                layoutParams.leftMargin = (iArr[0] - iM33470e) + iM33468c;
                layoutParams.topMargin = iArr[1] + ((viewM33445a.getHeight() - iM33466b) / 2) + iM33469d;
            } else if (iM33455d == 3) {
                iDip2px = ScreenUtil.getInstance().dip2px(5);
                iM33468c = z11 ? iDip2px : aVarM33457e.m33468c();
                iM33469d = z12 ? 0 : aVarM33457e.m33469d();
                layoutParams.leftMargin = iArr[0] + viewM33445a.getWidth() + iM33468c;
                layoutParams.topMargin = iArr[1] + ((viewM33445a.getHeight() - iM33466b) / 2) + iM33469d;
            } else if (iM33455d != 5) {
                layoutParams = null;
                i10 = 0;
                iM33469d = 0;
                iM33468c = 0;
            } else {
                i10 = -ScreenUtil.getInstance().dip2px(5);
                iM33468c = z11 ? 0 : aVarM33457e.m33468c();
                iM33469d = z12 ? i10 : aVarM33457e.m33469d();
                layoutParams.leftMargin = iArr[0] + ((viewM33445a.getWidth() / 2) - 54) + iM33468c;
                layoutParams.topMargin = (iArr[1] - iM33466b) + iM33469d;
            }
            i11 = iDip2px;
            i10 = 0;
        } else {
            i10 = -ScreenUtil.getInstance().dip2px(5);
            iM33468c = z11 ? 0 : aVarM33457e.m33468c();
            iM33469d = z12 ? i10 : aVarM33457e.m33469d();
            layoutParams.leftMargin = iArr[0] + ((viewM33445a.getWidth() - iM33470e) / 2) + iM33468c;
            layoutParams.topMargin = (iArr[1] - iM33466b) + iM33469d;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BubbleController", "getLayoutParams(), location = " + Arrays.toString(iArr) + " bubbleWidth = " + iM33470e + " bubbleHeight = " + iM33466b + " defaultHorizontalOffset = " + i11 + " defaultVerticalOffset = " + i10 + " horizontalOffset = " + iM33468c + " verticalOffset = " + iM33469d);
            StringBuilder sb2 = new StringBuilder("getLayoutParams(), anchorView.getWidth() = ");
            sb2.append(viewM33445a.getWidth());
            sb2.append(", anchorView.getHeight = ");
            sb2.append(viewM33445a.getHeight());
            LogUtil.m37974e("BubbleController", sb2.toString());
            StringBuilder sb3 = new StringBuilder("getLayoutParams(), layoutParams.leftMargin = ");
            sb3.append(layoutParams == null ? "null" : Integer.valueOf(layoutParams.leftMargin));
            sb3.append(", layoutParams.topMargin = ");
            sb3.append(layoutParams != null ? Integer.valueOf(layoutParams.topMargin) : "null");
            LogUtil.m37974e("BubbleController", sb3.toString());
        }
        return layoutParams;
    }

    /* JADX INFO: renamed from: b */
    private TextView m33480b(C6650b c6650b) {
        int iM33455d = c6650b.m33455d();
        if (iM33455d == 0) {
            return m33475a(C4662R.layout.nsdk_layout_route_result_bottom_bubble, c6650b);
        }
        if (iM33455d == 1) {
            return m33475a(C4662R.layout.nsdk_layout_route_result_right_bubble, c6650b);
        }
        if (iM33455d == 3) {
            return m33475a(C4662R.layout.nsdk_layout_route_result_left_bubble, c6650b);
        }
        if (iM33455d != 5) {
            return null;
        }
        return m33475a(C4662R.layout.nsdk_layout_route_result_right_top_bubble, c6650b);
    }

    /* JADX INFO: renamed from: f */
    private void m33483f() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f31450i, false);
    }

    /* JADX INFO: renamed from: g */
    private void m33484g() {
        ViewTreeObserver viewTreeObserver;
        try {
            C6650b c6650b = this.f31449h;
            if (c6650b == null || c6650b.m33445a() == null || (viewTreeObserver = this.f31447f) == null || !viewTreeObserver.isAlive()) {
                return;
            }
            this.f31447f.removeOnGlobalLayoutListener(this.f31448g);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("removeGlobalLayoutListener", e10);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m33491c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("BubbleController", "filterBubble", "mTotalBubbles", this.f31444c);
        }
        ArrayList<C6650b> arrayListMo33443a = this.f31446e.mo33443a(this.f31444c);
        this.f31445d = arrayListMo33443a;
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("BubbleController", "filterBubble", "mFilterBubbles", arrayListMo33443a);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m33492d() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BubbleController", "hide()");
        }
        m33486a(this.f31443b, 8);
        this.f31443b.removeAllViews();
        m33484g();
        m33483f();
        this.f31449h = null;
        this.f31447f = null;
    }

    /* JADX INFO: renamed from: e */
    public void m33493e() {
        m33486a(this.f31443b, 0);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.bubble.c$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private InterfaceC6652d f31458a = new C6649a.b();

        /* JADX INFO: renamed from: b */
        private final ArrayList<C6650b> f31459b = new ArrayList<>();

        public d(Context context) {
        }

        /* JADX INFO: renamed from: a */
        public void m33495a(C6651c c6651c) {
            if (c6651c == null) {
                return;
            }
            c6651c.m33485a();
            c6651c.m33488a(this.f31459b);
            c6651c.m33487a(this.f31458a);
            c6651c.m33491c();
            c6651c.m33490b();
        }

        /* JADX INFO: renamed from: a */
        public void m33494a(C6650b c6650b) {
            this.f31459b.add(c6650b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m33482b(int i10) {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f31450i, false);
        C7418c.m39119a().mo39124a(this.f31450i, new C7420e(2, 0), i10);
    }

    /* JADX INFO: renamed from: b */
    public void m33490b() {
        ArrayList<C6650b> arrayList = this.f31445d;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<C6650b> it = this.f31445d.iterator();
        while (it.hasNext()) {
            m33477a(it.next());
        }
    }

    /* JADX INFO: renamed from: b */
    private int m33479b(TextView textView, C6650b c6650b) {
        int i10 = 0;
        for (String str : c6650b.m33453c().toString().split("\n")) {
            int iM37843a = C7089k.m37843a(textView, str);
            if (iM37843a > i10) {
                i10 = iM37843a;
            }
        }
        return i10 + textView.getPaddingLeft() + textView.getPaddingRight();
    }

    /* JADX INFO: renamed from: a */
    public void m33488a(Collection<C6650b> collection) {
        if (LogUtil.LOGGABLE) {
            LogUtil.printList("BubbleController", "addAll", "bubbles", collection);
        }
        if (collection == null || collection.isEmpty()) {
            return;
        }
        for (C6650b c6650b : collection) {
            if (c6650b != null && c6650b.m33462j()) {
                this.f31444c.add(c6650b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33485a() {
        this.f31444c.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m33487a(InterfaceC6652d interfaceC6652d) {
        this.f31446e = interfaceC6652d;
    }

    /* JADX INFO: renamed from: a */
    private void m33477a(C6650b c6650b) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BubbleController", "showBubble(), bubble = " + c6650b);
        }
        if (c6650b == null || this.f31442a == null) {
            return;
        }
        this.f31443b.removeAllViews();
        this.f31449h = null;
        TextView textViewM33480b = m33480b(c6650b);
        View viewM33445a = c6650b.m33445a();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BubbleController", "showBubble(), bubbleView = " + textViewM33480b + " anchorView = " + viewM33445a);
        }
        if (viewM33445a == null || textViewM33480b == null) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BubbleController", "showBubble(), bubbleView = " + textViewM33480b + " anchorView = " + viewM33445a);
        }
        this.f31448g = new b(viewM33445a, c6650b, textViewM33480b);
        m33484g();
        ViewTreeObserver viewTreeObserver = viewM33445a.getViewTreeObserver();
        this.f31447f = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this.f31448g);
    }

    /* JADX INFO: renamed from: a */
    private TextView m33475a(int i10, C6650b c6650b) {
        TextView textView;
        if (this.f31442a == null || TextUtils.isEmpty(c6650b.m33453c()) || (textView = (TextView) JarUtils.inflate(this.f31442a, i10, null)) == null) {
            return null;
        }
        textView.setOnClickListener(new c(c6650b));
        textView.setMaxLines(c6650b.m33459g());
        textView.setVisibility(0);
        textView.setText(c6650b.m33453c());
        return textView;
    }

    /* JADX INFO: renamed from: a */
    private int m33471a(TextView textView, C6650b c6650b) {
        if (textView == null) {
            return 0;
        }
        if (c6650b.m33459g() > 1) {
            return m33479b(textView, c6650b);
        }
        return C7089k.m37843a(textView, textView.getText().toString()) + textView.getPaddingLeft() + textView.getPaddingRight();
    }

    /* JADX INFO: renamed from: a */
    public boolean m33489a(int i10) {
        C6650b c6650b = this.f31449h;
        return c6650b != null && c6650b.m33461i() == i10;
    }

    /* JADX INFO: renamed from: a */
    public <T extends View> void m33486a(T t10, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BubbleController", "setVisibility --> view = " + t10 + " visibility = " + i10);
        }
        if (t10 instanceof IVisibility) {
            ((IVisibility) t10).setVisible("bubble_controller", i10 == 0);
        } else if (t10 != null) {
            t10.setVisibility(i10);
        }
    }
}
