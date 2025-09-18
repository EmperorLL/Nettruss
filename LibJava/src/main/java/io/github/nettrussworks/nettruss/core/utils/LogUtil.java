package io.github.nettrussworks.nettruss.core.utils;

import android.annotation.SuppressLint;
import android.os.SystemProperties;
import android.util.Log;

import androidx.annotation.NonNull;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LogUtil {
    private LogUtil() {
    }
    private static final class LogUtilHolder {
        private static final LogUtil LOG_UTIL = new LogUtil();
    }

    private static LogUtil getInstance() {
        return LogUtilHolder.LOG_UTIL;
    }

    public enum LogLevel {
        V("Verbose"),
        D("Debug"),
        I("Info"),
        W("Warning"),
        E("Error");

        private final String value;

        LogLevel(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

    public enum LogType {
        FULL_TAG,
        FULL,
        CRITICAL_TAG,
        CRITICAL,
        STANDARD_TAG,
        STANDARD,
        SIMPLE_TAG,
        SIMPLE,
        MINIMAL_TAG,
        MINIMAL,
        SINGLE_TAG,
        SINGLE
    }

    private final ExecutorService singlePool = Executors.newSingleThreadExecutor();
    private String TAG = "QzdBackend";

    private final Date date = new Date();
    @SuppressLint("SimpleDateFormat")
    private final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private StackTraceElement mSte;

    private LogUtil setLogTag(String globalTag) {
        TAG = globalTag;
        mSte = new Exception().getStackTrace()[1];
        writeSdFile("New QzdBackend Module Task....", LogLevel.V, true);
        v(globalTag);
        return this;
    }

    private LogType mPrintLogType = LogType.SINGLE;

    public LogUtil setPrintLogType(LogType printLogType) {
        mPrintLogType = printLogType;
        return this;
    }

    private LogType mPrintInWriteLogType = LogType.SINGLE;
    private LogType mWriteLogType = LogType.SINGLE;

    public LogUtil setPrintInWriteLogType(LogType printInWriteLogType) {
        mPrintInWriteLogType = printInWriteLogType;
        return this;
    }

    public LogUtil setWriteLogType(LogType writeLogType) {
        mWriteLogType = writeLogType;
        return this;
    }

    public void done() {
        v("QzdBackend LogUtil Init Done!");
    }

    public static void init(String tag) {
        init(tag, LogType.FULL_TAG);
    }

    public static void init(String tag, LogType printLogType) {
        init(tag, printLogType, LogType.FULL_TAG, LogType.FULL_TAG);
    }

    public static void init(String tag, LogType printInWriteLogType, LogType writeLogType) {
        init(tag, LogType.FULL_TAG, printInWriteLogType, writeLogType);
    }

    public static void init(String tag, LogType printLogType, LogType printInWriteLogType, LogType writeLogType) {
        getInstance()
                .setLogTag(tag)
                .setPrintLogType(printLogType)
                .setPrintInWriteLogType(printInWriteLogType)
                .setWriteLogType(writeLogType)
                .done();
    }

    public static void v(String msg) {
        if (getInstance().isLogUnable()) return;
        getInstance().mSte = new Exception().getStackTrace()[1];
        String printMsg = getInstance().getPrintMsg(msg, LogLevel.V);
        Log.v(getInstance().TAG, printMsg);
        getInstance().writeSdFile(msg, LogLevel.V);
    }

    public static void d(String msg) {
        if (getInstance().isLogUnable()) return;
        getInstance().mSte = new Exception().getStackTrace()[1];
        String printMsg = getInstance().getPrintMsg(msg, LogLevel.D);
        Log.d(getInstance().TAG, printMsg);
        getInstance().writeSdFile(msg, LogLevel.D);
    }

    public static void i(String msg) {
        if (getInstance().isLogUnable()) return;
        getInstance().mSte = new Exception().getStackTrace()[1];
        String printMsg = getInstance().getPrintMsg(msg, LogLevel.I);
        Log.i(getInstance().TAG, printMsg);
        getInstance().writeSdFile(msg, LogLevel.I);
    }

    public static void w(String msg) {
        if (getInstance().isLogUnable()) return;
        getInstance().mSte = new Exception().getStackTrace()[1];
        String printMsg = getInstance().getPrintMsg(msg, LogLevel.W);
        Log.w(getInstance().TAG, printMsg);
        getInstance().writeSdFile(msg, LogLevel.W);
    }

    public static void e(String msg) {
        if (getInstance().isLogUnable()) return;
        Exception e = new Exception();
        getInstance().mSte = e.getStackTrace()[1];
        String printMsg = getInstance().getPrintMsg(msg, LogLevel.E);
        Log.e(getInstance().TAG, printMsg);
        getInstance(). writeSdFile(msg, LogLevel.E);
    }

    private synchronized void writeSdFile(String write_str, LogLevel level) {
        writeSdFile(write_str, level, false);
    }

    @SuppressWarnings("SdcardPath")
    private synchronized void writeSdFile(String write_str, LogLevel level, boolean first) {
        Runnable runnable = () -> {
            FileWriter writer = null;
            try {
                writer = new FileWriter("/sdcard/CarService/QzdBackend.log", true);
                String print = getWriteMsg(write_str, level);
                if (first) {
                    print = write_str + "\n";
                }
                writer.write(print);
                writer.close();

            } catch (IOException e) {
                Log.e(getInstance().TAG, e.toString());
            } finally {
                if (writer != null) {
                    try {
                        writer.close();
                    } catch (IOException e) {
                        Log.e(getInstance().TAG, e.toString());
                    }
                }
            }
        };
        singlePool.submit(runnable);
    }

    private boolean isLogUnable() {
        String enable = SystemProperties.get("persist.sys.car.developer_enable", "unable");
        return enable.contains("unable");
    }

    @NonNull
    private String getTime() {
        date.setTime(System.currentTimeMillis());
        return format.format(date);
    }

    private String getPrintMsg(String msg, LogLevel level) {
        return switch (mPrintLogType) {
            case FULL_TAG -> fullTagLogString(msg, level);
            case FULL -> fullLogString(msg, level);
            case CRITICAL_TAG -> criticalTagLogString(msg, level);
            case CRITICAL -> criticalLogString(msg, level);
            case STANDARD_TAG -> standardTagLogString(msg, level);
            case STANDARD -> standardLogString(msg, level);
            case SIMPLE_TAG -> simpleTagLogString(msg, level);
            case SIMPLE -> simpleLogString(msg, level);
            case MINIMAL_TAG -> minimalTagLogString(msg, level);
            case MINIMAL -> minimalLogString(msg, level);
            case SINGLE_TAG -> singleTagLogString(msg, level);
            case SINGLE -> singleLogString(msg, level);
        };
    }

    private String getPrintInWriteMsg(String msg, LogLevel level) {
        return switch (mPrintInWriteLogType) {
            case FULL_TAG -> fullTagLogString(msg, level);
            case FULL -> fullLogString(msg, level);
            case CRITICAL_TAG -> criticalTagLogString(msg, level);
            case CRITICAL -> criticalLogString(msg, level);
            case STANDARD_TAG -> standardTagLogString(msg, level);
            case STANDARD -> standardLogString(msg, level);
            case SIMPLE_TAG -> simpleTagLogString(msg, level);
            case SIMPLE -> simpleLogString(msg, level);
            case MINIMAL_TAG -> minimalTagLogString(msg, level);
            case MINIMAL -> minimalLogString(msg, level);
            case SINGLE_TAG -> singleTagLogString(msg, level);
            case SINGLE -> singleLogString(msg, level);
        };
    }

    private String getWriteMsg(String msg, LogLevel level) {
        return switch (mWriteLogType) {
            case FULL_TAG -> "\n" +
                    "-------------------> New Written <-------------------" + "\n" +
                    "[Time]:    " + getTime() + "\n" +
                    "[Thread]:  " + Thread.currentThread().getName() + "\n" +
                    "[Trigger]: " + mSte.getFileName() + ":::" + mSte.getClassName() + ":::" + mSte.getMethodName() + ":::" + mSte.getLineNumber() + "\n" +
                    "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level) +
                    "-------------------> End Written <-------------------" + "\n";
            case FULL -> "\n" +
                    "[Time]:    " + getTime() + "\n" +
                    "[Thread]:  " + Thread.currentThread().getName() + "\n" +
                    "[Trigger]: " + mSte.getFileName() + ":::" + mSte.getClassName() + ":::" + mSte.getMethodName() + ":::" + mSte.getLineNumber() + "\n" +
                    "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level);
            case CRITICAL_TAG -> "\n" +
                    "-------------------> New Written <-------------------" + "\n" +
                    "[Time]:    " + getTime() + "\n" +
                    "[Thread]:  " + Thread.currentThread().getName() + "\n" +
                    "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level) +
                    "-------------------> End Written <-------------------" + "\n";
            case CRITICAL -> "\n" +
                    "[Time]:    " + getTime() + "\n" +
                    "[Thread]:  " + Thread.currentThread().getName() + "\n" +
                    "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level);
            case STANDARD_TAG -> "\n" +
                    "-------------------> New Written <-------------------" + "\n" +
                    "[Time]:    " + getTime() + "\n" +
                    "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level) +
                    "-------------------> End Written <-------------------" + "\n";
            case STANDARD -> "\n" +
                    "[Time]:    " + getTime() + "\n" +
                    "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level);
            case SIMPLE_TAG -> "\n" +
                    "-------------------> New Written <-------------------" + "\n" +
                    "[Time]:    " + getTime() + "\n" +
                    getPrintInWriteMsg(msg, level) +
                    "-------------------> End Written <-------------------" + "\n";
            case SIMPLE -> "\n" +
                    "[Time]:    " + getTime() + "\n" +
                    getPrintInWriteMsg(msg, level);
            case MINIMAL_TAG -> "\n" +
                    "-------------------> New Written <-------------------" + "\n" +
                    "[ " + getTime() + " ] \n" + getPrintInWriteMsg(msg, level) +
                    "-------------------> End Written <-------------------" + "\n";
            case MINIMAL -> "\n" +
                    "[" + getTime() + "] \n" + getPrintInWriteMsg(msg, level);
            case SINGLE_TAG -> "\n" +
                    "-------------------> New Written <-------------------" + "\n" +
                    "[" + getTime() + "] " + getPrintInWriteMsg(msg, level) +
                    "-------------------> End Written <-------------------" + "\n";
            case SINGLE ->
                    "[" + getTime() + "] " + getPrintInWriteMsg(msg, level);
        };
    }

    @NonNull
    private String fullTagLogString(String msg, @NonNull LogLevel level) {
        String pre = "==================== New Log ====================" + "\n" +
                "↓[ Level: " + level.getValue() + " ]↓" + "\n" +
                "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n" +
                "↓[ ClassName: " + mSte.getClassName() + " ]↓" + "\n" +
                "↓[ MethodName: " + mSte.getMethodName() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String criticalTagLogString(String msg, @NonNull LogLevel level) {
        String pre = "==================== New Log ====================" + "\n" +
                "↓[ Level: " + level.getValue() + " ]↓" + "\n" +
                "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n" +
                "↓[ MethodName: " + mSte.getMethodName() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String standardTagLogString(String msg, @NonNull LogLevel level) {
        String pre = "==================== New Log ====================" + "\n" +
                "↓[ Level: " + level.getValue() + " ]↓" + "\n" +
                "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    private String simpleTagLogString(String msg, @NonNull LogLevel level) {
        String pre = "==================== New Log ====================" + "\n" +
                "↓[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String minimalTagLogString(String msg, @NonNull LogLevel level) {
        String pre = "==================== New Log ====================" + "\n" +
                "[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "]" + "\n";
        String content = "[Msg: " + msg + "]\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String singleTagLogString(String msg, LogLevel level) {
        String pre = "==================== New Log ====================" + "\n" +
                "[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "] ";
        String content = "[" + msg + "]\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String fullLogString(String msg, @NonNull LogLevel level) {
        String pre = "↓[ Level: " + level.getValue() + " ]↓" + "\n" +
                "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n" +
                "↓[ ClassName: " + mSte.getClassName() + " ]↓" + "\n" +
                "↓[ MethodName: " + mSte.getMethodName() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        return pre + content;
    }

    @NonNull
    private String criticalLogString(String msg, @NonNull LogLevel level) {
        String pre =
                "↓[ Level: " + level.getValue() + " ]↓" + "\n" +
                        "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n" +
                        "↓[ MethodName: " + mSte.getMethodName() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        return pre + content;
    }

    @NonNull
    private String standardLogString(String msg, @NonNull LogLevel level) {
        String pre =
                "↓[ Level: " + level.getValue() + " ]↓" + "\n" +
                        "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        return pre + content;
    }

    private String simpleLogString(String msg, @NonNull LogLevel level) {
        String pre = "↓[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        return pre + content;
    }

    @NonNull
    private String minimalLogString(String msg, @NonNull LogLevel level) {
        String pre =  "[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "]" + "\n";
        String content = "[Msg: " + msg + "]\n";
        return pre + content;
    }

    @NonNull
    private String singleLogString(String msg, @NonNull LogLevel level) {
        return "[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "] [" + msg + "]\n";
    }
}
