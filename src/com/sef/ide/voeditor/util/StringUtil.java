package com.sef.ide.voeditor.util;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;

import com.sef.ide.voeditor.tag.EditorGridProp;

/**
 * <pre>
 * 1.개요          : StringUtil
 * 2.처리내용       : 문자열 처리 유틸모음
 * </pre>
 * @ClassName     : StringUtil
 * @date          : 2024. 10. 28.
 * @author        : ChoiKyuMin
 * @history       :
 * ----------------------------------------------------------------------------
 *   변경일         작성자                     변경내용
 * ----------------------------------------------------------------------------
 * 2024. 10. 28.  ChoiKyuMin               최초작성 
 * ----------------------------------------------------------------------------
 * 
 */
public class StringUtil {
	/**
	  * 입력한 값이 null일 경우 null String을 return 한다.
	  *
	  * <pre>
	  *
	  * [사용 예제]
	  *
	  * NVL(null)    ===> ""
	  * NVL("abc  ")   ===> "abc"
	  *
	  * </pre>
	  *
	  * @param value
	  * @return String
	 */
	public static String nvl(String value) {
		return (value == null ? "" : value.trim());
	}
	
	 /**
	  * 빈값인지 체크
	  * @param value
	  * @return
	  */
	public static boolean isEmpty(String value) {
		return (value == null || "".equals(value) ? true : false);
	}

	/**
	 * <pre>
	 * 첫글자만 대/소 문자변경 true/false
	 * true -> aaaaa -> Aaaaa
	 * false -> AAAA -> aAAA
	 * </pre>
	 * @mathod        : changeFirstCharacterCase
	 * @date          : 2024. 9. 19.
	 * @author        : OU14230 / ChoiKyuMin
	 * @param str
	 * @param capitalize
	 * @return
	 */
	public static String changeFirstCharacterCase(String str, boolean capitalize) {
		if (str == null || str.length() == 0)
			return str;
		StringBuilder sb = new StringBuilder(str.length());
		if (capitalize)
			sb.append(Character.toUpperCase(str.charAt(0)));
		else
			sb.append(Character.toLowerCase(str.charAt(0)));

		sb.append(str.substring(1));

		return sb.toString();
	}
	
	/**
	 * snake_case를 camelCase로 변환
	 * @param snakeStr
	 * @return
	 */
	public static String changeSnakeToCamel(String snakeStr) {
		// snake_case 문자열을 소문자로 분할
        String[] parts = snakeStr.split("_");
        StringBuilder camelCaseStr = new StringBuilder(parts[0].toLowerCase());

        // 각 단어의 첫 글자를 대문자로 변환하고 연결
        for (int i = 1; i < parts.length; i++) {
            camelCaseStr.append(capitalize(parts[i]));
        }

        return camelCaseStr.toString();
	}
	
	/**
	 * 첫 글자를 대문자로 변환하는 헬퍼 메소드
	 * @param word
	 * @return
	 */
    private static String capitalize(String word) {
        if (word == null || word.isEmpty()) {
            return word;
        }
        return word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
    }
    
	/**
	 * 문자열의 길이를 맞추기 위해, 필요한 경우 공백( )으로 패딩을 추가하여 고정된 길이 우측패딩
	 * @param str
	 * @param length
	 * @return
	 */
	public static String padRight(String str, int length) {
	    return String.format("%-" + length + "s", str);
	}
	
    /**
     * 현재 날짜를 주어진 Format 의 String 으로 Return한다.
     *
     * <pre>
     *
     * [사용 예제]
     *
     * CDateUtil.getCurrentDateString("yyyy/MM/dd") ===> 2004/02/24
     * CDateUtil.getCurrentDateString("HH:mm:ss"));	===> 13:40:05
     * CDateUtil.getCurrentDateString("hh:mm:ss"));	===> 01:40:05
     *
     * format :  h        hour in am/pm (1~12)
     * format :  H        hour in day (0~23)
     *
     * </pre>
     *
     * @param format
     * @return java.lang.String
     */
    public static String getCurrentDateString(String format) {
        return formatTimestamp(getCurrentTimeStamp(), format, java.util.Locale.KOREA);
    }
    /**
     * 현재 날짜와 시각을 yyyy-MM-dd hh:mm:ss.fffffffff Format의 Timestamp 로 Return한다.
     *
     * <pre>
     *
     * [사용 예제]
     *
     * CDateUtil.getCurrentTimeStamp()	===> 2004-02-24 13:22:11.734
     *
     * </pre>
     *
     * @return Timestamp
     */
    public static Timestamp getCurrentTimeStamp() {
        return new Timestamp(new GregorianCalendar().getTime().getTime());
    }
    /**
     * Timestamp 형식의 날짜를 입력한 Format 과 Locale 에 따라 Formatting 한다.
     *
     * @param timestamp Timestamp 형식의 날짜
     * @param format SimpleDateFormat 에 적용할 format
     * @param locale 국가별 LOCALE
     * @return java.lang.String
     */
    public static String formatTimestamp(Timestamp timestamp, String format,
        java.util.Locale locale) {
      SimpleDateFormat formatter = new SimpleDateFormat(format, locale);
      return formatter.format(timestamp);
    }
    
    /**
     * str 값이 숫자인지 판단
     * @param input
     * @return
     */
    public static boolean isNumeric(String str) {
        return str != null && str.matches("-?\\d+(\\.\\d+)?");
    }
    
    /**
     * 필드명이 유효한지 검증하는 메서드
     *
     * @param fieldName 검증할 필드명
     * @return 유효하면 true, 아니면 false
     */
    public static boolean isValidFieldName(String fieldName) {
        if (fieldName == null || fieldName.isEmpty()) {
            return false;
        }

        // 소문자로 시작하고 알파벳, 숫자, 밑줄(_)만 포함하는지 확인
        String regex = "^[a-z][a-zA-Z0-9_]*$";
        return fieldName.matches(regex);
    }
    
 	/** 
 	 * 문자열이 숫자로만 구성되어 있는지 확인하고 숫자 형식으로 변환
 	 * @param input
 	 * @return
 	 */
    public static String formatToNumericString(String input) {
        if (input == null || input.isEmpty()) {
            return ""; // 입력이 null이거나 빈 문자열인 경우 빈 문자열 반환
        }

        // 문자열에서 공백 제거
        String trimmedInput = input.replaceAll("\\s", "");

        // 숫자가 아닌 값이 포함되어 있는지 확인
        if (!trimmedInput.matches("\\d+")) {
            throw new IllegalArgumentException("입력값은 숫자로만 구성되어야 합니다.");
        }

        // 맨 앞의 0 제거
        return trimmedInput.replaceFirst("^0+(?!$)", "");
    }
    
    /**
     * 메타 Str ' 와 space 공백(없음)치환
     * @param str
     * @return
     */
    public static String replaceMetaStr(String str) {   	
    	if(str == null || StringUtil.isEmpty(str)) {
    		return str;
    	}
    	return str.replace("'", "").replace(" ", "");
    }
    
    /**
     * VO 네이밍인지 체크
     * @param str
     * @return
     */
    public static boolean matchVoName(String str) {
    	return str.matches(".*("+String.join("|", EditorGridProp.META_TYPE.getDefaultArr())+").*");
    }
}
