package com.baidu.p055ar.content;

import com.baidu.p055ar.InterfaceC3044cv;
import com.baidu.p055ar.callback.ICancellable;
import com.baidu.p055ar.ihttp.IProgressCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IContentPlatform {
    ICancellable checkCaseUpdate(String str, InterfaceC3044cv interfaceC3044cv);

    ICancellable downloadCase(String str, IRequestCallback<IARCaseInfo> iRequestCallback, IProgressCallback iProgressCallback);

    ICancellable downloadCase(String str, String str2, IRequestCallback<IARCaseInfo> iRequestCallback, IProgressCallback iProgressCallback);

    ICancellable queryRecommendCases(String str, IRequestCallback<List<IARCaseInfo>> iRequestCallback);
}
