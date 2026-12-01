package com.baidu.p055ar.filter;

import com.efs.sdk.base.core.util.NetworkUtil;

/* JADX INFO: loaded from: classes.dex */
public enum FilterNode {
    lutFilter("globalLutFilter"),
    skinFilter("globalSkinFilter"),
    faceFilter("globalFaceFilter"),
    makeupFilter("globalBeautyMakeupFilter"),
    tuneColorFilter("globalTuneColorFilter"),
    highlightFilter("globalHighlightMeshFilter"),
    advanceBeautyFilter("globalAdvanceBeautyFilter"),
    unknown(NetworkUtil.NETWORK_CLASS_UNKNOWN);

    private String mNodeName;

    FilterNode(String str) {
        this.mNodeName = str;
    }

    public String getNodeName() {
        return this.mNodeName;
    }
}
