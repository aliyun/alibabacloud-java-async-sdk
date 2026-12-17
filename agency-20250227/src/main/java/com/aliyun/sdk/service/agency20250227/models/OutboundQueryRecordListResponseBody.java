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
         * <p>The detailed information about access denial returned when the RAM user does not have the required permissions in the POP API response.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder accessDeniedDetail(String accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>The return code. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The paginated result of outbound call records.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code used in the response of the POP API.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The message. This is a compatibility field.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder msg(String msg) {
            this.msg = msg;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-0006</p>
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
             * <p>The content of the ASR transcript.</p>
             * 
             * <strong>example:</strong>
             * <p>The customer expressed a purchase intention recently..</p>
             */
            public Builder asrText(String asrText) {
                this.asrText = asrText;
                return this;
            }

            /**
             * <p>The display content of the ASR transcript. It is a JSON array string concatenated sentence by sentence according to the speaker, such as [&quot;Partner: xxx&quot;, &quot;Customer: yyy&quot;].</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;Partner: Hello, is this Example Technology Co., Ltd.?&quot;, &quot;Customer: Yes, please go ahead.&quot;]</p>
             */
            public Builder asrTextShow(String asrTextShow) {
                this.asrTextShow = asrTextShow;
                return this;
            }

            /**
             * <p>The duration of the call, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>340</p>
             */
            public Builder callDuration(Long callDuration) {
                this.callDuration = callDuration;
                return this;
            }

            /**
             * <p>The end time of the call. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-18 10:26:10</p>
             */
            public Builder callEndTime(String callEndTime) {
                this.callEndTime = callEndTime;
                return this;
            }

            /**
             * <p>The start time of the call. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-18 10:20:30</p>
             */
            public Builder callStartTime(String callStartTime) {
                this.callStartTime = callStartTime;
                return this;
            }

            /**
             * <p>The call status. Valid values:</p>
             * <ul>
             * <li>1: Waiting for answer.</li>
             * <li>2: Connecting.</li>
             * <li>3: Call completed.</li>
             * <li>4: No answer.</li>
             * <li>5: Rejected.</li>
             * <li>6: Call failed.</li>
             * <li>7: Canceled by agent.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder callStatus(Integer callStatus) {
                this.callStatus = callStatus;
                return this;
            }

            /**
             * <p>The Chinese name of the call status.</p>
             * 
             * <strong>example:</strong>
             * <p>通话完成</p>
             */
            public Builder callStatusName(String callStatusName) {
                this.callStatusName = callStatusName;
                return this;
            }

            /**
             * <p>The name of the caller.</p>
             * 
             * <strong>example:</strong>
             * <p>Li Si</p>
             */
            public Builder callerName(String callerName) {
                this.callerName = callerName;
                return this;
            }

            /**
             * <p>The name of the contact. The name is masked by retaining the first character and replacing the remaining characters with asterisks (*).</p>
             * 
             * <strong>example:</strong>
             * <p>Z*</p>
             */
            public Builder contactName(String contactName) {
                this.contactName = contactName;
                return this;
            }

            /**
             * <p>The contact phone number. The phone number is masked by retaining only the last four digits.</p>
             * 
             * <strong>example:</strong>
             * <p>****8000</p>
             */
            public Builder contactPhone(String contactPhone) {
                this.contactPhone = contactPhone;
                return this;
            }

            /**
             * <p>The unique identifier of the CTI call.</p>
             * 
             * <strong>example:</strong>
             * <p>cti-20261118-0001</p>
             */
            public Builder ctiId(String ctiId) {
                this.ctiId = ctiId;
                return this;
            }

            /**
             * <p>The name of the customer account. The name is masked by retaining only the last four characters.</p>
             * 
             * <strong>example:</strong>
             * <p>**** Co., Ltd</p>
             */
            public Builder customerAccountName(String customerAccountName) {
                this.customerAccountName = customerAccountName;
                return this;
            }

            /**
             * <p>The name of the customer.</p>
             * 
             * <strong>example:</strong>
             * <p>Example Technology Co., Ltd</p>
             */
            public Builder customerName(String customerName) {
                this.customerName = customerName;
                return this;
            }

            /**
             * <p>The UID of the customer. The UID is masked by retaining only the last four digits.</p>
             * 
             * <strong>example:</strong>
             * <p>****7890</p>
             */
            public Builder customerUid(String customerUid) {
                this.customerUid = customerUid;
                return this;
            }

            /**
             * <p>The time when the record was created. Format: yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-11-18 10:20:30</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>Indicates whether an ASR transcript is available.</p>
             */
            public Builder hasAsrText(Boolean hasAsrText) {
                this.hasAsrText = hasAsrText;
                return this;
            }

            /**
             * <p>Indicates whether a recording is available.</p>
             */
            public Builder hasRecording(Boolean hasRecording) {
                this.hasRecording = hasRecording;
                return this;
            }

            /**
             * <p>The name of the lead.</p>
             * 
             * <strong>example:</strong>
             * <p>Cloud server purchase intention, database upgrade requirement</p>
             */
            public Builder leadName(String leadName) {
                this.leadName = leadName;
                return this;
            }

            /**
             * <p>The signed URL for recording playback. The URL is valid for 2 hours.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://oss.example.com/record/cti-20261118-0001.wav?sign=xxx">https://oss.example.com/record/cti-20261118-0001.wav?sign=xxx</a></p>
             */
            public Builder recordingUrl(String recordingUrl) {
                this.recordingUrl = recordingUrl;
                return this;
            }

            /**
             * <p>The summary of the call.</p>
             * 
             * <strong>example:</strong>
             * <p>The customer has an intention to purchase cloud servers and agreed to further communicate next week</p>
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
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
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
             * <p>The detailed information about access denial returned when the RAM user does not have the required permissions in the POP API response.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder accessDeniedDetail(String accessDeniedDetail) {
                this.accessDeniedDetail = accessDeniedDetail;
                return this;
            }

            /**
             * <p>The return code. A value of 200 indicates success.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The list of outbound call records.</p>
             */
            public Builder data(java.util.List<DataData> data) {
                this.data = data;
                return this;
            }

            /**
             * <p>The HTTP status code used in the response of the POP API.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder httpStatusCode(Integer httpStatusCode) {
                this.httpStatusCode = httpStatusCode;
                return this;
            }

            /**
             * <p>The message. This is a compatibility field.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The message.</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder msg(String msg) {
                this.msg = msg;
                return this;
            }

            /**
             * <p>The pagination information compatible with the legacy fenxiao-service API.</p>
             */
            public Builder pageInfo(PageInfo pageInfo) {
                this.pageInfo = pageInfo;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder pageNo(Integer pageNo) {
                this.pageNo = pageNo;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The request ID.</p>
             * 
             * <strong>example:</strong>
             * <p>A1B2C3D4-0006</p>
             */
            public Builder requestId(String requestId) {
                this.requestId = requestId;
                return this;
            }

            /**
             * <p>The total number of records.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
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
