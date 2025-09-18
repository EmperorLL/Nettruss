package io.github.nettrussworks.nettruss.core.utils;

import android.annotation.SuppressLint;
import android.os.SystemProperties;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.util.concurrent.ThreadFactoryBuilder;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Supplier;

/**
 * 日志工具类，用于在应用程序中统一管理日志输出，提供不同级别的日志功能。
 * 支持调试（DEBUG）、信息（INFO）、错误（ERROR）、警告（WARNING）日志，并可根据需求启用或禁用日志。
 */
@SuppressWarnings("all")
public class LogUtilV2 {
    public static class Config {
        public String tag = "LogUtilV2";
        public LogType printLogType = LogType.SINGLE;
        public LogType printInWriteLogType = LogType.SINGLE;
        public LogType writeLogType = LogType.SINGLE;
        public Supplier<Boolean> logEnableCondition = () ->
                SystemProperties.get("persist.sys.car.developer_enable", "unable")
                        .contains("unable");
        @SuppressLint("SdCardPath")
        public String logFilePath = "/sdcard/CarService/QzdBackend.log";

        public Config() {
        }

        public Config(String tag) {
            this.tag = tag;
        }

        public Config(String tag, LogType... logTypes) {
            this.tag = tag;
            this.printLogType = logTypes.length > 0 ? logTypes[0] : LogType.SINGLE;
            this.printInWriteLogType = logTypes.length > 1 ? logTypes[1] : LogType.SINGLE;
            this.writeLogType = logTypes.length > 2 ? logTypes[2] : LogType.SINGLE;
        }

        public Config setTag(String tag) {
            this.tag = tag;
            return this;
        }

        public Config setLogTypes(LogType... logTypes) {
            this.printLogType = logTypes.length > 0 ? logTypes[0] : LogType.SINGLE;
            this.printInWriteLogType = logTypes.length > 1 ? logTypes[1] : LogType.SINGLE;
            this.writeLogType = logTypes.length > 2 ? logTypes[2] : LogType.SINGLE;
            return this;
        }

        public Config setLogEnableCondition(Supplier<Boolean> logEnableCondition) {
            this.logEnableCondition = logEnableCondition;
            return this;
        }

        public Config setLogFilePath(String logFilePath) {
            this.logFilePath = logFilePath;
            return this;
        }
    }

    private LogUtilV2() {
    }

    private static final class HolderNew {
        private static final LogUtilV2 LOG_UTIL_NEW = new LogUtilV2();
    }

    private static LogUtilV2 getUtil() {
        return HolderNew.LOG_UTIL_NEW;
    }

    public enum LogLevel {
        V("Verbose"),
        D("Debug"),
        I("Info"),
        W("Warning"),
        E("Error"),
        WTF("What a Terrible Failure");

        private final String value;

        public String getValue() {
            return value;
        }

        LogLevel(String value) {
            this.value = value;
        }
    }

    public enum LogType {
        FULL_TAG, FULL,
        CRITICAL_TAG, CRITICAL,
        STANDARD_TAG, STANDARD,
        SIMPLE_TAG, SIMPLE,
        MINIMAL_TAG, MINIMAL,
        SINGLE_TAG, SINGLE
    }

    private Config config = new Config("QzdBackend");

    private boolean isLogUnable() {
        if (config.logEnableCondition == null) {
            w("mLogEnableCondition is null, are you forget to set it?");
            return false;
        }
        return config.logEnableCondition.get();
    }

    private final ThreadFactory threadFactory = new ThreadFactoryBuilder()
            .setNameFormat("LogWriter-%d")
            .build();
    private final ExecutorService singlePool = Executors.newSingleThreadExecutor(threadFactory);

