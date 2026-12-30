package com.aurionpro.gsg_ipms.interfaces

interface AttachmentEventListner {
    fun onAttachmentEvent(url: String?, attachmentName: String?)
    fun onViewWorkFlow(id: String?, type: String?)
    fun onVenderComparision(id: String?, type: String?)
}