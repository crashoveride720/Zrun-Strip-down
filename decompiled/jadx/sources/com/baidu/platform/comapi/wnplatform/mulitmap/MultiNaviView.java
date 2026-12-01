package com.baidu.platform.comapi.wnplatform.mulitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.mapapi.C3761b;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.LogoPosition;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapsdkplatform.comapi.commonutils.AssetsLoadUtil;
import com.baidu.platform.comapi.license.ILicenseAuthManager;
import com.baidu.platform.comapi.license.ILicenseAuthManagerListener;
import com.baidu.platform.comapi.license.LicenseAuthManager;
import com.baidu.platform.comapi.license.LicenseAuthManagerProvider;
import com.baidu.platform.comapi.map.CaptureMapViewListener;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.model.OverLookingMode;
import com.baidu.platform.comapi.wnplatform.walkmap.C7878c;
import com.baidu.platform.comapi.wnplatform.walkmap.WNaviBaiduMap;
import java.io.File;
import java.util.List;
import java.util.Map;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes3.dex */
public class MultiNaviView extends ViewGroup implements IMultiNaviView {

    /* JADX INFO: renamed from: a */
    private static final String f38208a = "MultiNaviView";

    /* JADX INFO: renamed from: b */
    private final C7878c f38209b;

    /* JADX INFO: renamed from: c */
    private ILicenseAuthManager f38210c;

    /* JADX INFO: renamed from: d */
    private final C7844b f38211d;

    /* JADX INFO: renamed from: e */
    private boolean f38212e;

    /* JADX INFO: renamed from: f */
    private int f38213f;

    /* JADX INFO: renamed from: g */
    private boolean f38214g;

    /* JADX INFO: renamed from: h */
    private ImageView f38215h;

    /* JADX INFO: renamed from: i */
    private int f38216i;

    /* JADX INFO: renamed from: j */
    private int f38217j;

    /* JADX INFO: renamed from: k */
    private int f38218k;

    /* JADX INFO: renamed from: l */
    private int f38219l;

    /* JADX INFO: renamed from: m */
    private int f38220m;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.mulitmap.MultiNaviView$a */
    public class C7843a implements CaptureMapViewListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ IMultiNaviView.SnapshotReadyCallback f38221a;

        public C7843a(IMultiNaviView.SnapshotReadyCallback snapshotReadyCallback) {
            this.f38221a = snapshotReadyCallback;
        }