    public static void shutdown() {
        try {
            if (!getUtil().singlePool.awaitTermination(5, TimeUnit.SECONDS)) {
                getUtil().singlePool.shutdownNow();
            }
        } catch (InterruptedException e) {
            getUtil().singlePool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    private final Date date = new Date();
    @SuppressLint("SimpleDateFormat")
    private final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    private StackTraceElement mSte;

    public void done() {
        v("LogUtil Init Done!");
    }

    public static void init(@NonNull Config config) {
        getUtil().config = config;
        getUtil().done();
    }

    public static void log(LogLevel level, String msg) {
        if (getUtil().isLogUnable()) return;
        getUtil().mSte = new Exception().getStackTrace()[2];
        String printMsg = getUtil().getPrintMsg(msg, level, false);
        switch (level) {
            case V -> Log.v(getUtil().config.tag, printMsg);
            case D -> Log.d(getUtil().config.tag, printMsg);
            case I -> Log.i(getUtil().config.tag, printMsg);
            case W -> Log.w(getUtil().config.tag, printMsg);
            case E -> Log.e(getUtil().config.tag, printMsg);
            case WTF -> Log.wtf(getUtil().config.tag, printMsg);
        }
        getUtil().writeSdFile(msg, level, false);
    }

    public static void log(LogLevel level, String msg, Throwable tr) {
        if (getUtil().isLogUnable()) return;
        getUtil().mSte = new Exception().getStackTrace()[2];
        String printMsg = getUtil().getPrintMsg(
                msg + "\n" + Log.getStackTraceString(tr),
                level, false
        );
        switch (level) {
            case E -> Log.e(getUtil().config.tag, printMsg);
            case WTF -> Log.wtf(getUtil().config.tag, printMsg);
            default -> log(level, msg + "\n" + Log.getStackTraceString(tr));
        }
        getUtil().writeSdFile(msg + "\n" + Log.getStackTraceString(tr), level, false);
    }

    public static void log(LogLevel level, String msg, boolean isImportant) {
        if (getUtil().isLogUnable()
            && !isImportant
            && level != LogLevel.W
            && level != LogLevel.E
            && level != LogLevel.WTF) return;
        getUtil().mSte = new Exception().getStackTrace()[2];
        String printMsg = getUtil().getPrintMsg(msg, level, isImportant);
        switch (level) {
            case V -> Log.v(getUtil().config.tag, printMsg);
            case D -> Log.d(getUtil().config.tag, printMsg);
            case I -> Log.i(getUtil().config.tag, printMsg);
            case W -> Log.w(getUtil().config.tag, printMsg);
            case E -> Log.e(getUtil().config.tag, printMsg);
            case WTF -> Log.wtf(getUtil().config.tag, printMsg);
        }
        getUtil().writeSdFile(msg, level, isImportant);
    }

    public static void log(LogLevel level, String msg, Throwable tr, boolean isImportant) {
        if (getUtil().isLogUnable()
            && !isImportant
            && level != LogLevel.E
            && level != LogLevel.WTF) return;
        getUtil().mSte = new Exception().getStackTrace()[2];
        String printMsg = getUtil().getPrintMsg(
                msg + "\n" + Log.getStackTraceString(tr),
                level, isImportant
        );
        switch (level) {
            case E -> Log.e(getUtil().config.tag, printMsg);
            case WTF -> Log.wtf(getUtil().config.tag, printMsg);
            default -> log(level, msg + "\n" + Log.getStackTraceString(tr));
        }
        getUtil().writeSdFile(msg + "\n" + Log.getStackTraceString(tr), level, isImportant);
    }

    public static void v(String msg) { log(LogLevel.V, msg); }
    public static void d(String msg) { log(LogLevel.D, msg); }
    public static void i(String msg) { log(LogLevel.I, msg); }
    public static void w(String msg) { log(LogLevel.W, msg); }
    public static void w(String msg, boolean isImportant) { log(LogLevel.W, msg, isImportant); }
    public static void e(String msg) { log(LogLevel.E, msg); }
    public static void e(String msg, Throwable tr) { log(LogLevel.E, msg, tr); }
    public static void e(String msg, boolean isImportant) { log(LogLevel.E, msg, isImportant); }
    public static void e(String msg, Throwable tr, boolean isImportant) { log(LogLevel.E, msg, tr, isImportant); }
    public static void wtf(String msg) { log(LogLevel.WTF, msg); }
    public static void wtf(String msg, Throwable tr) { log(LogLevel.WTF, msg, tr); }
    public static void wtf(String msg, boolean isImportant) { log(LogLevel.WTF, msg, isImportant); }
    public static void wtf(String msg, Throwable tr, boolean isImportant) { log(LogLevel.WTF, msg, tr, isImportant); }

    private final AtomicLong logCount = new AtomicLong();
    private final AtomicLong totalWriteTime = new AtomicLong();

    private synchronized void writeSdFile(String write_str, LogLevel level, boolean isImportant) {
        writeSdFile(write_str, level, false, isImportant);
    }

    private synchronized void writeSdFile(String write_str, LogLevel level, boolean first, boolean isImportant) {
        long startTime = System.nanoTime();
        singlePool.submit(() -> {
            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter(config.logFilePath, true))) {
                String print = first ? write_str + "\n" : getWriteMsg(write_str, level, isImportant);
                writer.write(print);
                logCount.incrementAndGet();
                totalWriteTime.addAndGet(System.nanoTime() - startTime);
            } catch (IOException e) {
                Log.e(config.tag, "Failed to write log: " + e);
            }
        });
    }

