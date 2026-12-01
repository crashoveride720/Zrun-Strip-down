package com.baidu.navisdk.navimap;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.jni.nativeif.JNINaviMap;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.navisdk.navimap.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5387a {

    /* JADX INFO: renamed from: d */
    private static final int[] f26351d = {4, 3, 5, 9};

    /* JADX INFO: renamed from: a */
    private PointF f26352a;

    /* JADX INFO: renamed from: b */
    private Rect f26353b;

    /* JADX INFO: renamed from: c */
    private final JNINaviMap f26354c = new JNINaviMap();

    private C5387a() {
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
    /* JADX INFO: renamed from: a */
    public void m25878a(C7504b c7504b, int i10, int i11, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, c7504b.f36056a);
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, c7504b.f36057b);
        bundle.putDouble("overlooking", c7504b.f36058c);
        bundle.putDouble("centerptx", c7504b.f36059d);
        bundle.putDouble("centerpty", c7504b.f36060e);
        bundle.putInt("left", c7504b.f36062g.f36080a);
        bundle.putInt("right", c7504b.f36062g.f36081b);
        bundle.putInt("top", c7504b.f36062g.f36082c);
        bundle.putInt("bottom", c7504b.f36062g.f36083d);
        bundle.putInt("lbx", c7504b.f36063h.f36076e.m39801c());
        bundle.putInt("lby", c7504b.f36063h.f36076e.m39802d());
        bundle.putInt("ltx", c7504b.f36063h.f36077f.m39801c());
        bundle.putInt("lty", c7504b.f36063h.f36077f.m39802d());
        bundle.putInt("rtx", c7504b.f36063h.f36078g.m39801c());
        bundle.putInt("rty", c7504b.f36063h.f36078g.m39802d());
        bundle.putInt("rbx", c7504b.f36063h.f36079h.m39801c());
        bundle.putInt("rby", c7504b.f36063h.f36079h.m39802d());
        bundle.putFloat("yoffset", c7504b.f36065j);
        bundle.putFloat("xoffset", c7504b.f36064i);
        if (i10 <= 0) {
            bundle.putInt("animation", 0);
            bundle.putInt("animatime", 0);
        } else {
            bundle.putInt("animation", i11);
            bundle.putInt("animatime", i10);
        }
        bundle.putInt("bfpp", c7504b.f36066k ? 1 : 0);
        bundle.putBoolean("useScreenOffset", z10);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setMapStatus = " + bundle);
        }
        this.f26354c.setMapStatus(bundle);
    }

    /* JADX INFO: renamed from: b */
    public C7504b m25884b(boolean z10) {
        Bundle mapStatus = this.f26354c.getMapStatus(z10);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("getMapStatus() --> bundle = ");
            sb2.append(mapStatus == null ? "null" : mapStatus.toString());
            enumC7268i.m38121e(sb2.toString());
        }
        if (mapStatus == null) {
            return null;
        }
        C7504b c7504b = new C7504b();
        c7504b.f36056a = (float) mapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
        c7504b.f36057b = (float) mapStatus.getDouble(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
        c7504b.f36058c = (int) mapStatus.getDouble("overlooking");
        c7504b.f36059d = (int) mapStatus.getDouble("centerptx");
        c7504b.f36060e = (int) mapStatus.getDouble("centerpty");
        c7504b.f36062g.f36080a = mapStatus.getInt("left");
        c7504b.f36062g.f36081b = mapStatus.getInt("right");
        c7504b.f36062g.f36082c = mapStatus.getInt("top");
        c7504b.f36062g.f36083d = mapStatus.getInt("bottom");
        c7504b.f36063h.f36072a = mapStatus.getLong("gleft");
        c7504b.f36063h.f36073b = mapStatus.getLong("gright");
        c7504b.f36063h.f36074c = mapStatus.getLong("gtop");
        c7504b.f36063h.f36075d = mapStatus.getLong("gbottom");
        c7504b.f36063h.f36076e.m39796a(mapStatus.getInt("lbx"));
        c7504b.f36063h.f36076e.m39800b(mapStatus.getInt("lby"));
        c7504b.f36063h.f36077f.m39796a(mapStatus.getInt("ltx"));
        c7504b.f36063h.f36077f.m39800b(mapStatus.getInt("lty"));
        c7504b.f36063h.f36078g.m39796a(mapStatus.getInt("rtx"));
        c7504b.f36063h.f36078g.m39800b(mapStatus.getInt("rty"));
        c7504b.f36063h.f36079h.m39796a(mapStatus.getInt("rbx"));
        c7504b.f36063h.f36079h.m39800b(mapStatus.getInt("rby"));
        c7504b.f36064i = (long) mapStatus.getFloat("xoffset");
        c7504b.f36065j = (long) mapStatus.getFloat("yoffset");
        c7504b.f36066k = mapStatus.getInt("bfpp") == 1;
        C7504b.a aVar = c7504b.f36063h;
        if (aVar.f36072a <= -20037508) {
            aVar.f36072a = -20037508L;
        }
        if (aVar.f36073b >= 20037508) {
            aVar.f36073b = 20037508L;
        }
        if (aVar.f36074c >= 20037508) {
            aVar.f36074c = 20037508L;
        }
        if (aVar.f36075d <= -20037508) {
            aVar.f36075d = -20037508L;
        }
        return c7504b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m25889c(boolean z10) {
        return this.f26354c.setBrowse(z10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m25891d(boolean z10) {
        return this.f26354c.setNightMode(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m25892e(boolean z10) {
        this.f26354c.setOverview(z10);
    }

    /* JADX INFO: renamed from: f */
    public void m25893f(boolean z10) {
        this.f26354c.setRedLineRender(z10);
    }

    /* JADX INFO: renamed from: g */
    public void m25894g(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("showCarResultLayer  show: " + z10);
        }
        for (int i10 : f26351d) {
            this.f26354c.showLayer(i10, z10);
            if (!z10) {
                this.f26354c.clearLayer(i10);
            }
            this.f26354c.updateLayer(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public C7504b m25887c() {
        return m25884b(true);
    }

    /* JADX INFO: renamed from: d */
    public boolean m25890d(int i10) {
        return this.f26354c.setScreenState(i10);
    }

    /* JADX INFO: renamed from: c */
    public void m25888c(int i10) {
        this.f26354c.setNaviMode(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m25875a(int i10, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("bShow", z10);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setMapElementShow --> mapElementType = " + i10 + ", bShow = " + z10);
        }
        this.f26354c.setMapElementInfo(i10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m25876a(int i10, boolean z10, int[] iArr) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("bShow", z10);
        bundle.putIntArray("arrCloseType", iArr);
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setMapElementShow --> mapElementType = " + i10 + ", bShow = " + z10);
        }
        this.f26354c.setMapElementInfo(i10, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m25877a(Rect rect) {
        if (rect == null) {
            return;
        }
        this.f26354c.setShowRect(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: a */
    public void m25879a(boolean z10) {
        this.f26354c.fullView(z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m25880a() {
        return this.f26354c.checkCamera();
    }

    /* JADX INFO: renamed from: a */
    public static C5387a m25870a(String str, long j10, long j11) {
        if (j11 == 0) {
            C6433a.m31364m().m31367a(EnumC7268i.MAP, "createDefaultMap baseMapAddr == 0, tag:" + str);
        }
        C5387a c5387a = new C5387a();
        c5387a.m25873b(str, j10, j11);
        return c5387a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m25883a(PointF pointF, Rect rect) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setCarLogoOffset: " + rect + SystemInfoUtil.COMMA + pointF);
        }
        if (pointF == null) {
            return false;
        }
        if (this.f26352a == null) {
            this.f26352a = new PointF();
        }
        this.f26352a.set(pointF);
        if (this.f26353b == null) {
            this.f26353b = new Rect();
        }
        if (rect != null) {
            this.f26353b.set(rect);
        } else {
            int i10 = (int) pointF.x;
            int i11 = (int) pointF.y;
            this.f26353b.set(i10, i11, i10, i11);
        }
        return this.f26354c.setCarLogoOffset(this.f26352a, this.f26353b);
    }

    /* JADX INFO: renamed from: a */
    public boolean m25881a(float f10, float f11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setCarLogoOffsetXY: " + f10 + SystemInfoUtil.COMMA + f11);
        }
        return m25883a(new PointF(f10, f11), (Rect) null);
    }

    /* JADX INFO: renamed from: a */
    public boolean m25882a(Bitmap bitmap, int i10) {
        if (this.f26354c != null && C5098a.m23421a() && bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int byteCount = (bitmap.getByteCount() * 8) / (width * height);
            byte[] bArrM25872a = m25872a(bitmap);
            if (bArrM25872a != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && byteCount > 0) {
                return m25871a(width, height, bArrM25872a, bitmap.getByteCount(), byteCount, i10);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m25871a(int i10, int i11, byte[] bArr, int i12, int i13, int i14) {
        if (this.f26354c == null || !C5098a.m23421a()) {
            return false;
        }
        return this.f26354c.nativeSetDIYImageToMapByType(i10, i11, bArr, i12, i13, i14);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m25872a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused) {
        }
        return byteArray;
    }

    /* JADX INFO: renamed from: a */
    public void m25874a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c("NaviMapController", "setICarScreenMode: " + i10);
        }
        this.f26354c.setICarScreenMode(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m25885b() {
        this.f26354c.destroy();
    }

    /* JADX INFO: renamed from: b */
    private void m25873b(String str, long j10, long j11) {
        this.f26354c.create(str, j10, j11);
    }

    /* JADX INFO: renamed from: b */
    public void m25886b(int i10) {
        this.f26354c.setLimitFrame(i10);
    }
}
