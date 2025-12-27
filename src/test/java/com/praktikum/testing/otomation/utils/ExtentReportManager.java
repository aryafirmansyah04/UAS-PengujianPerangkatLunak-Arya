package com.praktikum.testing.otomation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.aventstack.extentreports.reporter.configuration.ViewName;

public class ExtentReportManager {
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            // lokasi penyimpanan Report
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter("reports/TestReport.html");

            // Konfigurasi tampilan grafik (Bar/Pie Chart)
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("UAS PPL - Demoblaze Automation Report");
            sparkReporter.config().setReportName("Hasil Pengujian Otomatis Demoblaze");
            sparkReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
            sparkReporter.viewConfigurer()
                    .viewOrder()
                    .as(new ViewName[] {
                            ViewName.DASHBOARD,
                            ViewName.TEST,
                            ViewName.CATEGORY,
                            ViewName.AUTHOR
                    })
                    .apply();

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            // Informasi Sistem untuk Laporan BAB VI
            extent.setSystemInfo("Project Name", "Demoblaze Automation UAS");
            extent.setSystemInfo("Tester", "Arya Firmansyah");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("OS", "MacBook Air M4");
            extent.setSystemInfo("JDK Version", "21");
        }
        return extent;
    }
}