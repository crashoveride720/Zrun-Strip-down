package com.jieli.component.audio;

import android.content.Context;
import android.os.Environment;
import com.jieli.component.utils.FileUtil;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class AudioConfig {
    public static final String AUDIO_PCM_FILENAME = "test_data.pcm";
    public static final String DIR_AUDIO = "audio";
    private int audioInput = 1;
    private int audioSampleRate = 16000;
    private int channelConfig = 16;
    private int audioFormat = 2;
    private int outputChannel = 4;
    private int streamType = 3;

    public static long getFileSize(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }

    public static String getRawFilePath(Context context) {
        if (context == null) {
            return "";
        }
        return FileUtil.createFilePath(context, context.getPackageName(), DIR_AUDIO) + "/test_data.pcm";
    }

    public static boolean isSdcardExit() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public int getAudioFormat() {
        return this.audioFormat;
    }

    public int getAudioInputWay() {
        return this.audioInput;
    }

    public int getAudioSampleRate() {
        return this.audioSampleRate;
    }

    public int getChannelConfig() {
        return this.channelConfig;
    }

    public int getOutputChannel() {
        return this.outputChannel;
    }

    public int getStreamType() {
        return this.streamType;
    }

    public void setAudioFormat(int i10) {
        this.audioFormat = i10;
    }

    public void setAudioInputWay(int i10) {
        this.audioInput = i10;
    }

    public void setAudioSampleRate(int i10) {
        this.audioSampleRate = i10;
    }

    public void setChannelConfig(int i10) {
        this.channelConfig = i10;
    }

    public void setOutputChannel(int i10) {
        this.outputChannel = i10;
    }

    public void setStreamType(int i10) {
        this.streamType = i10;
    }
}
