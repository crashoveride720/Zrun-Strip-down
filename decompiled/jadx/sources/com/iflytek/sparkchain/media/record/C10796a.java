package com.iflytek.sparkchain.media.record;

import android.content.Context;
import android.media.AudioTrack;
import android.os.MemoryFile;
import android.util.Log;
import com.iflytek.sparkchain.utils.FileUtil;
import com.iflytek.sparkchain.utils.log.LogUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.iflytek.sparkchain.media.record.a */
/* JADX INFO: loaded from: classes4.dex */
public class C10796a {
    public static final int DEF_PROC_SCALE = 100;
    private ArrayList<a> mAudioInfo;
    private Context mContext;
    private String mLocal_save_path;
    private int mMaxFileSize;
    private volatile long mPercent;
    private int mProcScale;
    private int mRate;
    public volatile long mTotalSize;
    private final int DEF_BYTE = 2;
    private final int DEF_CHANNEL = 1;
    private final int DEF_RATE = 16000;
    private final int DEF_MIN_BUF_SEC = 60;
    private final int BLANK_BLOCK_MS = 500;
    private final int DEF_MIN_BUF_SIZE = 1920000;
    private MemoryFile memFile = null;
    private volatile int mReadOffset = 0;
    private a mTempAudio = null;
    private String mFilepath = "";
    private byte[] mAudioBuf = null;
    private int mBufOffset = 0;
    private int mBufLen = 0;
    private final float MAX_PLAYABLE_PERCANT = 0.95f;
    private boolean mEndWithNull = true;
    private int audioTrackBuffSize = 0;

    /* JADX INFO: renamed from: com.iflytek.sparkchain.media.record.a$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public int f64185a;

        /* JADX INFO: renamed from: b */
        public long f64186b;

        /* JADX INFO: renamed from: c */
        public long f64187c;

        /* JADX INFO: renamed from: d */
        public int f64188d;

