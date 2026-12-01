package com.baidu.navisdk.module.routepreference.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes2.dex */
public class RoutePreferSeekBarView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private SeekBar f25762a;

    /* JADX INFO: renamed from: b */
    private TextView f25763b;

    /* JADX INFO: renamed from: c */
    private TextView f25764c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5275c f25765d;

    /* JADX INFO: renamed from: e */
    private RelativeLayout f25766e;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.views.RoutePreferSeekBarView$a */
    public class C5273a implements SeekBar.OnSeekBarChangeListener {
        public C5273a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (RoutePreferSeekBarView.this.f25765d != null) {
                RoutePreferSeekBarView.this.f25765d.m25103a(i10);
            }
            RoutePreferSeekBarView routePreferSeekBarView = RoutePreferSeekBarView.this;
            routePreferSeekBarView.m25098a(routePreferSeekBarView.f25763b);
            RoutePreferSeekBarView routePreferSeekBarView2 = RoutePreferSeekBarView.this;
            routePreferSeekBarView2.m25098a(routePreferSeekBarView2.f25764c);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            RoutePreferSeekBarView.this.f25763b.setVisibility(8);
            if (RoutePreferSeekBarView.this.f25764c != null) {
                RoutePreferSeekBarView.this.f25764c.setVisibility(0);
            }
            RoutePreferSeekBarView.this.f25762a.setThumb(RoutePreferSeekBarView.this.getContext().getResources().getDrawable(C4662R.drawable.nsdk_route_prefer_seekbar_thumb_pressed));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            RoutePreferSeekBarView.this.f25763b.setVisibility(0);
            if (RoutePreferSeekBarView.this.f25764c != null) {
                RoutePreferSeekBarView.this.f25764c.setVisibility(8);
            }
            if (RoutePreferSeekBarView.this.f25765d != null) {
                RoutePreferSeekBarView.this.f25765d.m25104b(RoutePreferSeekBarView.this.f25762a.getProgress());
            }
            RoutePreferSeekBarView.this.f25762a.setThumb(RoutePreferSeekBarView.this.getContext().getResources().getDrawable(C4662R.drawable.nsdk_route_prefer_seekbar_thumb_normal));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.views.RoutePreferSeekBarView$b */
    public class ViewOnLayoutChangeListenerC5274b implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.views.RoutePreferSeekBarView$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RoutePreferSeekBarView routePreferSeekBarView = RoutePreferSeekBarView.this;
                routePreferSeekBarView.m25098a(routePreferSeekBarView.f25763b);
            }
        }

        public ViewOnLayoutChangeListenerC5274b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            RoutePreferSeekBarView.this.post(new a());
            RoutePreferSeekBarView.this.f25763b.removeOnLayoutChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.views.RoutePreferSeekBarView$c */
    public interface InterfaceC5275c {
        /* JADX INFO: renamed from: a */
        void m25103a(int i10);

        /* JADX INFO: renamed from: b */
        void m25104b(int i10);
    }

    public RoutePreferSeekBarView(Context context) {
        super(context);
        m25097a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25098a(View view) {
        if (this.f25762a == null || view == null) {
            return;
        }
        int width = view.getWidth();
        int width2 = ((this.f25762a.getWidth() * this.f25762a.getProgress()) / 100) - (width / 2);
        int width3 = (this.f25762a.getWidth() - this.f25762a.getPaddingRight()) - width;
        int paddingLeft = this.f25762a.getPaddingLeft();
        if (view == this.f25764c) {
            width3 += ScreenUtil.getInstance().dip2px(15);
            paddingLeft -= ScreenUtil.getInstance().dip2px(20);
        }
        if (width2 < paddingLeft) {
            width2 = paddingLeft;
        }
        if (width2 <= width3) {
            width3 = width2;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).leftMargin = width3;
            view.setLayoutParams(layoutParams);
        }
    }

    private ImageView getTagView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(getContext().getResources().getDrawable(C4662R.drawable.nsdk_route_prefer_seekbar_tag));
        return imageView;
    }

    public void setBottomHintViewText(String str) {
        TextView textView = this.f25763b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setCallBack(InterfaceC5275c interfaceC5275c) {
        this.f25765d = interfaceC5275c;
    }

    public void setProgress(int i10) {
        this.f25762a.setProgress(i10);
    }

    public void setTopHintView(TextView textView) {
        this.f25764c = textView;
    }

    public void setTopHintViewText(String str) {
        TextView textView = this.f25764c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public RoutePreferSeekBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25097a();
    }

    public RoutePreferSeekBarView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25097a();
    }

    /* JADX INFO: renamed from: a */
    private void m25097a() {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_route_prefer_seekbar_view, this);
        this.f25762a = (SeekBar) findViewById(C4662R.id.seekbar);
        this.f25763b = (TextView) findViewById(C4662R.id.bottomHintView);
        this.f25766e = (RelativeLayout) findViewById(C4662R.id.progressTag);
        this.f25762a.setOnSeekBarChangeListener(new C5273a());
        this.f25763b.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5274b());
    }
}
