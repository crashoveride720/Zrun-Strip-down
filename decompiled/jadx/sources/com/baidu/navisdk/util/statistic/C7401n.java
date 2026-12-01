package com.baidu.navisdk.util.statistic;

import android.content.Context;
import android.os.Bundle;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4765m;
import com.baidu.navisdk.jni.nativeif.JNIStatisticsControl;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.text.DecimalFormat;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.n */
/* JADX INFO: loaded from: classes3.dex */
public class C7401n implements C4751a.a {

    /* JADX INFO: renamed from: c */
    private static final String f35465c = "com.baidu.navisdk.util.statistic.n";

    /* JADX INFO: renamed from: d */
    private static C7401n f35466d;

    /* JADX INFO: renamed from: a */
    private StringBuffer f35467a;

    /* JADX INFO: renamed from: b */
    private String f35468b;

    private C7401n() {
        this.f35467a = null;
        this.f35467a = new StringBuffer();
        C4751a.m21395a().m21400a(this, C4765m.class, new Class[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static String m39008c(String str) {
        if (str == null) {
            return null;
        }
        if (!str.startsWith(BNWebViewClient.URL_HTTP_PREFIX) || str.length() <= 7) {
            return (!str.startsWith(BNWebViewClient.URL_HTTPS_PREFIX) || str.length() <= 8) ? str : str.substring(8);
        }
        return str.substring(7);
    }

    /* JADX INFO: renamed from: d */
    public static C7401n m39009d() {
        if (f35466d == null) {
            f35466d = new C7401n();
        }
        return f35466d;
    }

    /* JADX INFO: renamed from: a */
    public void m39011a(Context context) {
        if (context == null) {
            return;
        }
        C7269i0.m38129a(context).m38144b("navi.end.flag.key", false);
        String strM39010a = m39010a();
        StringBuffer stringBuffer = this.f35467a;
        String string = stringBuffer != null ? stringBuffer.toString() : "";
        StringBuilder sb2 = new StringBuilder();
        String str = f35465c;
        sb2.append(str);
        sb2.append("_endStat engine:");
        LogUtil.m37974e(sb2.toString(), strM39010a);
        LogUtil.m37974e(str + "_endStat http:", string);
        this.f35468b = strM39010a + "||" + string;
        ProNaviStatItem.m38884L().m38906c(this.f35468b);
        m39013b();
        m39015c();
    }

    /* JADX INFO: renamed from: b */
    public void m39014b(Context context) {
        if (context == null && (context = C4665a.m20958c().m20959a()) == null) {
            return;
        }
        boolean zM38137a = C7269i0.m38129a(context).m38137a("navi.end.flag.key", false);
        if (C7255b0.m38006t()) {
            ProNaviStatItem.m38884L().m38907d(zM38137a ? 1 : 0);
        }
        C7269i0.m38129a(context).m38144b("navi.end.flag.key", true);
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        if (obj instanceof C4765m) {
            C4765m c4765m = (C4765m) obj;
            a aVar = new a();
            aVar.m39018a(c4765m.f22445b, c4765m.f22446c, c4765m.f22448e);
            aVar.m39017a(c4765m.f22447d);
            aVar.m39016a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.n$a */
    public static class a {

        /* JADX INFO: renamed from: e */
        private static DecimalFormat f35469e;

        /* JADX INFO: renamed from: a */
        private long f35470a = 0;

        /* JADX INFO: renamed from: b */
        private float f35471b = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: c */
        private float f35472c = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: d */
        private String f35473d = null;

        public a() {
            if (f35469e == null) {
                f35469e = new DecimalFormat(".0");
            }
        }

        /* JADX INFO: renamed from: a */
        public void m39018a(long j10, long j11, String str) {
            this.f35473d = C7401n.m39008c(str);
            this.f35470a = j10;
            this.f35471b = (j11 >> 9) / 2.0f;
        }

        public String toString() {
            if (f35469e == null) {
                f35469e = new DecimalFormat(".0");
            }
            StringBuffer stringBuffer = new StringBuffer("c;");
            stringBuffer.append(this.f35470a + ";");
            stringBuffer.append(f35469e.format((double) (this.f35471b + this.f35472c)) + ";");
            if (this.f35473d == null) {
                this.f35473d = "";
            }
            stringBuffer.append(this.f35473d);
            return stringBuffer.toString();
        }

        /* JADX INFO: renamed from: a */
        public void m39017a(long j10) {
            this.f35472c = (j10 >> 9) / 2.0f;
        }

        /* JADX INFO: renamed from: a */
        public void m39016a() {
            C7401n.m39009d().m39012a(toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m39015c() {
        f35466d = null;
        this.f35467a = null;
    }

    /* JADX INFO: renamed from: b */
    public void m39013b() {
        JNIStatisticsControl.sInstance.clearOldNetWorkDataRecord();
    }

    /* JADX INFO: renamed from: a */
    private String m39006a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = bundle.getInt("count.sum");
        for (int i11 = 0; i11 < i10; i11++) {
            Bundle bundle2 = bundle.getBundle(i11 + "");
            if (bundle2 != null) {
                stringBuffer.append("e;");
                stringBuffer.append(bundle2.getLong("tick.count"));
                stringBuffer.append(";");
                stringBuffer.append(bundle2.getDouble("data.size"));
                stringBuffer.append(";");
                stringBuffer.append(m39008c(bundle2.getString("pstdomain.name")));
                if (i11 + 1 < i10) {
                    stringBuffer.append("||");
                }
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public String m39010a() {
        Bundle bundle = new Bundle();
        JNIStatisticsControl.sInstance.getAllNetWorkDataSize(bundle);
        return m39006a(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m39012a(String str) {
        if (str == null) {
            return;
        }
        if (this.f35467a == null) {
            this.f35467a = new StringBuffer();
        }
        if (!this.f35467a.toString().equals("")) {
            this.f35467a.append("||");
        }
        this.f35467a.append(str);
    }
}
