package sd;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: sd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C18459b extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map f94156a;

    public C18459b(C18458a c18458a, Map map) {
        this.f94156a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map map = this.f94156a;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        C18461d.m89614a(builderBuildUpon.build().toString());
    }
}
