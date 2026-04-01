package com.brexa.used.report.service;

import java.util.List;

import com.brexa.used.comm.SearchCondition;
import com.brexa.used.report.vo.ReportVO;

public interface ReportService {
	public int repoWrite(ReportVO rvo);
	public int repoMaxno();
	public List<ReportVO> repoList(SearchCondition sc);
	public int repoCnt(SearchCondition sc); //총 신고 횟수(sc)
	public int repoBan(ReportVO rvo); //계정 정지
	public int repoCount(String mno); //총 신고 횟수(mno)
	public int updateRcnt(String mno); // 신고 횟수 +1
}
