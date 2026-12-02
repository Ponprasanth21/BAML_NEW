package com.bornfire.Services;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bornfire.entity.T4AccReport;
import com.bornfire.entity.T4AccReportsRep;
import com.bornfire.entity.T4Report;
import com.bornfire.entity.T4ReportsRep;
import com.bornfire.entity.t11.T11DetailRep;
import com.bornfire.entity.t11.T11Details;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;

@Service
@ConfigurationProperties("output")
@Transactional
public class InputReportRejectServices {
	@Autowired
	SessionFactory sessionFactory;

	@Autowired
	T4AccReportsRep t4AccReportRep;

	@Autowired
	T4ReportsRep t4ReportRep;

	@Autowired
	T11DetailRep t11DetailRep;

	@Autowired
	DataSource srcdataSource;

	private static final Logger logger = LoggerFactory.getLogger(InputReportRejectServices.class);

	public String addlist(T4Report t4Report, T4AccReport t4AccReport, T11Details t11Details, String formmode)
			throws ParseException {

		String msg = "";
		if (formmode != null && formmode.contains(",")) {
			formmode = formmode.split(",")[0].trim();
		}
		if (formmode != null && formmode.contains("CustomerAdd")) {
			T4Report up = t4Report;
			up.setReport_code("T4");
			if (up.getSrl_no() == null || up.getSrl_no().trim().isEmpty()) {
				up.setSrl_no(getT4SrlNo());
			}
			if (up.getEntity_flg() == null) {
				up.setEntity_flg('N');
			}
			if (up.getDel_flg() == null) {
				up.setDel_flg('N');
			}
			if (up.getModify_flg() == null) {
				up.setModify_flg('N');
			}
			if (up.getEntry_user() == null || up.getEntry_user().trim().isEmpty()) {
				up.setEntry_user("ADMIN");
			}
			if (up.getEntry_time() == null) {
				up.setEntry_time(new Date());
			}
			if (up.getReport_date() == null) {
				up.setReport_date(new Date());
			}
			t4ReportRep.save(up);
			msg = "Added Successfully";
		} else if (formmode != null && formmode.contains("AccountAdd")) {
			T4AccReport up = t4AccReport;
			up.setReport_code("T4");
			if (up.getSrl_no() == null || up.getSrl_no().trim().isEmpty()) {
				up.setSrl_no(getAccSrlNo());
			}
			if (up.getEntity_flg() == null) {
				up.setEntity_flg('N');
			}
			if (up.getDel_flg() == null) {
				up.setDel_flg('N');
			}
			if (up.getModify_flg() == null) {
				up.setModify_flg('N');
			}
			if (up.getEntry_user() == null || up.getEntry_user().trim().isEmpty()) {
				up.setEntry_user("ADMIN");
			}
			if (up.getEntry_time() == null) {
				up.setEntry_time(new Date());
			}
			if (up.getReport_date() == null) {
				up.setReport_date(new Date());
			}
			t4AccReportRep.save(up);
			msg = "Added Successfully";
		} else if (formmode != null && (formmode.contains("TransactionAdd") || formmode.contains("TransactionAdd1"))) {
			T11Details up = t11Details;
			up.setReport_code("T11");
			if (up.getSrl_no() == null || up.getSrl_no().trim().isEmpty()) {
				up.setSrl_no(getTranSrlNo());
			}
			if (up.getEntity_flg() == null) {
				up.setEntity_flg('N');
			}
			if (up.getDel_flg() == null) {
				up.setDel_flg('N');
			}
			if (up.getModify_flg() == null) {
				up.setModify_flg('N');
			}
			if (up.getEntry_user() == null || up.getEntry_user().trim().isEmpty()) {
				up.setEntry_user("ADMIN");
			}
			if (up.getEntry_date() == null) {
				up.setEntry_date(new Date());
			}
			if (up.getReport_date() == null) {
				up.setReport_date(new Date());
			}
			if (up.getReport_name() == null) {
				up.setReport_name(new Date());
			}
			if (up.getTran_date() == null) {
				up.setTran_date(new Date());
			}
			if (up.getPart_tran_id() == null) {
				up.setPart_tran_id(new BigDecimal(1));
			}
			t11DetailRep.save(up);
			msg = "Added Successfully";
		}
		return msg;
	}

