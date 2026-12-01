package com.baidu.p055ar.util;

import android.content.Context;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class LogcatHelper {
    private static LogcatHelper sInatance;
    private static String sPath;
    private C3489a mLogDumper = null;
    private int mPId;

    /* JADX INFO: renamed from: com.baidu.ar.util.LogcatHelper$a */
    public class C3489a extends Thread {

        /* JADX INFO: renamed from: CV */
        private Process f16157CV;

        /* JADX INFO: renamed from: CW */
        private BufferedReader f16158CW = null;

        /* JADX INFO: renamed from: CX */
        private boolean f16159CX = true;

        /* JADX INFO: renamed from: CY */
        String f16160CY;

        /* JADX INFO: renamed from: CZ */
        private String f16161CZ;

        /* JADX INFO: renamed from: Da */
        private FileOutputStream f16162Da;

        public C3489a(String str, String str2) {
            this.f16160CY = null;
            this.f16162Da = null;
            this.f16161CZ = str;
            try {
                this.f16162Da = new FileOutputStream(new File(str2, "Log-" + LogcatHelper.this.getDateToString(System.currentTimeMillis()) + ".log"));
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
            }
            this.f16160CY = "logcat *:e *:i -s 'huangyn1' | grep \"(" + LogcatHelper.this.mPId + ")\"";
        }

        /* JADX INFO: renamed from: he */
        public void m15179he() {
            this.f16159CX = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            String line;
            try {
                try {
                    this.f16157CV = Runtime.getRuntime().exec(this.f16160CY);
                    this.f16158CW = new BufferedReader(new InputStreamReader(this.f16157CV.getInputStream()), 1024);
                    while (this.f16159CX && (line = this.f16158CW.readLine()) != null && this.f16159CX) {
                        if (line.length() != 0 && this.f16162Da != null && line.contains(this.f16161CZ)) {
                            this.f16162Da.write((line + "\n").getBytes());
                        }
                    }
                    Process process = this.f16157CV;
                    if (process != null) {
                        process.destroy();
                        this.f16157CV = null;
                    }
                    BufferedReader bufferedReader = this.f16158CW;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            this.f16158CW = null;
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    fileOutputStream = this.f16162Da;
                    if (fileOutputStream == null) {
                        return;
                    }
                } catch (Throwable th2) {
                    Process process2 = this.f16157CV;
                    if (process2 != null) {
                        process2.destroy();
                        this.f16157CV = null;
                    }
                    BufferedReader bufferedReader2 = this.f16158CW;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                            this.f16158CW = null;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                    FileOutputStream fileOutputStream2 = this.f16162Da;
                    if (fileOutputStream2 == null) {
                        throw th2;
                    }
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    this.f16162Da = null;
                    throw th2;
                }
            } catch (IOException e13) {
                e13.printStackTrace();
                Process process3 = this.f16157CV;
                if (process3 != null) {
                    process3.destroy();
                    this.f16157CV = null;
                }
                BufferedReader bufferedReader3 = this.f16158CW;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                        this.f16158CW = null;
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                fileOutputStream = this.f16162Da;
                if (fileOutputStream == null) {
                    return;
                }
            }
            try {
                fileOutputStream.close();
            } catch (IOException e15) {
                e15.printStackTrace();
            }
            this.f16162Da = null;
        }
    }

    private LogcatHelper(Context context) {
        init(context);
        this.mPId = Process.myPid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDateToString(long j10) {
        return new SimpleDateFormat("yyyy年MM月dd日-HH:mm:ss").format(new Date(j10));
    }

    public static LogcatHelper getInstance(Context context) {
        if (sInatance == null) {
            sInatance = new LogcatHelper(context);
        }
        return sInatance;
    }

    public void init(Context context) {
        String str;
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            str = context.getFilesDir().getAbsolutePath() + File.separator + "Navigation";
        } else {
            str = externalFilesDir.getAbsolutePath() + File.separator + "Navigation";
        }
        sPath = str;
        File file = new File(sPath);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public void start() {
        if (this.mLogDumper == null) {
            this.mLogDumper = new C3489a(String.valueOf(this.mPId), sPath);
        }
        this.mLogDumper.start();
    }

    public void stop() {
        C3489a c3489a = this.mLogDumper;
        if (c3489a != null) {
            c3489a.m15179he();
            this.mLogDumper = null;
        }
    }
}
