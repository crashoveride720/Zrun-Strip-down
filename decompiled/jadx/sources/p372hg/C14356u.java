package p372hg;

import android.os.IBinder;
import com.baidu.p057b.C3582i;
import java.util.Map;
import p614rp.C18248r0;

/* JADX INFO: renamed from: hg.u */
/* JADX INFO: loaded from: classes4.dex */
public final class C14356u extends AbstractC14318b.a {

    /* JADX INFO: renamed from: a */
    public String f79031a;

    /* JADX INFO: renamed from: b */
    public String f79032b;

    /* JADX INFO: renamed from: c */
    public Map f79033c;

    /* JADX INFO: renamed from: d */
    public IBinder f79034d;

    @Override // p372hg.AbstractC14318b.a
    /* JADX INFO: renamed from: a */
    public final AbstractC14318b mo75087a() {
        String str;
        Map map;
        String str2 = this.f79031a;
        if (str2 != null && (str = this.f79032b) != null && (map = this.f79033c) != null) {
            return new C14337k0(str2, str, map, this.f79034d, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f79031a == null) {
            sb2.append(" targetAppPackageName");
        }
        if (this.f79032b == null) {
            sb2.append(" referrer");
        }
        if (this.f79033c == null) {
            sb2.append(" extraQueryParams");
        }
        C18248r0.m88772a("Missing required properties:".concat(sb2.toString()));
        return null;
    }

    @Override // p372hg.AbstractC14318b.a
    /* JADX INFO: renamed from: b */
    public final AbstractC14318b.a mo75088b(Map<String, String> map) {
        if (map != null) {
            this.f79033c = map;
            return this;
        }
        C3582i.m15514a("Null extraQueryParams");
        return null;
    }

    @Override // p372hg.AbstractC14318b.a
    /* JADX INFO: renamed from: c */
    public final AbstractC14318b.a mo75089c(String str) {
        if (str != null) {
            this.f79032b = str;
            return this;
        }
        C3582i.m15514a("Null referrer");
        return null;
    }

    @Override // p372hg.AbstractC14318b.a
    /* JADX INFO: renamed from: d */
    public final AbstractC14318b.a mo75090d(String str) {
        if (str != null) {
            this.f79031a = str;
            return this;
        }
        C3582i.m15514a("Null targetAppPackageName");
        return null;
    }

    @Override // p372hg.AbstractC14318b.a
    /* JADX INFO: renamed from: e */
    public final AbstractC14318b.a mo75091e(IBinder iBinder) {
        this.f79034d = iBinder;
        return this;
    }
}
