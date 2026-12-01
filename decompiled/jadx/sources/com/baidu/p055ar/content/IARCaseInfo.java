package com.baidu.p055ar.content;

import com.baidu.p055ar.bean.ARCaseBundleInfo;
import com.baidu.p055ar.bean.FunctionType;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface IARCaseInfo {
    String getARKey();

    int getARType();

    String getAcId();

    String getArCasePath();

    ARCaseBundleInfo getCaseBundleInfo();

    Map<FunctionType, Boolean> getFeatures();

    String[] getMultiResourceUrl();

    String getRedirectUrl();

    String getResourceUrl();

    String getThumbnailUrl();

    String getVersionCode();

    String getZipMd5();

    boolean isHardwareSatisfied();

    boolean isRefused();

    boolean isShowAudioDialog();
}
