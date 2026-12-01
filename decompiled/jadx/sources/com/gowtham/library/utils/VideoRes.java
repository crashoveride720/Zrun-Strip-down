package com.gowtham.library.utils;

import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.camera.CameraManager;

/* JADX INFO: loaded from: classes4.dex */
public enum VideoRes {
    LOWER_SD("<360p", -1),
    SD_360("360p", 360),
    SD("480p", 480),
    HD("720p", CameraManager.DEFAULTHEIGHT),
    FULL_HD("1080p", ScreenUtil.DEFAULT_WIDTH);

    private final String displayName;
    private final int res;

    VideoRes(String str, int i10) {
        this.displayName = str;
        this.res = i10;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final int getRes() {
        return this.res;
    }
}
