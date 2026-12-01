package p781zd;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.WebSettings;
import com.google.android.gms.common.C8660h;
import se.C18465d;
import se.C18480s;

/* JADX INFO: renamed from: zd.g1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21159g1 {

    /* JADX INFO: renamed from: b */
    public static C21159g1 f102812b;

    /* JADX INFO: renamed from: a */
    public String f102813a;

    /* JADX INFO: renamed from: a */
    public static C21159g1 m98870a() {
        if (f102812b == null) {
            f102812b = new C21159g1();
        }
        return f102812b;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX INFO: renamed from: b */
    public final void m98871b(Context context) {
        SharedPreferences.Editor editorPutString;
        C21183m1.m98902k("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        if (!defaultUserAgent.equals(this.f102813a)) {
            Context contextM45673c = C8660h.m45673c(context);
            if (C18465d.m89626a()) {
                editorPutString = context.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(context));
                if (contextM45673c == null) {
                    editorPutString.apply();
                } else {
                    C18480s.m89666a(context, editorPutString, "admob_user_agent");
                }
            } else if (contextM45673c == null) {
                contextM45673c = null;
                editorPutString = context.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(context));
                if (contextM45673c == null) {
                    editorPutString.apply();
                } else {
                    C18480s.m89666a(context, editorPutString, "admob_user_agent");
                }
            }
            this.f102813a = defaultUserAgent;
        }
        C21183m1.m98902k("User agent is updated.");
    }
}
