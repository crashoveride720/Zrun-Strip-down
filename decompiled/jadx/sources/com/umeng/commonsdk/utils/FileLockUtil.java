package com.umeng.commonsdk.utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes3.dex */
public class FileLockUtil {
    private final Object lockObject = new Object();

    /* JADX WARN: Code duplicated, block: B:22:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static FileLock getFileLock(String str) {
        FileChannel channel;
        try {
            channel = new RandomAccessFile(str, "rw").getChannel();
            try {
                return channel.lock();
            } catch (FileNotFoundException e10) {
                e = e10;
                e.printStackTrace();
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                }
                return null;
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
                if (channel != null) {
                    channel.close();
                }
                return null;
            }
        } catch (FileNotFoundException e13) {
            e = e13;
            channel = null;
        } catch (IOException e14) {
            e = e14;
            channel = null;
        }
    }

    public void doFileOperateion(String str, FileLockCallback fileLockCallback) {
        FileChannel fileChannelChannel;
        File file = new File(str);
        if (file.exists()) {
            synchronized (this.lockObject) {
                FileLock fileLock = getFileLock(str);
                try {
                    if (fileLock != null) {
                        try {
                            try {
                                fileLockCallback.onFileLock(file.getName());
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            }
                            fileChannelChannel.close();
                        } catch (Throwable th2) {
                            try {
                                fileLock.release();
                                fileLock.channel().close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            throw th2;
                        }
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    public void doFileOperateion(File file, FileLockCallback fileLockCallback, int i10) {
        FileChannel fileChannelChannel;
        if (file.exists()) {
            synchronized (this.lockObject) {
                FileLock fileLock = getFileLock(file.getAbsolutePath());
                try {
                    if (fileLock != null) {
                        try {
                            try {
                                fileLockCallback.onFileLock(file, i10);
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            }
                            fileChannelChannel.close();
                        } catch (Throwable th2) {
                            try {
                                fileLock.release();
                                fileLock.channel().close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
            }
        }
    }

    public void doFileOperateion(File file, FileLockCallback fileLockCallback) {
        FileChannel fileChannelChannel;
        if (file.exists()) {
            synchronized (this.lockObject) {
                FileLock fileLock = getFileLock(file.getAbsolutePath());
                try {
                    if (fileLock != null) {
                        try {
                            try {
                                fileLockCallback.onFileLock(file.getName());
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            }
                            fileChannelChannel.close();
                        } catch (Throwable th2) {
                            try {
                                fileLock.release();
                                fileLock.channel().close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            throw th2;
                        }
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
        }
    }

    public void doFileOperateion(File file, FileLockCallback fileLockCallback, Object obj) {
        FileChannel fileChannelChannel;
        if (file.exists()) {
            synchronized (this.lockObject) {
                FileLock fileLock = getFileLock(file.getAbsolutePath());
                try {
                    if (fileLock != null) {
                        try {
                            try {
                                fileLockCallback.onFileLock(file.getName(), obj);
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                fileLock.release();
                                fileChannelChannel = fileLock.channel();
                            }
                            fileChannelChannel.close();
                        } catch (Throwable th2) {
                            try {
                                fileLock.release();
                                fileLock.channel().close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            throw th2;
                        }
                    }
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
            }
        }
    }
}
