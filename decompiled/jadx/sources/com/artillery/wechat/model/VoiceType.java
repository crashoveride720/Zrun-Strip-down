package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public abstract class VoiceType {
    public static final Companion Companion = new Companion(null);
    private final int type;

    @Keep
    public static final class AMR extends VoiceType {
        public static final AMR INSTANCE = new AMR();

        private AMR() {
            super(0, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AMR);
        }

        public int hashCode() {
            return 403280204;
        }

        public String toString() {
            return "AMR";
        }
    }

    @Keep
    public static final class MP3 extends VoiceType {
        public static final MP3 INSTANCE = new MP3();

        private MP3() {
            super(2, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MP3);
        }

        public int hashCode() {
            return 403291798;
        }

        public String toString() {
            return "MP3";
        }
    }

    @Keep
    public static final class SILK extends VoiceType {
        public static final SILK INSTANCE = new SILK();

        private SILK() {
            super(4, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SILK);
        }

        public int hashCode() {
            return -382683281;
        }

        public String toString() {
            return "SILK";
        }
    }

    @Keep
    public static final class SPEEX extends VoiceType {
        public static final SPEEX INSTANCE = new SPEEX();

        private SPEEX() {
            super(1, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SPEEX);
        }

        public int hashCode() {
            return 1021921889;
        }

        public String toString() {
            return "SPEEX";
        }
    }

    @Keep
    public static final class WAVE extends VoiceType {
        public static final WAVE INSTANCE = new WAVE();

        private WAVE() {
            super(3, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof WAVE);
        }

        public int hashCode() {
            return -382571501;
        }

        public String toString() {
            return "WAVE";
        }
    }

    private VoiceType(int i10) {
        this.type = i10;
    }

    public final int getType() {
        return this.type;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        @Keep
        /* JADX INFO: renamed from: of */
        public final VoiceType m12557of(int i10) {
            AMR amr = AMR.INSTANCE;
            if (i10 == amr.getType()) {
                return amr;
            }
            SPEEX speex = SPEEX.INSTANCE;
            if (i10 == speex.getType()) {
                return speex;
            }
            MP3 mp3 = MP3.INSTANCE;
            if (i10 != mp3.getType()) {
                WAVE wave = WAVE.INSTANCE;
                if (i10 == wave.getType()) {
                    return wave;
                }
                SILK silk = SILK.INSTANCE;
                if (i10 == silk.getType()) {
                    return silk;
                }
            }
            return mp3;
        }

        private Companion() {
        }
    }

    public /* synthetic */ VoiceType(int i10, C15509j c15509j) {
        this(i10);
    }
}
