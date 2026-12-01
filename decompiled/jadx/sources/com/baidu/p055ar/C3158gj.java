package com.baidu.p055ar;

import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.baidu.ar.gj */
/* JADX INFO: loaded from: classes.dex */
public class C3158gj implements InterfaceC3155gg {
    private String mBaseUrl;
    private String mDirectory;
    private long mMaxSize;

    /* JADX INFO: renamed from: uA */
    private File f14994uA;

    /* JADX INFO: renamed from: uB */
    private File f14995uB;

    /* JADX INFO: renamed from: uC */
    private long f14996uC;

    /* JADX INFO: renamed from: uD */
    private Writer f14997uD;

    /* JADX INFO: renamed from: uE */
    private int f14998uE;

    /* JADX INFO: renamed from: uz */
    private File f15002uz;
    private boolean isDebug = false;

    /* JADX INFO: renamed from: uF */
    private final LinkedHashMap<String, a> f14999uF = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: uG */
    final ThreadPoolExecutor f15000uG = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: uH */
    private final Callable<Void> f15001uH = new Callable<Void>() { // from class: com.baidu.ar.gj.1
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eE, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (C3158gj.this) {
                try {
                    if (C3158gj.this.f14997uD == null) {
                        return null;
                    }
                    C3158gj.this.trimToSize();
                    if (C3158gj.this.m13852eC()) {
                        C3158gj.this.m13851eB();
                        C3158gj.this.f14998uE = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    };

    /* JADX INFO: renamed from: com.baidu.ar.gj$a */
    public static class a {
        String key;

        /* JADX INFO: renamed from: uJ */
        String f15004uJ;

        /* JADX INFO: renamed from: uK */
        String f15005uK;

        /* JADX INFO: renamed from: uL */
        long f15006uL;
    }

    /* JADX INFO: renamed from: aR */
    private void m13844aR(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            C2923a0.m12816a("unexpected journal line: ".concat(str));
            return;
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f14999uF.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        a aVar = this.f14999uF.get(strSubstring);
        if (aVar == null) {
            aVar = new a();
            this.f14999uF.put(strSubstring, aVar);
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        if (strArrSplit.length != 3) {
            C2923a0.m12816a("unexpected journal line: ".concat(str));
            return;
        }
        aVar.f15006uL = Long.parseLong(strArrSplit[0]);
        aVar.f15005uK = strArrSplit[1];
        aVar.f15004uJ = strArrSplit[2];
    }

    /* JADX INFO: renamed from: aS */
    private String m13845aS(String str) {
        return C3274kp.m14506cp(str);
    }

    /* JADX INFO: renamed from: c */
    private static void m13847c(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: eA */
    private void m13850eA() throws IOException {
        m13847c(this.f14994uA);
        Iterator<a> it = this.f14999uF.values().iterator();
        while (it.hasNext()) {
            this.f14996uC += it.next().f15006uL;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eB */
    public synchronized void m13851eB() {
        try {
            if (this.isDebug) {
                Log.d("OBRModule", "rebuild journal file");
            }
            Writer writer = this.f14997uD;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f14994uA), C3163go.UTF_8));
            try {
                bufferedWriter.write("baidu.ar.obr.cache");
                bufferedWriter.write("\n");
                for (a aVar : this.f14999uF.values()) {
                    bufferedWriter.write("ADD " + aVar.key + ' ' + aVar.f15006uL + ' ' + aVar.f15005uK + ' ' + aVar.f15004uJ + "\n");
                }
                bufferedWriter.close();
                if (this.f15002uz.exists()) {
                    m13843a(this.f15002uz, this.f14995uB, true);
                }
                m13843a(this.f14994uA, this.f15002uz, false);
                this.f14995uB.delete();
                this.f14997uD = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f15002uz, true), C3163go.UTF_8));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eC */
    public boolean m13852eC() {
        int i10 = this.f14998uE;
        return i10 >= 100 && i10 >= this.f14999uF.size();
    }

    /* JADX INFO: renamed from: eD */
    private void m13853eD() {
        if (this.f14997uD != null) {
            return;
        }
        C18248r0.m88772a("cache is closed");
    }

    /* JADX INFO: renamed from: ez */
    private void m13854ez() {
        C3162gn c3162gn = new C3162gn(new FileInputStream(this.f15002uz), C3163go.UTF_8);
        try {
            try {
                String line = c3162gn.readLine();
                if (!TextUtils.equals(line, "baidu.ar.obr.cache")) {
                    throw new IOException("unexpected journal header: [" + line + "]");
                }
                int i10 = 0;
                while (true) {
                    try {
                        m13844aR(c3162gn.readLine());
                        i10++;
                    } catch (EOFException unused) {
                        this.f14998uE = i10 - this.f14999uF.size();
                        if (c3162gn.m13887eN()) {
                            m13851eB();
                        } else {
                            this.f14997uD = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f15002uz, true), C3163go.UTF_8));
                        }
                        C3163go.closeQuietly(c3162gn);
                        return;
                    }
                }
            } catch (Exception e10) {
                throw new IOException(e10);
            }
        } catch (Throwable th2) {
            C3163go.closeQuietly(c3162gn);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trimToSize() {
        while (this.f14996uC > this.mMaxSize) {
            mo13835aO(this.f14999uF.entrySet().iterator().next().getKey());
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3155gg
    /* JADX INFO: renamed from: a */
    public void mo13831a(String str, String str2, long j10) throws IOException {
        File file = new File(str2, "obr_journal.bkp");
        if (file.exists()) {
            File file2 = new File(str2, "obr_journal");
            if (file2.exists()) {
                file.delete();
            } else {
                m13843a(file, file2, false);
            }
        }
        this.mBaseUrl = str;
        this.mDirectory = str2;
        this.mMaxSize = j10;
        this.f15002uz = new File(str2, "obr_journal");
        this.f14994uA = new File(str2, "obr_journal.temp");
        this.f14995uB = new File(str2, "obr_journal.bkp");
        if (this.f15002uz.exists()) {
            m13854ez();
            m13850eA();
        } else {
            new File(str2).mkdirs();
            m13851eB();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3155gg
    /* JADX INFO: renamed from: aL */
    public boolean mo13832aL(String str) {
        return new File(this.mDirectory, str).exists();
    }

    @Override // com.baidu.p055ar.InterfaceC3155gg
    /* JADX INFO: renamed from: aM */
    public boolean mo13833aM(String str) {
        a aVar = this.f14999uF.get(m13845aS(str));
        if (aVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = Long.parseLong(aVar.f15005uK) + 86400000;
            aVar.f15005uK = String.valueOf(jCurrentTimeMillis);
            if (j10 < jCurrentTimeMillis) {
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.p055ar.InterfaceC3155gg
    /* JADX INFO: renamed from: aN */
    public void mo13834aN(String str) {
        String strM13845aS = m13845aS(str);
        a aVar = this.f14999uF.get(strM13845aS);
        if (aVar == null) {
            aVar = new a();
        }
        File file = new File(this.mDirectory, str);
        long j10 = aVar.f15006uL;
        long length = file.length();
        this.f14996uC = (this.f14996uC - j10) + length;
        aVar.f15006uL = length;
        aVar.f15005uK = String.valueOf(System.currentTimeMillis());
        aVar.key = strM13845aS;
        this.f14999uF.put(strM13845aS, aVar);
        try {
            Writer writer = this.f14997uD;
            if (writer != null) {
                writer.write("ADD " + aVar.key + ' ' + aVar.f15006uL + ' ' + aVar.f15005uK + ' ' + aVar.f15004uJ + "\n");
                this.f14997uD.flush();
                if (this.isDebug) {
                    Log.d("OBRModule", "OBRCache write ADD " + aVar.key + ' ' + aVar.f15006uL + ' ' + aVar.f15005uK + ' ' + aVar.f15004uJ);
                }
            }
        } catch (IOException e10) {
            if (this.isDebug) {
                Log.d("OBRModule", "OBRCache update info mistake : " + e10.getMessage());
            }
        }
        this.f14998uE++;
        if (this.f14996uC <= this.mMaxSize || !m13852eC()) {
            return;
        }
        this.f15000uG.submit(this.f15001uH);
    }

    @Override // com.baidu.p055ar.InterfaceC3155gg
    /* JADX INFO: renamed from: aO */
    public boolean mo13835aO(String str) {
        m13853eD();
        String strM13845aS = m13845aS(str);
        a aVar = this.f14999uF.get(strM13845aS);
        if (aVar == null) {
            return false;
        }
        File file = new File(this.mDirectory, str);
        if (file.exists() && !file.delete()) {
            if (this.isDebug) {
                Log.d("OBRModule", "failed to delete " + file);
            }
            return false;
        }
        this.f14996uC -= aVar.f15006uL;
        aVar.f15006uL = 0L;
        this.f14998uE++;
        this.f14999uF.remove(strM13845aS);
        try {
            Writer writer = this.f14997uD;
            if (writer != null) {
                writer.write("REMOVE " + strM13845aS + "\n");
                this.f14997uD.flush();
                if (this.isDebug) {
                    Log.d("OBRModule", "OBRCache write REMOVE " + strM13845aS);
                }
            }
        } catch (IOException e10) {
            if (this.isDebug) {
                Log.d("OBRModule", "OBRCache remove info mistake : " + e10.getMessage());
            }
        }
        if (m13852eC()) {
            this.f15000uG.submit(this.f15001uH);
        }
        return true;
    }

    @Override // com.baidu.p055ar.InterfaceC3155gg
    /* JADX INFO: renamed from: o */
    public boolean mo13836o(String str, String str2) {
        String strM13845aS = m13845aS(str2);
        a aVar = this.f14999uF.get(strM13845aS);
        if (aVar != null && !TextUtils.equals(aVar.f15004uJ, "")) {
            if (TextUtils.equals(str, aVar.f15004uJ)) {
                return false;
            }
            aVar.f15004uJ = str;
            this.f14999uF.put(strM13845aS, aVar);
        }
        return true;
    }

    @Override // com.baidu.p055ar.InterfaceC3155gg
    public void release() {
        Writer writer = this.f14997uD;
        if (writer != null) {
            try {
                writer.close();
            } catch (IOException e10) {
                if (this.isDebug) {
                    Log.d("OBRModule", "OBRCache close writer mistake : " + e10.getMessage());
                }
            }
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3155gg
    public void setDebug(boolean z10) {
        this.isDebug = z10;
    }

    /* JADX INFO: renamed from: a */
    private static void m13843a(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            m13847c(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }
}
