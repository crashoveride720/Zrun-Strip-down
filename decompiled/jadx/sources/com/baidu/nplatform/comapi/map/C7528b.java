package com.baidu.nplatform.comapi.map;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.map.p170v2.enlarge.EnlargeMapGLTextureViewV2;
import com.baidu.nplatform.comapi.map.p170v2.mapswitch.MapSwitchGLTextureViewV2;
import com.zijun.voicelib.llm.LlmConfig;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C7528b {

    /* JADX INFO: renamed from: a */
    public static final C7528b f36215a = new C7528b();

    private C7528b() {
    }

    /* JADX INFO: renamed from: c */
    private final boolean m39934c() {
        return C5044f.m23195c().f24147q.f24230f;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m39935d() {
        C5044f.i0 i0Var = C5044f.m23195c().f24147q;
        return (i0Var.f24225a && !TextUtils.isEmpty(i0Var.f24226b) && C19614g0.m93895a0(i0Var.f24226b, String.valueOf(Build.VERSION.SDK_INT), false, 2, null)) || BNSettingManager.isUseTextureViewDebugEnabled();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC7544i m39936a(Context context, int i10, int i11, float f10) {
        if (m39938a()) {
            EnlargeMapGLTextureViewV2 enlargeMapGLTextureViewV2 = new EnlargeMapGLTextureViewV2(context);
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                enlargeMapGLTextureViewV2.setMapRadius(f10, i10, i11);
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNWindowContainerFactory", "mNavSurfaceAndTextConfig:  enlarge use Base GLTextureView");
                TipTool.onCreateDebugToast(context, "放大图使用 基线容器");
            }
            return enlargeMapGLTextureViewV2;
        }
        if (!m39939b()) {
            C7532f c7532f = new C7532f(context);
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNWindowContainerFactory", "mNavSurfaceAndTextConfig: enlarge use GLSurfaceView");
            }
            return c7532f;
        }
        C7530d c7530d = new C7530d(context);
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            c7530d.m39950a(f10, i10, i11);
        }
        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("BNWindowContainerFactory", "mNavSurfaceAndTextConfig: enlarge use GLTextureView");
            TipTool.onCreateDebugToast(context, "放大图使用 Texture");
        }
        return c7530d;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m39939b() {
        C5044f.i0 i0Var = C5044f.m23195c().f24147q;
        return (i0Var.f24227c && !TextUtils.isEmpty(i0Var.f24228d) && C19614g0.m93895a0(i0Var.f24228d, String.valueOf(Build.VERSION.SDK_INT), false, 2, null)) || BNSettingManager.isUseTextureViewDebugEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, com.baidu.nplatform.comapi.map.j] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX INFO: renamed from: a */
    public final InterfaceC7545j m39937a(Context context) {
        ?? r10;
        if (m39934c()) {
            MapSwitchGLTextureViewV2 mapSwitchGLTextureViewV2 = new MapSwitchGLTextureViewV2(context);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            r10 = mapSwitchGLTextureViewV2;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("BNWindowContainerFactory", "mNavSurfaceAndTextConfig: minimap use Base GLTextureView");
                TipTool.onCreateDebugToast(context, "全览小窗使用 基线Texture");
                r10 = mapSwitchGLTextureViewV2;
            }
        } else if (m39935d()) {
            C7555t c7555t = new C7555t(context);
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            r10 = c7555t;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("BNWindowContainerFactory", "mNavSurfaceAndTextConfig: minimap use GLTextureView");
                TipTool.onCreateDebugToast(context, "全览小窗使用 Texture");
                r10 = c7555t;
            }
        } else {
            C7554s c7554s = new C7554s(context);
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            r10 = c7554s;
            if (enumC7268i3.m38117c()) {
                enumC7268i3.m38116c("BNWindowContainerFactory", "mNavSurfaceAndTextConfig: minimap use GLSurfaceView");
                r10 = c7554s;
            }
        }
        r10.setId(C4662R.id.bnav_rg_cp_map_switch);
        return r10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m39938a() {
        return C5044f.m23195c().f24147q.f24229e;
    }
}