	public File getCustFile(String report_code) throws FileNotFoundException, JRException, SQLException {
		String fileName = report_code + "_" + "Report";
		String path = fileName + ".pdf";
		File outputFile;
		logger.info("Getting Output file :" + report_code);
		try {
			InputStream fileStream = this.getClass().getResourceAsStream("/static/jasper/AmlJasper/T4/T4.jasper");
			HashMap<String, Object> map = new HashMap<String, Object>();
			JasperReport jr = (JasperReport) JRLoader.loadObject(fileStream);
			map.put("REPORT_CODE", report_code);
			JasperPrint jp = JasperFillManager.fillReport(jr, map, srcdataSource.getConnection());
			JasperExportManager.exportReportToPdfFile(jp, path);
			logger.info("PDF File exported");
		} catch (Exception e) {
			logger.error("Error in getCustFile", e);
		}
		outputFile = new File(path);
		return outputFile;
	}

	public File getAcctFile(String report_code) throws FileNotFoundException, JRException, SQLException {
		String fileName = report_code + "_" + "Report";
		String path = fileName + ".pdf";
		File outputFile;
		logger.info("Getting Output file :" + report_code);
		try {
			InputStream fileStream = this.getClass().getResourceAsStream("/static/jasper/AmlJasper/T4/T4.jasper");
			HashMap<String, Object> map = new HashMap<String, Object>();
			JasperReport jr = (JasperReport) JRLoader.loadObject(fileStream);
			map.put("REPORT_CODE", report_code);
			JasperPrint jp = JasperFillManager.fillReport(jr, map, srcdataSource.getConnection());
			JasperExportManager.exportReportToPdfFile(jp, path);
			logger.info("PDF File exported");
		} catch (Exception e) {
			logger.error("Error in getAcctFile", e);
		}
		outputFile = new File(path);
		return outputFile;
	}

	public File getFile(String formmode, String filetype, String reportid)
			throws FileNotFoundException, JRException, SQLException {
		String fileName = reportid + "_" + "Report";
		File outputFile;
		List<T4Report> list = t4ReportRep.findAll();
		try {
			if (filetype != null && filetype.equalsIgnoreCase("excel")) {
				outputFile = new File(fileName + ".xlsx");
				generateCustomerExcel(outputFile, list);
			} else {
				outputFile = new File(fileName + ".pdf");
				generateCustomerPdf(outputFile, list);
			}
		} catch (Exception e) {
			logger.error("Error generating Customer rejection export", e);
			outputFile = new File(fileName + (filetype != null && filetype.equalsIgnoreCase("excel") ? ".xlsx" : ".pdf"));
		}
		return outputFile;
	}

	public File getAccFile(String formmode, String filetype, String reportid)
			throws FileNotFoundException, JRException, SQLException {
		String fileName = reportid + "_" + "Report";
		File outputFile;
		List<T4AccReport> list = t4AccReportRep.findAll();
		try {
			if (filetype != null && filetype.equalsIgnoreCase("excel")) {
				outputFile = new File(fileName + ".xlsx");
				generateAccountExcel(outputFile, list);
			} else {
				outputFile = new File(fileName + ".pdf");
				generateAccountPdf(outputFile, list);
			}
		} catch (Exception e) {
			logger.error("Error generating Account rejection export", e);
			outputFile = new File(fileName + (filetype != null && filetype.equalsIgnoreCase("excel") ? ".xlsx" : ".pdf"));
		}
		return outputFile;
	}

	public File getTranFile(String formmode, String filetype, String reportid)
			throws FileNotFoundException, JRException, SQLException {
		String fileName = reportid + "_" + "Report";
		File outputFile;
		List<T11Details> list = t11DetailRep.findAll();
		try {
			if (filetype != null && filetype.equalsIgnoreCase("excel")) {
				outputFile = new File(fileName + ".xlsx");
				generateTransactionExcel(outputFile, list);
			} else {
				outputFile = new File(fileName + ".pdf");
				generateTransactionPdf(outputFile, list);
			}
		} catch (Exception e) {
			logger.error("Error generating Transaction rejection export", e);
			outputFile = new File(fileName + (filetype != null && filetype.equalsIgnoreCase("excel") ? ".xlsx" : ".pdf"));
		}
		return outputFile;
	}

