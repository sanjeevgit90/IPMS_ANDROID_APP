package com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.common

import com.aurionpro.gsg_ipms.network.ApiRequestReferralCode
import com.aurionpro.gsg_ipms.ui.reports.pending_payment_report.data.response.PendingPaymentResponse

class PendingPaymentReportCommonResponseModel(var api: ApiRequestReferralCode, var response: PendingPaymentResponse? = null)