    @NonNull
    private String getTime() {
        date.setTime(System.currentTimeMillis());
        return format.format(date);
    }

    private String getPrintMsg(String msg, LogLevel level, boolean isImportant) {
        return switch (config.printLogType) {
            case FULL_TAG -> fullTagLogString(msg, level, isImportant);
            case FULL -> fullLogString(msg, level, isImportant);
            case CRITICAL_TAG -> criticalTagLogString(msg, level, isImportant);
            case CRITICAL -> criticalLogString(msg, level, isImportant);
            case STANDARD_TAG -> standardTagLogString(msg, level, isImportant);
            case STANDARD -> standardLogString(msg, level, isImportant);
            case SIMPLE_TAG -> simpleTagLogString(msg, level, isImportant);
            case SIMPLE -> simpleLogString(msg, level, isImportant);
            case MINIMAL_TAG -> minimalTagLogString(msg, level, isImportant);
            case MINIMAL -> minimalLogString(msg, level, isImportant);
            case SINGLE_TAG -> singleTagLogString(msg, level, isImportant);
            case SINGLE -> singleLogString(msg, level, isImportant);
        };
    }

    private String getPrintInWriteMsg(String msg, LogLevel level, boolean isImportant) {
        return switch (config.printInWriteLogType) {
            case FULL_TAG -> fullTagLogString(msg, level, isImportant);
            case FULL -> fullLogString(msg, level, isImportant);
            case CRITICAL_TAG -> criticalTagLogString(msg, level, isImportant);
            case CRITICAL -> criticalLogString(msg, level, isImportant);
            case STANDARD_TAG -> standardTagLogString(msg, level, isImportant);
            case STANDARD -> standardLogString(msg, level, isImportant);
            case SIMPLE_TAG -> simpleTagLogString(msg, level, isImportant);
            case SIMPLE -> simpleLogString(msg, level, isImportant);
            case MINIMAL_TAG -> minimalTagLogString(msg, level, isImportant);
            case MINIMAL -> minimalLogString(msg, level, isImportant);
            case SINGLE_TAG -> singleTagLogString(msg, level, isImportant);
            case SINGLE -> singleLogString(msg, level, isImportant);
        };
    }

