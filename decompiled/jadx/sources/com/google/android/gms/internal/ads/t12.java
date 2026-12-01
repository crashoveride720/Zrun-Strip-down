package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class t12 {

    /* JADX INFO: renamed from: d */
    public static final m94 f56732d;

    /* JADX INFO: renamed from: e */
    public static final m94 f56733e;

    /* JADX INFO: renamed from: a */
    public final String f56734a;

    /* JADX INFO: renamed from: b */
    public final s12 f56735b;

    /* JADX INFO: renamed from: c */
    public final s12 f56736c;

    static {
        s12 s12Var = s12.PUBLIC_API_CALL;
        s12 s12Var2 = s12.PUBLIC_API_CALLBACK;
        t12 t12Var = new t12("tqgt", s12Var, s12Var2);
        s12 s12Var3 = s12.DYNAMITE_ENTER;
        t12 t12Var2 = new t12("l.dl", s12Var, s12Var3);
        s12 s12Var4 = s12.READ_FROM_DISK_START;
        t12 t12Var3 = new t12("l.rccde", s12Var3, s12Var4);
        t12 t12Var4 = new t12("l.rfd", s12Var4, s12.READ_FROM_DISK_END);
        s12 s12Var5 = s12.CLIENT_SIGNALS_START;
        t12 t12Var5 = new t12("l.rcc", s12Var3, s12Var5);
        s12 s12Var6 = s12.CLIENT_SIGNALS_END;
        t12 t12Var6 = new t12("l.cs", s12Var5, s12Var6);
        s12 s12Var7 = s12.SERVICE_CONNECTED;
        t12 t12Var7 = new t12("l.cts", s12Var6, s12Var7);
        s12 s12Var8 = s12.GMS_SIGNALS_START;
        s12 s12Var9 = s12.GMS_SIGNALS_END;
        t12 t12Var8 = new t12("l.gs", s12Var8, s12Var9);
        s12 s12Var10 = s12.GET_SIGNALS_SDKCORE_START;
        t12 t12Var9 = new t12("l.jse", s12Var9, s12Var10);
        s12 s12Var11 = s12.GET_SIGNALS_SDKCORE_END;
        t12 t12Var10 = new t12("l.gs-sdkcore", s12Var10, s12Var11);
        t12 t12Var11 = new t12("l.gs-pp", s12Var11, s12Var2);
        s12 s12Var12 = s12.RENDERING_START;
        t12 t12Var12 = new t12("l.render", s12Var12, s12Var2);
        s12 s12Var13 = s12.RENDERING_WEBVIEW_CREATION_START;
        t12 t12Var13 = new t12("l.render.pre", s12Var12, s12Var13);
        s12 s12Var14 = s12.RENDERING_WEBVIEW_CREATION_END;
        t12 t12Var14 = new t12("l.render.wvc", s12Var13, s12Var14);
        s12 s12Var15 = s12.RENDERING_AD_COMPONENT_CREATION_END;
        t12 t12Var15 = new t12("l.render.acc", s12Var14, s12Var15);
        s12 s12Var16 = s12.RENDERING_CONFIGURE_WEBVIEW_START;
        s12 s12Var17 = s12.RENDERING_CONFIGURE_WEBVIEW_END;
        t12 t12Var16 = new t12("l.render.cfg-wv", s12Var16, s12Var17);
        s12 s12Var18 = s12.RENDERING_WEBVIEW_LOAD_HTML_START;
        s12 s12Var19 = s12.RENDERING_WEBVIEW_LOAD_HTML_END;
        f56732d = m94.m52741x(t12Var, t12Var2, t12Var3, t12Var4, t12Var5, t12Var6, t12Var7, t12Var8, t12Var9, t12Var10, t12Var11, t12Var12, t12Var13, t12Var14, t12Var15, t12Var16, new t12("l.render.wvlh", s12Var18, s12Var19), new t12("l.render.post", s12Var19, s12Var2), new t12("l.sodv", s12.SIGNAL_ON_DISK_VALIDATION_START, s12.SIGNAL_ON_DISK_VALIDATION_END), new t12("l.sodck", s12.SIGNAL_ON_DISK_CACHE_KEY_START, s12.SIGNAL_ON_DISK_CACHE_KEY_END), new t12("l.sodrar", s12.SIGNAL_ON_DISK_READ_AND_REMOVE_START, s12.SIGNAL_ON_DISK_READ_AND_REMOVE_END), new t12("l.soddc", s12.SIGNAL_ON_DISK_DECODE_START, s12.SIGNAL_ON_DISK_DECODE_END));
        t12 t12Var17 = new t12("l.al", s12Var, s12Var2);
        t12 t12Var18 = new t12("l.al2", s12Var3, s12Var2);
        t12 t12Var19 = new t12("l.dl", s12Var, s12Var3);
        t12 t12Var20 = new t12("l.rcc", s12Var3, s12Var5);
        t12 t12Var21 = new t12("l.cs", s12Var5, s12Var6);
        t12 t12Var22 = new t12("l.cts", s12Var6, s12Var7);
        t12 t12Var23 = new t12("l.gs", s12Var8, s12Var9);
        s12 s12Var20 = s12.GET_AD_DICTIONARY_SDKCORE_START;
        t12 t12Var24 = new t12("l.jse", s12Var9, s12Var20);
        s12 s12Var21 = s12.GET_AD_DICTIONARY_SDKCORE_END;
        t12 t12Var25 = new t12("l.gad-js", s12Var20, s12Var21);
        s12 s12Var22 = s12.HTTP_RESPONSE_READY;
        t12 t12Var26 = new t12("l.http", s12Var21, s12Var22);
        s12 s12Var23 = s12.SCAR_PRELOADER_READY;
        t12 t12Var27 = new t12("l.slas.pre", s12Var, s12Var23);
        s12 s12Var24 = s12.SCAR_PRELOADER_PROCESSING_DONE;
        t12 t12Var28 = new t12("l.slas.prel.p", s12Var23, s12Var24);
        s12 s12Var25 = s12.NORMALIZATION_AD_RESPONSE_START;
        t12 t12Var29 = new t12("l.jse-nml", s12Var22, s12Var25);
        t12 t12Var30 = new t12("l.jse-nml", s12Var24, s12Var25);
        s12 s12Var26 = s12.NORMALIZATION_AD_RESPONSE_END;
        t12 t12Var31 = new t12("l.nml-js", s12Var25, s12Var26);
        s12 s12Var27 = s12.BINDER_CALL_START;
        t12 t12Var32 = new t12("l.nml-gmsg", s12Var26, s12Var27);
        s12 s12Var28 = s12.SERVER_RESPONSE_PARSE_START;
        t12 t12Var33 = new t12("l.nml-gmsg.s2s", s12Var26, s12Var28);
        t12 t12Var34 = new t12("l.binder", s12Var27, s12Var28);
        t12 t12Var35 = new t12("l.sr", s12Var28, s12Var12);
        t12 t12Var36 = new t12("l.render", s12Var12, s12Var2);
        t12 t12Var37 = new t12("l.t2", s12.RENDERING_ADSTRING_TYPE2_FETCH_START, s12.RENDERING_ADSTRING_TYPE2_FETCH_END);
        s12 s12Var29 = s12.RENDERING_NATIVE_ADS_NATIVE_JS_WEBVIEW_START;
        s12 s12Var30 = s12.RENDERING_NATIVE_ADS_PREPROCESS_START;
        t12 t12Var38 = new t12("l.render.na.js", s12Var29, s12Var30);
        t12 t12Var39 = new t12("l.render.na.prep", s12Var30, s12.RENDERING_NATIVE_ADS_PREPROCESS_END);
        t12 t12Var40 = new t12("l.render.na.lna", s12.RENDERING_NATIVE_ASSETS_LOADING_START, s12.RENDERING_NATIVE_ASSETS_LOADING_END);
        t12 t12Var41 = new t12("l.render.wvc", s12Var13, s12Var14);
        t12 t12Var42 = new t12("l.render.acc", s12Var14, s12Var15);
        t12 t12Var43 = new t12("l.render.cfg-wv", s12Var16, s12Var17);
        t12 t12Var44 = new t12("l.render.pre", s12Var12, s12Var13);
        t12 t12Var45 = new t12("l.render.post", s12Var19, s12Var2);
        t12 t12Var46 = new t12("l.render.na.post", s12Var17, s12Var2);
        t12 t12Var47 = new t12("l.render.wvlh", s12Var18, s12Var19);
        t12 t12Var48 = new t12("l.na.b", s12.NATIVE_ASSETS_LOADING_BASIC_START, s12.NATIVE_ASSETS_LOADING_BASIC_END);
        t12 t12Var49 = new t12("l.na.im", s12.NATIVE_ASSETS_LOADING_IMAGE_START, s12.NATIVE_ASSETS_LOADING_IMAGE_END);
        t12 t12Var50 = new t12("l.na.imc", s12.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_START, s12.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_END);
        t12 t12Var51 = new t12("l.na.l", s12.NATIVE_ASSETS_LOADING_LOGO_START, s12.NATIVE_ASSETS_LOADING_LOGO_END);
        t12 t12Var52 = new t12("l.na.ic", s12.NATIVE_ASSETS_LOADING_ICON_START, s12.NATIVE_ASSETS_LOADING_ICON_END);
        t12 t12Var53 = new t12("l.na.a", s12.NATIVE_ASSETS_LOADING_ATTRIBUTION_START, s12.NATIVE_ASSETS_LOADING_ATTRIBUTION_END);
        s12 s12Var31 = s12.NATIVE_ASSETS_LOADING_VIDEO_START;
        s12 s12Var32 = s12.NATIVE_ASSETS_LOADING_VIDEO_END;
        f56733e = m94.m52741x(t12Var17, t12Var18, t12Var19, t12Var20, t12Var21, t12Var22, t12Var23, t12Var24, t12Var25, t12Var26, t12Var27, t12Var28, t12Var29, t12Var30, t12Var31, t12Var32, t12Var33, t12Var34, t12Var35, t12Var36, t12Var37, t12Var38, t12Var39, t12Var40, t12Var41, t12Var42, t12Var43, t12Var44, t12Var45, t12Var46, t12Var47, t12Var48, t12Var49, t12Var50, t12Var51, t12Var52, t12Var53, new t12("l.na.v", s12Var31, s12Var32), new t12("l.na.vc", s12.NATIVE_ASSETS_LOADING_VIDEO_COMPOSITION_START, s12Var32), new t12("l.na.m", s12.NATIVE_ASSETS_LOADING_MEDIA_START, s12.NATIVE_ASSETS_LOADING_MEDIA_END), new t12("l.na.c", s12.NATIVE_ASSETS_LOADING_CUSTOM_START, s12.NATIVE_ASSETS_LOADING_CUSTOM_END), new t12("l.na.o", s12.NATIVE_ASSETS_LOADING_OMID_START, s12.NATIVE_ASSETS_LOADING_OMID_END));
    }

    public t12(String str, s12 s12Var, s12 s12Var2) {
        this.f56734a = str;
        this.f56735b = s12Var;
        this.f56736c = s12Var2;
    }

    /* JADX INFO: renamed from: a */
    public final String m55938a() {
        return this.f56734a;
    }

    /* JADX INFO: renamed from: b */
    public final s12 m55939b() {
        return this.f56735b;
    }

    /* JADX INFO: renamed from: c */
    public final s12 m55940c() {
        return this.f56736c;
    }
}
