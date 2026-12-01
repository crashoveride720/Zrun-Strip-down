package com.zijun.baidu.p263ui.navigation;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AbstractC1035j;
import com.baidu.navisdk.adapter.BNaviCommonParams;
import com.baidu.navisdk.adapter.BaiduNaviManagerFactory;
import com.baidu.navisdk.adapter.IBNRouteGuideManager;
import com.baidu.navisdk.adapter.IBNaviListener;
import com.baidu.navisdk.adapter.IBNaviViewListener;
import com.baidu.navisdk.adapter.struct.BNGuideConfig;
import com.baidu.navisdk.adapter.struct.BNaviInfo;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.kongzue.dialogx.dialogs.PopTip;
import com.zijun.baidu.R$id;
import com.zijun.baidu.R$layout;
import com.zijun.baidu.base.NavBarInsetKt;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import p467lq.C15836a;
import p583qj.C17709h;
import p610rk.C18160i;
import p610rk.InterfaceC18152a;
import p610rk.InterfaceC18159h;
import p687vo.C19614g0;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public final class DNaviGuideActivity extends FragmentActivity implements InterfaceC18159h {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DNaviGuideActivity";
    private FrameLayout contentView;
    private final InterfaceC18152a deviceNavController = (InterfaceC18152a) C17709h.m86337d(InterfaceC18152a.class, new Object[0]);
    private View naviView;
    private boolean routeGuideCreated;

    private final void createRouteGuideView() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(BNaviCommonParams.ProGuideKey.IS_SUPPORT_FULL_SCREEN, true);
        View viewOnCreate = getRouteGuideManager().onCreate(this, new BNGuideConfig.Builder().params(bundle).build());
        if (viewOnCreate == null) {
            C15836a.f84054a.m80962q(TAG).mo80954b("驾车专业导航 View 创建失败", new Object[0]);
            PopTip.show("驾车导航视图创建失败").iconError();
            finish();
            return;
        }
        this.naviView = viewOnCreate;
        this.routeGuideCreated = true;
        FrameLayout frameLayout = this.contentView;
        if (frameLayout != null) {
            frameLayout.addView(viewOnCreate);
        }
        setupRouteGuideListeners();
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70759b(2);
        }
    }

    private final SurfaceView findSurfaceView(View view) {
        if (view instanceof SurfaceView) {
            return (SurfaceView) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.getClass();
            SurfaceView surfaceViewFindSurfaceView = findSurfaceView(childAt);
            if (surfaceViewFindSurfaceView != null) {
                return surfaceViewFindSurfaceView;
            }
        }
        return null;
    }

    private final IBNRouteGuideManager getRouteGuideManager() {
        return BaiduNaviManagerFactory.getRouteGuideManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int parseTurnIconOrientation(String str) {
        if (str == null || str.length() == 0) {
            return 2;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (C19614g0.m93895a0(lowerCase, "left_front", false, 2, null) || C19614g0.m93895a0(lowerCase, "leftfront", false, 2, null)) {
            return 8;
        }
        if (C19614g0.m93895a0(lowerCase, "right_front", false, 2, null) || C19614g0.m93895a0(lowerCase, "rightfront", false, 2, null)) {
            return 3;
        }
        if (C19614g0.m93895a0(lowerCase, "left_back", false, 2, null) || C19614g0.m93895a0(lowerCase, "leftback", false, 2, null) || C19614g0.m93895a0(lowerCase, "uturn_left", false, 2, null)) {
            return 6;
        }
        if (C19614g0.m93895a0(lowerCase, "right_back", false, 2, null) || C19614g0.m93895a0(lowerCase, "rightback", false, 2, null) || C19614g0.m93895a0(lowerCase, "uturn_right", false, 2, null)) {
            return 5;
        }
        if (C19614g0.m93895a0(lowerCase, "left", false, 2, null)) {
            return 7;
        }
        if (C19614g0.m93895a0(lowerCase, "right", false, 2, null)) {
            return 4;
        }
        return (C19614g0.m93895a0(lowerCase, "front", false, 2, null) || C19614g0.m93895a0(lowerCase, RouteGuideParams.RGKey.SimpleGuideInfo.Straight, false, 2, null)) ? 2 : 0;
    }

    private final void setupRouteGuideListeners() {
        getRouteGuideManager().setNaviViewListener(new IBNaviViewListener() { // from class: com.zijun.baidu.ui.navigation.DNaviGuideActivity.setupRouteGuideListeners.1
        });
        getRouteGuideManager().setNaviListener(new IBNaviListener() { // from class: com.zijun.baidu.ui.navigation.DNaviGuideActivity.setupRouteGuideListeners.2
            @Override // com.baidu.navisdk.adapter.IBNaviListener
            public void onArriveDestination() {
                C15836a.f84054a.m80962q(DNaviGuideActivity.TAG).mo80953a("到达目的地", new Object[0]);
                InterfaceC18152a interfaceC18152a = DNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a != null) {
                    interfaceC18152a.mo70759b(4);
                }
            }

            @Override // com.baidu.navisdk.adapter.IBNaviListener
            public void onGuideInfoUpdate(BNaviInfo bNaviInfo, GuidePanelMessage guidePanelMessage) {
                if (bNaviInfo != null) {
                    DNaviGuideActivity dNaviGuideActivity = DNaviGuideActivity.this;
                    int turnIconOrientation = dNaviGuideActivity.parseTurnIconOrientation(bNaviInfo.turnIconName);
                    InterfaceC18152a interfaceC18152a = dNaviGuideActivity.deviceNavController;
                    if (interfaceC18152a != null) {
                        interfaceC18152a.mo70762e(turnIconOrientation);
                    }
                    C15836a.f84054a.m80962q(DNaviGuideActivity.TAG).mo80953a("导航引导更新: turnIconName=%s, orientation=%d", bNaviInfo.turnIconName, Integer.valueOf(turnIconOrientation));
                }
            }

            @Override // com.baidu.navisdk.adapter.IBNaviListener
            public void onNaviGuideEnd() {
                super.onNaviGuideEnd();
                C15836a.f84054a.m80962q(DNaviGuideActivity.TAG).mo80953a("导航结束", new Object[0]);
                DNaviGuideActivity.this.finish();
            }

            @Override // com.baidu.navisdk.adapter.IBNaviListener
            public void onRemainInfoUpdate(int i10, int i11) {
                InterfaceC18152a interfaceC18152a = DNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a != null) {
                    interfaceC18152a.mo70766i(i10);
                }
                InterfaceC18152a interfaceC18152a2 = DNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a2 != null) {
                    interfaceC18152a2.mo70765h(i11 / 60);
                }
                C15836a.f84054a.m80962q(DNaviGuideActivity.TAG).mo80953a("剩余: %d米, %d秒(%d分钟)", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i11 / 60));
            }

            @Override // com.baidu.navisdk.adapter.IBNaviListener
            public void onRoadNameUpdate(String str) {
                InterfaceC18152a interfaceC18152a = DNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a != null) {
                    interfaceC18152a.mo70767j(str == null ? "" : str);
                }
                C15836a.f84054a.m80962q(DNaviGuideActivity.TAG).mo80953a("道路名称更新: %s", str);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public static void m66780x(InterfaceC16567l interfaceC16567l, Bitmap bitmap, int i10) {
        if (i10 != 0) {
            bitmap = null;
        }
        interfaceC16567l.invoke(bitmap);
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (this.routeGuideCreated) {
            getRouteGuideManager().onActivityResult(i10, i11, intent);
        }
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        if (this.routeGuideCreated) {
            getRouteGuideManager().onBackPressed(false, true);
        } else {
            super.m63284t0();
        }
    }

    @Override // p269d.ActivityC12919j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        if (this.routeGuideCreated) {
            getRouteGuideManager().onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_drive_navi_guide);
        this.contentView = (FrameLayout) findViewById(R$id.map_container);
        View viewFindViewById = findViewById(R$id.root);
        viewFindViewById.getClass();
        NavBarInsetKt.applyNavBarInset(viewFindViewById);
        getWindow().addFlags(128);
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70758a(1);
        }
        int intExtra = getIntent().getIntExtra("navi_mode", 0);
        InterfaceC18152a interfaceC18152a2 = this.deviceNavController;
        if (interfaceC18152a2 != null) {
            interfaceC18152a2.mo70768k(intExtra);
        }
        InterfaceC18152a interfaceC18152a3 = this.deviceNavController;
        if (interfaceC18152a3 != null) {
            interfaceC18152a3.mo70759b(1);
        }
        InterfaceC18152a interfaceC18152a4 = this.deviceNavController;
        if (interfaceC18152a4 != null) {
            interfaceC18152a4.mo70763f((byte) 1);
        }
        C18160i.f93260a.m88474b(this);
        createRouteGuideView();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C18160i.f93260a.m88475c(this);
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70761d();
        }
        InterfaceC18152a interfaceC18152a2 = this.deviceNavController;
        if (interfaceC18152a2 != null) {
            interfaceC18152a2.mo70759b(3);
        }
        InterfaceC18152a interfaceC18152a3 = this.deviceNavController;
        if (interfaceC18152a3 != null) {
            interfaceC18152a3.mo70763f((byte) 0);
        }
        if (this.routeGuideCreated) {
            getRouteGuideManager().onDestroy(false);
            this.routeGuideCreated = false;
        }
        this.naviView = null;
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        keyEvent.getClass();
        if (this.routeGuideCreated && getRouteGuideManager().onKeyDown(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        if (this.routeGuideCreated) {
            getRouteGuideManager().onPause();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (this.routeGuideCreated) {
            getRouteGuideManager().onRequestPermissionsResult(i10, strArr, iArr);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70764g(this, this);
        }
        if (this.routeGuideCreated) {
            getRouteGuideManager().onResume();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.routeGuideCreated) {
            getRouteGuideManager().onStart();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        if (this.routeGuideCreated) {
            getRouteGuideManager().onStop();
        }
        super.onStop();
    }

    @Override // p610rk.InterfaceC18159h
    public void takeSnapshot(final InterfaceC16567l<? super Bitmap, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        if (!getLifecycle().mo5294b().m5305b(AbstractC1035j.b.RESUMED)) {
            C15836a.f84054a.m80962q(TAG).mo80953a("takeSnapshot: lifecycle not valid, state=%s", getLifecycle().mo5294b());
            interfaceC16567l.invoke(null);
            return;
        }
        View view = this.naviView;
        SurfaceView surfaceViewFindSurfaceView = view != null ? findSurfaceView(view) : null;
        if (surfaceViewFindSurfaceView == null || surfaceViewFindSurfaceView.getWidth() <= 0 || surfaceViewFindSurfaceView.getHeight() <= 0) {
            interfaceC16567l.invoke(null);
            return;
        }
        if (!surfaceViewFindSurfaceView.getHolder().getSurface().isValid()) {
            C15836a.f84054a.m80962q(TAG).mo80953a("takeSnapshot: surface not valid", new Object[0]);
            interfaceC16567l.invoke(null);
        } else {
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(surfaceViewFindSurfaceView.getWidth(), surfaceViewFindSurfaceView.getHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            PixelCopy.request(surfaceViewFindSurfaceView, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.zijun.baidu.ui.navigation.c
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i10) {
                    DNaviGuideActivity.m66780x(interfaceC16567l, bitmapCreateBitmap, i10);
                }
            }, new Handler(Looper.getMainLooper()));
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
