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
 * {@link OutboundQueryRecordListRequest} extends {@link RequestModel}
 *
 * <p>OutboundQueryRecordListRequest</p>
 */
public class OutboundQueryRecordListRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallStatus")
    private Integer callStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallTimeEnd")
    private String callTimeEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallTimeStart")
    private String callTimeStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallerName")
    private String callerName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomerName")
    private String customerName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Language")
    private String language;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LeadName")
    private String leadName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNum")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageNum;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneLast4")
    private String phoneLast4;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortField")
    private String sortField;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SortOrder")
    private String sortOrder;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ViewPartnerUid")
    private Long viewPartnerUid;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ViewRamUid")
    private Long viewRamUid;

    private OutboundQueryRecordListRequest(Builder builder) {
        super(builder);
        this.callStatus = builder.callStatus;
        this.callTimeEnd = builder.callTimeEnd;
        this.callTimeStart = builder.callTimeStart;
        this.callerName = builder.callerName;
        this.customerName = builder.customerName;
        this.language = builder.language;
        this.leadName = builder.leadName;
        this.pageNum = builder.pageNum;
        this.pageSize = builder.pageSize;
        this.phoneLast4 = builder.phoneLast4;
        this.sortField = builder.sortField;
        this.sortOrder = builder.sortOrder;
        this.viewPartnerUid = builder.viewPartnerUid;
        this.viewRamUid = builder.viewRamUid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OutboundQueryRecordListRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return callStatus
     */
    public Integer getCallStatus() {
        return this.callStatus;
    }

    /**
     * @return callTimeEnd
     */
    public String getCallTimeEnd() {
        return this.callTimeEnd;
    }

    /**
     * @return callTimeStart
     */
    public String getCallTimeStart() {
        return this.callTimeStart;
    }

    /**
     * @return callerName
     */
    public String getCallerName() {
        return this.callerName;
    }

    /**
     * @return customerName
     */
    public String getCustomerName() {
        return this.customerName;
    }

    /**
     * @return language
     */
    public String getLanguage() {
        return this.language;
    }

    /**
     * @return leadName
     */
    public String getLeadName() {
        return this.leadName;
    }

    /**
     * @return pageNum
     */
    public Integer getPageNum() {
        return this.pageNum;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return phoneLast4
     */
    public String getPhoneLast4() {
        return this.phoneLast4;
    }

    /**
     * @return sortField
     */
    public String getSortField() {
        return this.sortField;
    }

    /**
     * @return sortOrder
     */
    public String getSortOrder() {
        return this.sortOrder;
    }

    /**
     * @return viewPartnerUid
     */
    public Long getViewPartnerUid() {
        return this.viewPartnerUid;
    }

    /**
     * @return viewRamUid
     */
    public Long getViewRamUid() {
        return this.viewRamUid;
    }

    public static final class Builder extends Request.Builder<OutboundQueryRecordListRequest, Builder> {
        private Integer callStatus; 
        private String callTimeEnd; 
        private String callTimeStart; 
        private String callerName; 
        private String customerName; 
        private String language; 
        private String leadName; 
        private Integer pageNum; 
        private Integer pageSize; 
        private String phoneLast4; 
        private String sortField; 
        private String sortOrder; 
        private Long viewPartnerUid; 
        private Long viewRamUid; 

        private Builder() {
            super();
        } 

        private Builder(OutboundQueryRecordListRequest request) {
            super(request);
            this.callStatus = request.callStatus;
            this.callTimeEnd = request.callTimeEnd;
            this.callTimeStart = request.callTimeStart;
            this.callerName = request.callerName;
            this.customerName = request.customerName;
            this.language = request.language;
            this.leadName = request.leadName;
            this.pageNum = request.pageNum;
            this.pageSize = request.pageSize;
            this.phoneLast4 = request.phoneLast4;
            this.sortField = request.sortField;
            this.sortOrder = request.sortOrder;
            this.viewPartnerUid = request.viewPartnerUid;
            this.viewRamUid = request.viewRamUid;
        } 

        /**
         * <p>The call status filter. Valid values:</p>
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
            this.putQueryParameter("CallStatus", callStatus);
            this.callStatus = callStatus;
            return this;
        }

        /**
         * <p>The end time of the outbound call, which is the record creation time. Format: yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-18 23:59:59</p>
         */
        public Builder callTimeEnd(String callTimeEnd) {
            this.putQueryParameter("CallTimeEnd", callTimeEnd);
            this.callTimeEnd = callTimeEnd;
            return this;
        }

        /**
         * <p>The start time of the outbound call, which is the record creation time. Format: yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-18 00:00:00</p>
         */
        public Builder callTimeStart(String callTimeStart) {
            this.putQueryParameter("CallTimeStart", callTimeStart);
            this.callTimeStart = callTimeStart;
            return this;
        }

        /**
         * <p>The caller name for exact search.</p>
         * 
         * <strong>example:</strong>
         * <p>Li Si</p>
         */
        public Builder callerName(String callerName) {
            this.putQueryParameter("CallerName", callerName);
            this.callerName = callerName;
            return this;
        }

        /**
         * <p>The customer name for fuzzy search.</p>
         * 
         * <strong>example:</strong>
         * <p>Example Technology Co., Ltd</p>
         */
        public Builder customerName(String customerName) {
            this.putQueryParameter("CustomerName", customerName);
            this.customerName = customerName;
            return this;
        }

        /**
         * <p>The language code for display.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder language(String language) {
            this.putQueryParameter("Language", language);
            this.language = language;
            return this;
        }

        /**
         * <p>The lead name for fuzzy search.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud server purchase intention</p>
         */
        public Builder leadName(String leadName) {
            this.putQueryParameter("LeadName", leadName);
            this.leadName = leadName;
            return this;
        }

        /**
         * <p>The page number, starting from 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNum(Integer pageNum) {
            this.putQueryParameter("PageNum", pageNum);
            this.pageNum = pageNum;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 50.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The last four digits of the phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>8000</p>
         */
        public Builder phoneLast4(String phoneLast4) {
            this.putQueryParameter("PhoneLast4", phoneLast4);
            this.phoneLast4 = phoneLast4;
            return this;
        }

        /**
         * <p>The field by which to sort. Valid value: callStartTime.</p>
         * 
         * <strong>example:</strong>
         * <p>callStartTime</p>
         */
        public Builder sortField(String sortField) {
            this.putQueryParameter("SortField", sortField);
            this.sortField = sortField;
            return this;
        }

        /**
         * <p>The sort order. Valid values:</p>
         * <ul>
         * <li>asc: Ascending order.</li>
         * <li>desc: Descending order.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        public Builder sortOrder(String sortOrder) {
            this.putQueryParameter("SortOrder", sortOrder);
            this.sortOrder = sortOrder;
            return this;
        }

        /**
         * <p>The UID of the partner to view. This parameter takes effect only when called by a primary account and must match the partner to which the caller belongs. Otherwise, the query is performed based on the caller&quot;s own identity.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder viewPartnerUid(Long viewPartnerUid) {
            this.putBodyParameter("ViewPartnerUid", viewPartnerUid);
            this.viewPartnerUid = viewPartnerUid;
            return this;
        }

        /**
         * <p>The UID of the RAM user to view. This parameter takes effect only when called by a RAM user and must match the caller&quot;s own UID. Otherwise, the query is performed based on the caller&quot;s own identity.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder viewRamUid(Long viewRamUid) {
            this.putBodyParameter("ViewRamUid", viewRamUid);
            this.viewRamUid = viewRamUid;
            return this;
        }

        @Override
        public OutboundQueryRecordListRequest build() {
            return new OutboundQueryRecordListRequest(this);
        } 

    } 

}
