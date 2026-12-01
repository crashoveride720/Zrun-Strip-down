package com.artillery.wechat.model;

import androidx.annotation.Keep;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes.dex */
@Keep
public abstract class MessageType {
    public static final Companion Companion = new Companion(null);
    private final int type;

    @Keep
    public static final class AnimatedEmoticons extends MessageType {
        public static final AnimatedEmoticons INSTANCE = new AnimatedEmoticons();

        private AnimatedEmoticons() {
            super(47, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AnimatedEmoticons);
        }

        public int hashCode() {
            return 213919845;
        }

        public String toString() {
            return "AnimatedEmoticons";
        }
    }

    @Keep
    public static final class Audio extends MessageType {
        public static final Audio INSTANCE = new Audio();

        private Audio() {
            super(34, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Audio);
        }

        public int hashCode() {
            return -63986575;
        }

        public String toString() {
            return "Audio";
        }
    }

    @Keep
    public static final class Document extends MessageType {
        public static final Document INSTANCE = new Document();

        private Document() {
            super(49, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Document);
        }

        public int hashCode() {
            return 627326624;
        }

        public String toString() {
            return "Document";
        }
    }

    @Keep
    public static final class Image extends MessageType {
        public static final Image INSTANCE = new Image();

        private Image() {
            super(3, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Image);
        }

        public int hashCode() {
            return -56839690;
        }

        public String toString() {
            return "Image";
        }
    }

    @Keep
    public static final class Location extends MessageType {
        public static final Location INSTANCE = new Location();

        private Location() {
            super(48, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Location);
        }

        public int hashCode() {
            return 1666649402;
        }

        public String toString() {
            return "Location";
        }
    }

    @Keep
    public static final class Text extends MessageType {
        public static final Text INSTANCE = new Text();

        private Text() {
            super(1, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Text);
        }

        public int hashCode() {
            return 691223858;
        }

        public String toString() {
            return "Text";
        }
    }

    @Keep
    public static final class UNKNOWN extends MessageType {
        public static final UNKNOWN INSTANCE = new UNKNOWN();

        private UNKNOWN() {
            super(Integer.MIN_VALUE, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof UNKNOWN);
        }

        public int hashCode() {
            return -1931809243;
        }

        public String toString() {
            return "UNKNOWN";
        }
    }

    @Keep
    public static final class Video extends MessageType {
        public static final Video INSTANCE = new Video();

        private Video() {
            super(43, null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Video);
        }

        public int hashCode() {
            return -44950250;
        }

        public String toString() {
            return "Video";
        }
    }

    private MessageType(int i10) {
        this.type = i10;
    }

    public final int getType() {
        return this.type;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public static /* synthetic */ MessageType of$default(Companion companion, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = null;
            }
            return companion.m12555of(num);
        }

        @Keep
        /* JADX INFO: renamed from: of */
        public final MessageType m12555of(Integer num) {
            Text text = Text.INSTANCE;
            int type = text.getType();
            if (num != null && num.intValue() == type) {
                return text;
            }
            Image image = Image.INSTANCE;
            int type2 = image.getType();
            if (num != null && num.intValue() == type2) {
                return image;
            }
            Audio audio = Audio.INSTANCE;
            int type3 = audio.getType();
            if (num != null && num.intValue() == type3) {
                return audio;
            }
            Video video = Video.INSTANCE;
            int type4 = video.getType();
            if (num != null && num.intValue() == type4) {
                return video;
            }
            AnimatedEmoticons animatedEmoticons = AnimatedEmoticons.INSTANCE;
            int type5 = animatedEmoticons.getType();
            if (num != null && num.intValue() == type5) {
                return animatedEmoticons;
            }
            Location location = Location.INSTANCE;
            int type6 = location.getType();
            if (num != null && num.intValue() == type6) {
                return location;
            }
            Document document = Document.INSTANCE;
            return (num != null && num.intValue() == document.getType()) ? document : UNKNOWN.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MessageType(int i10, C15509j c15509j) {
        this(i10);
    }
}
