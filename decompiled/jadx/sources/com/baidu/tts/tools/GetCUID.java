package com.baidu.tts.tools;

import android.content.Context;
import com.baidu.android.common.util.CommonParam;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;

/* JADX INFO: loaded from: classes3.dex */
public class GetCUID {
    public static String getCUID(Context context) {
        String cuid = CommonParam.getCUID(context);
        LoggerProxy.m42870d("Device", "cuid=" + cuid);
        return cuid;
    }
}
