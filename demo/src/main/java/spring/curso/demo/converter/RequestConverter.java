package spring.curso.demo.converter;

import org.apache.commons.lang3.StringUtils;

public class RequestConverter {
    public static boolean isNumeric(String val){
        if (StringUtils.isEmpty(val))
            return false;

        String number = val.replace(",", ".");
        return number.matches("[-+]?[0-9]*\\.?[0-9]+");
    }

    public static Double strToDouble(String strNumber) {
        String number = strNumber.replaceAll(",", ".");
        return Double.parseDouble(number);
    }

    public static Long strToLong(String strNumber) {
        String number = strNumber.replaceAll(",", ".");
        return Long.parseLong(number);
    }

}
