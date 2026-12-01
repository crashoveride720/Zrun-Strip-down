package com.baidu.mapapi.map;

import android.animation.TypeEvaluator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.map.bmsdk.p080ui.RichView;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.animation.BDAnimation;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmIconMarker;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.BmTextMarker;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.p173ui.BmLabelUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmRichView;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmFrameResource;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;
import com.baidu.platform.comjni.tools.ParcelItem;
import com.umeng.analytics.AnalyticsConfig;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class Marker extends Overlay {

    /* JADX INFO: renamed from: E */
    int f18639E;

    /* JADX INFO: renamed from: G */
    ArrayList<BitmapDescriptor> f18641G;

    /* JADX INFO: renamed from: H */
    BmFrameResource f18642H;

    /* JADX INFO: renamed from: I */
    int f18643I;

    /* JADX INFO: renamed from: K */
    Animation f18645K;

    /* JADX INFO: renamed from: O */
    Point f18649O;

    /* JADX INFO: renamed from: P */
    InfoWindow f18650P;

    /* JADX INFO: renamed from: Q */
    InfoWindow.InterfaceC3804a f18651Q;

    /* JADX INFO: renamed from: X */
    InfoWindowAdapter f18658X;

    /* JADX INFO: renamed from: g */
    LatLng f18659g;

    /* JADX INFO: renamed from: h */
    BitmapDescriptor f18660h;

    /* JADX INFO: renamed from: i */
    BmBitmapResource f18661i;

    /* JADX INFO: renamed from: j */
    BmIconMarker f18662j;

    /* JADX INFO: renamed from: k */
    int f18663k;

    /* JADX INFO: renamed from: l */
    float f18664l;

    /* JADX INFO: renamed from: m */
    float f18665m;

    /* JADX INFO: renamed from: n */
    boolean f18666n;

    /* JADX INFO: renamed from: o */
    boolean f18667o;

    /* JADX INFO: renamed from: p */
    float f18668p;

    /* JADX INFO: renamed from: q */
    String f18669q;

    /* JADX INFO: renamed from: r */
    TitleOptions f18670r;

    /* JADX INFO: renamed from: s */
    BmTextMarker f18671s;

    /* JADX INFO: renamed from: t */
    int f18672t;

    /* JADX INFO: renamed from: u */
    int f18673u;

    /* JADX INFO: renamed from: x */
    float f18676x;

    /* JADX INFO: renamed from: y */
    int f18677y;

    /* JADX INFO: renamed from: v */
    boolean f18674v = false;

    /* JADX INFO: renamed from: w */
    boolean f18675w = false;

    /* JADX INFO: renamed from: z */
    boolean f18678z = false;

    /* JADX INFO: renamed from: A */
    boolean f18635A = true;

    /* JADX INFO: renamed from: B */
    boolean f18636B = false;

    /* JADX INFO: renamed from: C */
    boolean f18637C = false;

    /* JADX INFO: renamed from: D */
    boolean f18638D = false;

    /* JADX INFO: renamed from: F */
    int f18640F = 160;

    /* JADX INFO: renamed from: J */
    int f18644J = 20;

    /* JADX INFO: renamed from: L */
    float f18646L = 1.0f;

    /* JADX INFO: renamed from: M */
    float f18647M = 1.0f;

    /* JADX INFO: renamed from: N */
    float f18648N = 1.0f;

    /* JADX INFO: renamed from: R */
    boolean f18652R = false;

    /* JADX INFO: renamed from: S */
    int f18653S = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: T */
    int f18654T = 0;

    /* JADX INFO: renamed from: U */
    int f18655U = 4;

    /* JADX INFO: renamed from: V */
    int f18656V = 22;

    /* JADX INFO: renamed from: W */
    int f18657W = 0;

    public Marker() {
        this.type = EnumC4085d.marker;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        Bundle bundle2 = new Bundle();
        BitmapDescriptor bitmapDescriptor = this.f18660h;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.m16739a());
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18659g);
        bundle.putInt("animatetype", this.f18677y);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("perspective", this.f18666n ? 1 : 0);
        bundle.putFloat("anchor_x", this.f18664l);
        bundle.putFloat("anchor_y", this.f18665m);
        bundle.putFloat("rotate", this.f18668p);
        bundle.putInt("y_offset", this.f18672t);
        bundle.putInt("x_offset", this.f18673u);
        bundle.putInt("isflat", this.f18674v ? 1 : 0);
        bundle.putInt("istop", this.f18675w ? 1 : 0);
        bundle.putInt(AnalyticsConfig.RTD_PERIOD, this.f18644J);
        bundle.putFloat("alpha", this.f18676x);
        bundle.putInt("m_height", this.f18639E);
        bundle.putFloat("scaleX", this.f18646L);
        bundle.putFloat("scaleY", this.f18647M);
        bundle.putInt("isClickable", this.f18635A ? 1 : 0);
        bundle.putInt("priority", this.f18653S);
        bundle.putInt("isJoinCollision", this.f18636B ? 1 : 0);
        bundle.putInt("isForceDisplay", this.f18638D ? 1 : 0);
        bundle.putInt("startLevel", this.f18655U);
        bundle.putInt("endLevel", this.f18656V);
        Point point = this.f18649O;
        if (point != null) {
            bundle.putInt("fix_x", point.x);
            bundle.putInt("fix_y", this.f18649O.y);
        }
        bundle.putInt("isfixed", this.f18678z ? 1 : 0);
        ArrayList<BitmapDescriptor> arrayList = this.f18641G;
        if (arrayList != null && arrayList.size() > 0) {
            m16838a(this.f18641G, bundle);
        }
        bundle2.putBundle("param", bundle);
        TitleOptions titleOptions = this.f18670r;
        if (titleOptions != null) {
            bundle.putBundle("m_title", titleOptions.m16915a());
            int titleYOffset = this.f18670r.getTitleYOffset();
            BitmapDescriptor bitmapDescriptor2 = this.f18660h;
            if (bitmapDescriptor2 != null) {
                titleYOffset -= (int) (bitmapDescriptor2.getBitmap().getHeight() * this.f18647M);
            }
            Bundle bundle3 = bundle.getBundle("m_title");
            if (bundle3 != null) {
                bundle3.putInt("title_y_offset", titleYOffset);
            }
        }
        bundle.putInt("update", this.f18657W);
        bundle.putInt("poi_collied", this.f18637C ? 1 : 0);
        return bundle;
    }

    public void addRichView(RichView richView) {
        BmIconMarker bmIconMarker;
        if (richView == null || !OverlayUtil.isOverlayUpgrade() || (bmIconMarker = this.f18662j) == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40400a(richView.getBmRichView());
        this.f18760f.m40484b();
    }

    public void cancelAnimation() {
        if (this.f18645K != null) {
            boolean zIsOverlayUpgrade = OverlayUtil.isOverlayUpgrade();
            Animation animation = this.f18645K;
            if (!zIsOverlayUpgrade) {
                animation.bdAnimation.cancelAnimation();
            } else {
                animation.bmAnimation.cancel();
                this.f18760f.m40484b();
            }
        }
    }

    public void clearRichViews() {
        BmIconMarker bmIconMarker;
        if (!OverlayUtil.isOverlayUpgrade() || (bmIconMarker = this.f18662j) == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40406c();
        this.f18760f.m40484b();
    }

    public float getAlpha() {
        return this.f18676x;
    }

    public float getAnchorX() {
        return this.f18664l;
    }

    public float getAnchorY() {
        return this.f18665m;
    }

    public BmBitmapResource getBmBitmapResource() {
        return this.f18661i;
    }

    public int getEndLevel() {
        return this.f18656V;
    }

    public Point getFixedPosition() {
        return this.f18649O;
    }

    public Point getFixedScreenPosition() {
        return this.f18649O;
    }

    public BitmapDescriptor getIcon() {
        return this.f18660h;
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        return this.f18641G;
    }

    public String getId() {
        return this.f18755a;
    }

    public InfoWindow getInfoWindow() {
        return this.f18650P;
    }

    @Deprecated
    public int getPeriod() {
        if (OverlayUtil.isOverlayUpgrade()) {
            return 0;
        }
        return this.f18644J;
    }

    public LatLng getPosition() {
        return this.f18659g;
    }

    public int getPriority() {
        return this.f18653S;
    }

    public float getRotate() {
        return this.f18668p;
    }

    public float getScale() {
        return this.f18648N;
    }

    public float getScaleX() {
        return this.f18646L;
    }

    public float getScaleY() {
        return this.f18647M;
    }

    public int getStartLevel() {
        return this.f18655U;
    }

    public String getTitle() {
        return this.f18669q;
    }

    public TitleOptions getTitleOptions() {
        return this.f18670r;
    }

    public int getXOffset() {
        return this.f18673u;
    }

    public int getYOffset() {
        return this.f18672t;
    }

    public void hideInfoWindow() {
        InfoWindow.InterfaceC3804a interfaceC3804a = this.f18651Q;
        if (interfaceC3804a != null) {
            interfaceC3804a.mo16701a(this.f18650P);
            this.f18652R = false;
        }
        this.f18650P = null;
    }

    public boolean isClickable() {
        return this.f18635A;
    }

    public boolean isDraggable() {
        return this.f18667o;
    }

    public boolean isFixed() {
        return this.f18678z;
    }

    public boolean isFlat() {
        return this.f18674v;
    }

    public boolean isForceDisplay() {
        return this.f18638D;
    }

    public boolean isInfoWindowEnabled() {
        return this.f18652R;
    }

    public boolean isJoinCollision() {
        return this.f18636B;
    }

    public boolean isPerspective() {
        return this.f18666n;
    }

    public boolean isPoiCollided() {
        return this.f18637C;
    }

    public void pauseAnimation() {
        if (this.f18645K == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18645K.bmAnimation.pause();
        this.f18760f.m40484b();
    }

    public void poiCollided(boolean z10) {
        this.f18637C = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (z10) {
            this.f18654T |= CollisionBehavior.COLLIDE_WITH_BASEPOI.getNumber();
        } else {
            this.f18654T = (~CollisionBehavior.COLLIDE_WITH_BASEPOI.getNumber()) & this.f18654T;
        }
        this.f18662j.m40410e(this.f18654T);
        this.f18760f.m40484b();
    }

    public void removeRichView(RichView richView) {
        BmIconMarker bmIconMarker;
        if (richView == null || !OverlayUtil.isOverlayUpgrade() || (bmIconMarker = this.f18662j) == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40405b(richView.getBmRichView());
        this.f18760f.m40484b();
    }

    public void resumeAnimation() {
        if (this.f18645K == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18645K.bmAnimation.resume();
        this.f18760f.m40484b();
    }

    public void setAlpha(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0d) {
            this.f18676x = 1.0f;
            return;
        }
        this.f18676x = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40443a(this.f18676x);
        this.f18760f.m40484b();
    }

    public void setAnchor(float f10, float f11) {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f || f11 < LlmConfig.TEMPERATURE_MIN || f11 > 1.0f) {
            return;
        }
        this.f18664l = f10;
        this.f18665m = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40403b(f10);
        this.f18662j.m40407c(f11);
        BmTextMarker bmTextMarker = this.f18671s;
        if (bmTextMarker != null) {
            bmTextMarker.m40403b(f10);
            this.f18671s.m40407c(f11);
        }
        this.f18760f.m40484b();
    }

    public void setAnimateType(int i10) {
        this.f18677y = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40474o(i10);
        this.f18760f.m40484b();
    }

    public void setAnimation(Animation animation) {
        if (animation == null) {
            return;
        }
        this.f18645K = animation;
        boolean zIsOverlayUpgrade = OverlayUtil.isOverlayUpgrade();
        Animation animation2 = this.f18645K;
        if (!zIsOverlayUpgrade) {
            BDAnimation bDAnimation = animation2.bdAnimation;
            if (bDAnimation != null) {
                bDAnimation.setAnimation(this, animation);
                return;
            }
            return;
        }
        BmAnimation bmAnimation = animation2.bmAnimation;
        if (bmAnimation != null) {
            this.f18662j.m40446a(bmAnimation);
            this.f18760f.m40484b();
        }
    }

    public void setBmBitmapResource(BmBitmapResource bmBitmapResource) {
        BmIconMarker bmIconMarker;
        if (bmBitmapResource == null) {
            C16412h0.m82600a("BDMapSDKException: marker's icon can not be null");
            return;
        }
        this.f18661i = bmBitmapResource;
        if (!OverlayUtil.isOverlayUpgrade() || (bmIconMarker = this.f18662j) == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40471a(this.f18661i);
        this.f18760f.m40484b();
    }

    public void setClickable(boolean z10) {
        this.f18635A = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40447a(z10);
        this.f18760f.m40484b();
    }

    public void setDraggable(boolean z10) {
        this.f18667o = z10;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo16699c(this);
    }

    public void setEndLevel(int i10) {
        this.f18656V = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40444a(i10);
        this.f18760f.m40484b();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setFixedScreenPosition(Point point) {
        if (point == null) {
            C16412h0.m82600a("BDMapSDKException: the screenPosition can not be null");
            return;
        }
        this.f18649O = point;
        this.f18678z = true;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40417j(this.f18678z ? 1 : 0);
        this.f18662j.m40414g(this.f18649O.x);
        this.f18662j.m40415h(this.f18649O.y);
        this.f18760f.m40484b();
    }

    public void setFlat(boolean z10) {
        this.f18674v = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        if (z10) {
            bmIconMarker.m40416i(3);
        } else {
            bmIconMarker.m40416i(0);
        }
        this.f18760f.m40484b();
    }

    public void setForceDisplay(boolean z10) {
        this.f18638D = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (z10) {
            this.f18654T |= CollisionBehavior.ALWAYS_SHOW.getNumber();
        } else {
            this.f18654T = (~CollisionBehavior.ALWAYS_SHOW.getNumber()) & this.f18654T;
        }
        this.f18662j.m40410e(this.f18654T);
        this.f18760f.m40484b();
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            C16412h0.m82600a("BDMapSDKException: marker's icon can not be null");
            return;
        }
        this.f18660h = bitmapDescriptor;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40471a(new BmBitmapResource(this.f18660h.getBitmap()));
        this.f18760f.m40484b();
    }

    public void setIcons(ArrayList<BitmapDescriptor> arrayList) {
        if (arrayList == null) {
            C16412h0.m82600a("BDMapSDKException: marker's icons can not be null");
            return;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            this.f18660h = arrayList.get(0);
        } else {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (arrayList.get(i10) == null || arrayList.get(i10).f18297a == null) {
                    return;
                }
            }
            this.f18641G = (ArrayList) arrayList.clone();
            this.f18660h = null;
        }
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        if (this.f18641G != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<BitmapDescriptor> it = this.f18641G.iterator();
            while (it.hasNext()) {
                arrayList2.add(new BmBitmapResource(it.next().getBitmap()));
            }
            BmFrameResource bmFrameResource = new BmFrameResource(arrayList2, this.f18640F, Integer.MAX_VALUE);
            this.f18642H = bmFrameResource;
            this.f18662j.m40471a(bmFrameResource);
        } else if (this.f18660h != null) {
            bmIconMarker.m40471a(new BmBitmapResource(this.f18660h.getBitmap()));
        }
        this.f18760f.m40484b();
    }

    public void setInterval(int i10) {
        BmFrameResource bmFrameResource;
        int i11;
        if (i10 > 0 && OverlayUtil.isOverlayUpgrade() && (bmFrameResource = this.f18642H) != null && (i11 = this.f18643I) > 0) {
            bmFrameResource.m40550a(i11, this.f18640F);
            this.f18640F = i10;
            this.f18760f.m40484b();
        }
    }

    public void setJoinCollision(boolean z10) {
        this.f18636B = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (z10) {
            this.f18654T |= CollisionBehavior.COLLIDE_WITH_INNER.getNumber();
        } else {
            this.f18654T = (~CollisionBehavior.COLLIDE_WITH_INNER.getNumber()) & this.f18654T;
        }
        this.f18662j.m40410e(this.f18654T);
        this.f18760f.m40484b();
    }

    @Deprecated
    public void setPeriod(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        if (i10 <= 0) {
            C16412h0.m82600a("BDMapSDKException: marker's period must be greater than zero ");
        } else {
            this.f18644J = i10;
            this.listener.mo16699c(this);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setPerspective(boolean z10) {
        this.f18666n = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40421n(this.f18666n ? 1 : 0);
        this.f18760f.m40484b();
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: marker's position can not be null");
            return;
        }
        this.f18659g = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18662j == null || this.f18760f == null) {
            return;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18659g);
        this.f18662j.m40399a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        BmTextMarker bmTextMarker = this.f18671s;
        if (bmTextMarker != null) {
            bmTextMarker.m40399a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        this.f18760f.m40484b();
    }

    public void setPositionWithInfoWindow(LatLng latLng) {
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: marker's position can not be null");
            return;
        }
        this.f18659g = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else if (this.f18662j != null && this.f18760f != null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18659g);
            this.f18662j.m40399a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f18760f.m40484b();
        }
        InfoWindow infoWindow = this.f18650P;
        if (infoWindow != null) {
            infoWindow.setPosition(latLng);
        }
    }

    public void setPriority(int i10) {
        this.f18653S = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40412f(i10);
        this.f18760f.m40484b();
    }

    public void setRotate(float f10) {
        while (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 += 360.0f;
        }
        float f11 = f10 % 360.0f;
        this.f18668p = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40408d(f11);
        this.f18760f.m40484b();
    }

    public void setScale(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 1.0f;
        }
        this.f18646L = f10;
        this.f18647M = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40409e(f10);
        if (this.f18671s != null) {
            int titleYOffset = this.f18670r.getTitleYOffset();
            BitmapDescriptor bitmapDescriptor = this.f18660h;
            if (bitmapDescriptor != null) {
                titleYOffset -= (int) (bitmapDescriptor.getBitmap().getHeight() * this.f18647M);
            }
            this.f18671s.m40420m((titleYOffset * 310) / SysOSUtil.getDensityDpi());
        }
        this.f18760f.m40484b();
    }

    public void setScaleX(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 1.0f;
        }
        this.f18646L = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40411f(f10);
        this.f18760f.m40484b();
    }

    public void setScaleY(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 1.0f;
        }
        this.f18647M = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40413g(f10);
        if (this.f18671s != null) {
            int titleYOffset = this.f18670r.getTitleYOffset();
            BitmapDescriptor bitmapDescriptor = this.f18660h;
            if (bitmapDescriptor != null) {
                titleYOffset -= (int) (bitmapDescriptor.getBitmap().getHeight() * this.f18647M);
            }
            this.f18671s.m40420m((titleYOffset * 310) / SysOSUtil.getDensityDpi());
        }
        this.f18760f.m40484b();
    }

    public void setStartLevel(int i10) {
        this.f18655U = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40449b(i10);
        this.f18760f.m40484b();
    }

    public void setTitle(String str) {
        this.f18669q = str;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo16699c(this);
    }

    public void setTitleOptions(TitleOptions titleOptions) {
        if (titleOptions == null) {
            return;
        }
        this.f18670r = titleOptions;
        this.f18657W = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18662j == null || this.f18760f == null) {
            return;
        }
        BmLabelUI bmLabelUI = new BmLabelUI();
        bmLabelUI.setName("titleOption");
        bmLabelUI.m40599b(this.f18670r.getText());
        bmLabelUI.m40584b(this.f18670r.getTitleXOffset(), this.f18670r.getTitleYOffset(), 0, 0);
        bmLabelUI.m40583b(this.f18670r.getTitleBgColor());
        BmTextStyle bmTextStyle = new BmTextStyle();
        bmTextStyle.m40562d(this.f18670r.getTitleFontColor());
        bmTextStyle.m40563e(this.f18670r.getTitleFontSize());
        bmLabelUI.m40597a(bmTextStyle);
        BmRichView bmRichView = new BmRichView();
        bmRichView.m40606a(bmLabelUI);
        this.f18662j.m40400a(bmRichView);
        this.f18760f.m40484b();
    }

    public void setToTop() {
        BmLayer bmLayer;
        this.f18675w = true;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || (bmLayer = this.f18760f) == null) {
            return;
        }
        BmDrawItem bmDrawItemM40476a = bmLayer.m40476a(bmIconMarker.getName());
        if (bmDrawItemM40476a != null) {
            this.f18760f.m40480a(bmDrawItemM40476a);
        }
        this.f18760f.m40483a(this.f18662j.getName(), this.f18662j);
        this.f18760f.m40484b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public void setVisible(boolean z10) {
        this.f18758d = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40451c(z10 ? 1 : 0);
        this.f18760f.m40484b();
    }

    public void setXOffset(int i10) {
        this.f18673u = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40419l(i10);
        this.f18760f.m40484b();
    }

    public void setYOffset(int i10) {
        this.f18672t = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        bmIconMarker.m40420m(i10);
        this.f18760f.m40484b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public void setZIndex(int i10) {
        BmLayer bmLayer;
        this.f18757c = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || (bmLayer = this.f18760f) == null) {
            return;
        }
        if (bmLayer.m40476a(bmIconMarker.getName()) != null) {
            this.f18760f.m40480a(this.f18662j);
        }
        this.f18760f.m40481a(this.f18662j, i10);
        this.f18760f.m40484b();
    }

    public void showInfoWindow() {
        LatLng latLng;
        InfoWindowAdapter infoWindowAdapter = this.f18658X;
        if (infoWindowAdapter == null) {
            Log.e("BDMapSDKException", "Marker showInfoWindow InfoWindowAdapter listener can not be null");
            return;
        }
        InfoWindow infoWindow = infoWindowAdapter.getInfoWindow(this);
        if (infoWindow == null) {
            View infoWindowView = this.f18658X.getInfoWindowView(this);
            int infoWindowViewYOffset = this.f18658X.getInfoWindowViewYOffset();
            if (infoWindowView != null && (latLng = this.f18659g) != null) {
                infoWindow = new InfoWindow(infoWindowView, latLng, infoWindowViewYOffset);
            }
        }
        if (infoWindow != null) {
            InfoWindow infoWindow2 = this.f18650P;
            if (infoWindow2 == null) {
                this.f18650P = infoWindow;
            } else {
                InfoWindow.InterfaceC3804a interfaceC3804a = this.f18651Q;
                if (interfaceC3804a != null) {
                    interfaceC3804a.mo16701a(infoWindow2);
                }
                m16837a(this.f18650P, infoWindow);
            }
            InfoWindow.InterfaceC3804a interfaceC3804a2 = this.f18651Q;
            if (interfaceC3804a2 != null) {
                interfaceC3804a2.mo16702b(this.f18650P);
                this.f18652R = true;
            }
        }
    }

    public void showSmoothMoveInfoWindow(InfoWindow infoWindow) {
        if (infoWindow == null) {
            return;
        }
        if (!infoWindow.f18525n) {
            C16412h0.m82600a("BDMapSDKException: the SmoothMoveInfoWindow must build with View");
            return;
        }
        if (infoWindow.f18514c == null) {
            C16412h0.m82600a("BDMapSDKException: the SmoothMoveInfoWindow's View can not be null");
            return;
        }
        InfoWindow infoWindow2 = this.f18650P;
        if (infoWindow2 == null) {
            this.f18650P = infoWindow;
        } else {
            m16837a(infoWindow2, infoWindow);
        }
        InfoWindow infoWindow3 = this.f18650P;
        infoWindow3.f18524m = true;
        InfoWindow.InterfaceC3804a interfaceC3804a = this.f18651Q;
        if (interfaceC3804a != null) {
            interfaceC3804a.mo16702b(infoWindow3);
            this.f18652R = true;
        }
    }

    public void startAnimation() {
        if (this.f18645K != null) {
            boolean zIsOverlayUpgrade = OverlayUtil.isOverlayUpgrade();
            Animation animation = this.f18645K;
            if (!zIsOverlayUpgrade) {
                animation.bdAnimation.startAnimation();
            } else {
                animation.bmAnimation.start();
                this.f18760f.m40484b();
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmIconMarker bmIconMarker = new BmIconMarker();
        this.f18662j = bmIconMarker;
        bmIconMarker.m40470a(this);
        setDrawItem(this.f18662j);
        super.toDrawItem();
        if (this.f18641G != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<BitmapDescriptor> it = this.f18641G.iterator();
            while (it.hasNext()) {
                arrayList.add(new BmBitmapResource(it.next().getBitmap()));
            }
            this.f18642H = new BmFrameResource(arrayList, this.f18640F, Integer.MAX_VALUE);
            this.f18643I = arrayList.size();
            this.f18662j.m40471a(this.f18642H);
        } else {
            BmBitmapResource bmBitmapResource = this.f18661i;
            if (bmBitmapResource != null) {
                this.f18662j.m40471a(bmBitmapResource);
            } else if (this.f18660h != null) {
                this.f18662j.m40471a(new BmBitmapResource(this.f18660h.getBitmap()));
            }
        }
        LatLng latLng = this.f18659g;
        if (latLng != null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
            this.f18662j.m40399a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        this.f18662j.m40418k(this.f18663k);
        this.f18662j.m40443a(this.f18676x);
        this.f18662j.m40447a(this.f18635A);
        this.f18662j.m40445a(this.f18655U, this.f18656V);
        this.f18662j.m40452d(this.f18757c);
        this.f18662j.m40409e(this.f18648N);
        this.f18662j.m40411f(this.f18646L);
        this.f18662j.m40413g(this.f18647M);
        this.f18662j.m40419l(this.f18673u);
        this.f18662j.m40420m(this.f18672t);
        this.f18662j.m40408d(this.f18668p);
        this.f18662j.m40474o(this.f18677y);
        Animation animation = this.f18645K;
        if (animation != null) {
            this.f18662j.m40446a(animation.bmAnimation);
        }
        this.f18662j.m40401a(this.f18755a);
        this.f18662j.m40452d(this.f18757c);
        this.f18662j.m40417j(this.f18678z ? 1 : 0);
        this.f18662j.m40421n(this.f18666n ? 1 : 0);
        if (this.f18636B) {
            this.f18654T |= CollisionBehavior.COLLIDE_WITH_INNER.getNumber();
        }
        if (this.f18638D) {
            this.f18654T |= CollisionBehavior.ALWAYS_SHOW.getNumber();
        }
        if (this.f18637C) {
            this.f18654T |= CollisionBehavior.COLLIDE_WITH_BASEPOI.getNumber();
        }
        Point point = this.f18649O;
        if (point != null) {
            this.f18662j.m40414g(point.x);
            this.f18662j.m40415h(this.f18649O.y);
            this.f18654T = CollisionBehavior.NOT_COLLIDE.getNumber();
        }
        this.f18662j.m40410e(this.f18654T);
        this.f18662j.m40412f(this.f18653S);
        boolean z10 = this.f18674v;
        BmIconMarker bmIconMarker2 = this.f18662j;
        if (z10) {
            bmIconMarker2.m40416i(3);
        } else {
            bmIconMarker2.m40416i(0);
        }
        this.f18662j.m40403b(this.f18664l);
        this.f18662j.m40407c(this.f18665m);
        if (this.f18670r != null) {
            BmTextMarker bmTextMarker = this.f18671s;
            if (bmTextMarker != null) {
                this.f18760f.m40480a(bmTextMarker);
                this.f18671s = null;
            }
            BmTextMarker bmTextMarker2 = new BmTextMarker();
            this.f18671s = bmTextMarker2;
            bmTextMarker2.setName("titleOption");
            this.f18671s.m40533b(this.f18670r.getText());
            boolean z11 = this.f18636B;
            BmTextMarker bmTextMarker3 = this.f18671s;
            if (z11) {
                CollisionBehavior collisionBehavior = CollisionBehavior.ALWAYS_SHOW;
                bmTextMarker3.m40410e(collisionBehavior.getNumber());
                this.f18662j.m40410e(collisionBehavior.getNumber());
                if (this.f18637C) {
                    BmTextMarker bmTextMarker4 = this.f18671s;
                    int number = collisionBehavior.getNumber();
                    CollisionBehavior collisionBehavior2 = CollisionBehavior.COLLIDE_WITH_BASEPOI;
                    bmTextMarker4.m40410e(number | collisionBehavior2.getNumber());
                    this.f18662j.m40410e(collisionBehavior.getNumber() | collisionBehavior2.getNumber());
                }
            } else {
                bmTextMarker3.m40410e(this.f18654T);
                this.f18671s.m40412f(this.f18653S);
            }
            BmTextStyle bmTextStyle = new BmTextStyle();
            bmTextStyle.m40563e((this.f18670r.getTitleFontSize() * 310) / SysOSUtil.getDensityDpi());
            bmTextStyle.m40562d(this.f18670r.getTitleFontColor());
            bmTextStyle.m40561c(0);
            this.f18671s.m40408d(this.f18670r.getTitleRotate());
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f18659g);
            this.f18671s.m40399a(new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
            this.f18671s.m40403b(this.f18670r.getTitleAnchorX());
            this.f18671s.m40407c(this.f18670r.getTitleAnchorY());
            this.f18671s.m40419l((this.f18670r.getTitleXOffset() * 310) / SysOSUtil.getDensityDpi());
            int titleYOffset = this.f18670r.getTitleYOffset();
            BitmapDescriptor bitmapDescriptor = this.f18660h;
            if (bitmapDescriptor != null) {
                titleYOffset -= (int) (bitmapDescriptor.getBitmap().getHeight() * this.f18647M);
            }
            this.f18671s.m40420m((titleYOffset * 310) / SysOSUtil.getDensityDpi());
            this.f18671s.m40532a(bmTextStyle);
            this.f18760f.m40481a(this.f18671s, this.f18662j.m40448b() + 1);
            this.f18760f.m40484b();
        }
        return this.f18662j;
    }

    public void updateInfoWindowBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        InfoWindow infoWindow = this.f18650P;
        if (infoWindow == null || infoWindow.f18526o) {
            return;
        }
        infoWindow.setBitmapDescriptor(bitmapDescriptor);
    }

    public void updateInfoWindowPosition(LatLng latLng) {
        InfoWindow infoWindow = this.f18650P;
        if (infoWindow != null) {
            infoWindow.setPosition(latLng);
        }
    }

    public void updateInfoWindowView(View view) {
        InfoWindow infoWindow = this.f18650P;
        if (infoWindow == null || !infoWindow.f18525n) {
            return;
        }
        infoWindow.setView(view);
    }

    public void updateInfoWindowYOffset(int i10) {
        InfoWindow infoWindow = this.f18650P;
        if (infoWindow != null) {
            infoWindow.setYOffset(i10);
        }
    }

    public void updateRichView() {
        BmLayer bmLayer;
        if (!OverlayUtil.isOverlayUpgrade() || (bmLayer = this.f18760f) == null) {
            return;
        }
        bmLayer.m40484b();
    }

    public void setAnimation(Animation animation, TypeEvaluator typeEvaluator) {
        if (animation != null) {
            this.f18645K = animation;
            animation.bdAnimation.setTypeEvaluator(typeEvaluator);
            this.f18645K.bdAnimation.setAnimation(this, animation);
        }
    }

    public void showInfoWindow(InfoWindow infoWindow) {
        if (infoWindow != null) {
            InfoWindow infoWindow2 = this.f18650P;
            if (infoWindow2 == null) {
                this.f18650P = infoWindow;
            } else {
                InfoWindow.InterfaceC3804a interfaceC3804a = this.f18651Q;
                if (interfaceC3804a != null) {
                    interfaceC3804a.mo16701a(infoWindow2);
                }
                m16837a(this.f18650P, infoWindow);
            }
            InfoWindow.InterfaceC3804a interfaceC3804a2 = this.f18651Q;
            if (interfaceC3804a2 != null) {
                interfaceC3804a2.mo16702b(this.f18650P);
                this.f18652R = true;
                return;
            }
            return;
        }
        C16412h0.m82600a("BDMapSDKException: the InfoWindow can not be null");
    }

    public void setIcons(ArrayList<BitmapDescriptor> arrayList, int[] iArr, int i10) {
        if (!OverlayUtil.isOverlayUpgrade() || arrayList == null || arrayList.isEmpty() || arrayList.size() > iArr.length || i10 < 0) {
            return;
        }
        if (arrayList.size() == 1) {
            this.f18660h = arrayList.get(0);
        } else {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (arrayList.get(i11) == null || arrayList.get(i11).f18297a == null) {
                    return;
                }
            }
            this.f18641G = (ArrayList) arrayList.clone();
            this.f18660h = null;
        }
        BmIconMarker bmIconMarker = this.f18662j;
        if (bmIconMarker == null || this.f18760f == null) {
            return;
        }
        if (this.f18641G != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<BitmapDescriptor> it = this.f18641G.iterator();
            while (it.hasNext()) {
                arrayList2.add(new BmBitmapResource(it.next().getBitmap()));
            }
            BmFrameResource bmFrameResource = new BmFrameResource(arrayList2, iArr, i10);
            this.f18642H = bmFrameResource;
            this.f18662j.m40471a(bmFrameResource);
        } else if (this.f18660h != null) {
            bmIconMarker.m40471a(new BmBitmapResource(this.f18660h.getBitmap()));
        }
        this.f18760f.m40484b();
    }

    /* JADX INFO: renamed from: a */
    private void m16837a(InfoWindow infoWindow, InfoWindow infoWindow2) {
        infoWindow.f18513b = infoWindow2.getBitmapDescriptor();
        infoWindow.f18515d = infoWindow2.getPosition();
        infoWindow.f18512a = infoWindow2.getTag();
        infoWindow.f18514c = infoWindow2.getView();
        infoWindow.f18521j = infoWindow2.getYOffset();
        infoWindow.f18525n = infoWindow2.f18525n;
        infoWindow.f18519h = infoWindow2.f18519h;
    }

    /* JADX INFO: renamed from: a */
    private void m16838a(ArrayList<BitmapDescriptor> arrayList, Bundle bundle) {
        int i10;
        MessageDigest messageDigest;
        ArrayList arrayList2 = new ArrayList();
        Iterator<BitmapDescriptor> it = arrayList.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            BitmapDescriptor next = it.next();
            ParcelItem parcelItem = new ParcelItem();
            Bundle bundle2 = new Bundle();
            Bitmap bitmap = next.f18297a;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getWidth() * bitmap.getHeight() * 4);
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            bundle2.putByteArray("image_data", bArrArray);
            bundle2.putInt(RouteGuideParams.RGKey.ExpandMap.ImageWidth, bitmap.getWidth());
            bundle2.putInt(RouteGuideParams.RGKey.ExpandMap.ImageHeight, bitmap.getHeight());
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException e10) {
                e10.printStackTrace();
                messageDigest = null;
            }
            if (messageDigest != null) {
                messageDigest.update(bArrArray, 0, bArrArray.length);
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb2 = new StringBuilder("");
                while (i10 < bArrDigest.length) {
                    sb2.append(Integer.toString((bArrDigest[i10] & 255) + 256, 16).substring(1));
                    i10++;
                }
                bundle2.putString("image_hashcode", sb2.toString());
            }
            parcelItem.setBundle(bundle2);
            arrayList2.add(parcelItem);
        }
        if (arrayList2.size() > 0) {
            ParcelItem[] parcelItemArr = new ParcelItem[arrayList2.size()];
            while (i10 < arrayList2.size()) {
                parcelItemArr[i10] = (ParcelItem) arrayList2.get(i10);
                i10++;
            }
            bundle.putParcelableArray("icons", parcelItemArr);
        }
    }
}
