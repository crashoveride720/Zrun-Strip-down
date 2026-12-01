package com.baidu.location.p070b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.text.TextUtils;
import com.baidu.location.p075e.AbstractC3744f;
import com.baidu.location.p075e.C3738b;
import com.baidu.location.p075e.C3742d;
import com.iflytek.sparkchain.utils.DataUtil;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.location.b.y */
/* JADX INFO: loaded from: classes2.dex */
public class C3672y {

    /* JADX INFO: renamed from: a */
    private b f17350a;

    /* JADX INFO: renamed from: b */
    private long f17351b = 0;

    /* JADX INFO: renamed from: c */
    private long f17352c = 0;

    /* JADX INFO: renamed from: com.baidu.location.b.y$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static C3672y f17353a = new C3672y();
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: a */
    public void m16087a(GnssNavigationMessage gnssNavigationMessage, long j10) {
        C3667t.m16040a().m16042a(gnssNavigationMessage, j10);
        this.f17351b = System.currentTimeMillis();
        this.f17352c = j10;
    }

    /* JADX INFO: renamed from: b */
    public void m16088b() {
        ArrayList<String> arrayListM16043b;
        if (this.f17351b == 0 || Math.abs(System.currentTimeMillis() - this.f17351b) >= 20000) {
            return;
        }
        if (this.f17350a == null) {
            this.f17350a = new b();
        }
        b bVar = this.f17350a;
        if (bVar == null || bVar.m16091b() || (arrayListM16043b = C3667t.m16040a().m16043b()) == null || arrayListM16043b.size() <= 0) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<String> it = arrayListM16043b.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            stringBuffer.append(it.next());
            i10++;
            if (i10 != arrayListM16043b.size()) {
                stringBuffer.append(";");
            }
        }
        this.f17350a.m16090a(stringBuffer.toString(), this.f17352c);
    }

    /* JADX INFO: renamed from: a */
    public static C3672y m16086a() {
        return a.f17353a;
    }

    /* JADX INFO: renamed from: com.baidu.location.b.y$b */
    public class b extends AbstractC3744f {

        /* JADX INFO: renamed from: d */
        private boolean f17357d = false;

        /* JADX INFO: renamed from: e */
        private String f17358e = null;

        /* JADX INFO: renamed from: a */
        public boolean f17354a = false;

        /* JADX INFO: renamed from: b */
        public long f17355b = 0;

        public b() {
            this.f17767el = new HashMap();
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15754a() {
            String strM16438c = C3738b.m16430a().m16438c();
            if (strM16438c != null) {
                strM16438c = strM16438c + "&gnsst=" + this.f17355b;
            }
            String strM15949a = C3661n.m15948a().m15949a(strM16438c);
            String strReplaceAll = !TextUtils.isEmpty(strM15949a) ? strM15949a.trim().replaceAll("\r|\n", "") : "null";
            String strM15949a2 = C3661n.m15948a().m15949a(this.f17358e);
            String strReplaceAll2 = TextUtils.isEmpty(strM15949a2) ? "null" : strM15949a2.trim().replaceAll("\r|\n", "");
            try {
                this.f17767el.put("info", URLEncoder.encode(strReplaceAll, DataUtil.UTF8));
                this.f17767el.put("enl", URLEncoder.encode(strReplaceAll2, DataUtil.UTF8));
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m16091b() {
            return this.f17357d;
        }

        /* JADX INFO: renamed from: a */
        public void m16090a(String str, long j10) {
            if (this.f17357d) {
                return;
            }
            this.f17357d = true;
            this.f17358e = str;
            this.f17355b = j10;
            ExecutorService executorServiceM16083c = C3671x.m16081a().m16083c();
            if (executorServiceM16083c != null) {
                m16458a(executorServiceM16083c, C3742d.f17742n);
            } else {
                m16460b(C3742d.f17742n);
            }
        }

        @Override // com.baidu.location.p075e.AbstractC3744f
        /* JADX INFO: renamed from: a */
        public void mo15756a(boolean z10) {
            if (z10 && this.f17765ej != null) {
                try {
                    new JSONObject(this.f17765ej);
                    this.f17354a = true;
                } catch (Throwable unused) {
                }
            }
            Map<String, Object> map = this.f17767el;
            if (map != null) {
                map.clear();
            }
            this.f17357d = false;
        }
    }
}
