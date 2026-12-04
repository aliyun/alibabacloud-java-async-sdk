// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link QueryRCSUpRecordsRequest} extends {@link RequestModel}
 *
 * <p>QueryRCSUpRecordsRequest</p>
 */
public class QueryRCSUpRecordsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InReplyToRcsId")
    private String inReplyToRcsId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumber")
    private String phoneNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SendTimeEnd")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sendTimeEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SendTimeStart")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sendTimeStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    private String templateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UpType")
    private String upType;

    private QueryRCSUpRecordsRequest(Builder builder) {
        super(builder);
        this.currentPage = builder.currentPage;
        this.inReplyToRcsId = builder.inReplyToRcsId;
        this.pageSize = builder.pageSize;
        this.phoneNumber = builder.phoneNumber;
        this.sendTimeEnd = builder.sendTimeEnd;
        this.sendTimeStart = builder.sendTimeStart;
        this.signName = builder.signName;
        this.templateCode = builder.templateCode;
        this.upType = builder.upType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryRCSUpRecordsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return currentPage
     */
    public Long getCurrentPage() {
        return this.currentPage;
    }

    /**
     * @return inReplyToRcsId
     */
    public String getInReplyToRcsId() {
        return this.inReplyToRcsId;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return phoneNumber
     */
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    /**
     * @return sendTimeEnd
     */
    public String getSendTimeEnd() {
        return this.sendTimeEnd;
    }

    /**
     * @return sendTimeStart
     */
    public String getSendTimeStart() {
        return this.sendTimeStart;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    /**
     * @return upType
     */
    public String getUpType() {
        return this.upType;
    }

    public static final class Builder extends Request.Builder<QueryRCSUpRecordsRequest, Builder> {
        private Long currentPage; 
        private String inReplyToRcsId; 
        private Long pageSize; 
        private String phoneNumber; 
        private String sendTimeEnd; 
        private String sendTimeStart; 
        private String signName; 
        private String templateCode; 
        private String upType; 

        private Builder() {
            super();
        } 

        private Builder(QueryRCSUpRecordsRequest request) {
            super(request);
            this.currentPage = request.currentPage;
            this.inReplyToRcsId = request.inReplyToRcsId;
            this.pageSize = request.pageSize;
            this.phoneNumber = request.phoneNumber;
            this.sendTimeEnd = request.sendTimeEnd;
            this.sendTimeStart = request.sendTimeStart;
            this.signName = request.signName;
            this.templateCode = request.templateCode;
            this.upType = request.upType;
        } 

        /**
         * <p>The page number, starting from 1.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder currentPage(Long currentPage) {
            this.putQueryParameter("CurrentPage", currentPage);
            this.currentPage = currentPage;
            return this;
        }

        /**
         * <p>The unique ID of the replied 5G message. This field may not be present for upstream messages.</p>
         * 
         * <strong>example:</strong>
         * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
         */
        public Builder inReplyToRcsId(String inReplyToRcsId) {
            this.putQueryParameter("InReplyToRcsId", inReplyToRcsId);
            this.inReplyToRcsId = inReplyToRcsId;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 50.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The phone number. Exact match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>13900001234</p>
         */
        public Builder phoneNumber(String phoneNumber) {
            this.putQueryParameter("PhoneNumber", phoneNumber);
            this.phoneNumber = phoneNumber;
            return this;
        }

        /**
         * <p>The end time of the time range during which upstream messages are sent. The time range is a closed interval. The end time cannot be earlier than the start time. The maximum time span for a single request is 31 days.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-24 23:59:59</p>
         */
        public Builder sendTimeEnd(String sendTimeEnd) {
            this.putQueryParameter("SendTimeEnd", sendTimeEnd);
            this.sendTimeEnd = sendTimeEnd;
            return this;
        }

        /**
         * <p>The start time of the time range during which upstream messages are sent. The time range is a closed interval. Specify the time in the yyyy-MM-dd HH:mm:ss format. You can query records from up to six months ago.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01 00:00:00</p>
         */
        public Builder sendTimeStart(String sendTimeStart) {
            this.putQueryParameter("SendTimeStart", sendTimeStart);
            this.sendTimeStart = sendTimeStart;
            return this;
        }

        /**
         * <p>The chatbot signature.</p>
         * 
         * <strong>example:</strong>
         * <p>[Test signature]</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The template code corresponding to the InReplyToRcsId of the upstream record, if applicable.</p>
         * 
         * <strong>example:</strong>
         * <p>SMS_123456789</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        /**
         * <p>The upstream type. Valid values: INPUT (user-initiated input), REPLY (quick reply by the user), and ACTION (user click interaction).</p>
         * 
         * <strong>example:</strong>
         * <p>INPUT</p>
         */
        public Builder upType(String upType) {
            this.putQueryParameter("UpType", upType);
            this.upType = upType;
            return this;
        }

        @Override
        public QueryRCSUpRecordsRequest build() {
            return new QueryRCSUpRecordsRequest(this);
        } 

    } 

}