        public a(long j10, long j11, int i10, int i11) {
            this.f64186b = j10;
            this.f64187c = j11;
            this.f64188d = i10;
            this.f64185a = i11;
        }
    }

    public C10796a(Context context, int i10, int i11, String str, int i12) {
        this.mMaxFileSize = 1920000;
        this.mAudioInfo = null;
        this.mContext = null;
        this.mRate = 16000;
        this.mPercent = 0L;
        this.mTotalSize = 0L;
        this.mLocal_save_path = null;
        this.mProcScale = 100;
        this.mContext = context;
        this.mPercent = 0L;
        this.mAudioInfo = new ArrayList<>();
        this.mTotalSize = 0L;
        this.mRate = i10;
        this.mLocal_save_path = str;
        this.mProcScale = i12;
        this.mMaxFileSize = (i10 * 2 * i11) + 1920000;
        LogUtil.m61786d("min audio seconds: " + i11 + ", max audio buf size: " + this.mMaxFileSize);
    }

    private String genFileName() {
        return FileUtil.getUserPath(this.mContext) + System.currentTimeMillis() + "tts.pcm";
    }

    private void readAudio(int i10) throws IOException {
        if (this.mAudioBuf == null) {
            this.mAudioBuf = new byte[i10 * 10];
        }
        int length = this.mAudioBuf.length;
        int i11 = (int) (this.mTotalSize - ((long) this.mReadOffset));
        if (i11 < length) {
            length = i11;
        }
        this.memFile.readBytes(this.mAudioBuf, this.mReadOffset, 0, length);
        this.mReadOffset += length;
        this.mBufOffset = 0;
        this.mBufLen = length;
        LogUtil.m61786d("readAudio leave, dataSize=" + length + ", bufLen=" + i11);
    }

    private void writeToFile(byte[] bArr) throws IOException {
        String str;
        String str2;
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (this.memFile == null) {
            this.mFilepath = genFileName();
            try {
                MemoryFile memoryFile = new MemoryFile(this.mFilepath, this.mMaxFileSize);
                this.memFile = memoryFile;
                memoryFile.allowPurging(false);
                this.memFile.writeBytes(bArr, 0, (int) this.mTotalSize, bArr.length);
                this.mTotalSize += (long) bArr.length;
                str = "mTotalSize : " + this.mTotalSize;
                str2 = "TAG";
            } catch (Exception e10) {
                str = "PcmBuffer:writeToFile:" + e10.toString();
                str2 = "AEE";
            }
        } else {
            this.memFile.writeBytes(bArr, 0, (int) this.mTotalSize, bArr.length);
            this.mTotalSize += (long) bArr.length;
            str = "mTotalSize : " + this.mTotalSize;
            str2 = "TAG";
        }
        Log.e(str2, str);
    }

    public void beginRead() throws IOException {
        this.mReadOffset = 0;
        this.mTempAudio = null;
        if (this.mAudioInfo.size() > 0) {
            this.mTempAudio = this.mAudioInfo.get(0);
        }
    }

    public void deleteFile() {
        LogUtil.m61786d("deleteFile");
        try {
            MemoryFile memoryFile = this.memFile;
            if (memoryFile != null) {
                memoryFile.close();
                this.memFile = null;
            }
        } catch (Exception e10) {
            LogUtil.m61789e(e10);
        }
    }

    public void finalize() throws Throwable {
        deleteFile();
        super.finalize();
    }

    public boolean getEndWithNull() {
        return this.mEndWithNull;
    }

    public int getMemFileLenth() {
        MemoryFile memoryFile = this.memFile;
        if (memoryFile != null) {
            return memoryFile.length();
        }
        return 0;
    }

    public a getPalyAudioInfo() {
        if (this.mTempAudio == null) {
            return null;
        }
        long j10 = this.mReadOffset - (this.mBufLen - this.mBufOffset);
        a aVar = this.mTempAudio;
        if (j10 >= aVar.f64186b && j10 <= aVar.f64187c) {
            return aVar;
        }
        synchronized (this.mAudioInfo) {
            try {
                for (a aVar2 : this.mAudioInfo) {
                    this.mTempAudio = aVar2;
                    if (j10 >= aVar2.f64186b && j10 <= aVar2.f64187c) {
                        return aVar2;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int getPlayPercent() {
        if (this.mTotalSize <= 0) {
            return 0;
        }
        return (int) ((((long) (this.mReadOffset - (this.mBufLen - this.mBufOffset))) * this.mPercent) / this.mTotalSize);
    }

    public int getRate() {
        return this.mRate;
    }

    public long getTotalSize() {
        return this.mTotalSize;
    }

    public boolean hasMoreBuffer(int i10) {
        return ((long) i10) <= ((this.mTotalSize - ((long) this.mReadOffset)) + ((long) this.mBufLen)) - ((long) this.mBufOffset);
    }

    public boolean isBufferingFinished() {
        return ((long) this.mProcScale) == this.mPercent;
    }

    public boolean isOver() {
        return ((long) this.mProcScale) == this.mPercent && ((long) this.mReadOffset) >= this.mTotalSize && this.mBufOffset >= this.mBufLen;
    }

    public boolean playAble() {
        return ((long) this.mReadOffset) < this.mTotalSize || this.mBufOffset < this.mBufLen;
    }

    public boolean readyToPlay(int i10) {
        if (this.mPercent > this.mProcScale * 0.95f) {
            return true;
        }
        return this.mTotalSize / 32 >= ((long) i10) && 0 < this.mTotalSize;
    }

    public boolean renameToLocal(String str) {
        LogUtil.m61786d("save to local: format = " + str + " totalSize = " + this.mTotalSize + " maxSize=" + this.mMaxFileSize);
        if (FileUtil.saveFile(this.memFile, this.mTotalSize, this.mLocal_save_path)) {
            return FileUtil.formatPcm(str, this.mLocal_save_path, getRate());
        }
        return false;
    }

    public void reset(Context context, int i10, int i11, String str, int i12) {
        this.mContext = context;
        this.mPercent = 0L;
        this.mAudioInfo = new ArrayList<>();
        this.mTotalSize = 0L;
        this.mRate = i10;
        this.mLocal_save_path = str;
        this.mProcScale = i12;
        this.mReadOffset = 0;
        this.mBufOffset = 0;
        this.mBufLen = 0;
        this.mMaxFileSize = (this.mRate * 2 * i11) + 1920000;
        LogUtil.m61786d("min audio seconds: " + i11 + ", max audio buf size: " + this.mMaxFileSize);
    }

    public void setAudioTrackBuffSize(int i10) {
        this.audioTrackBuffSize = i10;
    }

    public void setEndWithNull(boolean z10) {
        this.mEndWithNull = z10;
    }

    public void setMaxFileSize(int i10) {
        this.mMaxFileSize = i10;
    }

    public void setPercent(int i10) {
        if (i10 < 0 || i10 > this.mProcScale) {
            return;
        }
        this.mPercent = i10;
    }

    public void writeBuffer(ConcurrentLinkedQueue<byte[]> concurrentLinkedQueue) throws IOException {
        if (concurrentLinkedQueue == null) {
            return;
        }
        Iterator<byte[]> it = concurrentLinkedQueue.iterator();
        while (it.hasNext()) {
            writeToFile(it.next());
        }
    }

    public boolean writeStream(ArrayList<byte[]> arrayList, int i10, int i11, int i12) {
        C10796a c10796a;
        boolean z10 = false;
        try {
            LogUtil.m61792i("buffer percent = " + i10 + ", beg=" + i11 + ", end=" + i12);
            c10796a = this;
            try {
                a aVar = c10796a.new a(this.mTotalSize, this.mTotalSize, i11, i12);
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    writeToFile(arrayList.get(i13));
                }
                aVar.f64187c = c10796a.mTotalSize;
                c10796a.mPercent = i10;
                synchronized (c10796a.mAudioInfo) {
                    c10796a.mAudioInfo.add(aVar);
                }
                z10 = true;
            } catch (IOException e10) {
                e = e10;
                IOException iOException = e;
                LogUtil.m61792i(iOException.getMessage() + " ");
                iOException.printStackTrace();
            }
        } catch (IOException e11) {
            e = e11;
            c10796a = this;
        }
        LogUtil.m61792i("allSize = " + c10796a.mTotalSize + " maxSize=" + c10796a.mMaxFileSize);
        return z10;
    }

    public void writeTrack(AudioTrack audioTrack, int i10) throws IOException {
        if (this.mBufOffset >= this.mBufLen) {
            readAudio(i10);
        }
        int i11 = i10 * 2;
        int i12 = this.mBufLen;
        int i13 = this.mBufOffset;
        int i14 = i12 - i13;
        if (i11 <= i14) {
            i14 = i10;
        }
        audioTrack.write(this.mAudioBuf, i13, i14);
        this.mBufOffset += i14;
        if (isOver() && getEndWithNull()) {
            writeTrackBlankBlock(audioTrack, i10);
        }
    }

    public void writeTrackBlankBlock(AudioTrack audioTrack, int i10) {
        long j10 = this.mTotalSize;
        long j11 = this.audioTrackBuffSize;
        if (j10 < j11) {
            int i11 = (int) (j11 - this.mTotalSize);
            LogUtil.m61792i("mBuffer.writeTrack writeTrackBlankBlock size: " + i11);
            audioTrack.write(new byte[i11], 0, i11);
        }
    }
}
