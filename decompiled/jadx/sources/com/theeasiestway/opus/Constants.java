package com.theeasiestway.opus;

import com.baidu.navisdk.util.common.ScreenUtil;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.umeng.analytics.pro.C11874k;
import com.umeng.commonsdk.statistics.UMErrorCode;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class Constants {
    public static final Constants INSTANCE = new Constants();

    private Constants() {
    }

    public static final class Application {
        public static final Companion Companion = new Companion(null);

        /* JADX INFO: renamed from: v */
        private final int f66435v;

        private Application(int i10) {
            this.f66435v = i10;
        }

        public final int getV() {
            return this.f66435v;
        }

        public static final class Companion {
            public /* synthetic */ Companion(C15509j c15509j) {
                this();
            }

            public final Application audio() {
                return new Application(C11874k.f67541a, null);
            }

            public final Application lowdelay() {
                return new Application(2051, null);
            }

            public final Application voip() {
                return new Application(2048, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Application(int i10, C15509j c15509j) {
            this(i10);
        }
    }

    public static final class Bitrate {
        public static final Companion Companion = new Companion(null);

        /* JADX INFO: renamed from: v */
        private final int f66436v;

        private Bitrate(int i10) {
            this.f66436v = i10;
        }

        public final int getV() {
            return this.f66436v;
        }

        public static final class Companion {
            public /* synthetic */ Companion(C15509j c15509j) {
                this();
            }

            public final Bitrate auto() {
                return new Bitrate(-1000, null);
            }

            public final Bitrate instance(int i10) {
                C15509j c15509j = null;
                int i11 = 500;
                if (i10 < 500) {
                    return new Bitrate(i11, c15509j);
                }
                return i10 > 512000 ? new Bitrate(512000, c15509j) : new Bitrate(i10, c15509j);
            }

            public final Bitrate max() {
                return new Bitrate(-1, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Bitrate(int i10, C15509j c15509j) {
            this(i10);
        }
    }

    public static final class Channels {
        public static final Companion Companion = new Companion(null);

        /* JADX INFO: renamed from: v */
        private final int f66437v;

        private Channels(int i10) {
            this.f66437v = i10;
        }

        public final int getV() {
            return this.f66437v;
        }

        public static final class Companion {
            public /* synthetic */ Companion(C15509j c15509j) {
                this();
            }

            public final Channels mono() {
                return new Channels(1, null);
            }

            public final Channels stereo() {
                return new Channels(2, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Channels(int i10, C15509j c15509j) {
            this(i10);
        }
    }

    public static final class Complexity {
        public static final Companion Companion = new Companion(null);

        /* JADX INFO: renamed from: v */
        private final int f66438v;

        private Complexity(int i10) {
            this.f66438v = i10;
        }

        public final int getV() {
            return this.f66438v;
        }

        public static final class Companion {
            public /* synthetic */ Companion(C15509j c15509j) {
                this();
            }

            public final Complexity instance(int i10) {
                C15509j c15509j = null;
                if (i10 < 0) {
                    return new Complexity(0, c15509j);
                }
                return i10 > 10 ? new Complexity(10, c15509j) : new Complexity(i10, c15509j);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Complexity(int i10, C15509j c15509j) {
            this(i10);
        }
    }

    public static final class FrameSize {
        public static final Companion Companion = new Companion(null);

        /* JADX INFO: renamed from: v */
        private final int f66439v;

        private FrameSize(int i10) {
            this.f66439v = i10;
        }

        public final int getV() {
            return this.f66439v;
        }

        public static final class Companion {
            public /* synthetic */ Companion(C15509j c15509j) {
                this();
            }

            public final FrameSize _120() {
                return new FrameSize(UMErrorCode.E_UM_BE_NOT_MAINPROCESS, null);
            }

            public final FrameSize _1280() {
                return new FrameSize(1280, null);
            }

            public final FrameSize _160() {
                return new FrameSize(160, null);
            }

            public final FrameSize _1920() {
                return new FrameSize(ScreenUtil.DEFAULT_HEIGHT, null);
            }

            public final FrameSize _240() {
                return new FrameSize(240, null);
            }

            public final FrameSize _2560() {
                return new FrameSize(2560, null);
            }

            public final FrameSize _2880() {
                return new FrameSize(2880, null);
            }

            public final FrameSize _320() {
                return new FrameSize(320, null);
            }

            public final FrameSize _480() {
                return new FrameSize(480, null);
            }

            public final FrameSize _640() {
                return new FrameSize(ScreenUtil.SCREEN_SIZE_Y_LARGE, null);
            }

            public final FrameSize _960() {
                return new FrameSize(960, null);
            }

            public final FrameSize _custom(int i10) {
                return new FrameSize(i10, null);
            }

            public final FrameSize fromValue(int i10) {
                switch (i10) {
                    case UMErrorCode.E_UM_BE_NOT_MAINPROCESS /* 120 */:
                        return _120();
                    case 160:
                        return _160();
                    case 240:
                        return _240();
                    case 320:
                        return _320();
                    case 480:
                        return _480();
                    case ScreenUtil.SCREEN_SIZE_Y_LARGE /* 640 */:
                        return _640();
                    case 960:
                        return _960();
                    case 1280:
                        return _1280();
                    case ScreenUtil.DEFAULT_HEIGHT /* 1920 */:
                        return _1920();
                    case 2560:
                        return _2560();
                    case 2880:
                        return _2880();
                    default:
                        return _custom(i10);
                }
            }

            private Companion() {
            }
        }

        public /* synthetic */ FrameSize(int i10, C15509j c15509j) {
            this(i10);
        }
    }

    public static final class SampleRate {
        public static final Companion Companion = new Companion(null);

        /* JADX INFO: renamed from: v */
        private final int f66440v;

        private SampleRate(int i10) {
            this.f66440v = i10;
        }

        public final int getV() {
            return this.f66440v;
        }

        public static final class Companion {
            public /* synthetic */ Companion(C15509j c15509j) {
                this();
            }

            public final SampleRate _12000() {
                return new SampleRate(ErrorCode.MSP_ERROR_HTTP_BASE, null);
            }

            public final SampleRate _16000() {
                return new SampleRate(16000, null);
            }

            public final SampleRate _24000() {
                return new SampleRate(24000, null);
            }

            public final SampleRate _48000() {
                return new SampleRate(48000, null);
            }

            public final SampleRate _8000() {
                return new SampleRate(8000, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ SampleRate(int i10, C15509j c15509j) {
            this(i10);
        }
    }
}
