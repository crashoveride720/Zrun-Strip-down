package com.baidu.p055ar.content;

import android.content.Context;
import com.baidu.p055ar.C3043cu;
import com.baidu.p055ar.C3045cw;
import com.baidu.p055ar.C3046cx;
import com.baidu.p055ar.C3047cy;
import com.baidu.p055ar.C3048cz;
import com.baidu.p055ar.C3051da;
import com.baidu.p055ar.C3169gu;
import com.baidu.p055ar.InterfaceC3044cv;
import com.baidu.p055ar.callback.ICancellable;
import com.baidu.p055ar.ihttp.IProgressCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ContentCloud implements IContentPlatform {
    private Context mContext;

    /* JADX INFO: renamed from: oa */
    private ARResourceManager f14540oa;

    /* JADX INFO: renamed from: od */
    private C3046cx f14541od;

    public ContentCloud(Context context, String str, String str2) {
        this.mContext = context.getApplicationContext();
        C3046cx c3046cx = new C3046cx();
        this.f14541od = c3046cx;
        c3046cx.appId = str;
        c3046cx.f14559oc = str2;
        this.f14540oa = new ARResourceManager(this.mContext);
    }

    @Override // com.baidu.p055ar.content.IContentPlatform
    public ICancellable checkCaseUpdate(String str, InterfaceC3044cv interfaceC3044cv) {
        return C3169gu.m13901b(new C3048cz(this.mContext, this.f14541od), new String[]{str, null}).mo13900d(new C3045cw(this.f14540oa, interfaceC3044cv));
    }

    @Override // com.baidu.p055ar.content.IContentPlatform
    public ICancellable downloadCase(String str, IRequestCallback<IARCaseInfo> iRequestCallback, IProgressCallback iProgressCallback) {
        return C3169gu.m13901b(new C3048cz(this.mContext, this.f14541od), new String[]{str, null}).mo13900d(new C3047cy(this.f14540oa, iProgressCallback)).mo13900d(new C3043cu(iRequestCallback));
    }

    public String getCasePath(String str) {
        return this.f14540oa.getCaseDirPath(str);
    }

    public ARResourceManager getResManager() {
        return this.f14540oa;
    }

    @Override // com.baidu.p055ar.content.IContentPlatform
    public ICancellable queryRecommendCases(String str, IRequestCallback<List<IARCaseInfo>> iRequestCallback) {
        return C3169gu.m13901b(new C3051da(this.mContext), str).mo13900d(new C3043cu(iRequestCallback));
    }

    public void release() {
        this.mContext = null;
        this.f14540oa = null;
        this.f14541od = null;
    }

    public ContentCloud(Context context, ARResourceManager aRResourceManager) {
        this.mContext = context.getApplicationContext();
        if (aRResourceManager == null) {
            this.f14540oa = new ARResourceManager(this.mContext);
        } else {
            this.f14540oa = aRResourceManager;
        }
    }

    public ContentCloud(Context context) {
        this(context, null);
    }

    @Override // com.baidu.p055ar.content.IContentPlatform
    public ICancellable downloadCase(String str, String str2, IRequestCallback<IARCaseInfo> iRequestCallback, IProgressCallback iProgressCallback) {
        return C3169gu.m13901b(new C3048cz(this.mContext, this.f14541od), new String[]{str, str2}).mo13900d(new C3047cy(this.f14540oa, iProgressCallback)).mo13900d(new C3043cu(iRequestCallback));
    }
}
