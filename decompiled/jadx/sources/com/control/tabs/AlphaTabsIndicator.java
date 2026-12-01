package com.control.tabs;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.baidu.p057b.C3582i;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;
import p654u9.C18979a;
import p654u9.InterfaceC18981c;

/* JADX INFO: loaded from: classes3.dex */
public class AlphaTabsIndicator extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public ViewPager f39972a;

    /* JADX INFO: renamed from: b */
    public List<C18979a> f39973b;

    /* JADX INFO: renamed from: c */
    public boolean f39974c;

    /* JADX INFO: renamed from: d */
    public int f39975d;

    /* JADX INFO: renamed from: e */
    public int f39976e;

    /* JADX INFO: renamed from: com.control.tabs.AlphaTabsIndicator$a */
    public class RunnableC8248a implements Runnable {
        public RunnableC8248a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AlphaTabsIndicator.this.m43792h();
        }
    }

    /* JADX INFO: renamed from: com.control.tabs.AlphaTabsIndicator$b */
    public class ViewOnClickListenerC8249b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public int f39978a;

        public ViewOnClickListenerC8249b(int i10) {
            this.f39978a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AlphaTabsIndicator.this.m43793i();
            ((C18979a) AlphaTabsIndicator.this.f39973b.get(this.f39978a)).setIconAlpha(1.0f);
            AlphaTabsIndicator.m43785a(AlphaTabsIndicator.this);
            if (AlphaTabsIndicator.this.f39972a != null) {
                AlphaTabsIndicator.this.f39972a.setCurrentItem(this.f39978a, false);
            }
            AlphaTabsIndicator.this.f39976e = this.f39978a;
        }
    }

    /* JADX INFO: renamed from: com.control.tabs.AlphaTabsIndicator$c */
    public class C8250c extends ViewPager.C1257m {
        public C8250c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrolled(int i10, float f10, int i11) {
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                ((C18979a) AlphaTabsIndicator.this.f39973b.get(i10)).setIconAlpha(1.0f - f10);
                ((C18979a) AlphaTabsIndicator.this.f39973b.get(i10 + 1)).setIconAlpha(f10);
            }
            AlphaTabsIndicator.this.f39976e = i10;
        }

        @Override // androidx.viewpager.widget.ViewPager.C1257m, androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            AlphaTabsIndicator.this.m43793i();
            ((C18979a) AlphaTabsIndicator.this.f39973b.get(i10)).setIconAlpha(1.0f);
            AlphaTabsIndicator.this.f39976e = i10;
        }
    }

    public AlphaTabsIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f39976e = 0;
        post(new RunnableC8248a());
    }

    /* JADX INFO: renamed from: a */
    public static /* bridge */ /* synthetic */ InterfaceC18981c m43785a(AlphaTabsIndicator alphaTabsIndicator) {
        alphaTabsIndicator.getClass();
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m43791g() {
        this.f39974c = true;
        this.f39973b = new ArrayList();
        this.f39975d = getChildCount();
        ViewPager viewPager = this.f39972a;
        if (viewPager != null) {
            if (viewPager.getAdapter() == null) {
                C3582i.m15514a("viewpager的adapter为null");
                return;
            } else {
                if (this.f39972a.getAdapter().getCount() != this.f39975d) {
                    C16412h0.m82600a("子View数量必须和ViewPager条目数量一致");
                    return;
                }
                this.f39972a.addOnPageChangeListener(new C8250c());
            }
        }
        for (int i10 = 0; i10 < this.f39975d; i10++) {
            if (!(getChildAt(i10) instanceof C18979a)) {
                C16412h0.m82600a("TabIndicator的子View必须是TabView");
                return;
            }
            C18979a c18979a = (C18979a) getChildAt(i10);
            this.f39973b.add(c18979a);
            c18979a.setOnClickListener(new ViewOnClickListenerC8249b(i10));
        }
        this.f39973b.get(this.f39976e).setIconAlpha(1.0f);
    }

    public C18979a getCurrentItemView() {
        m43792h();
        return this.f39973b.get(this.f39976e);
    }

    public C18979a getTabView(int i10) {
        m43792h();
        return this.f39973b.get(i10);
    }

    /* JADX INFO: renamed from: h */
    public final void m43792h() {
        if (this.f39974c) {
            return;
        }
        m43791g();
    }

    /* JADX INFO: renamed from: i */
    public final void m43793i() {
        for (int i10 = 0; i10 < this.f39975d; i10++) {
            this.f39973b.get(i10).setIconAlpha(LlmConfig.TEMPERATURE_MIN);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f39976e = bundle.getInt("state_item");
        m43793i();
        List<C18979a> list = this.f39973b;
        if (list != null) {
            list.get(this.f39976e).setIconAlpha(1.0f);
        }
        super.onRestoreInstanceState(bundle.getParcelable("instance_state"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instance_state", super.onSaveInstanceState());
        bundle.putInt("state_item", this.f39976e);
        return bundle;
    }

    public void setOnTabChangedListner(InterfaceC18981c interfaceC18981c) {
        m43792h();
    }

    public void setTabCurrenItem(int i10) {
        if (i10 >= this.f39975d || i10 <= -1) {
            C16412h0.m82600a("IndexOutOfBoundsException");
        } else {
            this.f39973b.get(i10).performClick();
        }
    }

    public void setViewPager(ViewPager viewPager) {
        this.f39972a = viewPager;
        m43791g();
    }

    public AlphaTabsIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlphaTabsIndicator(Context context) {
        this(context, null);
    }
}
