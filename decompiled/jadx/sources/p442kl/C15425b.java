package p442kl;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: renamed from: kl.b */
/* JADX INFO: loaded from: classes5.dex */
public class C15425b {

    /* JADX INFO: renamed from: a */
    @SerializedName("Code")
    private Integer f83234a;

    /* JADX INFO: renamed from: b */
    @SerializedName("ret")
    private int f83235b;

    /* JADX INFO: renamed from: c */
    @SerializedName("Success")
    private Boolean f83236c;

    /* JADX INFO: renamed from: d */
    @SerializedName("Message")
    private String f83237d;

    /* JADX INFO: renamed from: e */
    @SerializedName("msg")
    private String f83238e;

    /* JADX INFO: renamed from: f */
    @SerializedName("Data")
    private C15424a f83239f;

    /* JADX INFO: renamed from: g */
    @SerializedName("Data62")
    private Object f83240g;

    /* JADX INFO: renamed from: h */
    @SerializedName("DeviceId")
    private String f83241h;

    /* JADX INFO: renamed from: a */
    public C15424a m79828a() {
        return this.f83239f;
    }

    public String toString() {
        return "QRResponse{code=" + this.f83234a + ", ret=" + this.f83235b + ", success=" + this.f83236c + ", message='" + this.f83237d + "', msg='" + this.f83238e + "', data=" + this.f83239f + ", data62=" + this.f83240g + ", deviceId='" + this.f83241h + "'}";
    }
}
