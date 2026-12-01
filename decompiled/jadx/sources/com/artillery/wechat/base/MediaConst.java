package com.artillery.wechat.base;

import androidx.annotation.Keep;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class MediaConst {
    private static final MediaType FORM;
    private static final MediaType GIF;
    private static final MediaType HTML;
    private static final MediaType IMG;
    public static final MediaConst INSTANCE = new MediaConst();
    private static final MediaType JPEG;
    private static final MediaType JSON;
    private static final MediaType MP4;
    private static final MediaType OCTET_STREAM;
    private static final MediaType PNG;
    private static final MediaType TXT;
    private static final MediaType URLENCODED;
    private static final MediaType XML;

    static {
        MediaType.Companion companion = MediaType.Companion;
        IMG = companion.get("image/*");
        GIF = companion.get("image/gif");
        JPEG = companion.get("image/jpeg");
        PNG = companion.get("image/png");
        MP4 = companion.get("video/mpeg");
        TXT = companion.get("text/plain");
        JSON = companion.get("application/json; charset=utf-8");
        XML = companion.get("application/xml");
        HTML = companion.get("text/html");
        FORM = companion.get("multipart/form-data");
        OCTET_STREAM = companion.get("application/octet-stream");
        URLENCODED = companion.get("application/x-www-form-urlencoded");
    }

    private MediaConst() {
    }

    public final MediaType getFORM() {
        return FORM;
    }

    public final MediaType getGIF() {
        return GIF;
    }

    public final MediaType getHTML() {
        return HTML;
    }

    public final MediaType getIMG() {
        return IMG;
    }

    public final MediaType getJPEG() {
        return JPEG;
    }

    public final MediaType getJSON() {
        return JSON;
    }

    public final MediaType getMP4() {
        return MP4;
    }

    public final MediaType getOCTET_STREAM() {
        return OCTET_STREAM;
    }

    public final MediaType getPNG() {
        return PNG;
    }

    public final MediaType getTXT() {
        return TXT;
    }

    public final MediaType getURLENCODED() {
        return URLENCODED;
    }

    public final MediaType getXML() {
        return XML;
    }
}
