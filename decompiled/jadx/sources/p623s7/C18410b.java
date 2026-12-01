package p623s7;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: s7.b */
/* JADX INFO: loaded from: classes.dex */
public class C18410b implements InterfaceC18414f {
    @Override // p623s7.InterfaceC18414f
    /* JADX INFO: renamed from: a */
    public InterfaceC18412d mo89348a(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new C18409a(httpURLConnection);
    }
}
