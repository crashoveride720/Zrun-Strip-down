package com.gowtham.library.utils;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.baidu.p057b.C3582i;
import com.google.gson.Gson;
import com.gowtham.library.p252ui.ActVideoTrimmer;
import p317f.AbstractC13451b;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public class TrimVideo {
    public static final String ENABLE_COMPRESSION = "is_compression_enabled";
    public static final String TRIMMED_VIDEO_PATH = "trimmed_video_path";
    public static final String TRIM_VIDEO_OPTION = "trim_video_option";
    public static final String TRIM_VIDEO_URI = "trim_video_uri";

    public static ActivityBuilder activity(String str) {
        return new ActivityBuilder(str);
    }

    public static String getTrimmedVideoPath(Intent intent) {
        return intent.getStringExtra(TRIMMED_VIDEO_PATH);
    }

    public static final class ActivityBuilder {
        private final TrimVideoOptions options;
        private final String videoUri;

        public ActivityBuilder(String str) {
            this.videoUri = str;
            TrimVideoOptions trimVideoOptions = new TrimVideoOptions();
            this.options = trimVideoOptions;
            trimVideoOptions.trimType = TrimType.DEFAULT;
        }

        private Intent getIntent(Activity activity) {
            Intent intent = new Intent(activity, (Class<?>) ActVideoTrimmer.class);
            Gson gson = new Gson();
            Bundle bundle = new Bundle();
            bundle.putString(TrimVideo.TRIM_VIDEO_URI, this.videoUri);
            bundle.putString(TrimVideo.TRIM_VIDEO_OPTION, gson.toJson(this.options));
            bundle.putBoolean(TrimVideo.ENABLE_COMPRESSION, this.options.isCompressionEnabled);
            intent.putExtras(bundle);
            return intent;
        }

        private void validate() {
            String str = this.videoUri;
            if (str == null) {
                C3582i.m15514a("VideoUri cannot be null.");
                return;
            }
            if (str.isEmpty()) {
                C16412h0.m82600a("VideoUri cannot be empty");
                return;
            }
            TrimVideoOptions trimVideoOptions = this.options;
            TrimType trimType = trimVideoOptions.trimType;
            if (trimType == null) {
                C3582i.m15514a("TrimType cannot be null");
                return;
            }
            if (trimVideoOptions.minDuration < 0) {
                C16412h0.m82600a("Cannot set min duration to a number < 1");
                return;
            }
            if (trimVideoOptions.fixedDuration < 0) {
                C16412h0.m82600a("Cannot set fixed duration to a number < 1");
                return;
            }
            if (trimType == TrimType.MIN_MAX_DURATION && trimVideoOptions.minToMax == null) {
                C16412h0.m82600a("Used trim type is TrimType.MIN_MAX_DURATION.Give the min and max duration");
                return;
            }
            long[] jArr = trimVideoOptions.minToMax;
            if (jArr != null) {
                long j10 = jArr[0];
                if (j10 >= 0) {
                    long j11 = jArr[1];
                    if (j11 >= 0) {
                        if (j10 > j11) {
                            C16412h0.m82600a("Minimum duration cannot be larger than max duration");
                            return;
                        } else {
                            if (j10 != j11) {
                                return;
                            }
                            C16412h0.m82600a("Minimum duration cannot be same as max duration.Use Fixed duration");
                            return;
                        }
                    }
                }
                C16412h0.m82600a("Cannot set min to max duration to a number < 1");
            }
        }

        public ActivityBuilder disableCompression() {
            this.options.isCompressionEnabled = false;
            return this;
        }

        public ActivityBuilder setCompressOption(CompressOption compressOption) {
            this.options.compressOption = compressOption;
            return this;
        }

        public ActivityBuilder setFileName(String str) {
            this.options.fileName = str;
            return this;
        }

        public ActivityBuilder setFixedDuration(long j10) {
            this.options.fixedDuration = j10;
            return this;
        }

        public ActivityBuilder setHideSeekBar(boolean z10) {
            this.options.hideSeekBar = z10;
            return this;
        }

        public ActivityBuilder setLocal(String str) {
            this.options.local = str;
            return this;
        }

        public ActivityBuilder setMinDuration(long j10) {
            this.options.minDuration = j10;
            return this;
        }

        public ActivityBuilder setMinToMax(long j10, long j11) {
            this.options.minToMax = new long[]{j10, j11};
            return this;
        }

        public ActivityBuilder setTitle(String str) {
            this.options.title = str;
            return this;
        }

        public ActivityBuilder setTrimType(TrimType trimType) {
            this.options.trimType = trimType;
            return this;
        }

        public ActivityBuilder showFileLocationAlert() {
            this.options.showFileLocationAlert = true;
            return this;
        }

        public void start(Fragment fragment, AbstractC13451b<Intent> abstractC13451b) {
            validate();
            abstractC13451b.m71989a(getIntent(fragment.getActivity()));
        }

        public void start(Activity activity, AbstractC13451b<Intent> abstractC13451b) {
            validate();
            abstractC13451b.m71989a(getIntent(activity));
        }
    }
}
