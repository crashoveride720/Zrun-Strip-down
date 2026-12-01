package com.baidu.navisdk.p159ui.navtag;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import androidx.viewpager.widget.AbstractC1259a;
import androidx.viewpager.widget.ViewPager;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: loaded from: classes3.dex */
public class BNAutoScrollViewPager extends ViewPager {

    /* JADX INFO: renamed from: a */
    public int f31705a;

    /* JADX INFO: renamed from: b */
    private int f31706b;

    /* JADX INFO: renamed from: c */
    private boolean f31707c;

    /* JADX INFO: renamed from: d */
    private ViewPager.InterfaceC1254j f31708d;

    /* JADX INFO: renamed from: e */
    private HandlerC7426a f31709e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.navtag.BNAutoScrollViewPager$a */
    public class C6710a implements ViewPager.InterfaceC1254j {

        /* JADX INFO: renamed from: a */
        private boolean f31710a = false;

        /* JADX INFO: renamed from: b */
        private int f31711b = 0;

        public C6710a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrollStateChanged(int i10) {
            if (i10 == 0 && this.f31710a) {
                this.f31710a = false;
                BNAutoScrollViewPager.this.setCurrentItem(this.f31711b, false);
            }
            if (i10 == 0) {
                if (BNAutoScrollViewPager.this.f31707c) {
                    BNAutoScrollViewPager.this.m33753b();
                }
            } else if (i10 == 1 || i10 == 2) {
                if (BNAutoScrollViewPager.this.f31706b >= 0) {
                    BNAutoScrollViewPager.this.f31707c = false;
                }
                BNAutoScrollViewPager.this.m33752a();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageSelected(int i10) {
            AbstractC1259a adapter = BNAutoScrollViewPager.this.getAdapter();
            if (adapter == null) {
                return;
            }
            int count = adapter.getCount() - 1;
            int count2 = adapter.getCount() - 2;
            if (count < 0) {
                count = 0;
            }
            if (count2 < 0) {
                count2 = 0;
            }
            if (i10 == count) {
                this.f31710a = true;
                this.f31711b = 1;
            } else if (i10 == 0) {
                this.f31710a = true;
                this.f31711b = count2;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.navtag.BNAutoScrollViewPager$b */
    public class HandlerC6711b extends HandlerC7426a {
        public HandlerC6711b() {
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a, android.os.Handler
        public void handleMessage(Message message) {
            BNAutoScrollViewPager bNAutoScrollViewPager = BNAutoScrollViewPager.this;
            bNAutoScrollViewPager.setCurrentItem(bNAutoScrollViewPager.getCurrentItem() + 1, true);
            sendEmptyMessageDelayed(0, BNAutoScrollViewPager.this.f31705a);
        }
    }

    public BNAutoScrollViewPager(Context context) {
        super(context);
        this.f31705a = 3000;
        this.f31706b = -1;
        this.f31707c = false;
        this.f31708d = new C6710a();
        this.f31709e = new HandlerC6711b();
        m33751c();
    }

    /* JADX INFO: renamed from: c */
    private void m33751c() {
        addOnPageChangeListener(this.f31708d);
    }

    /* JADX INFO: renamed from: a */
    public void m33752a() {
        this.f31707c = false;
        this.f31709e.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: b */
    public void m33753b() {
        this.f31707c = true;
        m33752a();
        this.f31709e.sendEmptyMessageDelayed(0, this.f31705a);
    }

    public void setEndPosition(int i10) {
        this.f31706b = i10;
    }

    public void setLoopTime(int i10) {
        this.f31705a = i10;
    }

    public BNAutoScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31705a = 3000;
        this.f31706b = -1;
        this.f31707c = false;
        this.f31708d = new C6710a();
        this.f31709e = new HandlerC6711b();
        m33751c();
    }
}
