package p442kl;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: renamed from: kl.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15424a {

    /* JADX INFO: renamed from: a */
    @SerializedName("appId")
    private String f83229a;

    /* JADX INFO: renamed from: b */
    @SerializedName("QrBase64")
    private String f83230b;

    /* JADX INFO: renamed from: c */
    @SerializedName("Uuid")
    private String f83231c;

    /* JADX INFO: renamed from: d */
    @SerializedName("QrUrl")
    private String f83232d;

    /* JADX INFO: renamed from: e */
    @SerializedName("ExpiredTime")
    private String f83233e;

    /* JADX INFO: renamed from: a */
    public String m79825a() {
        return this.f83232d;
    }

    /* JADX INFO: renamed from: b */
    public void m79826b(String str) {
        this.f83230b = str;
    }

    /* JADX INFO: renamed from: c */
    public void m79827c(String str) {
        this.f83232d = str;
    }

    public String toString() {
        return "QRData{appId='" + this.f83229a + "', qrBase64='" + this.f83230b + "', uuid='" + this.f83231c + "', qrUrl='" + this.f83232d + "', expiredTime='" + this.f83233e + "'}";
    }
}
