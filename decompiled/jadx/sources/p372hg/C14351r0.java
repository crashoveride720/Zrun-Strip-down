package p372hg;

import android.content.Intent;
import android.net.Uri;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Map;

/* JADX INFO: renamed from: hg.r0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C14351r0 {
    /* JADX INFO: renamed from: a */
    public static Intent m75116a(String str, String str2, Map map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS).authority("play.google.com").path("store/apps/details").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals("referrer")) {
                    builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", builderAppendQueryParameter.build());
        intent.setPackage("com.android.vending");
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public static Intent m75117b(String str, String str2, String str3, Map map) {
        Intent intent = new Intent("android.intent.action.VIEW", m75118c(str, str2, map));
        intent.setPackage("com.android.vending");
        intent.putExtra("overlay", true);
        intent.putExtra("callerId", str3);
        intent.putExtra("hsdp_caller_source", "hpoa");
        return intent;
    }

    /* JADX INFO: renamed from: c */
    public static Uri m75118c(String str, String str2, Map map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS).authority("play.google.com").path("d").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals("referrer")) {
                    builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        return builderAppendQueryParameter.build();
    }
}
