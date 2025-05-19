package com.sef.ide.voeditor;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.jface.dialogs.ProgressMonitorDialog;
import org.eclipse.jface.operation.IRunnableWithProgress;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Shell;

import com.sef.ide.voeditor.util.ExcelGenernate;
import com.sef.ide.voeditor.util.FileGenernate;
import com.sef.ide.voeditor.vo.FieldMeta;
import com.sef.ide.voeditor.vo.FileInfo;

/**
 * <pre>
 * 1.개요          : GenerationRunner 상태창 Runner
 * 2.처리내용       : 엑셀 및 파일 생성시 진행상태창을 보여준다
 * </pre>
 * @ClassName     : GenerationRunner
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
public class GenerationRunner {

	/**
	 * 엑셀다운로드
	 * @param fileName
	 * @param metaList
	 */
    public static void generateExcelWithProgress(String fileName, List<FieldMeta> metaList) {
        IRunnableWithProgress runnable = new IRunnableWithProgress() {
            @Override
            public void run(IProgressMonitor monitor) throws InvocationTargetException, InterruptedException {
                try {
                    monitor.beginTask("엑셀 파일 생성 중", 100);
                    ExcelGenernate excelGenerator = new ExcelGenernate(monitor);

                    monitor.subTask("엑셀 파일 저장 시작...");
                    excelGenerator.writeTempExcel(fileName, metaList);

                    monitor.worked(100);
                } catch (Exception e) {
                    throw new InvocationTargetException(e);
                } finally {
                    monitor.done();
                }
            }
        };

        // ProgressMonitorDialog를 사용하여 작업 실행
        ProgressMonitorDialog dialog = new ProgressMonitorDialog(Display.getDefault().getActiveShell());
        try {
            dialog.run(true, true, runnable);  // modal: true, cancelable: true
        } catch (InvocationTargetException | InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * VO class 파일생성
     * @param clsFile
     * @param fieldList
     * @param fileInfo
     * @param shell
     */
    public static void generateFileWithProgress(File clsFile, List<FieldMeta> fieldList, FileInfo fileInfo, Shell shell) {
        IRunnableWithProgress runnable = new IRunnableWithProgress() {
            @Override
            public void run(IProgressMonitor monitor) throws InvocationTargetException, InterruptedException {
                try {
                    monitor.beginTask("VO 파일 생성 중", 100);
                    FileGenernate fileGenernate = new FileGenernate(monitor);

                    monitor.subTask("VO 파일 저장 시작...");
                    fileGenernate.genernateFile(clsFile, fieldList, fileInfo, shell);
//                    fileGenernate.genernateFile(fieldList, fileInfo);

                    monitor.worked(100);
                } catch (Exception e) {
                    throw new InvocationTargetException(e);
                } finally {
                    monitor.done();
                }
            }
        };

        // ProgressMonitorDialog를 사용하여 작업 실행
        ProgressMonitorDialog dialog = new ProgressMonitorDialog(Display.getDefault().getActiveShell());
        try {
            dialog.run(true, true, runnable);  // modal: true, cancelable: true
        } catch (InvocationTargetException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
