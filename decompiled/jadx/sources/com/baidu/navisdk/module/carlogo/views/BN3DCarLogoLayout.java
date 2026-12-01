package com.baidu.navisdk.module.carlogo.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.carlogo.datas.C5012a;
import com.baidu.navisdk.module.carlogo.datas.C5014c;
import com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.widget.BNLoadingView;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class BN3DCarLogoLayout extends RelativeLayout implements InterfaceC5017b, View.OnClickListener, ViewPager.InterfaceC1254j, ThreeDColorLayout.InterfaceC5029a {

    /* JADX INFO: renamed from: a */
    private TextView f23995a;

    /* JADX INFO: renamed from: b */
    private ViewPager f23996b;

    /* JADX INFO: renamed from: c */
    private TextView f23997c;

    /* JADX INFO: renamed from: d */
    private ThreeDColorLayout f23998d;

    /* JADX INFO: renamed from: e */
    private View f23999e;

    /* JADX INFO: renamed from: f */
    private Button f24000f;

    /* JADX INFO: renamed from: g */
    private BNLoadingView f24001g;

    /* JADX INFO: renamed from: h */
    private C5030a f24002h;

    /* JADX INFO: renamed from: i */
    private InterfaceC5018a f24003i;

    /* JADX INFO: renamed from: j */
    private ArrayList<View> f24004j;

    /* JADX INFO: renamed from: k */
    private BN3DCarLogoPageItem f24005k;

    /* JADX INFO: renamed from: l */
    private int f24006l;

    /* JADX INFO: renamed from: m */
    private InterfaceC5027d f24007m;

    /* JADX INFO: renamed from: n */
    private int f24008n;

    /* JADX INFO: renamed from: o */
    private ArrayList<C5014c> f24009o;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.BN3DCarLogoLayout$b */
    public class RunnableC5025b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24011a;

        public RunnableC5025b(int i10) {
            this.f24011a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BN3DCarLogoLayout.this.m23054a(this.f24011a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.BN3DCarLogoLayout$c */
    public class ViewOnClickListenerC5026c implements View.OnClickListener {
        public ViewOnClickListenerC5026c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoLayout", "onClick 加载失败 重试");
            }
            if (BN3DCarLogoLayout.this.f24003i != null) {
                BN3DCarLogoLayout.this.f24003i.mo22948c();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.BN3DCarLogoLayout$d */
    public interface InterfaceC5027d {
        /* JADX INFO: renamed from: a */
        void mo23069a();
    }

    public BN3DCarLogoLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f24008n = 0;
        m23055a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m23055a(Context context) {
        setClipChildren(false);
        C7080b.m37782a(context, C4662R.layout.nsdk_layout_3d_car_logo_panel_layout, this);
        this.f23995a = (TextView) findViewById(C4662R.id.three_d_car_logo_title);
        this.f23996b = (ViewPager) findViewById(C4662R.id.three_d_car_logo_viewpage);
        this.f23997c = (TextView) findViewById(C4662R.id.three_d_car_logo_desc);
        this.f23998d = (ThreeDColorLayout) findViewById(C4662R.id.three_d_car_logo_color_layout);
        this.f24000f = (Button) findViewById(C4662R.id.three_d_car_logo_confirm);
        this.f23999e = findViewById(C4662R.id.car_logo_color_horizontal_scroll_view);
        this.f23998d.setOnColorChangeListener(this);
        this.f24000f.setOnClickListener(this);
        findViewById(C4662R.id.three_d_car_logo_more).setOnClickListener(this);
        findViewById(C4662R.id.bnav_rg_close_iv).setOnClickListener(this);
        this.f23996b.setClipChildren(false);
        this.f23996b.setPageMargin(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp));
        this.f23996b.addOnPageChangeListener(this);
        ViewPager viewPager = this.f23996b;
        viewPager.setPageTransformer(true, new C5031b(viewPager));
    }

    /* JADX INFO: renamed from: c */
    private void m23060c(C5014c c5014c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "changeConfirmBtnState: " + c5014c);
        }
        Button button = this.f24000f;
        if (button == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoLayout", "changeConfirmBtnState mConfirmBtn == null");
                return;
            }
            return;
        }
        int i10 = c5014c.f23980p;
        if (i10 != 1) {
            if (i10 == 2) {
                button.setText(C4662R.string.nsdk_start_download);
                this.f24000f.setEnabled(true);
                return;
            } else {
                button.setText(C4662R.string.nsdk_cancel_download);
                this.f24000f.setEnabled(true);
                return;
            }
        }
        boolean zM23029i = c5014c.m23029i();
        Button button2 = this.f24000f;
        if (zM23029i) {
            button2.setText(C4662R.string.nsdk_in_use);
            this.f24000f.setEnabled(false);
        } else {
            button2.setText(C4662R.string.nsdk_confirm_change);
            this.f24000f.setEnabled(true);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m23063d(C5014c c5014c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "changeDescAndColorIndicatorState: " + c5014c);
        }
        if (!c5014c.m23027g()) {
            View view = this.f23999e;
            if (view != null) {
                view.setVisibility(8);
            }
            TextView textView = this.f23997c;
            if (textView != null) {
                textView.setText(JarUtils.getResources().getString(C4662R.string.nsdk_3d_car_logo_space_usage_desc, c5014c.f23991j));
                this.f23997c.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView2 = this.f23997c;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        if (this.f23999e != null) {
            boolean zM23035c = c5014c.m23035c();
            View view2 = this.f23999e;
            if (!zM23035c) {
                view2.setVisibility(8);
                return;
            }
            view2.setVisibility(0);
            ThreeDColorLayout threeDColorLayout = this.f23998d;
            if (threeDColorLayout != null) {
                threeDColorLayout.m23087a(c5014c.f23994m, c5014c.f23978n, c5014c.f23982a);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m23064e() {
        BNLoadingView bNLoadingView = this.f24001g;
        if (bNLoadingView == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoLayout", "removeLoadingView loadingView == null");
            }
        } else if (bNLoadingView.getParent() != null) {
            removeView(this.f24001g);
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "removeLoadingView parent view is null");
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: b */
    public void mo23046b(C5014c c5014c, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "downloadZipSuccess: " + i10 + ", model:" + c5014c + ",mCurrentCarLogoId: " + this.f24006l);
        }
        if (i10 == this.f24006l) {
            BN3DCarLogoPageItem bN3DCarLogoPageItem = this.f24005k;
            if (bN3DCarLogoPageItem != null) {
                bN3DCarLogoPageItem.m23073a();
                InterfaceC5018a interfaceC5018a = this.f24003i;
                if (interfaceC5018a != null) {
                    this.f24005k.m23075a(c5014c.m23023a(interfaceC5018a.mo22943a()));
                }
            }
            mo23045b(c5014c);
            return;
        }
        C5030a c5030a = this.f24002h;
        BN3DCarLogoPageItem bN3DCarLogoPageItemM23098b = c5030a != null ? c5030a.m23098b(i10) : null;
        if (bN3DCarLogoPageItemM23098b != null) {
            bN3DCarLogoPageItemM23098b.m23073a();
            InterfaceC5018a interfaceC5018a2 = this.f24003i;
            if (interfaceC5018a2 != null) {
                bN3DCarLogoPageItemM23098b.m23075a(c5014c.m23023a(interfaceC5018a2.mo22943a()));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f24007m != null && motionEvent.getAction() == 0) {
            this.f24007m.mo23069a();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC5018a interfaceC5018a;
        int id2 = view.getId();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "onClick: " + view);
        }
        if (C7086h.m37839a()) {
            return;
        }
        if (id2 == C4662R.id.three_d_car_logo_more) {
            InterfaceC5018a interfaceC5018a2 = this.f24003i;
            if (interfaceC5018a2 != null) {
                interfaceC5018a2.mo22945b();
                return;
            }
            return;
        }
        if (id2 == C4662R.id.bnav_rg_close_iv) {
            InterfaceC5018a interfaceC5018a3 = this.f24003i;
            if (interfaceC5018a3 != null) {
                interfaceC5018a3.mo22942a(true);
                return;
            }
            return;
        }
        if (id2 != C4662R.id.three_d_car_logo_confirm || (interfaceC5018a = this.f24003i) == null) {
            return;
        }
        interfaceC5018a.mo22946b(this.f24006l);
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    public void onDestroy() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "onDestroy: ");
        }
        this.f24003i = null;
        ArrayList<View> arrayList = this.f24004j;
        if (arrayList != null) {
            arrayList.clear();
            this.f24004j = null;
        }
        ThreeDColorLayout threeDColorLayout = this.f23998d;
        if (threeDColorLayout != null) {
            threeDColorLayout.m23086a();
            this.f23998d = null;
        }
        ViewPager viewPager = this.f23996b;
        if (viewPager != null) {
            viewPager.setAdapter(null);
            this.f23996b = null;
        }
        this.f24005k = null;
        C5030a c5030a = this.f24002h;
        if (c5030a != null) {
            c5030a.m23096a();
            this.f24002h = null;
        }
        this.f24009o = null;
        this.f24007m = null;
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
    public void onPageScrollStateChanged(int i10) {
        BN3DCarLogoPageItem bN3DCarLogoPageItem;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "onPageScrollStateChanged: " + i10);
        }
        if (i10 != 1 || (bN3DCarLogoPageItem = this.f24005k) == null) {
            return;
        }
        bN3DCarLogoPageItem.m23079d();
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
    public void onPageScrolled(int i10, float f10, int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
    public void onPageSelected(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "onPageSelected mCurrentPosition: " + this.f24008n + ", position:" + i10);
        }
        this.f24008n = i10;
        C5030a c5030a = this.f24002h;
        if (c5030a != null) {
            BN3DCarLogoPageItem bN3DCarLogoPageItemM23095a = c5030a.m23095a(i10);
            this.f24005k = bN3DCarLogoPageItemM23095a;
            if (bN3DCarLogoPageItemM23095a != null) {
                m23054a(i10);
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoLayout", "onPageSelected mCurrentPageItem == null,  position:" + i10);
            }
            post(new RunnableC5025b(i10));
        }
    }

    public void setOnTouchDownListener(InterfaceC5027d interfaceC5027d) {
        this.f24007m = interfaceC5027d;
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    public void setPanelListener(InterfaceC5018a interfaceC5018a) {
        this.f24003i = interfaceC5018a;
    }

    public BN3DCarLogoLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BN3DCarLogoLayout(Context context) {
        this(context, null);
    }

    public BN3DCarLogoLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f24008n = 0;
        m23055a(context);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.BN3DCarLogoLayout$a */
    public class C5024a implements C5030a.b {
        public C5024a() {
        }

        @Override // com.baidu.navisdk.module.carlogo.views.C5030a.b
        /* JADX INFO: renamed from: a */
        public boolean mo23067a(int i10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoLayout", "isCurrentPosition: " + i10);
            }
            return i10 == BN3DCarLogoLayout.this.f24008n;
        }

        @Override // com.baidu.navisdk.module.carlogo.views.C5030a.b
        /* JADX INFO: renamed from: b */
        public void mo23068b(int i10) {
            int i11 = BN3DCarLogoLayout.this.f24008n;
            BN3DCarLogoLayout bN3DCarLogoLayout = BN3DCarLogoLayout.this;
            if (i10 == i11) {
                if (bN3DCarLogoLayout.f24005k != null) {
                    BN3DCarLogoLayout.this.f24005k.m23078c();
                }
            } else {
                if (bN3DCarLogoLayout.f24005k != null) {
                    BN3DCarLogoLayout.this.f24005k.m23079d();
                }
                if (BN3DCarLogoLayout.this.f23996b != null) {
                    BN3DCarLogoLayout.this.f23996b.setCurrentItem(i10, true);
                }
            }
        }

        @Override // com.baidu.navisdk.module.carlogo.views.C5030a.b
        /* JADX INFO: renamed from: a */
        public boolean mo23066a() {
            if (BN3DCarLogoLayout.this.f24003i != null) {
                return BN3DCarLogoLayout.this.f24003i.mo22943a();
            }
            return true;
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: c */
    public void mo23047c() {
        int id2;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "startLoading: ");
        }
        int childCount = getChildCount();
        if (this.f24004j == null) {
            this.f24004j = new ArrayList<>(childCount);
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (id2 = childAt.getId()) != C4662R.id.three_d_car_logo_title && id2 != C4662R.id.divide_line && id2 != C4662R.id.bnav_rg_close_iv) {
                this.f24004j.add(childAt);
                childAt.setVisibility(4);
            }
        }
        m23062d();
        BNLoadingView bNLoadingView = this.f24001g;
        if (bNLoadingView != null) {
            bNLoadingView.resetBottomLoadtab(1);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23058b(ArrayList<C5014c> arrayList, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "initPanel: " + Arrays.toString(arrayList.toArray()) + ", currentPosition:" + i10);
        }
        this.f24008n = i10;
        int width = (getWidth() / 4) + (this.f23996b.getPageMargin() * 2);
        if (width > 0) {
            this.f23996b.setPadding(width, 0, width, 0);
        }
        this.f24009o = arrayList;
        C5030a c5030a = this.f24002h;
        if (c5030a == null) {
            this.f24002h = new C5030a(getContext(), arrayList, new C5024a());
        } else {
            c5030a.m23097a(arrayList);
        }
        this.f23996b.setAdapter(this.f24002h);
    }

    /* JADX INFO: renamed from: d */
    private void m23062d() {
        if (this.f24001g == null) {
            this.f24001g = new BNLoadingView(getContext());
        }
        if (this.f24001g.getParent() != null) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "addLoadingView: ");
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_214dp));
        layoutParams.addRule(3, C4662R.id.three_d_car_logo_title);
        addView(this.f24001g, layoutParams);
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: b */
    public void mo23044b() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "loadFailed: ");
        }
        BNLoadingView bNLoadingView = this.f24001g;
        if (bNLoadingView != null) {
            bNLoadingView.resetBottomLoadtab(3);
            this.f24001g.setErrorViewText("加载失败", true);
            this.f24001g.setErrorRepeatBtnListener(new ViewOnClickListenerC5026c());
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: b */
    public void mo23045b(C5014c c5014c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "selectedCarLogoChange: " + c5014c);
        }
        if (c5014c == null) {
            return;
        }
        if (c5014c.f23982a != this.f24006l) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoLayout", "selectedCarLogoChange: " + c5014c.f23982a + ",mCurrentCarLogoId: " + this.f24006l);
            }
            LogUtil.printCallStack();
        }
        TextView textView = this.f23995a;
        if (textView != null) {
            textView.setText(c5014c.f23983b);
        }
        m23063d(c5014c);
        m23060c(c5014c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23054a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "changeCurrentSelected3DCarLogo: " + i10);
        }
        C5030a c5030a = this.f24002h;
        if (c5030a != null) {
            BN3DCarLogoPageItem bN3DCarLogoPageItemM23095a = c5030a.m23095a(i10);
            this.f24005k = bN3DCarLogoPageItemM23095a;
            if (bN3DCarLogoPageItemM23095a != null) {
                this.f24006l = ((Integer) bN3DCarLogoPageItemM23095a.getTag()).intValue();
                this.f24005k.m23078c();
                InterfaceC5018a interfaceC5018a = this.f24003i;
                if (interfaceC5018a != null) {
                    interfaceC5018a.mo22937a(i10, this.f24006l);
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BN3DCarLogoLayout", "changeCurrentSelected3DCarLogo position: " + i10 + ", mCurrentPageItem:" + this.f24005k + ", mCurrentCarLogoId:" + this.f24006l);
                    return;
                }
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoLayout", "changeCurrentSelected3DCarLogo mCurrentPageItem == null");
            }
            InterfaceC5018a interfaceC5018a2 = this.f24003i;
            if (interfaceC5018a2 != null) {
                interfaceC5018a2.mo22942a(false);
            }
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: a */
    public void mo23042a(ArrayList<C5014c> arrayList, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "loadSuccess currentPosition: " + i10 + ", " + Arrays.toString(arrayList.toArray()));
        }
        m23064e();
        ArrayList<View> arrayList2 = this.f24004j;
        if (arrayList2 != null) {
            for (View view : arrayList2) {
                if (view != null) {
                    view.setVisibility(0);
                }
            }
            this.f24004j.clear();
        }
        m23058b(arrayList, i10);
        if (i10 == 0) {
            onPageSelected(0);
        } else {
            this.f23996b.setCurrentItem(i10, false);
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: a */
    public void mo23040a(C5014c c5014c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "handlerCancelDownload: " + c5014c + ",mCurrentCarLogoId:" + this.f24006l);
        }
        if (c5014c != null && c5014c.f23982a == this.f24006l) {
            BN3DCarLogoPageItem bN3DCarLogoPageItem = this.f24005k;
            if (bN3DCarLogoPageItem != null) {
                bN3DCarLogoPageItem.m23073a();
            }
            m23060c(c5014c);
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: a */
    public void mo23037a() {
        BN3DCarLogoPageItem bN3DCarLogoPageItem = this.f24005k;
        if (bN3DCarLogoPageItem != null) {
            bN3DCarLogoPageItem.m23079d();
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: a */
    public void mo23039a(int i10, C5014c c5014c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "startDownloadZip: " + i10);
        }
        BN3DCarLogoPageItem bN3DCarLogoPageItem = this.f24005k;
        if (bN3DCarLogoPageItem != null && i10 == this.f24006l) {
            bN3DCarLogoPageItem.m23074a(0);
        }
        m23060c(c5014c);
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: a */
    public void mo23041a(C5014c c5014c, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "downloadZipFailed: " + i10 + ", mCurrentCarLogoId:" + this.f24006l);
        }
        if (i10 == this.f24006l) {
            BN3DCarLogoPageItem bN3DCarLogoPageItem = this.f24005k;
            if (bN3DCarLogoPageItem != null) {
                bN3DCarLogoPageItem.m23073a();
            }
            Button button = this.f24000f;
            if (button != null) {
                button.setEnabled(true);
            }
            if (c5014c != null) {
                m23060c(c5014c);
                return;
            }
            return;
        }
        C5030a c5030a = this.f24002h;
        BN3DCarLogoPageItem bN3DCarLogoPageItemM23098b = c5030a != null ? c5030a.m23098b(i10) : null;
        if (bN3DCarLogoPageItemM23098b != null) {
            bN3DCarLogoPageItemM23098b.m23073a();
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: a */
    public void mo23038a(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "onDownloadZipProgress: " + i10 + ",carLogoId: " + i11 + ", mCurrentCarLogoId:" + this.f24006l);
        }
        BN3DCarLogoPageItem bN3DCarLogoPageItem = this.f24005k;
        if (bN3DCarLogoPageItem != null && i11 == this.f24006l) {
            bN3DCarLogoPageItem.m23074a(i10);
            return;
        }
        C5030a c5030a = this.f24002h;
        BN3DCarLogoPageItem bN3DCarLogoPageItemM23098b = c5030a != null ? c5030a.m23098b(i11) : null;
        if (bN3DCarLogoPageItemM23098b != null) {
            bN3DCarLogoPageItemM23098b.m23074a(i10);
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.views.ThreeDColorLayout.InterfaceC5029a
    /* JADX INFO: renamed from: a */
    public void mo23065a(C5012a c5012a, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "onColorChange: " + c5012a + ", carLogoId:" + i10);
        }
        InterfaceC5018a interfaceC5018a = this.f24003i;
        if (interfaceC5018a != null) {
            boolean zMo22944a = interfaceC5018a.mo22944a(c5012a, i10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoLayout", "onColorChange result: " + zMo22944a);
            }
            if (zMo22944a) {
                C5014c c5014cMo22936a = this.f24003i.mo22936a(i10);
                BN3DCarLogoPageItem bN3DCarLogoPageItem = this.f24005k;
                if (bN3DCarLogoPageItem != null) {
                    bN3DCarLogoPageItem.m23075a(c5014cMo22936a.m23023a(this.f24003i.mo22943a()));
                }
                m23060c(c5014cMo22936a);
            }
        }
    }

    @Override // com.baidu.navisdk.module.carlogo.interfaces.InterfaceC5017b
    /* JADX INFO: renamed from: a */
    public void mo23043a(boolean z10) {
        ArrayList<C5014c> arrayList;
        if (this.f24002h != null && (arrayList = this.f24009o) != null && !arrayList.isEmpty()) {
            int size = this.f24009o.size();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BN3DCarLogoLayout", "updateStyle childCount: " + size);
            }
            for (int i10 = 0; i10 < size; i10++) {
                BN3DCarLogoPageItem bN3DCarLogoPageItemM23095a = this.f24002h.m23095a(i10);
                if (bN3DCarLogoPageItemM23095a == null) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("BN3DCarLogoLayout", "updateStyle pageItem == null index:" + i10);
                    }
                } else {
                    C5014c c5014c = this.f24009o.get(i10);
                    if (c5014c != null) {
                        bN3DCarLogoPageItemM23095a.m23075a(c5014c.m23023a(z10));
                    }
                }
            }
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BN3DCarLogoLayout", "updateStyle mLogoAdapter == null or m3DModelList == null ");
        }
    }
}
