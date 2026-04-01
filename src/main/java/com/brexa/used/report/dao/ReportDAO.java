package com.brexa.used.report.dao;

import java.util.List;

import com.brexa.used.comm.SearchCondition;
import com.brexa.used.report.vo.ReportVO;

public interface ReportDAO {
	public int repoWrite(ReportVO rvo);
	public int repoMaxno();
	public List<ReportVO> repoList(SearchCondition sc); //신고목록
	public int repoBan(ReportVO rvo); //계정 정지
	public int repoCount(String mno); //총 신고 횟수
	public int updateRcnt(String mno); // 신고 횟수 +1
	public int repoCnt(SearchCondition sc); //총 신고 횟수
}
