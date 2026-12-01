package ie;

import android.net.Uri;
import com.google.android.gms.internal.ads.y50;
import java.util.Map;

/* JADX INFO: renamed from: ie.c */
/* JADX INFO: loaded from: classes3.dex */
public class C14615c {

    /* JADX INFO: renamed from: a */
    public final String f80050a = (String) y50.f60097a.m53280e();

    /* JADX INFO: renamed from: a */
    public String m76128a(Map<String, String> map) {
        Uri.Builder builderBuildUpon = Uri.parse(this.f80050a).buildUpon();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        return builderBuildUpon.build().toString();
    }
}
