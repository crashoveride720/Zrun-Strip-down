package com.baidu.mshield.p114x6.p118e;

import android.content.Context;
import com.baidu.mshield.p088b.p089a.C4129d;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.p114x6.p119f.C4224g;
import com.baidu.mshield.p114x6.p119f.C4229l;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x6.e.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4212c {

    /* JADX INFO: renamed from: a */
    public Context f20880a;

    /* JADX INFO: renamed from: b */
    public C4216g f20881b;

    /* JADX INFO: renamed from: c */
    public C4204b f20882c;

    /* JADX INFO: renamed from: d */
    public int f20883d;

    public C4212c(Context context, int i10) {
        this.f20880a = context;
        this.f20883d = i10;
        this.f20881b = new C4216g(context, i10);
        this.f20882c = new C4204b(this.f20880a);
    }

    /* JADX INFO: renamed from: a */
    public final long m18581a() {
        long j10 = 300000;
        try {
            int i10 = C4217h.f20897d;
            if (i10 == 0 || i10 == 1 || i10 == 2) {
                j10 = 5000;
            } else if ((i10 < 3 || i10 >= 10) && i10 >= 10) {
                j10 = -1;
            }
            C4217h.f20897d = i10 + 1;
            return j10;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return j10;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18582b() {
        JSONObject jSONObjectM18635a;
        try {
            C4134a.m17965a("report static alive for start");
            JSONObject jSONObjectM18593a = this.f20881b.m18593a();
            if (jSONObjectM18593a != null) {
                jSONObjectM18635a = C4223f.m18635a(this.f20880a, jSONObjectM18593a, C4224g.f20912c, true);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("11111", "-1");
                jSONObjectM18635a = C4223f.m18635a(this.f20880a, jSONObject, C4224g.f20912c, true);
            }
            C4134a.m17965a("sendJson:" + jSONObjectM18635a);
            if (!C4129d.m17946b(this.f20880a)) {
                C4217h.f20896c = false;
                C4217h.f20896c = false;
                return;
            }
            int iM18666a = C4229l.m18666a(this.f20880a, jSONObjectM18635a.toString());
            C4134a.m17968c("result: " + iM18666a);
            if (iM18666a == 0) {
                this.f20882c.m18517s(C4223f.m18644c());
                this.f20882c.m18465b(true);
                this.f20882c.m18479e(false);
            } else {
                long jM18581a = m18581a();
                if (C4129d.m17946b(this.f20880a) && jM18581a > 0) {
                    C4215f.m18589b(this.f20880a).m18590a(jM18581a);
                }
            }
        } catch (Throwable th2) {
            try {
                C4223f.m18642b(th2);
            } finally {
                C4217h.f20896c = false;
            }
        }
    }
}
