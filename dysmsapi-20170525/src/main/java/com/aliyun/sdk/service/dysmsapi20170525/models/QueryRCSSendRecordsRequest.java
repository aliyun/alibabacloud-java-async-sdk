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
 * {@link QueryRCSSendRecordsRequest} extends {@link RequestModel}
 *
 * <p>QueryRCSSendRecordsRequest</p>
 */
public class QueryRCSSendRecordsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private Long bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CurrentPage")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long currentPage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumber")
    private String phoneNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RcsId")
    private String rcsId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReadStatus")
    private String readStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SendStatus")
    private String sendStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SendTimeEnd")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sendTimeEnd;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SendTimeStart")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sendTimeStart;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SendType")
    private String sendType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    private String templateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateFormat")
    private String templateFormat;

    private QueryRCSSendRecordsRequest(Builder builder) {
        super(builder);
        this.bizId = builder.bizId;
        this.currentPage = builder.currentPage;
        this.pageSize = builder.pageSize;
        this.phoneNumber = builder.phoneNumber;
        this.rcsId = builder.rcsId;
        this.readStatus = builder.readStatus;
        this.sendStatus = builder.sendStatus;
        this.sendTimeEnd = builder.sendTimeEnd;
        this.sendTimeStart = builder.sendTimeStart;
        this.sendType = builder.sendType;
        this.signName = builder.signName;
        this.templateCode = builder.templateCode;
        this.templateFormat = builder.templateFormat;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryRCSSendRecordsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bizId
     */
    public Long getBizId() {
        return this.bizId;
    }

    /**
     * @return currentPage
     */
    public Long getCurrentPage() {
        return this.currentPage;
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
     * @return rcsId
     */
    public String getRcsId() {
        return this.rcsId;
    }

    /**
     * @return readStatus
     */
    public String getReadStatus() {
        return this.readStatus;
    }

    /**
     * @return sendStatus
     */
    public String getSendStatus() {
        return this.sendStatus;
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
     * @return sendType
     */
    public String getSendType() {
        return this.sendType;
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
     * @return templateFormat
     */
    public String getTemplateFormat() {
        return this.templateFormat;
    }

    public static final class Builder extends Request.Builder<QueryRCSSendRecordsRequest, Builder> {
        private Long bizId; 
        private Long currentPage; 
        private Long pageSize; 
        private String phoneNumber; 
        private String rcsId; 
        private String readStatus; 
        private String sendStatus; 
        private String sendTimeEnd; 
        private String sendTimeStart; 
        private String sendType; 
        private String signName; 
        private String templateCode; 
        private String templateFormat; 

        private Builder() {
            super();
        } 

        private Builder(QueryRCSSendRecordsRequest request) {
            super(request);
            this.bizId = request.bizId;
            this.currentPage = request.currentPage;
            this.pageSize = request.pageSize;
            this.phoneNumber = request.phoneNumber;
            this.rcsId = request.rcsId;
            this.readStatus = request.readStatus;
            this.sendStatus = request.sendStatus;
            this.sendTimeEnd = request.sendTimeEnd;
            this.sendTimeStart = request.sendTimeStart;
            this.sendType = request.sendType;
            this.signName = request.signName;
            this.templateCode = request.templateCode;
            this.templateFormat = request.templateFormat;
        } 

        /**
         * <p>The ID of the sending receipt (business serial number).</p>
         * 
         * <strong>example:</strong>
         * <p>1000000001</p>
         */
        public Builder bizId(Long bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1.</p>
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
         * <p>The plaintext mobile phone number of the recipient. Exact match is used.</p>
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
         * <p>The unique ID of the 5G message (RcsId). Exact match is used.</p>
         * 
         * <strong>example:</strong>
         * <p>8f3a1c2e-5b7d-4e9a-9c1f-2d3e4f5a6b7c</p>
         */
        public Builder rcsId(String rcsId) {
            this.putQueryParameter("RcsId", rcsId);
            this.rcsId = rcsId;
            return this;
        }

        /**
         * <p>The read status. Valid values: UNKNOWN (unknown) and READ (read).</p>
         * 
         * <strong>example:</strong>
         * <p>READ</p>
         */
        public Builder readStatus(String readStatus) {
            this.putQueryParameter("ReadStatus", readStatus);
            this.readStatus = readStatus;
            return this;
        }

        /**
         * <p>The sending status. Valid values: SENDING, SEND_SUCCESS, and SEND_FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>SEND_SUCCESS</p>
         */
        public Builder sendStatus(String sendStatus) {
            this.putQueryParameter("SendStatus", sendStatus);
            this.sendStatus = sendStatus;
            return this;
        }

        /**
         * <p>The end time of the sending time range (inclusive). The end time cannot be earlier than the start time. A single request can span a maximum of 31 days.</p>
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
         * <p>The start time of the sending time range (inclusive). The format is yyyy-MM-dd HH:mm:ss. You can query data from up to six months ago.</p>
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
         * <p>The type of the sent message. Valid values: INPUT (proactive sending) and REPLY (reply message).</p>
         * 
         * <strong>example:</strong>
         * <p>INPUT</p>
         */
        public Builder sendType(String sendType) {
            this.putQueryParameter("SendType", sendType);
            this.sendType = sendType;
            return this;
        }

        /**
         * <p>The name of the signature.</p>
         * 
         * <strong>example:</strong>
         * <p>[Test Signature]</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The code of the 5G template.</p>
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
         * <p>The format of the template. Valid values: PLAIN_TEXT (plain text) and RCS (rich media).</p>
         * 
         * <strong>example:</strong>
         * <p>PLAIN_TEXT</p>
         */
        public Builder templateFormat(String templateFormat) {
            this.putQueryParameter("TemplateFormat", templateFormat);
            this.templateFormat = templateFormat;
            return this;
        }

        @Override
        public QueryRCSSendRecordsRequest build() {
            return new QueryRCSSendRecordsRequest(this);
        } 

    } 

}
