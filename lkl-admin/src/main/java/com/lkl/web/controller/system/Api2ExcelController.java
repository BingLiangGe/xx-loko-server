package com.lkl.web.controller.system;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.lkl.common.config.RuoYiConfig;
import com.lkl.common.core.controller.BaseController;
import com.lkl.common.core.domain.AjaxResult;
import com.lkl.common.utils.StringUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.springframework.web.bind.annotation.*;
import com.alibaba.fastjson2.JSON;


import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

@RestController
@RequestMapping("/system/api2excel")
public class Api2ExcelController extends BaseController{

//    private static final String API_URL = "https://data.szns.gov.cn/route/hffegg/zhuoxun_register_api/educationHealthcare/shekangList";
//    String API_URL  ="http://localhost:8080/hotel/group/list";
    // accessToken 值
    private static final String ACCESS_TOKEN = "7a5dfb85-2b2c-4746-a4a4-58c60fc39729";
//    @RequestParam String API_URL,
    @GetMapping("/excel1")
    public AjaxResult exportToExcel(
            @RequestParam String API_URL,
            @RequestParam int pageIndex,
            @RequestParam int pageSize,
            HttpServletResponse response) throws IOException {

        // 构造 GET 请求 URL
        String url = API_URL + "?pageIndex=" + pageIndex + "&pageSize=" + pageSize;
//        String url = API_URL + "?pageNum=1&pageSize=10";


        System.out.println(url);
        // 创建 HTTP 客户端
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            // 设置 headers
            request.setHeader("accessToken", ACCESS_TOKEN);
            String t="eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJleHBpcmUiOjE3MzM4NzQxNDEyNDUsInVzZXJUeXBlIjoxLCJ1c2VySWQiOjJ9.bht_oG8qNu6i75EBlep2zOfd63e-kc75qgotIr09rwc";
//            request.setHeader("token", t);

            // 发送请求
            CloseableHttpResponse httpResponse = httpClient.execute(request);
            HttpEntity entity = httpResponse.getEntity();

            try
            {
                String path="";
                if (entity != null) {
                    String result = EntityUtils.toString(entity);

                    // 解析 JSON 数据
                    JSONObject jsonObject = JSON.parseObject(result);
                    JSONArray dataList = jsonObject.getJSONArray("data"); // 假设数据在 data 字段里
//                    JSONArray dataList = jsonObject.getJSONArray("rows"); // 假设数据在 data 字段里

                    if(ObjectUtils.isEmpty(dataList)) return  AjaxResult.success(jsonObject);
                    // 写入 Excel
                    Workbook workbook = new XSSFWorkbook();
                    Sheet sheet = workbook.createSheet("SheKang List");

                    // 表头
                    Row headerRow = sheet.createRow(0);
                    for (int i = 0; i < dataList.getJSONObject(0).keySet().size(); i++) {
                        Cell cell = headerRow.createCell(i);
                        cell.setCellValue(dataList.getJSONObject(0).keySet().toArray()[i].toString());
                    }

                    // 数据行
                    int rowNum = 1;
                    for (Object obj : dataList) {
                        JSONObject item = (JSONObject) obj;
                        Row row = sheet.createRow(rowNum++);
                        int colNum = 0;
                        for (Object value : item.values()) {
                            Cell cell = row.createCell(colNum++);
                            if (value instanceof String)
                                cell.setCellValue((String) value);
                            else if (value instanceof Number)
                                cell.setCellValue(((Number) value).doubleValue());
                            else
                                if(ObjectUtils.isNotEmpty(value))
                                  cell.setCellValue(value.toString());
                                else
                                    cell.setCellValue("");
                        }
                    }

                    // 输出 Excel 到浏览器下载
//                String fileName = URLEncoder.encode("shekang_list_page_" + pageIndex, "UTF-8");
//                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//                response.setHeader("Content-Disposition", "attachment; filename=" + fileName + ".xlsx");

                    // 保存到本地文件
                    String fileName = "shekang_list_page_" + pageIndex + "_" + System.currentTimeMillis() + ".xlsx";
                    String baseDir = RuoYiConfig.getProfile();
                    path=baseDir+"/"+fileName;
                    File file = new File(path);
                    try (FileOutputStream fos = new FileOutputStream(file)) {
                        workbook.write(fos);
                    }

                    System.out.println("Excel 文件已保存: " + file.getAbsolutePath());

//                    workbook.write(response.getOutputStream());
                    workbook.close();
                }
                return success("导出成功："+path);
            }
            catch (IOException e)
            {
                return AjaxResult.error(e.getMessage());
            }


        }
    }
}