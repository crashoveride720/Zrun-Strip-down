package com.baidu.mapapi.map;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.mapapi.BMapManager;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.AssetsLoadUtil;
import com.baidu.mapsdkplatform.comapi.map.C4084c;
import com.baidu.mapsdkplatform.comapi.map.C4086e;
import com.baidu.mapsdkplatform.comapi.map.C4098q;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.mapsdkplatform.comapi.map.ViewOnTouchListenerC4106y;
import com.baidu.navisdk.jni.nativeif.JNICloudDataInterface;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.map.InterfaceC7677v;
import com.baidu.platform.comapi.map.MapSurfaceView;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.p259uc.crashsdk.export.CrashStatKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Timer;
import java.util.TimerTask;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(20)
public class WearMapView extends ViewGroup implements View.OnApplyWindowInsetsListener {
    public static final int BT_INVIEW = 1;

    /* JADX INFO: renamed from: b */
    private static String f19116b;

    /* JADX INFO: renamed from: h */
    private static final SparseArray<Integer> f19122h;

    /* JADX INFO: renamed from: A */
    private float f19123A;

    /* JADX INFO: renamed from: B */
    private int f19124B;

    /* JADX INFO: renamed from: C */
    private int f19125C;

    /* JADX INFO: renamed from: D */
    private int f19126D;

    /* JADX INFO: renamed from: E */
    private int f19127E;

    /* JADX INFO: renamed from: F */
    private int f19128F;

    /* JADX INFO: renamed from: G */
    private int f19129G;

    /* JADX INFO: renamed from: H */
    private boolean f19130H;

    /* JADX INFO: renamed from: i */
    private MapSurfaceView f19131i;

    /* JADX INFO: renamed from: j */
    private BaiduMap f19132j;

    /* JADX INFO: renamed from: k */
    private ImageView f19133k;

    /* JADX INFO: renamed from: l */
    private Bitmap f19134l;

    /* JADX INFO: renamed from: m */
    private ViewOnTouchListenerC4106y f19135m;
    public AnimationTask mTask;
    public Timer mTimer;
    public HandlerC3834f mTimerHandler;

    /* JADX INFO: renamed from: n */
    private boolean f19136n;

    /* JADX INFO: renamed from: o */
    private Point f19137o;

    /* JADX INFO: renamed from: p */
    private Point f19138p;

    /* JADX INFO: renamed from: q */
    private RelativeLayout f19139q;

    /* JADX INFO: renamed from: r */
    private SwipeDismissView f19140r;

    /* JADX INFO: renamed from: s */
    private TextView f19141s;

    /* JADX INFO: renamed from: t */
    private TextView f19142t;

    /* JADX INFO: renamed from: u */
    private ImageView f19143u;

    /* JADX INFO: renamed from: v */
    private boolean f19144v;

    /* JADX INFO: renamed from: w */
    private Context f19145w;

    /* JADX INFO: renamed from: x */
    ScreenShape f19146x;

    /* JADX INFO: renamed from: y */
    private boolean f19147y;

    /* JADX INFO: renamed from: z */
    private boolean f19148z;

    /* JADX INFO: renamed from: a */
    private static final String f19115a = MapView.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static int f19117c = 0;

    /* JADX INFO: renamed from: d */
    private static int f19118d = 0;

    /* JADX INFO: renamed from: e */
    private static int f19119e = 0;

    /* JADX INFO: renamed from: f */
    private static int f19120f = 0;

    /* JADX INFO: renamed from: g */
    private static int f19121g = 10;

