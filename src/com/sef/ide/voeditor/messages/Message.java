package com.sef.ide.voeditor.messages;

import org.eclipse.osgi.util.NLS;

/**
 * <pre>
 * 1.개요          : VOEditor Message
 * 2.처리내용       : plugIn에서 사용되는 메시지 모음 (Message.properties)
 * </pre>
 * @ClassName     : Message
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
public class Message extends NLS {

    private static final String BUNDLE_NAME = Message.class.getName(); // properties 파일 경로

    public static String editor_class_name;
    public static String editor_ko_class_name;
    public static String editor_pakage_name;
    public static String editor_author;
    public static String editor_description;
    public static String editor_btn_save;
    public static String editor_btn_save_err;
    public static String editor_btn_clear;
    public static String editor_btn_clear_err;
    public static String editor_btn_Meta;
    public static String editor_btn_Excel;
    public static String editor_btn_save_suc;
    public static String dialog_type_select_title;
    public static String dialog_type_select_msg;
    public static String dialog_primitive_select;
    public static String dialog_meta;
    public static String dialog_meta_table_name;
    public static String dialog_meta_search;
    public static String dialog_meta_select;
    public static String dialog_meta_search_err;
    public static String dialog_meta_save;
    public static String btn_search;
    public static String btn_add;
    public static String btn_delete;
    public static String wizard_title;
    public static String wizard_description;
    public static String wizard_type_name_vaild;
    public static String tableName;
    public static String tableComment;
    public static String colName;
    public static String colComment;
    public static String dataType;
    public static String dataLength;
    public static String dataScale;
    public static String nullAble;
    public static String initValue;
    
    static {
        // 메시지 번들을 초기화
        NLS.initializeMessages(BUNDLE_NAME, Message.class);
    }

    private Message() {
        // 인스턴스화 방지
    }
}