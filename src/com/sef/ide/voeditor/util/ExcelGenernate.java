package com.sef.ide.voeditor.util;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.eclipse.core.runtime.IProgressMonitor;

import com.sef.ide.voeditor.providers.FieldMetaColumnLabelProvider;
import com.sef.ide.voeditor.tag.EditorGridProp;
import com.sef.ide.voeditor.vo.FieldMeta;

/**
 * <pre>
 * 1.개요          : VOEditor ExcelDownLoad
 * 2.처리내용       : Meta Data Excel Download
 * </pre>
 * @ClassName     : ExcelGenernate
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
public class ExcelGenernate {
	private IProgressMonitor monitor;
	
	public ExcelGenernate(IProgressMonitor monitor) {
		this.monitor = monitor;
	}

	/**
	 * Excel Download 처리
	 * @param fileName
	 * @param listData
	 * @throws Exception
	 */
	public void writeTempExcel(String fileName, List<FieldMeta> listData) throws Exception {
		
        File tempFile = File.createTempFile(fileName, ".xlsx");
        System.out.println("[생성시작]엑셀파일명 : " + tempFile.getAbsolutePath());

        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            XSSFSheet sheet = workbook.createSheet("Data");
            XSSFFont fontOfGothic = workbook.createFont();
            fontOfGothic.setFontName("맑은 고딕");

            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);
            headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            headerStyle.setFont(fontOfGothic);

            CellStyle dataStyle = workbook.createCellStyle();
            dataStyle.setBorderTop(BorderStyle.THIN);
            dataStyle.setBorderBottom(BorderStyle.THIN);
            dataStyle.setBorderLeft(BorderStyle.THIN);
            dataStyle.setBorderRight(BorderStyle.THIN);
            dataStyle.setFont(fontOfGothic);

            int rowId = 0;
            int headerCols = 0;
            int nextRowId = rowId + 1;
            XSSFRow row = sheet.createRow(rowId);
            int cellId = 0;

            for (String headerName : EditorGridProp.HEADER_NAME.getDefaultArr()) {
                String entry = headerName;
                XSSFCell cell = row.createCell(cellId++);
                cell.setCellValue(entry);
                cell.setCellStyle(headerStyle);
            }

            monitor.worked(10); // 10% 진행

            System.out.println("[헤더생성완료]");

            int i;
            for (i = 0; i < listData.size(); ++i) {
                row = sheet.createRow(nextRowId++);
                cellId = 0;
                FieldMeta fm = listData.get(i);

                for(int j=0 ; j < EditorGridProp.HEADER_NAME.getDefaultArr().length ; j++) {
                    String entryData = new FieldMetaColumnLabelProvider(j).getText(fm);
                    XSSFCell cell = row.createCell(cellId++);
                    cell.setCellValue(entryData);
                    cell.setCellStyle(dataStyle);					
                }
                monitor.worked(80 / listData.size()); // 데이터 행 추가 시 진행 상황 갱신
            }

            System.out.println("[데이터생성완료]");

            for (i = 0; i < headerCols; ++i) {
                sheet.autoSizeColumn(i);
                sheet.setColumnWidth(i, sheet.getColumnWidth(i));
            }

            System.out.println("[셀 넓이 조정완료]");
            try (FileOutputStream fos = new FileOutputStream(tempFile, false)) {
                workbook.write(fos);
            }

            monitor.worked(10); // 남은 10% 진행
        }

        System.out.println("[생성완료]엑셀파일명 : " + tempFile.getAbsolutePath());
        Runtime.getRuntime().exec("explorer.exe " + tempFile.getAbsolutePath());
    }
}