    public class AnimationTask extends TimerTask {
        public AnimationTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Message message = new Message();
            message.what = 1;
            WearMapView.this.mTimerHandler.sendMessage(message);
        }
    }

    public interface OnDismissCallback {
        void onDismiss();

        void onNotify();
    }

    public enum ScreenShape {
        ROUND,
        RECTANGLE,
        UNDETECTED
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.WearMapView$a */
    public class C3829a implements C4084c.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CustomMapStyleCallBack f19151a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MapCustomStyleOptions f19152b;

        public C3829a(CustomMapStyleCallBack customMapStyleCallBack, MapCustomStyleOptions mapCustomStyleOptions) {
            this.f19151a = customMapStyleCallBack;
            this.f19152b = mapCustomStyleOptions;
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4084c.c
        public void onCustomMapStyleLoadFailed(int i10, String str, String str2) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f19151a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadFailed(i10, str, str2)) && !WearMapView.this.f19130H) {
                WearMapView.this.m16928a(str2, this.f19152b);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4084c.c
        public void onCustomMapStyleLoadSuccess(boolean z10, String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f19151a;
            if ((customMapStyleCallBack == null || !customMapStyleCallBack.onCustomMapStyleLoadSuccess(z10, str)) && !TextUtils.isEmpty(str)) {
                WearMapView.this.m16929a(str, "");
                WearMapView.this.setMapCustomStyleEnable(true);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.C4084c.c
        public void onPreLoadLastCustomMapStyle(String str) {
            CustomMapStyleCallBack customMapStyleCallBack = this.f19151a;
            if (customMapStyleCallBack == null || !customMapStyleCallBack.onPreLoadLastCustomMapStyle(str)) {
                WearMapView.this.f19130H = true;
                WearMapView.this.m16928a(str, this.f19152b);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.WearMapView$b */
    public class C3830b implements InterfaceC7677v {
        public C3830b() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16706a(C4100s c4100s) {
            if (WearMapView.this.f19131i == null || WearMapView.this.f19131i.getBaseMap() == null) {
                return;
            }
            float zoomLevel = WearMapView.this.f19131i.getZoomLevel();
            float f10 = WearMapView.this.f19131i.getController().mMinZoomLevel;
            WearMapView wearMapView = WearMapView.this;
            if (zoomLevel < f10) {
                zoomLevel = wearMapView.f19131i.getController().mMinZoomLevel;
            } else if (zoomLevel > wearMapView.f19131i.getController().mMaxZoomLevel) {
                zoomLevel = WearMapView.this.f19131i.getController().mMaxZoomLevel;
            }
            if (Math.abs(WearMapView.this.f19123A - zoomLevel) > LlmConfig.TEMPERATURE_MIN) {
                Integer num = (Integer) WearMapView.f19122h.get(Math.round(zoomLevel));
                int iIntValue = num.intValue();
                int zoomUnitsInMeter = ((int) (((double) iIntValue) / WearMapView.this.f19131i.getController().getZoomUnitsInMeter())) / 2;
                WearMapView.this.f19143u.setPadding(zoomUnitsInMeter, 0, zoomUnitsInMeter, 0);
                String str = iIntValue >= 1000 ? String.format(" %d公里 ", Integer.valueOf(iIntValue / 1000)) : String.format(" %d米 ", num);
                WearMapView.this.f19141s.setText(str);
                WearMapView.this.f19142t.setText(str);
                WearMapView.this.f19123A = zoomLevel;
            }
            WearMapView.this.requestLayout();
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public boolean mo16720b(Point point, Point point2, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public boolean mo16724c(Point point, Point point2, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: d */
        public boolean mo16727d(Point point, Point point2, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: e */
        public void mo16728e(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: f */
        public void mo16729f(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: g */
        public void mo16730g(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        public void onFirstMapTileLoaded() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16717b(C4100s c4100s) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public void mo16722c(C4100s c4100s) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: d */
        public void mo16726d(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16718b(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public void mo16723c(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: d */
        public void mo16725d() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16719b(String str) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: c */
        public void mo16721c() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: b */
        public void mo16716b() {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16705a(MotionEvent motionEvent) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16707a(GeoPoint geoPoint) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16708a(GL10 gl10, C4100s c4100s) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16709a(boolean z10) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16710a(boolean z10, int i10) {
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16711a(Point point, Point point2, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16712a(Point point, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16713a(MotionEvent motionEvent, float f10, float f11, C4100s c4100s) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16714a(BmDrawItem bmDrawItem) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public boolean mo16715a(String str) {
            return false;
        }

        @Override // com.baidu.platform.comapi.map.InterfaceC7677v
        /* JADX INFO: renamed from: a */
        public void mo16704a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.WearMapView$c */
    public class ViewOnClickListenerC3831c implements View.OnClickListener {
        public ViewOnClickListenerC3831c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C4100s c4100sM17707y = WearMapView.this.f19131i.getBaseMap().m17707y();
            c4100sM17707y.f20496a -= 1.0f;
            WearMapView.this.f19131i.getBaseMap().m17628a(c4100sM17707y, 300);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.WearMapView$d */
    public class ViewOnClickListenerC3832d implements View.OnClickListener {
        public ViewOnClickListenerC3832d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C4100s c4100sM17707y = WearMapView.this.f19131i.getBaseMap().m17707y();
            c4100sM17707y.f20496a += 1.0f;
            WearMapView.this.f19131i.getBaseMap().m17628a(c4100sM17707y, 300);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.WearMapView$e */
    public class C3833e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f19157a;

        public C3833e(View view) {
            this.f19157a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19157a.setVisibility(4);
            super.onAnimationEnd(animator);
        }
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.WearMapView$f */
    @SuppressLint({"HandlerLeak"})
    public class HandlerC3834f extends Handler {

        /* JADX INFO: renamed from: a */
        private final WeakReference<Context> f19159a;

        public HandlerC3834f(Context context) {
            this.f19159a = new WeakReference<>(context);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f19159a.get() == null) {
                return;
            }
            super.handleMessage(message);
            if (message.what == 1 && WearMapView.this.f19135m != null) {
                WearMapView.this.m16930a(true);
            }
        }
    }

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        f19122h = sparseArray;
        sparseArray.append(3, 2000000);
        sparseArray.append(4, Integer.valueOf(CrashStatKey.STATS_REPORT_FINISHED));
        sparseArray.append(5, 500000);
        sparseArray.append(6, 200000);
        sparseArray.append(7, Integer.valueOf(ComplexPt.TEN_THOUSAND));
        sparseArray.append(8, 50000);
        sparseArray.append(9, Integer.valueOf(ErrorCode.ERROR_IVW_ENGINE_UNINI));
        sparseArray.append(10, 20000);
        sparseArray.append(11, 10000);
        sparseArray.append(12, 5000);
        sparseArray.append(13, 2000);
        sparseArray.append(14, 1000);
        sparseArray.append(15, 500);
        sparseArray.append(16, 200);
        sparseArray.append(17, 100);
        sparseArray.append(18, 50);
        sparseArray.append(19, 20);
        sparseArray.append(20, 10);
        sparseArray.append(21, 5);
        sparseArray.append(22, 2);
    }

    public WearMapView(Context context) {
        super(context);
        this.f19136n = true;
        this.f19144v = true;
        this.f19146x = ScreenShape.ROUND;
        this.f19147y = true;
        this.f19148z = true;
        this.f19130H = false;
        m16922a(context, (BaiduMapOptions) null);
    }

    /* JADX INFO: renamed from: a */
    private void m16925a(View view, boolean z10) {
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, "TranslationY", LlmConfig.TEMPERATURE_MIN, -50.0f), ObjectAnimator.ofFloat(view, "alpha", 1.0f, LlmConfig.TEMPERATURE_MIN));
            animatorSet.addListener(new C3833e(view));
            animatorSet.setDuration(JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI);
            animatorSet.start();
            return;
        }
        view.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, "TranslationY", -50.0f, LlmConfig.TEMPERATURE_MIN), ObjectAnimator.ofFloat(view, "alpha", LlmConfig.TEMPERATURE_MIN, 1.0f));
        animatorSet2.setDuration(JNICloudDataInterface.CloudDataDataId.DYNAMIC_NAVI_PANEL_UI);
        animatorSet2.start();
    }

    /* JADX INFO: renamed from: b */
    private void m16935b(Context context) {
        this.f19139q = new RelativeLayout(context);
        this.f19139q.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f19141s = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        this.f19141s.setTextColor(Color.parseColor("#FFFFFF"));
        this.f19141s.setTextSize(2, 11.0f);
        TextView textView = this.f19141s;
        textView.setTypeface(textView.getTypeface(), 1);
        this.f19141s.setLayoutParams(layoutParams);
        this.f19141s.setId(Integer.MAX_VALUE);
        this.f19139q.addView(this.f19141s);
        this.f19142t = new TextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = -2;
        layoutParams2.height = -2;
        layoutParams2.addRule(14);
        this.f19142t.setTextColor(Color.parseColor("#000000"));
        this.f19142t.setTextSize(2, 11.0f);
        this.f19142t.setLayoutParams(layoutParams2);
        this.f19139q.addView(this.f19142t);
        this.f19143u = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.width = -2;
        layoutParams3.height = -2;
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, this.f19141s.getId());
        this.f19143u.setLayoutParams(layoutParams3);
        Bitmap bitmapLoadAssetsFile = AssetsLoadUtil.loadAssetsFile("icon_scale.9.png", context);
        byte[] ninePatchChunk = bitmapLoadAssetsFile.getNinePatchChunk();
        NinePatch.isNinePatchChunk(ninePatchChunk);
        this.f19143u.setBackgroundDrawable(new NinePatchDrawable(bitmapLoadAssetsFile, ninePatchChunk, new Rect(), null));
        this.f19139q.addView(this.f19143u);
        addView(this.f19139q);
    }

    /* JADX INFO: renamed from: c */
    private void m16939c(Context context) {
        this.f19140r = new SwipeDismissView(context, this);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams((int) ((context.getResources().getDisplayMetrics().density * 34.0f) + 0.5f), f19120f);
        this.f19140r.setBackgroundColor(Color.argb(0, 0, 0, 0));
        this.f19140r.setLayoutParams(layoutParams);
        addView(this.f19140r);
    }

    /* JADX INFO: renamed from: d */
    private void m16942d(Context context) {
        ViewOnTouchListenerC4106y viewOnTouchListenerC4106y = new ViewOnTouchListenerC4106y(context, true);
        this.f19135m = viewOnTouchListenerC4106y;
        if (viewOnTouchListenerC4106y.m17792c()) {
            this.f19135m.setOnZoomOutClickListener(new ViewOnClickListenerC3831c());
            this.f19135m.setOnZoomInClickListener(new ViewOnClickListenerC3832d());
            addView(this.f19135m);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m16944e() {
        if (this.f19131i != null && this.f19144v) {
            m16934b();
            this.f19144v = false;
        }
    }

    @Deprecated
    public static void setCustomMapStylePath(String str) {
        if (str == null || str.length() == 0) {
            C3552j.m15396a("BDMapSDKException: customMapStylePath String is illegal");
        } else if (new File(str).exists()) {
            f19116b = str;
        } else {
            C3552j.m15396a("BDMapSDKException: please check whether the customMapStylePath file exits");
        }
    }

    @Deprecated
    public static void setIconCustom(int i10) {
        f19118d = i10;
    }

    @Deprecated
    public static void setLoadCustomMapStyleFileMode(int i10) {
        f19117c = i10;
    }

    @Deprecated
    public static void setMapCustomEnable(boolean z10) {
    }

    private static void setScreenSize(Context context) {
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof MapViewLayoutParams) {
            super.addView(view, layoutParams);
        }
    }

    public final BaiduMap getMap() {
        BaiduMap baiduMap = this.f19132j;
        baiduMap.f18239j0 = this;
        return baiduMap;
    }

    public final int getMapLevel() {
        return f19122h.get((int) this.f19131i.getZoomLevel()).intValue();
    }

    public int getScaleControlViewHeight() {
        return this.f19128F;
    }

    public int getScaleControlViewWidth() {
        return this.f19129G;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (windowInsets.isRound()) {
            this.f19146x = ScreenShape.ROUND;
            return windowInsets;
        }
        this.f19146x = ScreenShape.RECTANGLE;
        return windowInsets;
    }

    public void onCreate(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        MapStatus mapStatus = (MapStatus) bundle.getParcelable("mapstatus");
        if (this.f19137o != null) {
            this.f19137o = (Point) bundle.getParcelable("scalePosition");
        }
        if (this.f19138p != null) {
            this.f19138p = (Point) bundle.getParcelable("zoomPosition");
        }
        this.f19147y = bundle.getBoolean("mZoomControlEnabled");
        this.f19148z = bundle.getBoolean("mScaleControlEnabled");
        setPadding(bundle.getInt(DimenAttr.DIMEN_PADDING_LEFT), bundle.getInt(DimenAttr.DIMEN_PADDING_TOP), bundle.getInt(DimenAttr.DIMEN_PADDING_RIGHT), bundle.getInt(DimenAttr.DIMEN_PADDING_BOTTOM));
        m16922a(context, new BaiduMapOptions().mapStatus(mapStatus));
    }

    public final void onDestroy() {
        if (this.f19145w != null) {
            this.f19131i.unInit();
        }
        Bitmap bitmap = this.f19134l;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f19134l.recycle();
            this.f19134l = null;
        }
        this.f19135m.m17793d();
        BMapManager.destroy();
        C4086e.m17734a();
        AnimationTask animationTask = this.mTask;
        if (animationTask != null) {
            animationTask.cancel();
        }
        this.f19145w = null;
    }

    public final void onDismiss() {
        removeAllViews();
    }

    public final void onEnterAmbient(Bundle bundle) {
        m16920a(0);
    }

    public void onExitAmbient() {
        m16920a(1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.mTimer = new Timer();
                AnimationTask animationTask = this.mTask;
                if (animationTask != null) {
                    animationTask.cancel();
                }
                AnimationTask animationTask2 = new AnimationTask();
                this.mTask = animationTask2;
                this.mTimer.schedule(animationTask2, 5000L);
            }
        } else if (this.f19135m.getVisibility() == 0) {
            Timer timer = this.mTimer;
            if (timer != null) {
                if (this.mTask != null) {
                    timer.cancel();
                    this.mTask.cancel();
                }
                this.mTimer = null;
                this.mTask = null;
            }
        } else if (this.f19135m.getVisibility() == 4) {
            if (this.mTimer != null) {
                AnimationTask animationTask3 = this.mTask;
                if (animationTask3 != null) {
                    animationTask3.cancel();
                }
                this.mTimer.cancel();
                this.mTask = null;
                this.mTimer = null;
            }
            m16930a(false);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(20)
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float width;
        float height;
        int iM16918a;
        int iM16918a2;
        int iM16918a3;
        int iM16918a4;
        int childCount = getChildCount();
        m16924a(this.f19133k);
        if (((getWidth() - this.f19124B) - this.f19125C) - this.f19133k.getMeasuredWidth() <= 0 || ((getHeight() - this.f19126D) - this.f19127E) - this.f19133k.getMeasuredHeight() <= 0) {
            this.f19124B = 0;
            this.f19125C = 0;
            this.f19127E = 0;
            this.f19126D = 0;
            width = 1.0f;
            height = 1.0f;
        } else {
            width = ((getWidth() - this.f19124B) - this.f19125C) / getWidth();
            height = ((getHeight() - this.f19126D) - this.f19127E) / getHeight();
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            View view = this.f19131i;
            if (childAt == view) {
                view.layout(0, 0, getWidth(), getHeight());
            } else if (childAt == this.f19133k) {
                int i15 = (int) (this.f19127E + (12.0f * height));
                if (this.f19146x == ScreenShape.ROUND) {
                    m16924a(this.f19135m);
                    int i16 = f19119e / 2;
                    iM16918a3 = m16918a(i16, this.f19135m.getMeasuredWidth() / 2);
                    iM16918a4 = ((f19119e / 2) - m16918a(i16, i16 - iM16918a3)) + f19121g;
                } else {
                    iM16918a3 = 0;
                    iM16918a4 = 0;
                }
                int i17 = (f19120f - iM16918a3) - i15;
                int measuredHeight = i17 - this.f19133k.getMeasuredHeight();
                int i18 = f19119e - iM16918a4;
                this.f19133k.layout(i18 - this.f19133k.getMeasuredWidth(), measuredHeight, i18, i17);
            } else {
                ViewOnTouchListenerC4106y viewOnTouchListenerC4106y = this.f19135m;
                if (childAt == viewOnTouchListenerC4106y) {
                    if (viewOnTouchListenerC4106y.m17792c()) {
                        m16924a(this.f19135m);
                        Point point = this.f19138p;
                        if (point == null) {
                            int iM16918a5 = (int) ((12.0f * height) + this.f19126D + (this.f19146x == ScreenShape.ROUND ? m16918a(f19120f / 2, this.f19135m.getMeasuredWidth() / 2) : 0));
                            int measuredWidth = (f19119e - this.f19135m.getMeasuredWidth()) / 2;
                            this.f19135m.layout(measuredWidth, iM16918a5, this.f19135m.getMeasuredWidth() + measuredWidth, this.f19135m.getMeasuredHeight() + iM16918a5);
                        } else {
                            ViewOnTouchListenerC4106y viewOnTouchListenerC4106y2 = this.f19135m;
                            int i19 = point.x;
                            viewOnTouchListenerC4106y2.layout(i19, point.y, viewOnTouchListenerC4106y2.getMeasuredWidth() + i19, this.f19138p.y + this.f19135m.getMeasuredHeight());
                        }
                    }
                } else if (childAt == this.f19139q) {
                    if (this.f19146x == ScreenShape.ROUND) {
                        m16924a(viewOnTouchListenerC4106y);
                        int i20 = f19119e / 2;
                        iM16918a = m16918a(i20, this.f19135m.getMeasuredWidth() / 2);
                        iM16918a2 = ((f19119e / 2) - m16918a(i20, i20 - iM16918a)) + f19121g;
                    } else {
                        iM16918a = 0;
                        iM16918a2 = 0;
                    }
                    m16924a(this.f19139q);
                    Point point2 = this.f19137o;
                    if (point2 == null) {
                        int i21 = (int) (this.f19127E + (12.0f * height));
                        this.f19129G = this.f19139q.getMeasuredWidth();
                        this.f19128F = this.f19139q.getMeasuredHeight();
                        int i22 = (int) (this.f19124B + (5.0f * width) + iM16918a2);
                        int i23 = (f19120f - i21) - iM16918a;
                        this.f19139q.layout(i22, i23 - this.f19139q.getMeasuredHeight(), this.f19129G + i22, i23);
                    } else {
                        RelativeLayout relativeLayout = this.f19139q;
                        int i24 = point2.x;
                        relativeLayout.layout(i24, point2.y, relativeLayout.getMeasuredWidth() + i24, this.f19137o.y + this.f19139q.getMeasuredHeight());
                    }
                } else {
                    View view2 = this.f19140r;
                    if (childAt == view2) {
                        m16924a(view2);
                        this.f19140r.layout(0, 0, this.f19140r.getMeasuredWidth(), f19120f);
                    } else {
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        if (layoutParams instanceof MapViewLayoutParams) {
                            MapViewLayoutParams mapViewLayoutParams = (MapViewLayoutParams) layoutParams;
                            Point pointM17609a = mapViewLayoutParams.f18621c == MapViewLayoutParams.ELayoutMode.absoluteMode ? mapViewLayoutParams.f18620b : this.f19131i.getBaseMap() != null ? this.f19131i.getBaseMap().m17609a(CoordUtil.ll2mc(mapViewLayoutParams.f18619a)) : new Point();
                            m16924a(childAt);
                            int measuredWidth2 = childAt.getMeasuredWidth();
                            int measuredHeight2 = childAt.getMeasuredHeight();
                            float f10 = mapViewLayoutParams.f18622d;
                            float f11 = mapViewLayoutParams.f18623e;
                            int i25 = (int) (pointM17609a.x - (f10 * measuredWidth2));
                            int i26 = ((int) (pointM17609a.y - (f11 * measuredHeight2))) + mapViewLayoutParams.f18624f;
                            childAt.layout(i25, i26, measuredWidth2 + i25, measuredHeight2 + i26);
                        }
                    }
                }
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        BaiduMap baiduMap;
        if (bundle == null || (baiduMap = this.f19132j) == null) {
            return;
        }
        bundle.putParcelable("mapstatus", baiduMap.getMapStatus());
        Point point = this.f19137o;
        if (point != null) {
            bundle.putParcelable("scalePosition", point);
        }
        Point point2 = this.f19138p;
        if (point2 != null) {
            bundle.putParcelable("zoomPosition", point2);
        }
        bundle.putBoolean("mZoomControlEnabled", this.f19147y);
        bundle.putBoolean("mScaleControlEnabled", this.f19148z);
        bundle.putInt(DimenAttr.DIMEN_PADDING_LEFT, this.f19124B);
        bundle.putInt(DimenAttr.DIMEN_PADDING_TOP, this.f19126D);
        bundle.putInt(DimenAttr.DIMEN_PADDING_RIGHT, this.f19125C);
        bundle.putInt(DimenAttr.DIMEN_PADDING_BOTTOM, this.f19127E);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view == this.f19133k) {
            return;
        }
        super.removeView(view);
    }

    public void setCustomStyleFilePathAndMode(String str, int i10) {
    }

    public void setMapCustomStyle(MapCustomStyleOptions mapCustomStyleOptions, CustomMapStyleCallBack customMapStyleCallBack) {
        if (mapCustomStyleOptions == null) {
            return;
        }
        String customMapStyleId = mapCustomStyleOptions.getCustomMapStyleId();
        if (customMapStyleId != null && !customMapStyleId.isEmpty()) {
            C4084c.m17711a().m17732a(this.f19145w, customMapStyleId, new C3829a(customMapStyleCallBack, mapCustomStyleOptions));
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (localCustomStyleFilePath == null || localCustomStyleFilePath.isEmpty()) {
            return;
        }
        m16929a(localCustomStyleFilePath, "");
    }

    public void setMapCustomStyleEnable(boolean z10) {
    }

    public void setMapCustomStylePath(String str) {
        m16929a(str, "");
    }

    public void setOnDismissCallbackListener(OnDismissCallback onDismissCallback) {
        SwipeDismissView swipeDismissView = this.f19140r;
        if (swipeDismissView == null) {
            return;
        }
        swipeDismissView.setCallback(onDismissCallback);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f19124B = i10;
        this.f19126D = i11;
        this.f19125C = i12;
        this.f19127E = i13;
    }

    public void setScaleControlPosition(Point point) {
        int i10;
        if (point != null && (i10 = point.x) >= 0 && point.y >= 0 && i10 <= getWidth() && point.y <= getHeight()) {
            this.f19137o = point;
            requestLayout();
        }
    }

    public void setShape(ScreenShape screenShape) {
        this.f19146x = screenShape;
    }

    public void setViewAnimitionEnable(boolean z10) {
        this.f19136n = z10;
    }

    public void setZoomControlsPosition(Point point) {
        int i10;
        if (point != null && (i10 = point.x) >= 0 && point.y >= 0 && i10 <= getWidth() && point.y <= getHeight()) {
            this.f19138p = point;
            requestLayout();
        }
    }

    public void showScaleControl(boolean z10) {
        this.f19139q.setVisibility(z10 ? 0 : 8);
        this.f19148z = z10;
    }

    public void showZoomControls(boolean z10) {
        if (this.f19135m.m17792c()) {
            this.f19135m.setVisibility(z10 ? 0 : 8);
            this.f19147y = z10;
        }
    }

    public WearMapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19136n = true;
        this.f19144v = true;
        this.f19146x = ScreenShape.ROUND;
        this.f19147y = true;
        this.f19148z = true;
        this.f19130H = false;
        m16922a(context, (BaiduMapOptions) null);
    }

    public WearMapView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f19136n = true;
        this.f19144v = true;
        this.f19146x = ScreenShape.ROUND;
        this.f19147y = true;
        this.f19148z = true;
        this.f19130H = false;
        m16922a(context, (BaiduMapOptions) null);
    }

    public WearMapView(Context context, BaiduMapOptions baiduMapOptions) {
        super(context);
        this.f19136n = true;
        this.f19144v = true;
        this.f19146x = ScreenShape.ROUND;
        this.f19147y = true;
        this.f19148z = true;
        this.f19130H = false;
        m16922a(context, baiduMapOptions);
    }

    /* JADX INFO: renamed from: d */
    private void m16941d() {
        if (this.f19131i == null || this.f19144v) {
            return;
        }
        m16919a();
        this.f19144v = true;
    }

    /* JADX INFO: renamed from: a */
    private int m16918a(int i10, int i11) {
        return i10 - ((int) Math.sqrt(Math.pow(i10, 2.0d) - Math.pow(i11, 2.0d)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16928a(String str, MapCustomStyleOptions mapCustomStyleOptions) {
        if (!TextUtils.isEmpty(str)) {
            m16929a(str, "");
            setMapCustomStyleEnable(true);
            return;
        }
        String localCustomStyleFilePath = mapCustomStyleOptions.getLocalCustomStyleFilePath();
        if (TextUtils.isEmpty(localCustomStyleFilePath)) {
            return;
        }
        m16929a(localCustomStyleFilePath, "");
        setMapCustomStyleEnable(true);
    }

    /* JADX INFO: renamed from: a */
    private void m16922a(Context context, BaiduMapOptions baiduMapOptions) {
        Point point;
        Point point2;
        setScreenSize(context);
        setOnApplyWindowInsetsListener(this);
        this.f19145w = context;
        this.mTimerHandler = new HandlerC3834f(context);
        this.mTimer = new Timer();
        AnimationTask animationTask = this.mTask;
        if (animationTask != null) {
            animationTask.cancel();
        }
        AnimationTask animationTask2 = new AnimationTask();
        this.mTask = animationTask2;
        this.mTimer.schedule(animationTask2, 5000L);
        C4086e.m17736c();
        BMapManager.init();
        m16923a(context, baiduMapOptions, f19116b);
        this.f19131i.getController().set3DGestureEnable(false);
        this.f19131i.getController().setOverlookGestureEnable(false);
        m16921a(context);
        m16942d(context);
        m16939c(context);
        if (baiduMapOptions != null && !baiduMapOptions.f18292h) {
            this.f19135m.setVisibility(4);
        }
        m16935b(context);
        if (baiduMapOptions != null && !baiduMapOptions.f18293i) {
            this.f19139q.setVisibility(4);
        }
        if (baiduMapOptions != null && (point2 = baiduMapOptions.f18296l) != null) {
            this.f19138p = point2;
        }
        if (baiduMapOptions == null || (point = baiduMapOptions.f18295k) == null) {
            return;
        }
        this.f19137o = point;
    }

    /* JADX INFO: renamed from: a */
    private void m16923a(Context context, BaiduMapOptions baiduMapOptions, String str) {
        this.f19131i = new MapSurfaceView(context);
        if (baiduMapOptions != null) {
            this.f19132j = new BaiduMap(context, this.f19131i, baiduMapOptions.m16735a());
        } else {
            this.f19132j = new BaiduMap(context, this.f19131i, (C4098q) null);
        }
        addView(this.f19131i);
        this.f19131i.getBaseMap().m17632a(new C3830b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16930a(boolean z10) {
        if (this.f19136n) {
            m16925a(this.f19135m, z10);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16921a(Context context) {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapLoadAssetsFile = AssetsLoadUtil.loadAssetsFile(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            this.f19134l = Bitmap.createBitmap(bitmapLoadAssetsFile, 0, 0, bitmapLoadAssetsFile.getWidth(), bitmapLoadAssetsFile.getHeight(), matrix, true);
        } else if (densityDpi > 320 && densityDpi <= 480) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            this.f19134l = Bitmap.createBitmap(bitmapLoadAssetsFile, 0, 0, bitmapLoadAssetsFile.getWidth(), bitmapLoadAssetsFile.getHeight(), matrix2, true);
        } else {
            this.f19134l = bitmapLoadAssetsFile;
        }
        if (this.f19134l != null) {
            ImageView imageView = new ImageView(context);
            this.f19133k = imageView;
            imageView.setImageBitmap(this.f19134l);
            addView(this.f19133k);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16919a() {
        MapSurfaceView mapSurfaceView = this.f19131i;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.onBackground();
    }

    /* JADX INFO: renamed from: a */
    private void m16920a(int i10) {
        MapSurfaceView mapSurfaceView = this.f19131i;
        if (mapSurfaceView == null) {
            return;
        }
        if (i10 == 0) {
            mapSurfaceView.onPause();
            m16941d();
        } else {
            if (i10 != 1) {
                return;
            }
            mapSurfaceView.onResume();
            m16944e();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16924a(View view) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i10 = layoutParams.width;
        if (i10 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, MemoryConstants.f12967GB);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        int i11 = layoutParams.height;
        if (i11 > 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, MemoryConstants.f12967GB);
        } else {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16929a(String str, String str2) {
        MapSurfaceView mapSurfaceView = this.f19131i;
        if (mapSurfaceView == null || mapSurfaceView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f19115a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f19115a, "customStyleFile format is incorrect , please check!");
        } else if (!new File(str).exists()) {
            Log.e(f19115a, "customStyleFile does not exist , please check!");
        } else {
            this.f19131i.getBaseMap().m17635a(str, "");
        }
    }

    /* JADX INFO: renamed from: b */
    private void m16934b() {
        MapSurfaceView mapSurfaceView = this.f19131i;
        if (mapSurfaceView == null) {
            return;
        }
        mapSurfaceView.onForeground();
    }
}