    private String getWriteMsg(String msg, LogLevel level, boolean isImportant) {
        return switch (config.writeLogType) {
            case FULL_TAG -> "\n" +
                             "-------------------> New Written <-------------------" + "\n" +
                             "[Time]:    " + getTime() + "\n" +
                             "[Thread]:  " + Thread.currentThread().getName() + "\n" +
                             "[Trigger]: " + mSte.getFileName() + ":::" + mSte.getClassName() + ":::" + mSte.getMethodName() + ":::" + mSte.getLineNumber() + "\n" +
                             "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level, isImportant) +
                             "-------------------> End Written <-------------------" + "\n";
            case FULL -> "\n" +
                         "[Time]:    " + getTime() + "\n" +
                         "[Thread]:  " + Thread.currentThread().getName() + "\n" +
                         "[Trigger]: " + mSte.getFileName() + ":::" + mSte.getClassName() + ":::" + mSte.getMethodName() + ":::" + mSte.getLineNumber() + "\n" +
                         "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level, isImportant);
            case CRITICAL_TAG -> "\n" +
                                 "-------------------> New Written <-------------------" + "\n" +
                                 "[Time]:    " + getTime() + "\n" +
                                 "[Thread]:  " + Thread.currentThread().getName() + "\n" +
                                 "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level, isImportant) +
                                 "-------------------> End Written <-------------------" + "\n";
            case CRITICAL -> "\n" +
                             "[Time]:    " + getTime() + "\n" +
                             "[Thread]:  " + Thread.currentThread().getName() + "\n" +
                             "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level, isImportant);
            case STANDARD_TAG -> "\n" +
                                 "-------------------> New Written <-------------------" + "\n" +
                                 "[Time]:    " + getTime() + "\n" +
                                 "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level, isImportant) +
                                 "-------------------> End Written <-------------------" + "\n";
            case STANDARD -> "\n" +
                             "[Time]:    " + getTime() + "\n" +
                             "[Msg]: " + "\n" + getPrintInWriteMsg(msg, level, isImportant);
            case SIMPLE_TAG -> "\n" +
                               "-------------------> New Written <-------------------" + "\n" +
                               "[Time]:    " + getTime() + "\n" +
                               getPrintInWriteMsg(msg, level, isImportant) +
                               "-------------------> End Written <-------------------" + "\n";
            case SIMPLE -> "\n" +
                           "[Time]:    " + getTime() + "\n" +
                           getPrintInWriteMsg(msg, level, isImportant);
            case MINIMAL_TAG -> "\n" +
                                "-------------------> New Written <-------------------" + "\n" +
                                "[ " + getTime() + " ] \n" + getPrintInWriteMsg(msg, level, isImportant) +
                                "-------------------> End Written <-------------------" + "\n";
            case MINIMAL -> "\n" +
                            "[" + getTime() + "] \n" + getPrintInWriteMsg(msg, level, isImportant);
            case SINGLE_TAG -> "\n" +
                               "-------------------> New Written <-------------------" + "\n" +
                               "[" + getTime() + "] " + getPrintInWriteMsg(msg, level, isImportant) +
                               "-------------------> End Written <-------------------" + "\n";
            case SINGLE -> "[" + getTime() + "] " + getPrintInWriteMsg(msg, level, isImportant);
        };
    }

