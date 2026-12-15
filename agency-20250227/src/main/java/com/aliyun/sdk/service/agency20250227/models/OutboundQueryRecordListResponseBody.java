// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link OutboundQueryRecordListResponseBody} extends {@link TeaModel}
 *
 * <p>OutboundQueryRecordListResponseBody</p>
 */
public class OutboundQueryRecordListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private String accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Msg")
    private String msg;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private OutboundQueryRecordListResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.msg = builder.msg;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OutboundQueryRecordListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return msg
     */
    public String getMsg() {
        return this.msg;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private String accessDeniedDetail; 
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String msg; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(OutboundQueryRecordListResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.msg = model.msg;
            this.requestId = model.requestId;
        } 

        /**
         * AccessDeniedDetail.
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * Code.
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Data.
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * HttpStatusCode.
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * Message.
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * Msg.
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public OutboundQueryRecordListResponseBody build() {
            return new OutboundQueryRecordListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link OutboundQueryRecordListResponseBody} extends {@link TeaModel}
     *
     * <p>OutboundQueryRecordListResponseBody</p>
     */
    public static class DataData extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AsrText")
        private String asrText;

        @com.aliyun.core.annotation.NameInMap("AsrTextShow")
        private String asrTextShow;

        @com.aliyun.core.annotation.NameInMap("CallDuration")
        private Long callDuration;

        @com.aliyun.core.annotation.NameInMap("CallEndTime")
        private String callEndTime;

        @com.aliyun.core.annotation.NameInMap("CallStartTime")
        private String callStartTime;

        @com.aliyun.core.annotation.NameInMap("CallStatus")
        private Integer callStatus;

        @com.aliyun.core.annotation.NameInMap("CallStatusName")
        private String callStatusName;

        @com.aliyun.core.annotation.NameInMap("CallerName")
        private String callerName;

        @com.aliyun.core.annotation.NameInMap("ContactName")
        private String contactName;

        @com.aliyun.core.annotation.NameInMap("ContactPhone")
        private String contactPhone;

        @com.aliyun.core.annotation.NameInMap("CtiId")
        private String ctiId;

        @com.aliyun.core.annotation.NameInMap("CustomerAccountName")
        private String customerAccountName;

        @com.aliyun.core.annotation.NameInMap("CustomerName")
        private String customerName;

        @com.aliyun.core.annotation.NameInMap("CustomerUid")
        private String customerUid;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("HasAsrText")
        private Boolean hasAsrText;

        @com.aliyun.core.annotation.NameInMap("HasRecording")
        private Boolean hasRecording;

        @com.aliyun.core.annotation.NameInMap("LeadName")
        private String leadName;

        @com.aliyun.core.annotation.NameInMap("RecordingUrl")
        private String recordingUrl;

        @com.aliyun.core.annotation.NameInMap("Summary")
        private String summary;

        private DataData(Builder builder) {
            this.asrText = builder.asrText;
            this.asrTextShow = builder.asrTextShow;
            this.callDuration = builder.callDuration;
            this.callEndTime = builder.callEndTime;
            this.callStartTime = builder.callStartTime;
            this.callStatus = builder.callStatus;
            this.callStatusName = builder.callStatusName;
            this.callerName = builder.callerName;
            this.contactName = builder.contactName;
            this.contactPhone = builder.contactPhone;
            this.ctiId = builder.ctiId;
            this.customerAccountName = builder.customerAccountName;
            this.customerName = builder.customerName;
            this.customerUid = builder.customerUid;
            this.gmtCreate = builder.gmtCreate;
            this.hasAsrText = builder.hasAsrText;
            this.hasRecording = builder.hasRecording;
            this.leadName = builder.leadName;
            this.recordingUrl = builder.recordingUrl;
            this.summary = builder.summary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataData create() {
            return builder().build();
        }

        /**
         * @return asrText
         */
        public String getAsrText() {
            return this.asrText;
        }

        /**
         * @return asrTextShow
         */
        public String getAsrTextShow() {
            return this.asrTextShow;
        }

        /**
         * @return callDuration
         */
        public Long getCallDuration() {
            return this.callDuration;
        }

        /**
         * @return callEndTime
         */
        public String getCallEndTime() {
            return this.callEndTime;
        }

        /**
         * @return callStartTime
         */
        public String getCallStartTime() {
            return this.callStartTime;
        }

        /**
         * @return callStatus
         */
        public Integer getCallStatus() {
            return this.callStatus;
        }

        /**
         * @return callStatusName
         */
        public String getCallStatusName() {
            return this.callStatusName;
        }

        /**
         * @return callerName
         */
        public String getCallerName() {
            return this.callerName;
        }

        /**
         * @return contactName
         */
        public String getContactName() {
            return this.contactName;
        }

        /**
         * @return contactPhone
         */
        public String getContactPhone() {
            return this.contactPhone;
        }

        /**
         * @return ctiId
         */
        public String getCtiId() {
            return this.ctiId;
        }

        /**
         * @return customerAccountName
         */
        public String getCustomerAccountName() {
            return this.customerAccountName;
        }

        /**
         * @return customerName
         */
        public String getCustomerName() {
            return this.customerName;
        }

        /**
         * @return customerUid
         */
        public String getCustomerUid() {
            return this.customerUid;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return hasAsrText
         */
        public Boolean getHasAsrText() {
            return this.hasAsrText;
        }

        /**
         * @return hasRecording
         */
        public Boolean getHasRecording() {
            return this.hasRecording;
        }

        /**
         * @return leadName
         */
        public String getLeadName() {
            return this.leadName;
        }

        /**
         * @return recordingUrl
         */
        public String getRecordingUrl() {
            return this.recordingUrl;
        }

        /**
         * @return summary
         */
        public String getSummary() {
            return this.summary;
        }

        public static final class Builder {
            private String asrText; 
            private String asrTextShow; 
            private Long callDuration; 
            private String callEndTime; 
            private String callStartTime; 
            private Integer callStatus; 
            private String callStatusName; 
            private String callerName; 
            private String contactName; 
            private String contactPhone; 
            private String ctiId; 
            private String customerAccountName; 
            private String customerName; 
            private String customerUid; 
            private String gmtCreate; 
            private Boolean hasAsrText; 
            private Boolean hasRecording; 
            private String leadName; 
            private String recordingUrl; 
            private String summary; 

            private Builder() {
            } 

            private Builder(DataData model) {
                this.asrText = model.asrText;
                this.asrTextShow = model.asrTextShow;
                this.callDuration = model.callDuration;
                this.callEndTime = model.callEndTime;
                this.callStartTime = model.callStartTime;
                this.callStatus = model.callStatus;
                this.callStatusName = model.callStatusName;
                this.callerName = model.callerName;
                this.contactName = model.contactName;
                this.contactPhone = model.contactPhone;
                this.ctiId = model.ctiId;
                this.customerAccountName = model.customerAccountName;
                this.customerName = model.customerName;
                this.customerUid = model.customerUid;
                this.gmtCreate = model.gmtCreate;
                this.hasAsrText = model.hasAsrText;
                this.hasRecording = model.hasRecording;
                this.leadName = model.leadName;
                this.recordingUrl = model.recordingUrl;
                this.summary = model.summary;
            } 

            /**
             * AsrText.
             */
            public Builder asrText(String asrText) {
                this.asrText = asrText;
                return this;
            }

            /**
             * AsrTextShow.
             */
            public Builder asrTextShow(String asrTextShow) {
                this.asrTextShow = asrTextShow;
                return this;
            }

            /**
             * CallDuration.
             */
            public Builder callDuration(Long callDuration) {
                this.callDuration = callDuration;
                return this;
            }

            /**
             * CallEndTime.
             */
            public Builder callEndTime(String callEndTime) {
                this.callEndTime = callEndTime;
                return this;
            }

            /**
             * CallStartTime.
             */
            public Builder callStartTime(String callStartTime) {
                this.callStartTime = callStartTime;
                return this;
            }

            /**
             * CallStatus.
             */
            public Builder callStatus(Integer callStatus) {
                this.callStatus = callStatus;
                return this;
            }

            /**
             * CallStatusName.
             */
            public Builder callStatusName(String callStatusName) {
                this.callStatusName = callStatusName;
                return this;
            }

            /**
             * CallerName.
             */
            public Builder callerName(String callerName) {
                this.callerName = callerName;
                return this;
            }

            /**
             * ContactName.
             */
            public Builder contactName(String contactName) {
                this.contactName = contactName;
                return this;
            }

            /**
             * ContactPhone.
             */
            public Builder contactPhone(String contactPhone) {
                this.contactPhone = contactPhone;
                return this;
            }

            /**
             * CtiId.
             */
            public Builder ctiId(String ctiId) {
                this.ctiId = ctiId;
                return this;
            }

            /**
             * CustomerAccountName.
             */
            public Builder customerAccountName(String customerAccountName) {
                this.customerAccountName = customerAccountName;
                return this;
            }

            /**
             * CustomerName.
             */
            public Builder customerName(String customerName) {
                this.customerName = customerName;
                return this;
            }

            /**
             * CustomerUid.
             */
            public Builder customerUid(String customerUid) {
                this.customerUid = customerUid;
                return this;
            }

            /**
             * GmtCreate.
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * HasAsrText.
             */
            public Builder hasAsrText(Boolean hasAsrText) {
                this.hasAsrText = hasAsrText;
                return this;
            }

            /**
             * HasRecording.
             */
            public Builder hasRecording(Boolean hasRecording) {
                this.hasRecording = hasRecording;
                return this;
            }

            /**
             * LeadName.
             */
            public Builder leadName(String leadName) {
                this.leadName = leadName;
                return this;
            }

            /**
             * RecordingUrl.
             */
            public Builder recordingUrl(String recordingUrl) {
                this.recordingUrl = recordingUrl;
                return this;
            }

            /**
             * Summary.
             */
            public Builder summary(String summary) {
                this.summary = summary;
                return this;
            }

            public DataData build() {
                return new DataData(this);
            } 

        } 

    }
    /**
     * 
     * {@link OutboundQueryRecordListResponseBody} extends {@link TeaModel}
     *
     * <p>OutboundQueryRecordListResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Page")
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Integer total;

        private PageInfo(Builder builder) {
            this.page = builder.page;
            this.pageSize = builder.pageSize;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return page
         */
        public Integer getPage() {
            return this.page;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private Integer page; 
            private Integer pageSize; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.page = model.page;
                this.pageSize = model.pageSize;
                this.total = model.total;
            } 

            /**
             * Page.
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * PageSize.
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * Total.
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link OutboundQueryRecordListResponseBody} extends {@link TeaModel}
     *
     * <p>OutboundQueryRecordListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
        private String accessDeniedDetail;

        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Data")
        private java.util.List<DataData> data;

        @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
        private Integer httpStatusCode;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("Msg")
        private String msg;

        @com.aliyun.core.annotation.NameInMap("PageInfo")
        private PageInfo pageInfo;

        @com.aliyun.core.annotation.NameInMap("PageNo")
        private Integer pageNo;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("RequestId")
        private String requestId;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Integer total;

        private Data(Builder builder) {
            this.accessDeniedDetail = builder.accessDeniedDetail;
            this.code = builder.code;
            this.data = builder.data;
            this.httpStatusCode = builder.httpStatusCode;
            this.message = builder.message;
            this.msg = builder.msg;
            this.pageInfo = builder.pageInfo;
            this.pageNo = builder.pageNo;
            this.pageSize = builder.pageSize;
            this.requestId = builder.requestId;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return accessDeniedDetail
         */
        public String getAccessDeniedDetail() {
            return this.accessDeniedDetail;
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return data
         */
        public java.util.List<DataData> getData() {
            return this.data;
        }

        /**
         * @return httpStatusCode
         */
        public Integer getHttpStatusCode() {
            return this.httpStatusCode;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return msg
         */
        public String getMsg() {
            return this.msg;
        }

        /**
         * @return pageInfo
         */
        public PageInfo getPageInfo() {
            return this.pageInfo;
        }

        /**
         * @return pageNo
         */
        public Integer getPageNo() {
            return this.pageNo;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return requestId
         */
        public String getRequestId() {
            return this.requestId;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private String accessDeniedDetail; 
            private String code; 
            private java.util.List<DataData> data; 
            private Integer httpStatusCode; 
            private String message; 
            private String msg; 
            private PageInfo pageInfo; 
            private Integer pageNo; 
            private Integer pageSize; 
            private String requestId; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accessDeniedDetail = model.accessDeniedDetail;
                this.code = model.code;
                this.data = model.data;
                this.httpStatusCode = model.httpStatusCode;
                this.message = model.message;
                this.msg = model.msg;
                this.pageInfo = model.pageInfo;
                this.pageNo = model.pageNo;
                this.pageSize = model.pageSize;
                this.requestId = model.requestId;
                this.total = model.total;
            } 

            /**
             * AccessDeniedDetail.
             */
            public Builder accessDeniedDetail(String accessDeniedDetail) {
                this.accessDeniedDetail = accessDeniedDetail;
                return this;
            }

            /**
             * Code.
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * Data.
             */
            public Builder data(java.util.List<DataData> data) {
                this.data = data;
                return this;
            }

            /**
             * HttpStatusCode.
             */
            public Builder httpStatusCode(Integer httpStatusCode) {
                this.httpStatusCode = httpStatusCode;
                return this;
            }

            /**
             * Message.
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * Msg.
             */
            public Builder msg(String msg) {
                this.msg = msg;
                return this;
            }

            /**
             * PageInfo.
             */
            public Builder pageInfo(PageInfo pageInfo) {
                this.pageInfo = pageInfo;
                return this;
            }

            /**
             * PageNo.
             */
            public Builder pageNo(Integer pageNo) {
                this.pageNo = pageNo;
                return this;
            }

            /**
             * PageSize.
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * RequestId.
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * Total.
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
