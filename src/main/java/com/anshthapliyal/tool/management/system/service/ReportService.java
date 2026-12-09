package com.anshthapliyal.tool.management.system.service;

import com.anshthapliyal.tool.management.system.dto.sharedResponse.SuccessResponse;
import com.anshthapliyal.tool.management.system.dto.tool.TopToolReportDTO;
import java.util.List;

public interface ReportService {
    SuccessResponse getTopDemandedTools();

    SuccessResponse getMostBrokenTools();

    SuccessResponse getTopPricedTools();
}
