package com.iflytek.sparkchain.core.asr;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Transcription {
    private int index;
    private List<Segment> segments;

    public int getIndex() {
        return this.index;
    }

    public List<Segment> getSegments() {
        return this.segments;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setSegments(List<Segment> list) {
        this.segments = list;
    }
}
