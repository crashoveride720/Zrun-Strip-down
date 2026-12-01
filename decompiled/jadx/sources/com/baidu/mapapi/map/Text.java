package com.baidu.mapapi.map;

import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.bmsdk.p080ui.RichView;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.p233vi.EnvDrawText;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmTextMarker;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;
import com.zijun.voicelib.llm.LlmConfig;
import org.bouncycastle.i18n.TextBundle;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class Text extends Overlay {

    /* JADX INFO: renamed from: A */
    int f18940A;

    /* JADX INFO: renamed from: D */
    CollisionBehavior f18943D;

    /* JADX INFO: renamed from: F */
    Point f18945F;

    /* JADX INFO: renamed from: H */
    Animation f18947H;

    /* JADX INFO: renamed from: g */
    BmTextMarker f18948g;

    /* JADX INFO: renamed from: h */
    BmTextStyle f18949h;

    /* JADX INFO: renamed from: i */
    String f18950i;

    /* JADX INFO: renamed from: j */
    LatLng f18951j;

    /* JADX INFO: renamed from: k */
    int f18952k;

    /* JADX INFO: renamed from: l */
    int f18953l;

    /* JADX INFO: renamed from: m */
    int f18954m;

    /* JADX INFO: renamed from: o */
    int f18956o;

    /* JADX INFO: renamed from: r */
    int f18959r;

    /* JADX INFO: renamed from: s */
    int f18960s;

    /* JADX INFO: renamed from: t */
    float f18961t;

    /* JADX INFO: renamed from: u */
    int f18962u;

    /* JADX INFO: renamed from: w */
    int f18964w;

    /* JADX INFO: renamed from: x */
    int f18965x;

    /* JADX INFO: renamed from: y */
    boolean f18966y;

    /* JADX INFO: renamed from: z */
    int f18967z;

    /* JADX INFO: renamed from: n */
    Typeface f18955n = Typeface.DEFAULT;

    /* JADX INFO: renamed from: p */
    float f18957p = 0.5f;

    /* JADX INFO: renamed from: q */
    float f18958q = 0.5f;

    /* JADX INFO: renamed from: v */
    boolean f18963v = true;

    /* JADX INFO: renamed from: B */
    float f18941B = 1.0f;

    /* JADX INFO: renamed from: C */
    float f18942C = 1.0f;

    /* JADX INFO: renamed from: E */
    int f18944E = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: G */
    boolean f18946G = false;

    public Text() {
        this.type = EnumC4085d.text;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        float f10;
        super.mo16601a(bundle);
        if (this.f18951j == null) {
            C18248r0.m88772a("BDMapSDKException: when you add a text overlay, you must provide text and the position info.");
            return null;
        }
        bundle.putString(TextBundle.TEXT_ENTRY, this.f18950i);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18951j);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        int i10 = this.f18953l;
        bundle.putInt("font_color", Color.argb(i10 >>> 24, i10 & 255, (i10 >> 8) & 255, (i10 >> 16) & 255));
        int i11 = this.f18952k;
        bundle.putInt("bg_color", Color.argb(i11 >>> 24, i11 & 255, (i11 >> 8) & 255, (i11 >> 16) & 255));
        bundle.putInt("font_size", this.f18954m);
        Typeface typeface = this.f18955n;
        if (typeface != null) {
            EnvDrawText.registFontCache(typeface.hashCode(), this.f18955n);
            bundle.putInt("type_face", this.f18955n.hashCode());
        }
        int i12 = this.f18959r;
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (i12 != 1) {
            f10 = i12 != 2 ? 0.5f : 1.0f;
        } else {
            f10 = 0.0f;
        }
        bundle.putFloat("align_x", f10);
        int i13 = this.f18960s;
        if (i13 != 8) {
            f11 = i13 != 16 ? 0.5f : 1.0f;
        }
        bundle.putFloat("align_y", f11);
        bundle.putFloat("rotate", this.f18961t);
        bundle.putInt("update", this.f18962u);
        bundle.putInt("isClickable", this.f18963v ? 1 : 0);
        return bundle;
    }

    public void addRichView(RichView richView) {
        if (richView != null && OverlayUtil.isOverlayUpgrade()) {
            this.f18948g.m40400a(richView.getBmRichView());
            this.f18760f.m40484b();
        }
    }

    public void cancelAnimation() {
        if (this.f18947H == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18947H.bmAnimation.cancel();
        this.f18760f.m40484b();
    }

    public void clearRichViews() {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18948g.m40406c();
            this.f18760f.m40484b();
        }
    }

    public float getAlignX() {
        return this.f18959r;
    }

    public float getAlignY() {
        return this.f18960s;
    }

    public float getAnchorX() {
        return this.f18957p;
    }

    public float getAnchorY() {
        return this.f18958q;
    }

    public int getBgColor() {
        return this.f18952k;
    }

    public CollisionBehavior getCollisionBehavior() {
        return this.f18943D;
    }

    public int getEndLevel() {
        return this.f18965x;
    }

    public Point getFixedPosition() {
        return this.f18945F;
    }

    public int getFontColor() {
        return this.f18953l;
    }

    public int getFontSize() {
        return this.f18954m;
    }

    public LatLng getPosition() {
        return this.f18951j;
    }

    public int getPriority() {
        return this.f18944E;
    }

    public float getRotate() {
        return this.f18961t;
    }

    public float getScaleX() {
        return this.f18941B;
    }

    public float getScaleY() {
        return this.f18942C;
    }

    public int getStartLevel() {
        return this.f18964w;
    }

    public String getText() {
        return this.f18950i;
    }

    public Typeface getTypeface() {
        return this.f18955n;
    }

    public int getXOffset() {
        return this.f18940A;
    }

    public int getYOffset() {
        return this.f18967z;
    }

    public boolean isClickable() {
        return this.f18963v;
    }

    public boolean isFixed() {
        return this.f18946G;
    }

    public boolean isPerspective() {
        return this.f18966y;
    }

    public void pauseAnimation() {
        if (this.f18947H == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18947H.bmAnimation.pause();
        this.f18760f.m40484b();
    }

    public void removeRichView(RichView richView) {
        if (richView != null && OverlayUtil.isOverlayUpgrade()) {
            this.f18948g.m40405b(richView.getBmRichView());
            this.f18760f.m40484b();
        }
    }

    public void resumeAnimation() {
        if (this.f18947H == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18947H.bmAnimation.resume();
        this.f18760f.m40484b();
    }

    public void setAlign(int i10, int i11) {
        this.f18959r = i10;
        this.f18960s = i11;
        this.f18962u = 1;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo16699c(this);
    }

    public void setAnchor(float f10, float f11) {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f11 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f || f11 > 1.0f || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18957p = f10;
        this.f18958q = f11;
        this.f18948g.m40403b(f10);
        this.f18948g.m40407c(f11);
        this.f18760f.m40484b();
    }

    public void setAnimation(Animation animation) {
        BmAnimation bmAnimation;
        if (animation == null) {
            return;
        }
        this.f18947H = animation;
        if (!OverlayUtil.isOverlayUpgrade() || (bmAnimation = this.f18947H.bmAnimation) == null) {
            return;
        }
        this.f18948g.m40446a(bmAnimation);
        this.f18760f.m40484b();
    }

    public void setBgColor(int i10) {
        this.f18952k = i10;
        this.f18962u = 1;
        if (OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.listener.mo16699c(this);
    }

    public void setBorderColor(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18949h.m40559a(i10);
            this.f18760f.m40484b();
        }
    }

    public void setBorderWidth(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18949h.m40560b(i10);
            this.f18760f.m40484b();
        }
    }

    public void setClickable(boolean z10) {
        this.f18963v = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmTextMarker bmTextMarker = this.f18948g;
        if (bmTextMarker == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40447a(z10);
        this.f18760f.m40484b();
    }

    public void setCollisionBehavior(CollisionBehavior collisionBehavior) {
        BmTextMarker bmTextMarker;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        this.f18943D = collisionBehavior;
        bmTextMarker.m40410e(collisionBehavior.getNumber());
        this.f18760f.m40484b();
    }

    public void setEndLevel(int i10) {
        BmTextMarker bmTextMarker;
        this.f18965x = i10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40444a(i10);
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
        this.f18945F = point;
        this.f18946G = true;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmTextMarker bmTextMarker = this.f18948g;
        if (bmTextMarker == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40417j(this.f18946G ? 1 : 0);
        this.f18948g.m40414g(this.f18945F.x);
        this.f18948g.m40415h(this.f18945F.y);
        this.f18760f.m40484b();
    }

    public void setFontColor(int i10) {
        this.f18953l = i10;
        this.f18962u = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            this.f18949h.m40562d(i10);
            this.f18760f.m40484b();
        }
    }

    public void setFontSize(int i10) {
        this.f18954m = i10;
        this.f18962u = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            this.f18949h.m40563e(i10);
            this.f18760f.m40484b();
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
        BmTextMarker bmTextMarker;
        this.f18966y = z10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40421n(this.f18966y ? 1 : 0);
        this.f18760f.m40484b();
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: position can not be null");
            return;
        }
        this.f18951j = latLng;
        this.f18962u = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            if (this.f18948g == null || this.f18760f == null) {
                return;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18951j);
            this.f18948g.m40399a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f18760f.m40484b();
        }
    }

    public void setPriority(int i10) {
        BmTextMarker bmTextMarker;
        this.f18944E = i10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40412f((int) ((short) i10));
        this.f18760f.m40484b();
    }

    public void setRotate(float f10) {
        this.f18961t = f10;
        this.f18962u = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmTextMarker bmTextMarker = this.f18948g;
        if (bmTextMarker == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40408d(f10);
        this.f18760f.m40484b();
    }

    public void setScale(float f10) {
        BmTextMarker bmTextMarker;
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 1.0f;
        }
        this.f18941B = f10;
        this.f18942C = f10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40409e(f10);
        this.f18760f.m40484b();
    }

    public void setScaleX(float f10) {
        BmTextMarker bmTextMarker;
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 1.0f;
        }
        this.f18941B = f10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40411f(f10);
        this.f18760f.m40484b();
    }

    public void setScaleY(float f10) {
        BmTextMarker bmTextMarker;
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 1.0f;
        }
        this.f18942C = f10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40413g(f10);
        this.f18760f.m40484b();
    }

    public void setStartLevel(int i10) {
        BmTextMarker bmTextMarker;
        this.f18964w = i10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40449b(i10);
        this.f18760f.m40484b();
    }

    public void setText(String str) {
        if (str == null || str.equals("")) {
            C16412h0.m82600a("BDMapSDKException: text can not be null or empty");
            return;
        }
        this.f18950i = str;
        this.f18962u = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            this.f18948g.m40533b(str);
            this.f18760f.m40484b();
        }
    }

    public void setTypeface(Typeface typeface) {
        this.f18955n = typeface;
        this.f18962u = 1;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            this.f18949h.m40561c(typeface.getStyle());
            this.f18760f.m40484b();
        }
    }

    public void setXOffset(int i10) {
        BmTextMarker bmTextMarker;
        this.f18940A = i10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40419l(i10);
        this.f18760f.m40484b();
    }

    public void setYOffset(int i10) {
        BmTextMarker bmTextMarker;
        this.f18967z = i10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmTextMarker = this.f18948g) == null || this.f18760f == null) {
            return;
        }
        bmTextMarker.m40420m(i10);
        this.f18760f.m40484b();
    }

    public void startAnimation() {
        if (this.f18947H == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18947H.bmAnimation.start();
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
    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        this.f18948g = new BmTextMarker();
        this.f18949h = new BmTextStyle();
        this.f18948g.m40531a(this);
        setDrawItem(this.f18948g);
        super.toDrawItem();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18951j);
        this.f18948g.m40399a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        this.f18948g.m40533b(this.f18950i);
        this.f18949h.m40561c(this.f18955n.getStyle());
        this.f18949h.m40563e(this.f18954m);
        this.f18949h.m40562d(this.f18953l);
        this.f18949h.m40561c(this.f18956o);
        this.f18948g.m40532a(this.f18949h);
        this.f18948g.m40408d(this.f18961t);
        this.f18948g.m40403b(this.f18957p);
        this.f18948g.m40407c(this.f18958q);
        this.f18948g.m40421n(this.f18966y ? 1 : 0);
        this.f18948g.m40419l(this.f18940A);
        this.f18948g.m40420m(this.f18967z);
        this.f18948g.m40421n(this.f18966y ? 1 : 0);
        this.f18948g.m40419l(this.f18940A);
        this.f18948g.m40420m(this.f18967z);
        this.f18948g.m40411f(this.f18941B);
        this.f18948g.m40413g(this.f18942C);
        CollisionBehavior collisionBehavior = this.f18943D;
        if (collisionBehavior != null) {
            this.f18948g.m40410e(collisionBehavior.ordinal());
        }
        this.f18948g.m40412f(this.f18944E);
        Animation animation = this.f18947H;
        if (animation != null) {
            this.f18948g.m40446a(animation.bmAnimation);
        }
        return this.f18948g;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16858a() {
        Typeface typeface = this.f18955n;
        if (typeface != null) {
            EnvDrawText.removeFontCache(typeface.hashCode());
        }
        return super.mo16858a();
    }
}