    @NonNull
    private String fullTagLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre = "==================== New Log ====================" + "\n" +
                     "↓[ Level: " + level.getValue() + " ]" + (isImportant ? " [Important]" : "") + "↓\n" +
                     "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n" +
                     "↓[ ClassName: " + mSte.getClassName() + " ]↓" + "\n" +
                     "↓[ MethodName: " + mSte.getMethodName() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String criticalTagLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre = "==================== New Log ====================" + "\n" +
                     "↓[ Level: " + level.getValue() + " ]" + (isImportant ? " [Important]" : "") + "↓\n" +
                     "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]" + "↓\n" +
                     "↓[ MethodName: " + mSte.getMethodName() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String standardTagLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre = "==================== New Log ====================" + "\n" +
                     "↓[ Level: " + level.getValue() + " ]" + (isImportant ? " [Important]" : "") + "↓\n" +
                     "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    private String simpleTagLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre = "==================== New Log ====================" + "\n" +
                     "↓[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "]";
        pre += (isImportant ? " [Important]" : "") + "↓\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String minimalTagLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre = "==================== New Log ====================" + "\n" +
                     "[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "]";
        pre += (isImportant ? " [Important]" : "") + "\n";
        String content = "[Msg: " + msg + "]\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String singleTagLogString(String msg, LogLevel level, boolean isImportant) {
        String pre = "==================== New Log ====================" + "\n" +
                     "[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "] ";
        pre += isImportant ? "[Important]" : "";
        String content = "[" + msg + "]\n";
        String end = "==================== End Log ====================" + "\n";
        return pre + content + end;
    }

    @NonNull
    private String fullLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre = "↓[ Level: " + level.getValue() + " ]" + (isImportant ? " [Important]" : "") + "↓\n" +
                     "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n" +
                     "↓[ ClassName: " + mSte.getClassName() + " ]↓" + "\n" +
                     "↓[ MethodName: " + mSte.getMethodName() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        return pre + content;
    }

    @NonNull
    private String criticalLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre =
                "↓[ Level: " + level.getValue() + " ]" + (isImportant ? " [Important]" : "") + "↓\n" +
                "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]↓" + "\n" +
                "↓[ MethodName: " + mSte.getMethodName() + " ]↓" + "\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        return pre + content;
    }

    @NonNull
    private String standardLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre =
                "↓[ Level: " + level.getValue() + " ]" + (isImportant ? " [Important]" : "") + "↓\n" +
                "↓[ Line: " + mSte.getFileName() + ":" + mSte.getLineNumber() + " ]";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        return pre + content;
    }

    private String simpleLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre = "↓[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "]";
        pre += isImportant ? " [Important]↓\n" : "↓\n";
        String content = "→[\n\tMsg: " + msg + "\n ]←\n";
        return pre + content;
    }

    @NonNull
    private String minimalLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        String pre = "[" + level.getValue() + "] [" + mSte.getFileName() + ":" + mSte.getLineNumber() + "]";
        pre += (isImportant ? " [Important]" : "") + "\n";
        String content = "[Msg: " + msg + "]\n";
        return pre + content;
    }

    @NonNull
    private String singleLogString(String msg, @NonNull LogLevel level, boolean isImportant) {
        return "[" + level.getValue() + "] " +
               "[" + mSte.getFileName() + ":" + mSte.getLineNumber() + "] " +
               (isImportant ? "[Important] " : "") +
               "[" + msg + "]\n";
    }
}

//    格式化后复制回去增加阅读性
//    public static void v(String msg) { log(LogLevel.V, msg); }
//    public static void d(String msg) { log(LogLevel.D, msg); }
//    public static void i(String msg) { log(LogLevel.I, msg); }
//    public static void w(String msg) { log(LogLevel.W, msg); }
//    public static void w(String msg, boolean isImportant) { log(LogLevel.W, msg, isImportant); }
//    public static void e(String msg) { log(LogLevel.E, msg); }
//    public static void e(String msg, Throwable tr) { log(LogLevel.E, msg, tr); }
//    public static void e(String msg, boolean isImportant) { log(LogLevel.E, msg, isImportant); }
//    public static void e(String msg, Throwable tr, boolean isImportant) { log(LogLevel.E, msg, tr, isImportant); }
//    public static void wtf(String msg) { log(LogLevel.WTF, msg); }
//    public static void wtf(String msg, Throwable tr) { log(LogLevel.WTF, msg, tr); }
//    public static void wtf(String msg, boolean isImportant) { log(LogLevel.WTF, msg, isImportant); }
//    public static void wtf(String msg, Throwable tr, boolean isImportant) { log(LogLevel.WTF, msg, tr, isImportant); }