        @Override // com.baidu.platform.comapi.map.CaptureMapViewListener
        public void onCompleted(Bitmap bitmap) {
            this.f38221a.onSnapshotReady(bitmap);
        }
    }

    public MultiNaviView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f38212e = false;
        this.f38213f = -1;
        this.f38209b = C7699b.m41013m().m41117s();
        this.f38211d = new C7844b(this, null);
        this.f38214g = false;
        addView(m42242b(context));
        m42238a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m42238a(Context context) {
        int densityDpi = SysOSUtil.getDensityDpi();
        Bitmap bitmapLoadAssetsFile = AssetsLoadUtil.loadAssetsFile(densityDpi < 180 ? "logo_l.png" : "logo_h.png", context);
        if (bitmapLoadAssetsFile == null) {
            return;
        }
        if (densityDpi > 480) {
            Matrix matrix = new Matrix();
            matrix.postScale(2.0f, 2.0f);
            bitmapLoadAssetsFile = Bitmap.createBitmap(bitmapLoadAssetsFile, 0, 0, bitmapLoadAssetsFile.getWidth(), bitmapLoadAssetsFile.getHeight(), matrix, true);
        } else if (densityDpi > 320) {
            Matrix matrix2 = new Matrix();
            matrix2.postScale(1.5f, 1.5f);
            bitmapLoadAssetsFile = Bitmap.createBitmap(bitmapLoadAssetsFile, 0, 0, bitmapLoadAssetsFile.getWidth(), bitmapLoadAssetsFile.getHeight(), matrix2, true);
        }
        if (bitmapLoadAssetsFile != null) {
            ImageView imageView = new ImageView(context);
            this.f38215h = imageView;
            imageView.setImageBitmap(bitmapLoadAssetsFile);
            addView(this.f38215h);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m42243b() {
        int i10;
        int measuredHeight;
        int measuredHeight2;
        int measuredWidth;
        int height;
        int width;
        int width2;
        int measuredWidth2;
        ImageView imageView = this.f38215h;
        if (imageView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        int i11 = layoutParams.width;
        int iMakeMeasureSpec = i11 > 0 ? View.MeasureSpec.makeMeasureSpec(i11, MemoryConstants.f12967GB) : View.MeasureSpec.makeMeasureSpec(0, 0);
        int i12 = layoutParams.height;
        this.f38215h.measure(iMakeMeasureSpec, i12 > 0 ? View.MeasureSpec.makeMeasureSpec(i12, MemoryConstants.f12967GB) : View.MeasureSpec.makeMeasureSpec(0, 0));
        int i13 = this.f38216i;
        if (i13 != 1) {
            if (i13 == 2) {
                height = getHeight() - this.f38220m;
                measuredHeight = height - this.f38215h.getMeasuredHeight();
                width = (((getWidth() - this.f38215h.getMeasuredWidth()) + this.f38217j) - this.f38219l) / 2;
                width2 = (((getWidth() + this.f38215h.getMeasuredWidth()) + this.f38217j) - this.f38219l) / 2;
            } else if (i13 != 3) {
                if (i13 == 4) {
                    measuredHeight2 = getHeight() - this.f38220m;
                    measuredHeight = measuredHeight2 - this.f38215h.getMeasuredHeight();
                    measuredWidth = getWidth() - this.f38219l;
                    measuredWidth2 = this.f38215h.getMeasuredWidth();
                } else if (i13 != 5) {
                    i10 = this.f38217j;
                    measuredHeight2 = getHeight() - this.f38220m;
                    measuredWidth = this.f38215h.getMeasuredWidth() + i10;
                    measuredHeight = measuredHeight2 - this.f38215h.getMeasuredHeight();
                } else {
                    measuredHeight = this.f38218k;
                    measuredHeight2 = measuredHeight + this.f38215h.getMeasuredHeight();
                    measuredWidth = getWidth() - this.f38219l;
                    measuredWidth2 = this.f38215h.getMeasuredWidth();
                }
                i10 = measuredWidth - measuredWidth2;
            } else {
                measuredHeight = this.f38218k;
                height = this.f38215h.getMeasuredHeight() + measuredHeight;
                width = (((getWidth() - this.f38215h.getMeasuredWidth()) + this.f38217j) - this.f38219l) / 2;
                width2 = (((getWidth() + this.f38215h.getMeasuredWidth()) + this.f38217j) - this.f38219l) / 2;
            }
            int i14 = width2;
            measuredHeight2 = height;
            i10 = width;
            measuredWidth = i14;
        } else {
            i10 = this.f38217j;
            measuredHeight = this.f38218k;
            measuredHeight2 = this.f38215h.getMeasuredHeight() + measuredHeight;
            measuredWidth = this.f38215h.getMeasuredWidth() + i10;
        }
        this.f38215h.layout(i10, measuredHeight, measuredWidth, measuredHeight2);
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public MapTextureView getMapTextureView() {
        return m42237a();
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public boolean isSetBackgroundDraw() {
        return m42237a().isSetBackgroundDraw();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f38213f = 0;
        ILicenseAuthManager iLicenseAuthManager = this.f38210c;
        if (iLicenseAuthManager != null) {
            try {
                if (!iLicenseAuthManager.isHaveAuthority(iLicenseAuthManager.loadLocalAuth(getContext())) && this.f38212e) {
                    this.f38209b.m42448l();
                    this.f38212e = false;
                }
            } catch (BaseLicenseAuthDataStandardProcess.ProcessException e10) {
                if (!m42239a(e10.getCode(), null, null) && this.f38212e) {
                    this.f38209b.m42448l();
                    this.f38212e = false;
                }
            }
        }
        LicenseAuthManager.addLicenseAuthLicense(this.f38211d);
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public void onDestroy() {
        if (this.f38214g && this.f38213f == 4) {
            m42237a().onPause();
        }
        this.f38213f = 5;
        if (this.f38212e) {
            this.f38209b.m42448l();
            this.f38212e = false;
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        m42237a().onDestroy();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f38213f = 1;
        LicenseAuthManager.removeLicenseAuthLicense(this.f38211d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        m42237a().layout(0, 0, i12 - i10, i13 - i11);
        m42243b();
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public void onPause() {
        this.f38213f = 4;
        if (this.f38214g) {
            return;
        }
        m42237a().onPause();
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public void onResume() {
        if (this.f38213f == 3) {
            return;
        }
        this.f38213f = 3;
        m42237a().onResume();
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public void screenshot(IMultiNaviView.SnapshotReadyCallback snapshotReadyCallback) {
        if (snapshotReadyCallback == null) {
            return;
        }
        getMapTextureView().doCaptureMapView(new C7843a(snapshotReadyCallback), getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
    }

    public void setCustomMapEnable(boolean z10) {
        MapTextureView mapTextureView = getMapTextureView();
        if (mapTextureView == null || mapTextureView.getBaseMap() == null) {
            return;
        }
        mapTextureView.getBaseMap().setMapCustomEnableDynamic(z10);
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public boolean setDefaultLevel(float f10) {
        if (!this.f38212e) {
            return false;
        }
        MapController controller = m42237a().getController();
        if (controller != null) {
            float f11 = controller.mMaxZoomLevel;
            if (f10 < controller.mMinZoomLevel || f10 > f11) {
                return false;
            }
        }
        this.f38209b.m42425a(f10);
        return true;
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public boolean setDefaultOverlooking(OverLookingMode overLookingMode) {
        if (!this.f38212e) {
            return false;
        }
        this.f38209b.m42430a(overLookingMode);
        return true;
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public final void setLogoPosition(LogoPosition logoPosition) {
        if (logoPosition == null) {
            this.f38216i = LogoPosition.logoPostionleftBottom.ordinal();
        } else {
            this.f38216i = logoPosition.ordinal();
        }
        requestLayout();
    }

    public void setMapCustomStylePath(String str) {
        MapTextureView mapTextureView = getMapTextureView();
        if (mapTextureView == null || mapTextureView.getBaseMap() == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(f38208a, "customStyleFilePath is empty or null, please check!");
            return;
        }
        if (!str.endsWith(".sty")) {
            Log.e(f38208a, "customStyleFile format is incorrect , please check!");
        } else if (new File(str).exists()) {
            mapTextureView.getBaseMap().setCustomMapStyleParam(str, "");
        } else {
            Log.e(f38208a, "customStyleFile does not exist , please check!");
        }
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public void setMapDpiScale(float f10) {
        getMapTextureView().getController().getBaseMap().setDpiScale(f10);
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public void setMapPausedDraw(boolean z10) {
        this.f38214g = z10;
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public boolean setNaviType(int i10) {
        boolean zM42239a;
        if (this.f38212e) {
            this.f38209b.m42448l();
            this.f38212e = false;
        }
        ILicenseAuthManager iLicenseAuthManagerM42235a = m42235a(i10);
        this.f38210c = iLicenseAuthManagerM42235a;
        if (iLicenseAuthManagerM42235a.isHaveAuthority()) {
            if (!this.f38209b.m42433a(m42237a().getController().getMapId(), 17.0f)) {
                return false;
            }
            this.f38212e = true;
            return true;
        }
        try {
            ILicenseAuthManager iLicenseAuthManager = this.f38210c;
            zM42239a = iLicenseAuthManager.isHaveAuthority(iLicenseAuthManager.loadLocalAuth(getContext()));
        } catch (BaseLicenseAuthDataStandardProcess.ProcessException e10) {
            zM42239a = m42239a(e10.getCode(), null, null);
        }
        if (!zM42239a || !this.f38209b.m42433a(m42237a().getController().getMapId(), 17.0f)) {
            return false;
        }
        this.f38212e = true;
        return true;
    }

    @Override // android.view.View, com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f38217j = i10;
        this.f38218k = i11;
        this.f38219l = i12;
        this.f38220m = i13;
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public boolean setRotateMode(IMultiNaviView.Map_Rotate_Mode map_Rotate_Mode) {
        if (!this.f38212e) {
            return false;
        }
        this.f38209b.m42438c(map_Rotate_Mode.ordinal());
        return true;
    }

    @Override // com.baidu.platform.comapi.wnplatform.mulitmap.IMultiNaviView
    public boolean setSupBackgroundDraw(boolean z10) {
        m42237a().setSupBackgroundDraw(z10);
        return true;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.mulitmap.MultiNaviView$b */
    public class C7844b implements ILicenseAuthManagerListener {
        private C7844b() {
        }

        /* JADX INFO: renamed from: a */
        private void m42247a(boolean z10) {
            if (z10 && MultiNaviView.this.f38212e) {
                return;
            }
            MultiNaviView multiNaviView = MultiNaviView.this;
            if (z10) {
                multiNaviView.f38212e = multiNaviView.f38209b.m42433a(MultiNaviView.this.m42237a().getController().getMapId(), 17.0f);
            } else if (multiNaviView.f38212e) {
                MultiNaviView.this.f38209b.m42448l();
                MultiNaviView.this.f38212e = false;
            }
        }

        @Override // com.baidu.platform.comapi.license.ILicenseAuthManagerListener
        public void onError(String str, String str2, int i10, int i11, String str3) {
            if (m42248a(str, str2)) {
                m42247a(MultiNaviView.this.m42239a(i11, null, null));
            }
        }

        @Override // com.baidu.platform.comapi.license.ILicenseAuthManagerListener
        public void onSuccess(String str, String str2, int i10, Map<String, Integer> map) {
            if (m42248a(str, str2)) {
                m42247a(MultiNaviView.this.f38210c.isHaveAuthority(map));
            }
        }

        public /* synthetic */ C7844b(MultiNaviView multiNaviView, C7843a c7843a) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private boolean m42248a(String str, String str2) {
            ILicenseAuthManager iLicenseAuthManager = MultiNaviView.this.f38210c;
            if (iLicenseAuthManager == null) {
                return false;
            }
            return iLicenseAuthManager.isEffective(str, str2);
        }
    }

    public MultiNaviView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MultiNaviView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public MapTextureView m42237a() {
        View childAt = getChildAt(0);
        if (childAt instanceof MapTextureView) {
            return (MapTextureView) childAt;
        }
        C3761b.m16506a();
        return null;
    }

    /* JADX INFO: renamed from: a */
    private ILicenseAuthManager m42235a(int i10) {
        if (i10 == 0) {
            return LicenseAuthManagerProvider.getInstance().getMultiScreenWalkingNaviAuthManager();
        }
        if (i10 == 1) {
            return LicenseAuthManagerProvider.getInstance().getMultiScreenRidingNaviAuthManager();
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m42239a(int i10, List<Integer> list, List<Integer> list2) {
        if (list != null && list.contains(Integer.valueOf(i10))) {
            return true;
        }
        if (list2 == null || !list2.contains(Integer.valueOf(i10))) {
            return i10 == 0 || i10 == 1 || i10 == 100 || i10 == 101 || i10 == 102;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private MapTextureView m42242b(Context context) {
        MapTextureView mapTextureView = new MapTextureView(context);
        MapController mapController = new MapController();
        mapController.createByDuplicateAppBaseMap(WNaviBaiduMap.getId());
        Bundle bundle = new Bundle();
        bundle.putDouble("centerptx", 1.295815798E7d);
        bundle.putDouble("centerpty", 4825999.74d);
        int screenHeight = com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenHeight();
        bundle.putInt("right", com.baidu.platform.comapi.util.SysOSUtil.getInstance().getScreenWidth());
        bundle.putInt("bottom", screenHeight);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, 17.0d);
        mapController.initMapResources(bundle);
        mapTextureView.attachBaseMapController(mapController);
        return mapTextureView;
    }
}
