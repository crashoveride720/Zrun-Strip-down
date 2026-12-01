package com.jieli.watchtool.tool.logcat;

import com.baidu.p057b.p060c.p061a.C3552j;

/* JADX INFO: loaded from: classes4.dex */
public class LogcatBuilder {
    private int count;
    private String path;
    private int size;
    private int pid = -1;
    private String expr = "";

    public LogcatBuilder count(int i10) {
        this.count = i10;
        return this;
    }

    public LogcatBuilder expr(String str) {
        this.expr = str;
        return this;
    }

    public LogcatBuilder fileSize(int i10) {
        this.size = i10;
        return this;
    }

    public LogcatBuilder outPath(String str) {
        this.path = str;
        return this;
    }

    public LogcatBuilder pid(int i10) {
        this.pid = i10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("logcat");
        if (this.pid > 0) {
            sb2.append(" --pid ");
            sb2.append(this.pid);
        }
        if (this.count > 0) {
            sb2.append(" -n ");
            sb2.append(this.count);
        }
        if (this.size > 0) {
            sb2.append(" -r ");
            sb2.append(this.size);
        }
        String str = this.expr;
        if (str != null && str.length() > 0) {
            sb2.append(" -e \"");
            sb2.append(this.expr);
            sb2.append("\"");
        }
        String str2 = this.path;
        if (str2 == null || str2.length() < 1) {
            C3552j.m15396a("输出路径不能为空");
            return null;
        }
        sb2.append(" -f ");
        sb2.append(this.path);
        return sb2.toString();
    }
}
