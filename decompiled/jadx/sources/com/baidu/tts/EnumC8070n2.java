package com.baidu.tts;

import com.baidu.tts.client.SpeechSynthesizer;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: renamed from: com.baidu.tts.n2 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8070n2 {
    GB18030("gb18030", "0"),
    BIG5("big5", "1"),
    UTF8(DataUtil.UTF8, SpeechSynthesizer.REQUEST_HTTP_DNS_ON),
    GBK("gbk", "4"),
    UNICODE(DataUtil.UNICODE, "5");


    /* JADX INFO: renamed from: a */
    public final String f39036a;

    /* JADX INFO: renamed from: b */
    public final String f39037b;

    EnumC8070n2(String str, String str2) {
        this.f39036a = str;
        this.f39037b = str2;
    }
}
