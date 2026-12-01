package com.jieli.watchtool.tool.logcat;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes4.dex */
public class LogcatTask extends Thread {
    private final Context context;
    private final String tag = getClass().getSimpleName();

    public LogcatTask(Context context) {
        this.context = context;
    }

    private void processCmd(String str) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(str).getInputStream()));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return;
            } else {
                Log.e(this.tag, "logcat adb cmd -->: ".concat(line));
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int iMyPid = Process.myPid();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.context.getExternalCacheDir());
        String str = File.separator;
        sb2.append(str);
        sb2.append("log");
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdir();
        }
        String string2 = new LogcatBuilder().pid(iMyPid).fileSize(51200).count(5).outPath(string + str + "app_watch_test.log").toString();
        String str2 = this.tag;
        StringBuilder sb3 = new StringBuilder("logcat adb cmd: ");
        sb3.append(string2);
        Log.e(str2, sb3.toString());
        try {
            processCmd(string2);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }
}
