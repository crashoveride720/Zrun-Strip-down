package com.baidu.mapapi;

/* JADX INFO: loaded from: classes2.dex */
public class CommonInfo {

    /* JADX INFO: renamed from: a */
    private String f17909a;

    /* JADX INFO: renamed from: b */
    private String f17910b;

    /* JADX INFO: renamed from: c */
    private String f17911c;

    /* JADX INFO: renamed from: d */
    private String f17912d;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private String f17913a = "";

        /* JADX INFO: renamed from: b */
        private String f17914b = "";

        /* JADX INFO: renamed from: c */
        private String f17915c = "";

        /* JADX INFO: renamed from: d */
        private String f17916d = "";

        public Builder androidId(String str) {
            this.f17914b = str;
            return this;
        }

        public CommonInfo build() {
            return new CommonInfo(this.f17914b, this.f17913a, this.f17915c, this.f17916d);
        }

        public Builder channel(String str) {
            this.f17915c = str;
            return this;
        }

        public Builder oaid(String str) {
            this.f17913a = str;
            return this;
        }

        public Builder shareDeviceId(String str) {
            this.f17916d = str;
            return this;
        }
    }

    private CommonInfo(String str, String str2, String str3, String str4) {
        this.f17910b = str;
        this.f17909a = str2;
        this.f17911c = str3;
        this.f17912d = str4;
    }

    public String getAndroidID() {
        return this.f17910b;
    }

    public String getChannel() {
        return this.f17911c;
    }

    public String getOAID() {
        return this.f17909a;
    }

    public String getShareDeviceId() {
        return this.f17912d;
    }

    public void updateShareDeviceId(String str) {
        this.f17912d = str;
    }
}
