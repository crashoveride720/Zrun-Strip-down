package com.iflytek.sparkchain.core;

import java.security.InvalidParameterException;

/* JADX INFO: loaded from: classes4.dex */
public class AiVideo extends AbstractC10773a {
    public static String ENCODING_DEFAULT = "h264";
    public static String ENCODING_H264 = "h264";

    public static class Holder extends AiDataHolder<Holder, AiVideo> {
        private String encoding;
        private int frameRate;
        private int height;
        private int width;

        public Holder(String str) {
            super(new AiVideo(), str);
            this.encoding = AiVideo.ENCODING_DEFAULT;
            this.frameRate = -1;
            this.width = -1;
            this.height = -1;
        }

        public Holder encoding(String str) {
            this.encoding = (String) update(this.encoding, str);
            return this;
        }

        public Holder frameRate(int i10) {
            this.frameRate = ((Integer) update(Integer.valueOf(this.frameRate), Integer.valueOf(i10))).intValue();
            return this;
        }

        public Holder height(int i10) {
            this.height = ((Integer) update(Integer.valueOf(this.height), Integer.valueOf(i10))).intValue();
            return this;
        }

        @Override // com.iflytek.sparkchain.core.AiDataHolder
        public void paramSync(int i10) {
            sync(i10, "encoding", this.encoding.getBytes());
            sync(i10, "frame_rate", Integer.valueOf(this.frameRate));
            sync(i10, "width", Integer.valueOf(this.width));
            sync(i10, "height", Integer.valueOf(this.height));
        }

        @Override // com.iflytek.sparkchain.core.AiDataHolder
        public EnumC10778c type() {
            return EnumC10778c.VIDEO;
        }

        @Override // com.iflytek.sparkchain.core.AiDataHolder
        public AiVideo valid() {
            super.valid();
            if (this.frameRate == -1 || this.width == -1 || this.height == -1) {
                throw new InvalidParameterException();
            }
            return (AiVideo) this.object;
        }

        public Holder width(int i10) {
            this.width = ((Integer) update(Integer.valueOf(this.width), Integer.valueOf(i10))).intValue();
            return this;
        }
    }

    public static Holder get(String str) {
        return new Holder(str);
    }

    public static void main(String[] strArr) {
        get("video").data("").frameRate(1).valid();
    }
}
