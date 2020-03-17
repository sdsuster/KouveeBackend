package com.example.Kouvee.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateFormatter {
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy");
    public static String format(Date date){
        return dateFormat.format(date);
    }

}