	private void generateCustomerExcel(File file, List<T4Report> list) throws Exception {
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet("Customer Rejections");
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		XSSFCellStyle titleStyle = wb.createCellStyle();
		XSSFFont titleFont = wb.createFont();
		titleFont.setFontHeightInPoints((short) 13);
		titleFont.setBold(true);
		titleFont.setColor(new XSSFColor(new java.awt.Color(56, 98, 118)));
		titleStyle.setFont(titleFont);
		titleStyle.setAlignment(HorizontalAlignment.CENTER);

		XSSFCellStyle headerStyle = wb.createCellStyle();
		XSSFFont headerFont = wb.createFont();
		headerFont.setFontHeightInPoints((short) 10);
		headerFont.setBold(true);
		headerFont.setColor(IndexedColors.WHITE.getIndex());
		headerStyle.setFont(headerFont);
		headerStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(56, 98, 118)));
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setAlignment(HorizontalAlignment.CENTER);
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setBorderRight(BorderStyle.THIN);

		XSSFCellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(BorderStyle.THIN);
		cellStyle.setBorderTop(BorderStyle.THIN);
		cellStyle.setBorderLeft(BorderStyle.THIN);
		cellStyle.setBorderRight(BorderStyle.THIN);

		XSSFRow titleRow = sheet.createRow(0);
		XSSFCell titleCell = titleRow.createCell(0);
		titleCell.setCellValue("Table 4: New Customer Applications Rejected");
		titleCell.setCellStyle(titleStyle);
		sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 6));

		XSSFRow dateRow = sheet.createRow(1);
		XSSFCell dateCell = dateRow.createCell(0);
		dateCell.setCellValue("Report Generated On: " + sdf.format(new Date()));

		String[] headers = { "SRL No", "Customer Name", "Customer Type", "Date Of Application", "Reason For Rejection",
				"Date Of Rejection", "Remarks" };
		XSSFRow headerRow = sheet.createRow(3);
		for (int i = 0; i < headers.length; i++) {
			XSSFCell cell = headerRow.createCell(i);
			cell.setCellValue(headers[i]);
			cell.setCellStyle(headerStyle);
		}

		int rowIdx = 4;
		if (list != null && !list.isEmpty()) {
			for (T4Report r : list) {
				XSSFRow row = sheet.createRow(rowIdx++);
				createCell(row, 0, r.getSrl_no(), cellStyle);
				createCell(row, 1, r.getCust_name(), cellStyle);
				createCell(row, 2, r.getCust_type(), cellStyle);
				createCell(row, 3, r.getDate_of_appl() != null ? sdf.format(r.getDate_of_appl()) : "", cellStyle);
				createCell(row, 4, r.getReason_reject(), cellStyle);
				createCell(row, 5, r.getDate_of_rej() != null ? sdf.format(r.getDate_of_rej()) : "", cellStyle);
				createCell(row, 6, r.getRemarks(), cellStyle);
			}
		}

		for (int i = 0; i < headers.length; i++) {
			sheet.autoSizeColumn(i);
		}

		FileOutputStream out = new FileOutputStream(file);
		wb.write(out);
		out.close();
		wb.close();
	}

	private void generateCustomerPdf(File file, List<T4Report> list) throws Exception {
		Document doc = new Document(PageSize.A4.rotate(), 20, 20, 20, 20);
		PdfWriter.getInstance(doc, new FileOutputStream(file));
		doc.open();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13, new java.awt.Color(56, 98, 118));
		Paragraph title = new Paragraph("Table 4: New Customer Applications Rejected", titleFont);
		title.setAlignment(Element.ALIGN_CENTER);
		doc.add(title);

		Font dateFont = FontFactory.getFont(FontFactory.HELVETICA, 8, java.awt.Color.GRAY);
		Paragraph datePara = new Paragraph("Generated On: " + sdf.format(new Date()), dateFont);
		datePara.setAlignment(Element.ALIGN_RIGHT);
		datePara.setSpacingAfter(10);
		doc.add(datePara);

		String[] headers = { "SRL No", "Customer Name", "Customer Type", "Date Of Application", "Reason For Rejection",
				"Date Of Rejection", "Remarks" };
		PdfPTable table = new PdfPTable(headers.length);
		table.setWidthPercentage(100);
		table.setWidths(new float[] { 10f, 20f, 15f, 13f, 18f, 12f, 12f });

		Font thFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, java.awt.Color.WHITE);
		for (String h : headers) {
			PdfPCell cell = new PdfPCell(new Phrase(h, thFont));
			cell.setBackgroundColor(new java.awt.Color(56, 98, 118));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
			cell.setPadding(4);
			table.addCell(cell);
		}

		Font tdFont = FontFactory.getFont(FontFactory.HELVETICA, 7, java.awt.Color.BLACK);
		boolean alt = false;
		if (list != null && !list.isEmpty()) {
			for (T4Report r : list) {
				java.awt.Color bg = alt ? new java.awt.Color(245, 247, 249) : java.awt.Color.WHITE;
				alt = !alt;
				addPdfCell(table, r.getSrl_no(), tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getCust_name(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getCust_type(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getDate_of_appl() != null ? sdf.format(r.getDate_of_appl()) : "", tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getReason_reject(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getDate_of_rej() != null ? sdf.format(r.getDate_of_rej()) : "", tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getRemarks(), tdFont, bg, Element.ALIGN_LEFT);
			}
		}

		doc.add(table);
		doc.close();
	}

	private void generateAccountExcel(File file, List<T4AccReport> list) throws Exception {
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet("Account Rejections");
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		XSSFCellStyle titleStyle = wb.createCellStyle();
		XSSFFont titleFont = wb.createFont();
		titleFont.setFontHeightInPoints((short) 13);
		titleFont.setBold(true);
		titleFont.setColor(new XSSFColor(new java.awt.Color(56, 98, 118)));
		titleStyle.setFont(titleFont);
		titleStyle.setAlignment(HorizontalAlignment.CENTER);

		XSSFCellStyle headerStyle = wb.createCellStyle();
		XSSFFont headerFont = wb.createFont();
		headerFont.setFontHeightInPoints((short) 10);
		headerFont.setBold(true);
		headerFont.setColor(IndexedColors.WHITE.getIndex());
		headerStyle.setFont(headerFont);
		headerStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(56, 98, 118)));
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setAlignment(HorizontalAlignment.CENTER);
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setBorderRight(BorderStyle.THIN);

		XSSFCellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(BorderStyle.THIN);
		cellStyle.setBorderTop(BorderStyle.THIN);
		cellStyle.setBorderLeft(BorderStyle.THIN);
		cellStyle.setBorderRight(BorderStyle.THIN);

		XSSFRow titleRow = sheet.createRow(0);
		XSSFCell titleCell = titleRow.createCell(0);
		titleCell.setCellValue("Table 4: New Account Applications Rejected");
		titleCell.setCellStyle(titleStyle);
		sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 6));

		XSSFRow dateRow = sheet.createRow(1);
		XSSFCell dateCell = dateRow.createCell(0);
		dateCell.setCellValue("Report Generated On: " + sdf.format(new Date()));

		String[] headers = { "SRL No", "Account Name", "Account Type", "Date Of Application", "Reason For Rejection",
				"Date Of Rejection", "Remarks" };
		XSSFRow headerRow = sheet.createRow(3);
		for (int i = 0; i < headers.length; i++) {
			XSSFCell cell = headerRow.createCell(i);
			cell.setCellValue(headers[i]);
			cell.setCellStyle(headerStyle);
		}

		int rowIdx = 4;
		if (list != null && !list.isEmpty()) {
			for (T4AccReport r : list) {
				XSSFRow row = sheet.createRow(rowIdx++);
				createCell(row, 0, r.getSrl_no(), cellStyle);
				createCell(row, 1, r.getAcct_name(), cellStyle);
				createCell(row, 2, r.getAcct_type(), cellStyle);
				createCell(row, 3, r.getDate_of_appl() != null ? sdf.format(r.getDate_of_appl()) : "", cellStyle);
				createCell(row, 4, r.getReason_reject(), cellStyle);
				createCell(row, 5, r.getDate_of_rej() != null ? sdf.format(r.getDate_of_rej()) : "", cellStyle);
				createCell(row, 6, r.getRemarks(), cellStyle);
			}
		}

		for (int i = 0; i < headers.length; i++) {
			sheet.autoSizeColumn(i);
		}

		FileOutputStream out = new FileOutputStream(file);
		wb.write(out);
		out.close();
		wb.close();
	}

	private void generateAccountPdf(File file, List<T4AccReport> list) throws Exception {
		Document doc = new Document(PageSize.A4.rotate(), 20, 20, 20, 20);
		PdfWriter.getInstance(doc, new FileOutputStream(file));
		doc.open();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13, new java.awt.Color(56, 98, 118));
		Paragraph title = new Paragraph("Table 4: New Account Applications Rejected", titleFont);
		title.setAlignment(Element.ALIGN_CENTER);
		doc.add(title);

		Font dateFont = FontFactory.getFont(FontFactory.HELVETICA, 8, java.awt.Color.GRAY);
		Paragraph datePara = new Paragraph("Generated On: " + sdf.format(new Date()), dateFont);
		datePara.setAlignment(Element.ALIGN_RIGHT);
		datePara.setSpacingAfter(10);
		doc.add(datePara);

		String[] headers = { "SRL No", "Account Name", "Account Type", "Date Of Application", "Reason For Rejection",
				"Date Of Rejection", "Remarks" };
		PdfPTable table = new PdfPTable(headers.length);
		table.setWidthPercentage(100);
		table.setWidths(new float[] { 10f, 20f, 15f, 13f, 18f, 12f, 12f });

		Font thFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, java.awt.Color.WHITE);
		for (String h : headers) {
			PdfPCell cell = new PdfPCell(new Phrase(h, thFont));
			cell.setBackgroundColor(new java.awt.Color(56, 98, 118));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
			cell.setPadding(4);
			table.addCell(cell);
		}

		Font tdFont = FontFactory.getFont(FontFactory.HELVETICA, 7, java.awt.Color.BLACK);
		boolean alt = false;
		if (list != null && !list.isEmpty()) {
			for (T4AccReport r : list) {
				java.awt.Color bg = alt ? new java.awt.Color(245, 247, 249) : java.awt.Color.WHITE;
				alt = !alt;
				addPdfCell(table, r.getSrl_no(), tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getAcct_name(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getAcct_type(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getDate_of_appl() != null ? sdf.format(r.getDate_of_appl()) : "", tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getReason_reject(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getDate_of_rej() != null ? sdf.format(r.getDate_of_rej()) : "", tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getRemarks(), tdFont, bg, Element.ALIGN_LEFT);
			}
		}

		doc.add(table);
		doc.close();
	}

	private void generateTransactionExcel(File file, List<T11Details> list) throws Exception {
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet("Transactions Terminated");
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		XSSFCellStyle titleStyle = wb.createCellStyle();
		XSSFFont titleFont = wb.createFont();
		titleFont.setFontHeightInPoints((short) 13);
		titleFont.setBold(true);
		titleFont.setColor(new XSSFColor(new java.awt.Color(56, 98, 118)));
		titleStyle.setFont(titleFont);
		titleStyle.setAlignment(HorizontalAlignment.CENTER);

		XSSFCellStyle headerStyle = wb.createCellStyle();
		XSSFFont headerFont = wb.createFont();
		headerFont.setFontHeightInPoints((short) 10);
		headerFont.setBold(true);
		headerFont.setColor(IndexedColors.WHITE.getIndex());
		headerStyle.setFont(headerFont);
		headerStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(56, 98, 118)));
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		headerStyle.setAlignment(HorizontalAlignment.CENTER);
		headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		headerStyle.setBorderBottom(BorderStyle.THIN);
		headerStyle.setBorderTop(BorderStyle.THIN);
		headerStyle.setBorderLeft(BorderStyle.THIN);
		headerStyle.setBorderRight(BorderStyle.THIN);

		XSSFCellStyle cellStyle = wb.createCellStyle();
		cellStyle.setBorderBottom(BorderStyle.THIN);
		cellStyle.setBorderTop(BorderStyle.THIN);
		cellStyle.setBorderLeft(BorderStyle.THIN);
		cellStyle.setBorderRight(BorderStyle.THIN);

		XSSFRow titleRow = sheet.createRow(0);
		XSSFCell titleCell = titleRow.createCell(0);
		titleCell.setCellValue("Table 11: Transactions Terminated Or Not Processed Due To Concerns About CDD");
		titleCell.setCellStyle(titleStyle);
		sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 15));

		XSSFRow dateRow = sheet.createRow(1);
		XSSFCell dateCell = dateRow.createCell(0);
		dateCell.setCellValue("Report Generated On: " + sdf.format(new Date()));

		String[] headers = { "Customer Id", "Customer Name", "Customer Type", "Customer Rating", "Account No",
				"Account Name", "Tran Type", "Tran Sub Type", "Tran Date", "Tran Id", "Part Tran Id", "Part Tran Type",
				"Tran Currency", "Tran Amount", "Tran Category", "Quarter Flag" };
		XSSFRow headerRow = sheet.createRow(3);
		for (int i = 0; i < headers.length; i++) {
			XSSFCell cell = headerRow.createCell(i);
			cell.setCellValue(headers[i]);
			cell.setCellStyle(headerStyle);
		}

		int rowIdx = 4;
		if (list != null && !list.isEmpty()) {
			for (T11Details r : list) {
				XSSFRow row = sheet.createRow(rowIdx++);
				createCell(row, 0, r.getCust_id(), cellStyle);
				createCell(row, 1, r.getCust_name(), cellStyle);
				createCell(row, 2, r.getCust_type(), cellStyle);
				createCell(row, 3, r.getCust_rating(), cellStyle);
				createCell(row, 4, r.getAcct_no(), cellStyle);
				createCell(row, 5, r.getAcct_name(), cellStyle);
				createCell(row, 6, r.getTran_type(), cellStyle);
				createCell(row, 7, r.getTran_sub_type(), cellStyle);
				createCell(row, 8, r.getTran_date() != null ? sdf.format(r.getTran_date()) : "", cellStyle);
				createCell(row, 9, r.getTran_id(), cellStyle);
				createCell(row, 10, r.getPart_tran_id() != null ? r.getPart_tran_id().toString() : "", cellStyle);
				createCell(row, 11, r.getPart_tran_type() != null ? r.getPart_tran_type().toString() : "", cellStyle);
				createCell(row, 12, r.getTran_crncy(), cellStyle);
				createCell(row, 13, r.getTran_amt() != null ? String.format("%,.2f", r.getTran_amt()) : "", cellStyle);
				createCell(row, 14, r.getTran_category(), cellStyle);
				createCell(row, 15, r.getQtr_flg() != null ? r.getQtr_flg().toString() : "", cellStyle);
			}
		}

		for (int i = 0; i < headers.length; i++) {
			sheet.autoSizeColumn(i);
		}

		FileOutputStream out = new FileOutputStream(file);
		wb.write(out);
		out.close();
		wb.close();
	}

	private void generateTransactionPdf(File file, List<T11Details> list) throws Exception {
		Document doc = new Document(PageSize.A3.rotate(), 15, 15, 15, 15);
		PdfWriter.getInstance(doc, new FileOutputStream(file));
		doc.open();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13, new java.awt.Color(56, 98, 118));
		Paragraph title = new Paragraph("Table 11: Transactions Terminated Or Not Processed Due To Concerns About CDD",
				titleFont);
		title.setAlignment(Element.ALIGN_CENTER);
		doc.add(title);

		Font dateFont = FontFactory.getFont(FontFactory.HELVETICA, 8, java.awt.Color.GRAY);
		Paragraph datePara = new Paragraph("Generated On: " + sdf.format(new Date()), dateFont);
		datePara.setAlignment(Element.ALIGN_RIGHT);
		datePara.setSpacingAfter(10);
		doc.add(datePara);

		String[] headers = { "Customer Id", "Customer Name", "Customer Type", "Customer Rating", "Account No",
				"Account Name", "Tran Type", "Tran Sub Type", "Tran Date", "Tran Id", "Part Tran Id", "Part Tran Type",
				"Tran Currency", "Tran Amount", "Tran Category", "Quarter Flag" };
		PdfPTable table = new PdfPTable(headers.length);
		table.setWidthPercentage(100);
		table.setWidths(new float[] { 7f, 10f, 7f, 7f, 8f, 10f, 6f, 7f, 6f, 6f, 5f, 4f, 5f, 6f, 7f, 4f });

		Font thFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 7, java.awt.Color.WHITE);
		for (String h : headers) {
			PdfPCell cell = new PdfPCell(new Phrase(h, thFont));
			cell.setBackgroundColor(new java.awt.Color(56, 98, 118));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
			cell.setPadding(3);
			table.addCell(cell);
		}

		Font tdFont = FontFactory.getFont(FontFactory.HELVETICA, 6.5f, java.awt.Color.BLACK);
		boolean alt = false;
		if (list != null && !list.isEmpty()) {
			for (T11Details r : list) {
				java.awt.Color bg = alt ? new java.awt.Color(245, 247, 249) : java.awt.Color.WHITE;
				alt = !alt;
				addPdfCell(table, r.getCust_id(), tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getCust_name(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getCust_type(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getCust_rating(), tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getAcct_no(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getAcct_name(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getTran_type(), tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getTran_sub_type(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getTran_date() != null ? sdf.format(r.getTran_date()) : "", tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getTran_id(), tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getPart_tran_id() != null ? r.getPart_tran_id().toString() : "", tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getPart_tran_type() != null ? r.getPart_tran_type().toString() : "", tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getTran_crncy(), tdFont, bg, Element.ALIGN_CENTER);
				addPdfCell(table, r.getTran_amt() != null ? String.format("%,.2f", r.getTran_amt()) : "", tdFont, bg, Element.ALIGN_RIGHT);
				addPdfCell(table, r.getTran_category(), tdFont, bg, Element.ALIGN_LEFT);
				addPdfCell(table, r.getQtr_flg() != null ? r.getQtr_flg().toString() : "", tdFont, bg, Element.ALIGN_CENTER);
			}
		}

		doc.add(table);
		doc.close();
	}

	private void createCell(XSSFRow row, int col, String value, XSSFCellStyle style) {
		XSSFCell cell = row.createCell(col);
		cell.setCellValue(value != null ? value : "");
		cell.setCellStyle(style);
	}

	private void addPdfCell(PdfPTable table, String value, Font font, java.awt.Color bg, int align) {
		PdfPCell cell = new PdfPCell(new Phrase(value != null ? value : "", font));
		cell.setBackgroundColor(bg);
		cell.setHorizontalAlignment(align);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell.setPadding(3);
		cell.setBorderColor(new java.awt.Color(200, 200, 200));
		table.addCell(cell);
	}

	public String getT4SrlNo() {
		Session hs = sessionFactory.getCurrentSession();
		DecimalFormat numformate = new DecimalFormat("00");
		BigDecimal billNumber = (BigDecimal) hs
				.createNativeQuery("SELECT CAST(nextval('\"AML\".\"CUSTREJ\"') AS NUMERIC)").getSingleResult();
		String serialno = "CUSTREJ" + numformate.format(billNumber);
		System.out.println("CUSTREJ" + serialno);
		return serialno;
	}

	public String getAccSrlNo() {
		Session hs = sessionFactory.getCurrentSession();
		DecimalFormat numformate = new DecimalFormat("00");
		BigDecimal billNumber = (BigDecimal) hs
				.createNativeQuery("SELECT CAST(nextval('\"AML\".\"ACCREJ\"') AS NUMERIC)").getSingleResult();
		String serialno = "ACCREJ" + numformate.format(billNumber);
		System.out.println("ACCREJ" + serialno);
		return serialno;
	}

	public String getTranSrlNo() {
		Session hs = sessionFactory.getCurrentSession();
		DecimalFormat numformate = new DecimalFormat("00");
		BigDecimal billNumber = (BigDecimal) hs
				.createNativeQuery("SELECT CAST(nextval('\"AML\".\"TRANREJ\"') AS NUMERIC)").getSingleResult();
		String serialno = "TRANREJ" + numformate.format(billNumber);
		System.out.println("TRANREJ" + serialno);
		return serialno;
	}
}
