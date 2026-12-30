package com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.common

import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.response.PendingPaymentReportResultDto
import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.monthly_payment_report.data.response.MonthlyPaymentReportResponse

class MonthlyPaymentReportCommonResponseModel(var api: ApiRequestReferralCode, var response: MonthlyPaymentReportResponse? = null)