package in.ashokit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import in.ashokit.dao.ReportDao;

@Service
public class ReportService {
	
    @Value("${report.type}")
    private String reportType;
	
	private ReportDao reportDao;
	
	
	public ReportService(ReportDao dao) {
		System.out.println("param - Param Constructor");
		this.reportDao = dao;
	}
	
//	@Autowired
//	public ReportService(ReportDao reportDao) {
//		System.out.println("Param Constructor");
//		this.reportDao = reportDao;
//	}
//	
//	@Autowired
//	public void setReportDao(ReportDao reportDao) {
//		System.out.println("setReportDao() method called");
//		this.reportDao = reportDao;
//	}
//	

	
	public void printName(Integer userId) {
		System.out.println("Report Type :: "+ reportType);
		String nameById = reportDao.getNameById(userId);
		System.out.println(nameById);
	}

}
