package com.baidu.platform.comapi.cache.p175sp;

/* JADX INFO: loaded from: classes3.dex */
public class SpStorageConfig {

    /* JADX INFO: renamed from: a */
    private String f36687a;

    /* JADX INFO: renamed from: b */
    private boolean f36688b;

    private SpStorageConfig(String str, boolean z10) {
        this.f36687a = str;
        this.f36688b = z10;
    }

    public String getStorageName() {
        return this.f36687a;
    }

    public boolean isCacheModel() {
        return this.f36688b;
    }

    private SpStorageConfig() {
    }

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f36689a;

        /* JADX INFO: renamed from: b */
        private boolean f36690b;

        public Builder(SpStorageConfig spStorageConfig) {
            if (spStorageConfig != null) {
                this.f36689a = spStorageConfig.f36687a;
                this.f36690b = spStorageConfig.f36688b;
            }
        }

        public SpStorageConfig build() {
            return new SpStorageConfig(this.f36689a, this.f36690b);
        }

        public Builder setCacheModel(boolean z10) {
            this.f36690b = z10;
            return this;
        }

        public Builder setStorageName(String str) {
            this.f36689a = str;
            return this;
        }

        public Builder() {
            this(null);
        }
    }
}
