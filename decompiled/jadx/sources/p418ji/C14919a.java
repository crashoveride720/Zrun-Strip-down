package p418ji;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import p549p2.C17381a;

/* JADX INFO: renamed from: ji.a */
/* JADX INFO: loaded from: classes2.dex */
public class C14919a {

    /* JADX INFO: renamed from: d */
    public static final String f81113d = "a";

    /* JADX INFO: renamed from: a */
    public C17381a f81114a;

    /* JADX INFO: renamed from: b */
    public Intent f81115b;

    /* JADX INFO: renamed from: c */
    public String f81116c;

    /* JADX INFO: renamed from: e */
    public static C14919a m77375e(Context context) {
        C14919a c14919a = new C14919a();
        c14919a.f81114a = C17381a.m84982b(context.getApplicationContext());
        return c14919a;
    }

    /* JADX INFO: renamed from: a */
    public C14919a m77376a(String str) {
        this.f81116c = str;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m77377b() {
        String str;
        m77378c();
        Intent intent = this.f81115b;
        if (intent == null || (str = this.f81116c) == null) {
            return;
        }
        intent.setAction(str);
        C17381a c17381a = this.f81114a;
        if (c17381a != null) {
            c17381a.m84985d(this.f81115b);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m77378c() {
        if (this.f81115b == null) {
            Log.d(f81113d, "intent is not created");
        }
        if (this.f81115b == null) {
            if (!TextUtils.isEmpty(this.f81116c)) {
                this.f81115b = new Intent(this.f81116c);
            }
            Log.d(f81113d, "intent created with action");
        }
    }

    /* JADX INFO: renamed from: d */
    public C14919a m77379d(Bundle bundle) {
        m77378c();
        Intent intent = this.f81115b;
        if (intent == null) {
            Log.e(f81113d, "intent create failed");
            return this;
        }
        intent.putExtras(bundle);
        return this;
    }
}
