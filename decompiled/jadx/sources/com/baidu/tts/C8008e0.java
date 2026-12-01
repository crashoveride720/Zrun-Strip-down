package com.baidu.tts;

import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.tts.e0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8008e0 extends C8107t4 {

    /* JADX INFO: renamed from: z */
    public static Set<String> f38728z;

    /* JADX INFO: renamed from: g */
    public String f38729g;

    /* JADX INFO: renamed from: k */
    public String f38733k;

    /* JADX INFO: renamed from: l */
    public String f38734l;

    /* JADX INFO: renamed from: m */
    public String f38735m;

    /* JADX INFO: renamed from: o */
    public String f38737o;

    /* JADX INFO: renamed from: s */
    public String f38741s;

    /* JADX INFO: renamed from: t */
    public String f38742t;

    /* JADX INFO: renamed from: u */
    public String f38743u;

    /* JADX INFO: renamed from: v */
    public String f38744v;

    /* JADX INFO: renamed from: w */
    public String f38745w;

    /* JADX INFO: renamed from: x */
    public String f38746x;

    /* JADX INFO: renamed from: y */
    public String f38747y;

    /* JADX INFO: renamed from: h */
    public EnumC8058l2 f38730h = EnumC8058l2.f38994b;

    /* JADX INFO: renamed from: i */
    public EnumC8064m2 f38731i = EnumC8064m2.OPUS_16K;

    /* JADX INFO: renamed from: j */
    public String f38732j = "0";

    /* JADX INFO: renamed from: n */
    public int f38736n = EnumC8117v2.DEFAULT.m43046a();

    /* JADX INFO: renamed from: p */
    public int f38738p = -1;

    /* JADX INFO: renamed from: q */
    public String f38739q = SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS;

    /* JADX INFO: renamed from: r */
    public String f38740r = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;

    static {
        HashSet hashSet = new HashSet();
        f38728z = hashSet;
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        hashSet.add(RouteGuideParams.RGKey.AssistInfo.Speed);
    }

    /* JADX INFO: renamed from: b */
    public String m42890b() {
        return this.f38737o;
    }

    /* JADX INFO: renamed from: c */
    public int m42891c() {
        return this.f38738p;
    }

    /* JADX INFO: renamed from: d */
    public String m42892d() {
        return this.f38740r;
    }

    /* JADX INFO: renamed from: e */
    public String m42893e() {
        return this.f38741s;
    }
}
