package com.baidu.mapapi.tts;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class WNTTsInitConfig {
    public String appKey;
    public String authsn;
    public Context context;
    public String secretKey;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private Context f19703a;

        /* JADX INFO: renamed from: b */
        private String f19704b;

        /* JADX INFO: renamed from: c */
        private String f19705c;

        /* JADX INFO: renamed from: d */
        private String f19706d;

        public Builder appKey(String str) {
            this.f19704b = str;
            return this;
        }

        public Builder authSn(String str) {
            this.f19706d = str;
            return this;
        }

        public WNTTsInitConfig build() {
            return new WNTTsInitConfig(this.f19703a, this.f19704b, this.f19705c, this.f19706d);
        }

        public Builder context(Context context) {
            this.f19703a = context;
            return this;
        }

        public Builder secretKey(String str) {
            this.f19705c = str;
            return this;
        }
    }

    private WNTTsInitConfig(Context context, String str, String str2, String str3) {
        this.context = context;
        this.appKey = str;
        this.secretKey = str2;
        this.authsn = str3;
    }
}
