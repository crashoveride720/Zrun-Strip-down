package p623s7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p676v7.C19220e;

/* JADX INFO: renamed from: s7.a */
/* JADX INFO: loaded from: classes.dex */
public class C18409a implements InterfaceC18412d {

    /* JADX INFO: renamed from: a */
    public final HttpURLConnection f93948a;

    public C18409a(HttpURLConnection httpURLConnection) {
        this.f93948a = httpURLConnection;
    }

    @Override // p623s7.InterfaceC18412d
    /* JADX INFO: renamed from: N */
    public String mo89345N() {
        return this.f93948a.getContentType();
    }

    @Override // p623s7.InterfaceC18412d
    /* JADX INFO: renamed from: S */
    public InputStream mo89346S() throws IOException {
        return this.f93948a.getInputStream();
    }

    /* JADX INFO: renamed from: c */
    public final String m89347c(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th2;
            }
        }
        bufferedReader.close();
        return sb2.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f93948a.disconnect();
    }

    @Override // p623s7.InterfaceC18412d
    public String error() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f93948a.getURL() + ". Failed with " + this.f93948a.getResponseCode() + "\n" + m89347c(this.f93948a);
        } catch (IOException e10) {
            C19220e.m92799d("get error failed ", e10);
            return e10.getMessage();
        }
    }

    @Override // p623s7.InterfaceC18412d
    public boolean isSuccessful() {
        try {
            return this.f93948a.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }
}
