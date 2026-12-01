package com.android.mltcode.paycertification.entitys;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class BodyQuerySn {
    public String channle;
    public String mac;
    public String type;

    public BodyQuerySn(String str, String str2, String str3) {
        this.mac = str;
        this.channle = str2;
        this.type = str3;
    }

    public BodyQuerySn(String str, String str2) {
        this(str, str2, "3");
    }
}
