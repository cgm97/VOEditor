package com.sef.ide.voeditor.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;

import com.sef.ide.voeditor.RPMConnectActivator;
import com.sef.ide.voeditor.tag.DialogGridProp;

/**
 * <pre>
 * 1.개요          : RPM System 통신
 * 2.처리내용       : 쿼리 및 엑셀다운로드 등등
 * </pre>
 * @ClassName     : RPMConnection.java
 * @date          : 2024. 10. 22.
 * @author        : ChoiKyuMin
 * @history       :
 * ----------------------------------------------------------------------------
 *   변경일         작성자                     변경내용
 * ----------------------------------------------------------------------------
 * 2024. 10. 22.  ChoiKyuMin       			최초작성
 * ----------------------------------------------------------------------------
 *
 */
public class RPMConnection {

	/**
	 * RPM Servcer Connection (Meta Data Select)
	 * @return
	 */
	public static String selectMetaURL(String searchText, int searchType, int serverType) throws Exception {
		
		StringBuilder response = new StringBuilder();
		try {
	
			String rpsURL = "";
			if("LOCAL".equals(DialogGridProp.COMMBOBOX_SEARCH_PANEL.getNameArr()[serverType])) {
				rpsURL = RPMConnectActivator.getDefault().getPreferenceStore().getString("RPMConnetion_LOC_RPS_URL");
			} else {
				rpsURL = RPMConnectActivator.getDefault().getPreferenceStore().getString("RPMConnetion_DEV_RPS_URL");
			}
			// 요청을 보낼 URL 설정
			URL url = new URL(rpsURL + RPMConnectActivator.getDefault().getPreferenceStore().getString("RPMConnetion_GET_MetaColumns_ACTION"));
	
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	
			// Connection 타임아웃 설정 (연결 시도 시간)
			connection.setConnectTimeout(10000);
			// Read 타임아웃 설정 (서버 응답을 기다리는 시간)
			connection.setReadTimeout(15000); // 15초 (15000밀리초)
	
			// 요청 방식 설정: POST
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json; utf-8");
			connection.setRequestProperty("Accept", "application/json");
			connection.setDoOutput(true);
	
			// RequestBody에 넣을 데이터 (SEARCH_VALUE: TB_BCMM_CMCD, SEARCH_TYPE: TABLE)
			String jsonInputString = "{\"SEARCH_VALUE\": \""+searchText+"\", \"SEARCH_TYPE\":\""+DialogGridProp.COMMBOBOX_TYPE_PANEL.getNameArr()[searchType]+"\"}";
	
			// 데이터 전송
			OutputStream os = connection.getOutputStream();
		    byte[] input = jsonInputString.getBytes("utf-8");
		    os.write(input, 0, input.length);
	
			// 응답 코드 확인
			int responseCode = connection.getResponseCode();
			System.out.println("POST Response Code :: " + responseCode);
	
			// 응답 본문을 읽어오기
			BufferedReader br;
			if (responseCode == HttpURLConnection.HTTP_OK) { // 성공
				br = new BufferedReader(new InputStreamReader(connection.getInputStream(), "utf-8"));
			} else { // 에러
				br = new BufferedReader(new InputStreamReader(connection.getErrorStream(), "utf-8"));
			}
	
			// 응답 내용을 StringBuilder로 읽어들이기
			String responseLine;
			while ((responseLine = br.readLine()) != null) {
			    response.append(responseLine.trim());
			}
		} catch (ConnectException e) {
		    e.printStackTrace();
		    response.append("서버에 연결할 수 없습니다. 서버가 응답하지 않거나 연결이 거부되었습니다.");
		} catch (MalformedURLException e) {
		    e.printStackTrace();
		    response.append("URL 형식이 잘못되었습니다.");
		} catch (SocketTimeoutException e) {
		    e.printStackTrace();
		    response.append("서버와의 연결 또는 응답 시간이 초과되었습니다.");
		} catch (IOException e) {
		    e.printStackTrace();
		    response.append("입출력 오류가 발생했습니다.");
		} catch (Exception e) {
		    e.printStackTrace();
		    response.append("알 수 없는 오류가 발생했습니다.");
		}		
		return response.toString();
	}
}
